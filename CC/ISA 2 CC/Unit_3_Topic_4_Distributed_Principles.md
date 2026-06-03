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
