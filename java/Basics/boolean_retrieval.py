# BOOLEAN RETRIEVAL with file input

import re

# Read docs from file
docs = []
with open("movies2.txt", "r", encoding="utf-8") as f:
    for line in f:
        if line.strip():
            title, text = line.split("\t", 1)
            docs.append((title, text))
            print(title)

# Collect all terms (simple split on non-letters)
def tokenize(text):
    return re.findall(r"[A-Za-z]+", text.lower())  # lowercase words

print("fucntion call tokenizer ")
tokenize(text)

# Build vocabulary
vocab = []
for title, text in docs:
    for term in tokenize(text):
        if term not in vocab:
            vocab.append(term)

# Build incidence matrix
incidence = []
for term in vocab:
    row = []
    for title, text in docs:
        tokens = tokenize(text)
        row.append(1 if term in tokens else 0)
    incidence.append(row)

# After building incidence matrix
print("Indexing completed.")
print(f"Documents loaded: {len(docs)}")
print("Vocabulary size:", len(vocab))
print("Ready for queries...\n")

# Main loop
while True:
    print("\n-----------------------------")
    print("Enter Boolean Query (AND, OR, NOT)")
    print("Examples: film AND not comedy")
    print("Type EXIT to quit.")

    query = input("Query: ").strip()
    
    if query.upper() == "EXIT":
        print("Exiting program...")
        break

    print("Processing query:", query)
    result_vec = evaluate_query(query.upper())
    print("Query evaluated. Showing results...\n")
    show_results(result_vec)
    print("\n--- Query done ---")


# Get vector for term
def get_vector(term):
    term = term.lower()
    if term in vocab:
        return incidence[vocab.index(term)]
    return [0] * len(docs)

# Boolean operators
def AND(a, b): return [x & y for x, y in zip(a, b)]
def OR(a, b):  return [x | y for x, y in zip(a, b)]
def NOT(a):    return [1 - x for x in a]

# Evaluate simple Boolean queries
def evaluate_query(q):
    parts = q.split()

    if len(parts) == 2 and parts[0] == "NOT":
        return NOT(get_vector(parts[1]))

    if len(parts) == 3:
        t1, op, t2 = parts
        v1, v2 = get_vector(t1), get_vector(t2)
        if op == "AND": return AND(v1, v2)
        if op == "OR": return OR(v1, v2)

    if len(parts) == 4 and parts[1] == "AND" and parts[2] == "NOT":
        return AND(get_vector(parts[0]), NOT(get_vector(parts[3])))

    return [0] * len(docs)

# Show matches
def show_results(vec):
    print("\nMatching Documents:")
    found = False
    for i, bit in enumerate(vec):
        if bit == 1:
            print("✔", docs[i][0])
            found = True
    if not found:
        print("No matches")

# Main loop
print("Enter Boolean Queries (AND, OR, NOT, e.g. film AND matrix):")
query = input("Query: ").upper()
result_vec = evaluate_query(query)
show_results(result_vec)
