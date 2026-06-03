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
