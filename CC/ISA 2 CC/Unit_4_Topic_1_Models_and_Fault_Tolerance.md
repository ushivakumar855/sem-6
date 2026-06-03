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
