# Unit 3: Storage Foundations - Exam Reference

## 1. Storage Virtualization
Storage Virtualization is the pooling of physical storage from multiple network storage devices into a single logical storage unit managed from a central console.

### Levels of Virtualization
*   **Host Level:** Managed by software on the server (e.g., LVM in Linux).
*   **Network Level:** Managed by a device in the network (e.g., SAN switches).
*   **Array Level:** Managed by the storage controller itself (hardware level).

## 2. Storage Types Comparison Matrix

| Feature | Block Storage | File Storage | Object Storage |
| :--- | :--- | :--- | :--- |
| **Data Unit** | Blocks (Fixed size) | Files (Hierarchical) | Objects (Flat space) |
| **Access Method** | Fibre Channel / iSCSI | NFS / SMB | REST / HTTP (API) |
| **Metadata** | None | Limited | Rich/Customizable |
| **Best For** | Databases, OS Boot | Office Docs, Shares | Multimedia, Backups |
| **Scalability** | Lower | Moderate | **Infinite** |

## 3. Object Storage Deep Dive
*   **Flat Address Space:** Unlike hierarchical folders, objects are stored in "buckets" using a unique Key. This eliminates the latency of tree-traversal.
*   **Components:** Data (the payload) + Metadata (info about data) + Unique ID.
*   **Performance:** Lookup time is constant $O(1)$ regardless of volume.

## 4. Mnemonics & Memory Aids
**"B-F-O" Hierarchy (Performance vs Flexibility):**
*   **B**lock = **B**ase (Raw, Fast, for Databases).
*   **F**ile = **F**older (Organized, for Humans).
*   **O**bject = **O**cean (Infinite, Flat, for the Web).

## 5. GATE Focus Point: Addressability
*   **Question Type:** Comparison of access latency.
*   **Key Fact:** Object storage avoids "Inode" bottlenecks found in File Systems. In a file system, finding a file requires $O(\text{depth of tree})$. In object storage, it is a Hash-table lookup $O(1)$.


---

# Unit 3: Partitioning, Consistent Hashing, and Rebalancing - Exam Reference

## 1. Core Concepts of Partitioning
*   **Goal:** Break large volumes of data into smaller partitions distributed across a cluster to scale IO and query performance parallelly.
*   **Skew:** When some partitions have more data than others, reducing effectiveness.
*   **Hot Spot:** A partition with disproportionately high load (extreme skew).

