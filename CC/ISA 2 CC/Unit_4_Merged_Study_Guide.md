# Unit 4: Distributed Models, Communication & Fault Tolerance - Exam Reference

## 1. Master-Slave vs. P2P Models

**Client/Server (Master-Slave) Architecture:**
*   **Structure:** Asymmetric. One node provides services (Server/Master), others consume (Clients/Slaves/Workers).
*   **Characteristics:**
    *   Hierarchy exists; nodes are unequal.
    *   Master acts as a central coordinator (easy decision making).
    *   **Vulnerability:** Single-Point-of-Failure (SPOF) at the master.
    *   **Scalability:** Cannot scale out indefinitely; master becomes a performance bottleneck.
*   **Real-World Example:** Hadoop MapReduce (Single Master assigns work to multiple worker nodes).
*   **Cloud Control Context:** Eucalyptus (Cloud Controller acts as master over Cluster/Node controllers).

**Peer-to-Peer (P2P) Architecture:**
*   **Structure:** Symmetric. Every node acts as both a client and a server.
*   **Characteristics:**
    *   No hierarchy; all nodes are equal. No central coordinator.
    *   **No SPOF:** Highly resilient to faults and attacks.
    *   **Scalability:** Can scale out indefinitely (no master bottleneck).
    *   **Vulnerability:** Harder to manage, secure, and make global decisions because no node has a global state view.
*   **Real-World Example:** Amazon Aurora (Multi-master clusters with read/write capacity).

## 2. Unreliable Communication & Distributed Failures
Distributed systems are prone to "partial failures" (some parts broken, others working fine), which are non-deterministic.

*   **Communication Issues:**
    *   **Lost Requests/Responses:** Packets dropped due to network issues.
    *   **Queueing/Network Congestion:** Busy links cause packets to wait in switch queues. In multi-tenant clouds, "noisy neighbors" cause unpredictable queueing delays (jitter).
    *   **Unbounded Delays:** Asynchronous networks have no upper limit on delivery time. Timeouts must be chosen experimentally.
*   **Fault Models:**
    1.  **Crash-stop faults:** Node stops responding and never comes back.
    2.  **Crash recovery faults:** Node crashes but restarts later (loses in-memory state, keeps stable storage).
    3.  **Byzantine (arbitrary) faults:** Node exhibits arbitrary behavior (doing absolutely anything).
*   **Failure Detection:**
    *   **Heartbeats:** Nodes periodically send signals. If missed, declared failed (e.g., Google File System Master checking Chunkservers). Can be Centralized, All-to-All, or Ring topology.
    *   **Probing:** Sending lightweight service requests and waiting for a response.

## 3. Fault Tolerance & High Availability
**Goal:** Ensure the system continues operating un-interrupted despite component failures.

*   **Key Metrics:**
    *   **MTBF (Mean Time Between Failures):** Total uptime / # of breakdowns. (Higher is better).
    *   **MTTF (Mean Time To Failure):** Average time between *non-repairable* failures.
    *   **MTTR (Mean Time To Recovery):** Average time to fix a failure.
    *   **System Availability Formula:** $MTTF / (MTTF + MTTR)$.
*   **Approaches to Fault Tolerance:**
    1.  **Redundancy:** Eliminating SPOF via backup hardware/software.
    2.  **Reliability:** Dependability of components.
    3.  **Repairability:** Lowering MTTR.
    4.  **Recoverability:** Overcoming momentary failures (e.g., Checkpointing, Rollbacks, Error Control Coding like Parity/Hamming).
*   **Strategies for dealing with Partial Failures (Microservices):**
    *   **Retries with Exponential Backoff:** Retrying failed requests with increasing delays.
    *   **Timeouts:** Ensuring clients don't block indefinitely.
    *   **Circuit Breakers:** If error rate is too high, trip the circuit to stop calling the failing service immediately.
    *   **Fallbacks:** Returning cached data or a default value when a request fails.
    *   **Bulkheads (Isolate Failures):** Separate thread pools for different functions so one failure doesn't crash everything.
*   **Failover Architecture:**
    *   **Active-Active (Symmetric):** Both servers run applications. If one fails, the survivor handles both. (Continuous Availability).
    *   **Active-Passive (Asymmetric):** Primary handles traffic; standby does nothing until primary fails. Requires "Failback" once primary recovers.

