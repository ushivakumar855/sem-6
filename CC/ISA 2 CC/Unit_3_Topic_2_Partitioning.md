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