## 2. Approaches to Partitioning
1.  **Vertical Partitioning:** Partitioning by columns. Sets of columns are stored on different data stores to improve performance (no two critical columns stored together).
2.  **Workload Driven Partitioning:** Data access patterns are analyzed, and partitions are formed accordingly to improve throughput/response time.
3.  **Partitioning by Random Assignment:** Simple, avoids hotspots, distributes evenly. **Disadvantage:** Reading requires querying all nodes in parallel.
4.  **Horizontal Partitioning (Static):**
    *   **By Key-Range:** Assigns a continuous range of keys (e.g., timestamps). Good for range scans but can lead to hot spots (e.g., all writes go to today's partition).
    *   **Schema Based:** Designed to minimize distributed transactions by keeping related rows in the same partition.
    *   **Graph Partitioning:** Workload-based static partition by analyzing data access patterns.
    *   **By Hash of Key:** Applies a hash function to the key to assign the partition. Evens out distribution, avoids skew/hotspots. **Disadvantage:** Loses efficient range queries.

## 3. Distributed Hashing & Consistent Hashing
*   **The Rehashing Problem:** Using `hash(key) % N` means if `N` (number of servers) changes, most keys will need to be moved, causing heavy load.
*   **Consistent Hashing:** Maps servers and keys onto an abstract circle (hash ring). A key is assigned to the closest server moving clockwise. If a server is added/removed, only a small fraction of keys (those belonging to that specific segment) move.

## 4. Partitioning with Secondary Indexes
Secondary indexes do not identify records uniquely but find occurrences of a value (e.g., "find all red cars").
1.  **Document-based Partitioning (Local Index):**
    *   Each partition maintains its own secondary index for its documents only.
    *   **Writes:** Fast (only deal with the partition containing the document).
    *   **Reads:** Expensive. Requires querying all partitions and combining results (**Scatter/Gather**). Prone to tail latency amplification.
2.  **Term-based Partitioning (Global Index):**
    *   Constructs a global index that covers data in all partitions. The index itself is partitioned by the term being searched.
    *   **Reads:** Efficient (client requests only the partition containing the term).
    *   **Writes:** Slower and complicated (a single document write may affect multiple partitions of the index).

## 5. Strategies for Rebalancing Partitions
The process of moving load from one node to another when throughput increases, datasets grow, or machines fail/join.
*   **Hash mod N:** Excessively expensive (do not use).
*   **Fixed number of partitions:** Create many more partitions than nodes. When a node is added, it steals entire partitions from existing nodes. Number of partitions is independent of nodes.
*   **Dynamic Partitioning:** Partitions split when they exceed a size and merge when they shrink. Number of partitions adapts to data volume.
*   **Partitioning proportionally to nodes:** Fixed number of partitions *per node*. Size of partition grows with dataset size while nodes are unchanged. When nodes increase, partitions become smaller again.

## 6. Request Routing (Service Discovery)
How clients find the right IP and port for a partition:
*   **Approach 1:** Client contacts any node (Round-Robin). Node handles or forwards the request.
*   **Approach 2:** Client sends request to a routing tier (partition-aware load balancer) which forwards it.
*   **Approach 3:** Client is partition-aware and connects directly to the node.
*   **Approach 4 (ZooKeeper):** Nodes register with ZooKeeper. The routing tier subscribes to ZooKeeper. When ownership changes, ZooKeeper notifies the routing tier (used by HBase, SolrCloud, older Kafka).

## 7. Mnemonics & Memory Aids
**"S-H-A-R-D" (Goals of Partitioning):**
*   **S**cale throughput.
*   **H**otspot avoidance.
*   **A**vailability.
*   **R**outing efficiency.
*   **D**istribution (avoid Skew).

## 8. GATE Focus Point: Secondary Indexes
*   **Question Type:** Trade-offs in Read vs. Write performance.
*   **Key Fact:** Local Indexes (Document-based) optimize writes but use Scatter/Gather for reads. Global Indexes (Term-based) optimize reads but require distributed transactions (often asynchronous) for writes.


---

# Unit 3: Replication Strategies - Exam Reference

## 1. Why Replicate Data?
Replication is keeping a copy of the same data on multiple machines.
*   **Latency:** Keep data geographically close to users.
*   **Availability:** System continues working even if parts fail (fault tolerance).
*   **Throughput:** Scale out the number of machines serving read queries.

## 2. Leader-Based Replication (Master-Slave)
*   **How it works:** One replica is the **Leader**. All writes MUST go to the leader. The leader writes to local storage and sends a replication log to **Followers** (Read Replicas). Clients can read from any replica.
*   **Synchronous vs. Asynchronous:**
    *   *Synchronous:* Leader waits for followers to confirm the write before telling the user "success". (Safe, but slow. If a follower fails, write blocks).
    *   *Asynchronous:* Leader sends the message and immediately tells user "success" without waiting. (Fast, but risks data loss if leader fails before followers catch up).
*   **Implementation of Logs:**
    1.  **Statement-based:** Logs every SQL statement (e.g., `INSERT...`).
    2.  **Write-ahead log (WAL) shipping:** Appends bytes of writes to disk.
    3.  **Change data capture (CDC) / Logical log:** Sequence of records describing writes at the row level. Good for external parsing.
    4.  **Trigger-based:** Application layer code executes on data change.
*   **Handling Failures:**
    *   *Follower Failure (Catch-up recovery):* Follower reconnects, requests missing logs based on its last processed transaction, and catches up.
    *   *Leader Failure (Failover):* Complex. A follower must be promoted. Clients reconfigured. Can be manual or automatic.
*   **Replication Lag:** The delay between a write on the leader and it reflecting on the follower. Leads to **Eventual Consistency** (readers might temporarily see stale data).
    *   *Solution:* **Reading your own writes** (always read critical data or user's own updates from the leader).

## 3. Multi-Leader Replication (Master-Master)
*   **How it works:** More than one node can accept writes. Each leader simultaneously acts as a follower to other leaders.
*   **Use Cases:** Multi-datacenter operations, Clients with offline operation (local DB acts as leader), Collaborative editing.
*   **Advantages over Single-Leader:**
    *   *Performance:* Writes are processed locally (no internet latency to a distant leader).
    *   *Tolerance:* If one datacenter goes down, others continue independently.
    *   *Network Tolerance:* Tolerates temporary network interruptions between datacenters (replication is asynchronous).
*   **Challenges:** **Write Conflicts**. If two users edit the same record at two different leaders simultaneously.
    *   *Resolution:* Conflict avoidance (route same records to same leader), Converging (Last write wins using timestamps/UUIDs), or Custom Application Logic.
*   **Topologies:** Circular (A->B->C->A), Star (Root to others), All-to-all (best for avoiding single point of failure).

## 4. Leaderless Replication (Dynamo-Style)
*   **How it works:** All nodes are peers. A client broadcasts writes/reads to *all* replicas in parallel. No single bottleneck.
*   **Quorum (The "Magic" Formula):**
    *   To be successful, an operation must be acknowledged by a minimum number of nodes ($k$).
    *   $n$ = total replicas, $w$ = write quorum, $r$ = read quorum.
    *   **Rule for Consistency:** $w + r > n$. If this holds, at least one node in the read quorum will have the newest data (overlap).
    *   Typically, $n$ is odd (3, 5), and $w = r = (n+1)/2$.
*   **Catching Up (Node failures):**
    *   **Read Repair:** When a client reads from multiple nodes and detects a stale value (based on version number), it writes the newer value back to the stale node.
    *   **Anti-Entropy:** Background process (e.g., Gossip protocol) constantly comparing and copying missing data between replicas.
*   **Concurrent Writes:** Handled via "Last Write Wins" or Version Vectors (tracking versions per replica to determine "happens-before" relationships).

## 5. Mnemonics & Memory Aids
**The Replication "L-M-N" (Types of Replication):**
*   **L**eader-based: Single boss, bottleneck, easy to manage.
*   **M**ulti-leader: Multiple bosses (datacenters), conflict resolution needed.
*   **N**o-leader (Leaderless): Everyone is equal, relies on Quorum ($w+r>n$) and Read Repair.

## 6. GATE Focus Point: Quorum Calculations
*   **Question Type:** Determining valid read/write quorums.
*   **Formula:** $w + r > n$
*   *Example:* If $n=5$. If $w=3$, what must $r$ be for strong consistency? $r$ must be $> 2$, so $r$ is at least $3$. If $w=2$ (fast writes), $r$ must be $4$ (slow reads).


---

# Unit 3: Distributed Principles - Exam Reference

## 1. Consistency Models
*   **Definition:** Consistency ensures that all nodes in a replicated system have the same values for a data item.
*   **Eventual Consistency:** A weak guarantee. If writes stop, all replicas will eventually converge to the same value after an unspecified time. Improves performance but can lead to edge cases during high concurrency or faults.
*   **Sequential Consistency (Lamport):** All processes see the same order of memory access operations, but the exact order may not match real time. Not deterministic.
*   **Causal Consistency:** Relaxes sequential consistency. Only operations that are causally related (one influences the other) must be seen in the same order by all processes.
*   **PRAM (Pipelined RAM) Consistency:** Writes from a single process are seen by all others in the order they were performed. Writes from different processes can be seen in different orders.
*   **Strict Consistency (Linearizability):** Strong consistency. A read always returns the value of the most recent write, regardless of the process's location. Ensures atomic-like operations across multiple copies.
    *   *Linearizability Testing:* Can use operations like **cas** (compare and set) to enforce atomicity. Single-leader and Consensus algorithms (like ZooKeeper) can be linearizable. Multi-leader and Leaderless generally are not.

## 2. CAP Theorem
*   **Definition:** In a distributed data system with replication, it is impossible to simultaneously guarantee all three:
    *   **C - Consistency:** All reads receive the most recent write or an error.
    *   **A - Availability:** All working nodes return a valid response (no errors/timeouts), but it might not be the most recent data.
    *   **P - Partition Tolerance:** The system continues to operate despite network failures/delays between nodes.
*   **The Trade-off:** Since network partitions (P) are unavoidable in the cloud, systems must choose between **CP** (Consistency + Partition Tolerance) or **AP** (Availability + Partition Tolerance).
*   **Examples:**
    *   **CP:** MongoDB, HBase, BigTable, Redis (Blocks access during a partition to ensure consistency).
    *   **AP:** Cassandra, CouchDB, DynamoDB (Returns data during a partition, but it might be stale - eventual consistency).
    *   **CA:** RDBMS like MySQL (Not partition tolerant, so not truly distributed in the CAP sense).
*   **Criticism:** It's not a binary choice but a continuum. The theorem ignores latency. "Latency can be seen as another word for availability" due to timeouts.

## 3. Distributed Transactions & ACID
*   **Transaction:** A set of discrete steps that must all complete (Commit) or all fail (Abort/Revert).
*   **ACID Properties:**
    *   **A**tomic: All or nothing. No intermediate states.
    *   **C**onsistent: Invariants hold before and after (e.g., total money remains the same).
    *   **I**solated (Serializable): Concurrent transactions yield the same result as if run serially.
    *   **D**urable: Committed results are permanent and survive failures.
*   **Distributed Transactions:** Operations performed across multiple data repositories. Challenge is handling failures while preserving integrity.

## 4. Two-Phase Commit (2PC) Protocol
Used to ensure atomicity across distributed sites. A transaction must be committed at all sites or aborted at all sites.

*   **Architecture:** Involves a **Coordinator** and **Local Transaction Managers (Sites/Nodes)**.
*   **Phase 1: The Prepare Phase**
    1.  Coordinator logs `prepare T` and sends `prepare T` message to all sites.
    2.  Sites do necessary work. If ready to commit, they log `Ready T` and reply with `Ready T` to the Coordinator (entering pre-committed state, holding locks).
    3.  If a site cannot commit, it logs and replies `Don't Commit T`.
*   **Phase 2: The Commit/Abort Phase**
    1.  If Coordinator receives `Ready T` from **ALL** sites: Logs `Commit T` and sends `commit T` to all sites. Sites commit, release locks, and reply `Done`.
    2.  If Coordinator receives **ANY** `Don't commit T` (or times out): Logs `Abort T` and sends `abort T` to all sites. Sites roll back, release locks, and reply `Done`.

## 5. Mnemonics & Memory Aids
**CAP Triangle:**
*   **C**onsistent (Always right).
*   **A**vailable (Always answers).
*   **P**artition-Tolerant (Always survives splits).
*   *Rule:* You can only pick 2 when the network fails.

**2PC - The Wedding Mnemonic:**
*   **Phase 1 (The Vows):** Coordinator (Priest) asks "Are you ready?". Sites (Couple) say "I am ready" (Hold locks).
*   **Phase 2 (The Pronouncement):** If both said yes, Priest says "You are married" (Commit). If anyone said no or ran away, Priest says "Wedding cancelled" (Abort).

## 6. GATE Focus Point: 2PC Blocking
*   **Question Type:** Analyzing the blocking nature of 2PC.
*   **Key Fact:** In 2PC, if a site sends `Ready T` and then the Coordinator crashes before sending Phase 2 instructions, the site is **BLOCKED**. It must hold its locks indefinitely until the Coordinator recovers because it doesn't know if the global decision was Commit or Abort.
