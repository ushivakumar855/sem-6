# Information Retrieval with BM25 and BERT-based Re-Ranking

**Name:** Shivakumar
**SRN:** PES1UG23CS659
**Section:** K


---

## 1. Project Objective
The goal of this assignment is to design and implement a high-performance information retrieval (IR) pipeline. By combining traditional lexical matching with modern neural re-ranking techniques, the system achieves a balance between computational efficiency and high precision. The pipeline follows a hierarchical structure: Lexical Retrieval -> Semantic Re-ranking -> Deep Interaction Re-ranking.

## 2. Step-by-Step Implementation

### Step 1: Environment Configuration & Data Preparation
The implementation begins with setting up the necessary software environment. We utilize the `beir` library for dataset management, `rank_bm25` for the initial retrieval pass, and `sentence-transformers` for the deep learning models.
- **Dataset:** We use the **SciFact** dataset, which contains scientific claims and corresponding evidence from research papers.
- **Data Loading:** The corpus (documents), queries, and relevance judgments (ground truth) are loaded using the `GenericDataLoader`.

### Step 2: Stage 1 - Lexical Retrieval (BM25)
To handle large-scale corpora efficiently, we first prune the search space.
- **Indexing:** We build a BM25 index by tokenizing the combined title and text of all documents in the corpus.
- **Retrieval:** For every query, we use the BM25 algorithm to extract the **top 100 candidate documents**. This lexical pass ensures that we capture documents with high keyword overlap quickly.

### Step 3: Performance Benchmarking (Evaluation Framework)
We implement a custom evaluation suite to measure the effectiveness of our retrieval stages using standard IR metrics:
- **Precision@10:** Measures the accuracy of the top 10 results.
- **Recall@10:** Measures the ability to find all relevant documents within the top 10.
- **MRR (Mean Reciprocal Rank):** Evaluates the rank of the first relevant document.

### Step 4: Stage 2 - Semantic Re-Ranking (Bi-Encoder)
Lexical matching often fails when the query and document use different synonyms. To solve this, we introduce a **Bi-Encoder** (`multi-qa-MiniLM-L6-cos-v1`).
- **Embedding:** Queries and the 100 candidate documents are independently encoded into dense vectors.
- **Re-ranking:** We calculate the Cosine Similarity between the query vector and document vectors to re-rank the candidates based on semantic meaning rather than just keywords.

### Step 5: Stage 3 - Precision Maximization (Cross-Encoder)
The final refinement stage uses a **Cross-Encoder** (`cross-encoder/ms-marco-MiniLM-L-6-v2`) for maximum accuracy.
- **Interaction:** Unlike the Bi-Encoder, the Cross-Encoder processes the query and document pair simultaneously.
- **Refinement:** It performs word-level cross-attention, allowing for a deeper understanding of the relationship between the claim and the evidence. This produces the final, highly precise ranked list of results.

### Step 6: Final Evaluation and Comparison
The pipeline concludes by comparing the metrics across all three stages. We typically observe a significant jump in MRR and Precision as we move from BM25 to the neural re-rankers, demonstrating the power of hybrid IR systems.
