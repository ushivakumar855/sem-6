import markdown
import os
import win32com.client
import time

def md_to_pdf(md_files, output_pdf_name):
    # 1. Consolidate and Convert to HTML
    full_html = "<html><head><meta charset='utf-8'><style>body { font-family: 'Segoe UI', Arial, sans-serif; line-height: 1.6; padding: 40px; } h1 { color: #2c3e50; border-bottom: 2px solid #2c3e50; } h2 { color: #34495e; margin-top: 30px; } table { border-collapse: collapse; width: 100%; margin: 20px 0; } th, td { border: 1px solid #ddd; padding: 12px; text-align: left; } th { background-color: #f2f2f2; } code { background-color: #f8f8f8; padding: 2px 4px; border-radius: 4px; font-family: monospace; }</style></head><body>"
    
    for file in md_files:
        if os.path.exists(file):
            with open(file, 'r', encoding='utf-8') as f:
                md_content = f.read()
                full_html += markdown.markdown(md_content, extensions=['tables', 'fenced_code'])
                full_html += "<hr style='page-break-after: always;'>" # Add page break between topics
        else:
            print(f"Warning: {file} not found.")
            
    full_html += "</body></html>"
    
    html_file = output_pdf_name.replace('.pdf', '.html')
    with open(html_file, 'w', encoding='utf-8') as f:
        f.write(full_html)
    
    print(f"HTML intermediate created: {html_file}")

    # 2. Use Word to convert HTML to PDF
    try:
        word = win32com.client.Dispatch("Word.Application")
        word.Visible = False
        
        # Absolute path needed for Word
        abs_html_path = os.path.abspath(html_file)
        abs_pdf_path = os.path.abspath(output_pdf_name)
        
        doc = word.Documents.Open(abs_html_path)
        
        # wdFormatPDF = 17
        doc.SaveAs(abs_pdf_path, FileFormat=17)
        doc.Close()
        word.Quit()
        print(f"Successfully created: {output_pdf_name}")
        
        # Cleanup HTML
        os.remove(html_file)
        
    except Exception as e:
        print(f"Error during Word conversion: {e}")

if __name__ == "__main__":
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
    
    print("Starting Unit 3 conversion...")
    md_to_pdf(unit3_files, "Unit_3_Master_Study_Guide.pdf")
    
    print("\nStarting Unit 4 conversion...")
    md_to_pdf(unit4_files, "Unit_4_Master_Study_Guide.pdf")