## 4. Mnemonics & Memory Aids
**P2P vs Master-Slave (The Team vs The Boss):**
*   *Master-Slave:* Dictatorship. Fast decisions, but if the boss (Master) dies, work stops (SPOF).
*   *P2P:* Democracy. Everyone is equal, survives deaths easily, but takes forever to agree on things.

**Microservice Failure Patterns (The "CRAB" Defense):**
*   **C**ircuit Breakers (Stop the bleeding).
*   **R**etries (Try again).
*   **A**sync communication (Don't wait around).
*   **B**ulkheads / Backoff (Isolate the damage / wait longer).

## 5. GATE Focus Point: Availability Calculation
*   **Question Type:** Calculating uptime percentages or MTBF.
*   *Formula:* Percentage Availability = (Time agreed to be up - Downtime) / Time agreed to be up.
*   *Example:* If a system is monitored for 24 hours (86400s) and goes down for 10 mins (600s). Availability = (86400 - 600) / 86400 = 99.31%.


---

# Unit 4: Cluster Coordination - Exam Reference

## 1. Consensus in Distributed Systems
*   **Problem:** Getting all non-faulty nodes in a distributed system to agree on a single data value, despite failures, slow networks, or lack of a global clock.
*   **Requirements:**
    *   **Agreement:** All non-faulty nodes decide on the *same* value.
    *   **Termination:** All non-faulty nodes *eventually* decide.
    *   **Validity:** The decided value must have been proposed by some node.
    *   **Integrity:** A node decides at most once.
*   **Synchronous vs. Asynchronous:**
    *   *Synchronous:* Bounded message delays. Consensus is achievable.
    *   *Asynchronous:* Unbounded delays (like the Internet). **FLP Impossibility** states that deterministic consensus is impossible if even one node might crash. Probabilistic solutions are used in practice.
*   **Paxos Algorithm:** A family of consensus algorithms.
    *   *Roles:* **Proposer** (proposes value), **Acceptor** (votes on value), **Learner** (learns final decision). Nodes can play multiple roles.
    *   *Mechanism:* Two phases (Prepare/Promise, Accept/Accepted) using majority quorums and monotonically increasing proposal numbers to handle conflicts and failures.

## 2. Leader Election
*   **Goal:** Designate a single node as the coordinator to simplify synchronization and avoid conflicts. Must handle leader failure automatically.
*   **Ring Election Algorithm:**
    *   Nodes are arranged in a logical ring.
    *   When a node detects leader failure, it sends an `ELECTION` message with its ID clockwise.
    *   Nodes append their ID or forward the highest ID. The node with the highest ID wins.
    *   **Complexity:** Worst case requires $3(N-1)$ messages.
    *   *Problem:* If a node fails *during* the election, the algorithm might stall.
*   **Bully Algorithm:**
    *   Assumes every node can communicate with every other node and knows all IDs.
    *   When a node detects leader failure, it sends `ELECTION` to all nodes with *higher* IDs.
    *   If no higher ID responds, it declares itself the leader (`COORDINATOR` message).
    *   If a higher ID responds (`OK`), the lower ID waits for the higher ID to finish the election.
    *   **Complexity:** Worst case message overhead is $O(N^2)$ when the lowest ID node initiates. Best case is $O(N)$ when the second-highest ID initiates.

## 3. Distributed Locking
*   **Why use locks?**
    *   *Efficiency:* Prevent multiple nodes from doing identical expensive work.
    *   *Correctness:* Prevent data corruption from concurrent writes.
*   **Challenges:**
    *   If a node acquires a lock and crashes, the lock might be held forever (Deadlock).
    *   *Solution:* **Leases (Timeouts)**. The lock automatically expires.
*   **The GC Pause Problem & Fencing:**
    *   If a node acquires a lock, pauses (e.g., Garbage Collection), and the lease expires, another node might get the lock. When the first node wakes up, it still thinks it has the lock and writes corrupt data.
    *   *Solution:* **Fencing Tokens**. The lock server issues a monotonically increasing token (e.g., 33, 34). The storage server rejects writes with older tokens.

## 4. Apache ZooKeeper
*   **What is it?** An open-source, high-performance coordination service for distributed applications. Acts as a centralized cluster manager.
*   **Features:** Naming service, Configuration management, Distributed locks, Leader election.
*   **Architecture:**
    *   Works as an **Ensemble** (cluster) of servers. One Leader, rest are Followers.
    *   Data is stored in-memory in a hierarchical namespace (like a file system) called **znodes**.
    *   *Reads:* Fast, served by any connected follower.
    *   *Writes:* Must go through the Leader and require majority consensus (using the **Zab Protocol** / Atomic Broadcast).
*   **Znodes:**
    *   *Persistent:* Must be deleted explicitly.
    *   *Ephemeral:* Automatically deleted when the client session (TCP connection) ends. Crucial for detecting node failures (used heavily in leader election/locks).
    *   *Sequence:* Appends an increasing counter to the name.
*   **Watches:** Clients can set "watches" on znodes to be instantly notified of changes (e.g., if the leader znode is deleted).

## 5. Mnemonics & Memory Aids
**Consensus Properties (V-A-T-I):**
*   **V**alidity (Must be a proposed idea).
*   **A**greement (Everyone agrees).
*   **T**ermination (Must actually finish).
*   **I**ntegrity (Only decide once).

**Leader Election Algorithms:**
*   **Ring:** "Pass the baton in a circle." Highest ID wins. Vulnerable to breaks in the circle.
*   **Bully:** "Biggest guy wins." Shout at everyone bigger than you. If they don't answer, you're the boss. Expensive ($O(N^2)$) if the smallest guy starts it.

## 6. GATE Focus Point: Bully Algorithm Overhead
*   **Question Type:** Calculating message complexity in best/worst cases.
*   **Scenario:** 5 nodes (P1 to P5). P5 (Leader) fails.
    *   *Worst Case:* P1 detects it. P1 sends to P2,P3,P4,P5. P2 sends to P3,P4,P5. P3 sends to P4,P5. P4 sends to P5. Total messages = $O(N^2)$.
    *   *Best Case:* P4 detects it. P4 sends to P5. No reply. P4 broadcasts "I am leader" to P1,P2,P3. Fast and efficient.


---

# Unit 4: Advanced Infrastructure & Reliability - Exam Reference

## 1. Reverse Proxies & Forward Proxies
*   **Reverse Proxy:** Sits in front of backend web servers and forwards client requests to them. Clients think they are communicating directly with the reverse proxy.
    *   **Benefits:**
        *   **Security:** Hides backend servers (Zero Trust architecture), protects against DDoS.
        *   **Scalability/Flexibility:** Load balancing across multiple servers. No single point of failure.
        *   **Web Acceleration & Caching:** Caches static content to reduce backend load and speed up responses.
        *   **Identity Branding:** Conceals external service URLs (e.g., payment gateways).
    *   **Examples:** Nginx, Apache, Caddy.
*   **Forward Proxy:** Sits in front of client machines and forwards their requests to the Internet. Used by clients to bypass restrictions, block content (e.g., school firewalls), or protect identity/anonymity.

## 2. Nginx Architecture
*   **Structure:** Master-Slave, Event-driven, asynchronous, and non-blocking.
*   **Master:** Allocates jobs to workers and does not wait for responses (asynchronous).
*   **Workers:** Handle thousands of requests in a *single-threaded* manner. This saves RAM/ROM by working on the same memory space. Can handle 10,000+ simultaneous connections with low resources.
*   **Uses:** Load balancing, Security (TLS/SSL), Caching, Protocol Support (HTTP/2, gRPC).

## 3. Scalability vs. Elasticity
*   **Scalability:** Ability to increase workload capacity with existing hardware resources (pre-planned, long-term growth).
    *   *Vertical Scaling (Scale Up):* Adding more CPU/RAM to an existing server (or replacing it with a bigger one).
    *   *Horizontal Scaling (Scale Out):* Adding more servers/instances to split the workload.
*   **Elasticity:** System's ability to grow or shrink dynamically in real-time in response to changing workload demands (immediate, variable shifts).

## 4. Hybrid Cloud & Cloud Bursting
*   **Hybrid Cloud:** Combination of private and public clouds. Primary benefit is **agility**.
    *   *Benefits:* Cost savings, Disaster recovery, Flexibility, Separating critical (private) from non-critical (public) workloads, incremental cloud adoption.
*   **Cloud Bursting:** A configuration between private and public clouds. When the private cloud reaches 100% capacity due to a spike in demand, the overflow traffic is directed to the public cloud.
    *   *Use Cases:* Software development (CI/CD, testing), Marketing campaigns, Big data modeling, Seasonal businesses (Holiday shopping).
    *   *Example Implementation:* OpenNebula used with a reverse proxy (Nginx) to distribute load between local VMs and AWS EC2 instances.

## 5. Multitenancy & Multitenant Databases
*   **Definition:** A single instance of a software application serves multiple customers (tenants). Resources are shared to maximize efficiency and lower costs.
*   **Database Architecture Types:**
    1.  **Shared Machine, Separate DB Process:** Low scalability.
    2.  **One Database per Tenant (Separate Tables):** Single app instance, but each tenant has their own DB. Good isolation, lower scalability due to DB overhead.
    3.  **Single Multi-tenant Database (Shared Table):** Highest scalability. All tenant data is in the same table, differentiated by a `Tenant ID` column. Requires strict access control.
*   **Customization in Shared Tables:**
    *   *Pre-allocated columns:* Reserves space, but wastes memory if unused.
    *   *Name-Value pairs:* Space efficient but requires complex JOINs to reconstruct data.
    *   *XML Method:* Final column stores arbitrary XML.
*   **Security & Resource Sharing:** Requires **Authentication** (Centralized or Decentralized/Federated) and **Access Control** (Roles, Business Rules, ACLs, or Capability-based).

## 6. Failure Detection & Application Recovery
*   **Failure Monitoring:**
    *   *Heartbeats (Push):* Instance periodically sends "I am alive" to the monitor.
    *   *Probes (Pull):* Monitor periodically asks "Are you alive?".
    *   *Dual Scheme:* Starts with Push, switches to Pull if a heartbeat is missed.
    *   *Thresholds:* High thresholds are set for missed beats to avoid "false failures" caused by transient network overloads.
*   **Redirection:** Once a failure is detected, new requests are routed elsewhere (e.g., using HTTP 302 redirects).
*   **Application Recovery:**
    *   **Check-point/Restart:** System periodically saves state. If an app fails, it restarts from the last checkpoint.
    *   *Distributed Checkpointing:* All processes are checkpointed. If one fails, *all* are restarted from a common checkpoint. Limits scalability and risks data loss for in-transit messages.

## 7. Mnemonics & Memory Aids
**Scaling Types:**
*   **Vertical:** Building a taller skyscraper (bigger server).
*   **Horizontal:** Building a subdivision of identical houses (more servers).

**Proxy Directions:**
*   **Reverse Proxy:** Protects the **Server** (stands in front of the backend).
*   **Forward Proxy:** Protects the **Client** (stands in front of the user).

## 8. GATE Focus Point: Nginx Threading Model
*   **Question Type:** Understanding how Nginx handles high concurrency.
*   **Key Fact:** Nginx workers are **single-threaded** and use an asynchronous, non-blocking, event-driven architecture. This is contrary to traditional multi-threaded web servers (like older Apache versions) and is the reason for its high performance and low memory footprint.


---

# Unit 4: Cloud Security & Advanced Concepts - Exam Reference

## 1. Cloud Security Fundamentals
*   **Objectives:** Confidentiality, Integrity, Availability (CIA Triad), plus Cost-effectiveness, Reliability, and Performance.
*   **Infrastructure Types:** Security must be applied to both **Physical Infrastructure** (data centers) and **Virtual Infrastructure** (VMs, hypervisors).
*   **Physical Security:** Protection against intruders, natural disasters (floods), and human error. Requires a multi-layered approach (CCTV, man traps, backup systems, trained staff). *Rule:* Security is only as strong as its weakest link.
*   **Virtual Security Best Practices:**
    *   **Time Synchronization (NTP):** Crucial for log analysis and correlating events across distributed systems.
    *   **Identity Management (IMS):** Needs to scale. Often uses Federated Identity for Single Sign-On (SSO) across systems.
    *   **Access Management:** Multi-factor authentication for admins. No shared admin accounts. Whitelisting IP addresses.
    *   **Break-Glass Procedures:** Bypassing normal security controls in emergencies (must trigger alarms).
    *   **Key Management:** Secure generation, archiving, and revocation of encryption keys.
    *   **Security Testing:** Must test before deployment *and* continuously monitor for vulnerabilities (IDS/IPS).

## 2. Risk Management
The process of evaluating risks, deciding how to control them, and monitoring their operation.
*   **NIST Security Controls:** Divided into Technical, Operational, and Management categories.
*   **FIPS 200 Security Requirements:**
    *   *Low-Impact:* Limited degradation, primary functions still work.
    *   *Moderate-Impact:* Significant degradation, primary functions still work.
    *   *High-Impact:* Incapable of performing primary functions. (Needs greatest security controls).
*   **Risk Management Process:**
    1.  Categorize Information (Criticality & Sensitivity).
    2.  Select Security Controls.
    3.  Assess Risk (Do controls provide adequate protection?).
    4.  Implement Controls.
    5.  Operational Monitoring.
    6.  Periodic Review (for new threats/software).

## 3. Security Design Patterns
Standardized solutions to common security problems.
*   **Defense in Depth:** Layered defenses (e.g., VPN + Whitelisted IP + MFA).
*   **Honeypots:** Decoy systems to attract and trap attackers. Deployed by providers or customers.
*   **Sandboxes:** Executing software in a restricted environment to limit potential damage.
*   **Network Patterns:**
    *   *VM Isolation:* Encrypting traffic between VMs on the same hardware.
    *   *Subnet Isolation:* Physically separating admin, customer, and storage networks.
*   **Common Management Database (CMDB):** A central inventory of IT components and their configurations to simplify security management.

## 4. Cloud Threats: DoS & EDoS
*   **DoS (Denial of Service):** Overwhelming a target to render it unavailable to legitimate users. Targets capacity (Buffer Overflow or Flood attacks).
*   **DDoS (Distributed DoS):** Uses a network of compromised devices (**Botnet** made of zombies/bots) to launch the attack. Hard to block because the IP addresses belong to legitimate devices.
*   **EDoS (Economic Denial of Sustainability):** An attack specific to the cloud. Instead of crashing the server, it triggers the cloud's *auto-scaling* feature. The attacker generates fake traffic over a long period, causing the victim to consume massive resources and receive a huge bill, making the service economically unsustainable.

## 5. Edge and Fog Computing
*   **Problem with Cloud:** High latency, massive bandwidth costs for IoT, privacy concerns.
*   **Edge Computing:** Places storage and compute resources *closer* to where data is produced (devices, gateways, micro-data centers).
    *   *Benefits:* Ultra-low latency (single-digit ms), Bandwidth optimization (filter/compress data before sending to cloud), Enhanced Privacy (local processing keeps sensitive data off the public internet), Resilience (works offline).
*   **Heterogeneity Problem:** Edge devices range from tiny sensors to powerful gateways. *Solution:* "Computing Stream" - breaking apps into blocks and scheduling them dynamically across devices based on capacity/battery.
*   **Definitions:**
    *   *Cloudlet:* Mobile micro-cloud (data center in a box) at the edge.
    *   *Micro Data Center:* Small, self-contained modular unit.
    *   *Fog Computing:* Hierarchical resource pooling between the edge and the cloud.
*   **Frameworks:** OpenStack, Azure IoT Edge, AWS Greengrass.

## 6. Mnemonics & Memory Aids
**Risk Categories (TOM):**
*   **T**echnical
*   **O**perational
*   **M**anagement

**DoS vs. EDoS:**
*   **D**oS = **D**own the server (Short, massive spike).
*   **E**DoS = **E**mpty the wallet (Long, slow burn to trigger auto-scaling bills).

## 7. GATE Focus Point: EDoS Mechanics
*   **Question Type:** Differentiating between traditional attacks and cloud-native attacks.
*   **Key Fact:** DDoS aims to exhaust *technical* resources (CPU/Bandwidth) causing an outage. EDoS aims to exhaust *financial* resources by exploiting the cloud's elasticity (auto-scaling), meaning the service stays up, but the owner goes bankrupt.
