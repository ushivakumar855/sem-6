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
