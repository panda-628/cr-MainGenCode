import java.util.*;

 class Document {
    private String name;
    private Date creationDate;
    private String author;
    private int size;

public Document() {
    }
    public Document(String name, Date creationDate, String author, int size) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
    }

    public String getName() {
        return name;
    }

    public String getCreationDate() {
        return creationDate.toString();
    }

    public String getAuthor() {
        return author;
    }

    public int getSize() {
        return size;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setSize(int size) {
        this.size = size;
    }
}

 class Editor {
    private String name;

public Editor() {
    }
    public Editor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

 class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private Map<String, List<Document>> editors = new HashMap<>();
    
    public FileSystem() {
        // Initialize empty document list and empty editor map
    }

    public void addDocument(Document document, Editor editor) {
        documents.add(document);
        if (!editors.containsKey(editor.getName())) {
            editors.put(editor.getName(), new ArrayList<>());
        }
        editors.get(editor.getName()).add(document);
    }

    public void removeDocument(Document document) {
        documents.remove(document);
        for (Map.Entry<String, List<Document>> entry : editors.entrySet()) {
            if (entry.getValue().contains(document)) {
                entry.getValue().remove(document);
                if (entry.getValue().isEmpty()) {
                    entry.getKey();
                    entry.getValue();
                    // Handle removal of empty editor entry if needed
                }
            }
        }
    }

    /**
     * Calculate the total size of all documents.
     * @return Total size or 0 if no documents
     */
    public int totalSize() {
        int total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    /**
     * Compute average size for each editor.
     * @param editorName the name of the editor
     * @return average size or 0 if no documents for the editor
     */
    public double averageSizePerEditor(String editorName) {
        List<Document> editorDocs = getEditor(editorName);
        if (editorDocs.isEmpty()) {
            return 0;
        }
        return totalSizePerEditor(editorName) / editorDocs.size();
    }

    private int totalSizePerEditor(String editorName) {
        int total = 0;
        for (Document doc : getEditor(editorName)) {
            total += doc.getSize();
        }
        return total;
    }

    /**
     * Count documents created after a specified date.
     * @param date the date to compare against
     * @return count of documents created after the date
     */
    public int countDocumentsAfter(Date date) {
        return (int) documents.stream().filter(doc -> doc.getCreationDate() > date).count();
    }

    /**
     * Count documents for each editor.
     * @param editorName the name of the editor
     * @return count of documents for the editor
     */
    public int countDocumentsPerEditor(String editorName) {
        List<Document> editorDocs = getEditor(editorName);
        return editorDocs == null ? 0 : editorDocs.size();
    }

    /**
     * Retrieve names of all authors using a specified editor.
     * @param editorName the name of the editor
     * @return set of author names
     */
    public Set<String> countAuthorsPerEditor(String editorName) {
        List<Document> editorDocs = getEditor(editorName);
        Set<String> authors = new HashSet<>();
        for (Document doc : editorDocs) {
            authors.add(doc.getAuthor());
        }
        return authors;
    }

    private List<Document> getEditor(String editorName) {
        return editors.get(editorName) != null ? editors.get(editorName) : new ArrayList<>();
    }

    private List<Document> getDocumentByDate(String date) {
        return documents.stream().filter(doc -> doc.getCreationDate() > date).collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:31:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample10\src\FJC.java:134: 错误: 二元运算符 '>' 的操作数类型错误
        return (int) documents.stream().filter(doc -> doc.getCreationDate() > date).count();
                                                                            ^
  第一个类型:  String
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample10\src\FJC.java:166: 错误: 二元运算符 '>' 的操作数类型错误
        return documents.stream().filter(doc -> doc.getCreationDate() > date).collect(Collectors.toList());
                                                                      ^
  第一个类型:  String
  第二个类型: String
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample10\src\FJC.java:166: 错误: 找不到符号
        return documents.stream().filter(doc -> doc.getCreationDate() > date).collect(Collectors.toList());
                                                                                      ^
  符号:   变量 Collectors
  位置: 类 FileSystem
3 个错误
=== END COMPILE LOG ===*/
