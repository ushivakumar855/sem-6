def merge_files(file_list, output_name):
    with open(output_name, 'w', encoding='utf-8') as outfile:
        for i, fname in enumerate(file_list):
            with open(fname, 'r', encoding='utf-8') as infile:
                content = infile.read()
                outfile.write(content)
                if i < len(file_list) - 1:
                    outfile.write("\n\n---\n\n") # Add a horizontal rule between sections

unit3_files = [
    "Unit_3_Topic_1_Storage_Foundations.md",
    "Unit_3_Topic_2_Partitioning.md",
    "Unit_3_Topic_3_Replication.md",
    "Unit_3_Topic_4_Distributed_Principles.md"
]

unit4_files = [
    "Unit_4_Topic_1_Models_and_Fault_Tolerance.md",
    "Unit_4_Topic_2_Cluster_Coordination.md",
    "Unit_4_Topic_3_Advanced_Infrastructure.md",
    "Unit_4_Topic_4_Security_and_Advanced.md"
]

merge_files(unit3_files, "Unit_3_Merged_Study_Guide.md")
merge_files(unit4_files, "Unit_4_Merged_Study_Guide.md")
print("Merge complete.")
