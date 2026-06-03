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
