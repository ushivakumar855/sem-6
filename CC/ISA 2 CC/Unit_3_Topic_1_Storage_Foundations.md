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
