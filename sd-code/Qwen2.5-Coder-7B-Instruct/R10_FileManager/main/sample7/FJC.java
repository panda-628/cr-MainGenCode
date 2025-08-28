import java.util.*;

/**
 * Represents a document in the file system.
 */
class Document {
    private String name;
    private Date creationDate;
    private String author;
    private int size;
    private Editor editor;

public Document() {
    }
    public Document(String name, Date creationDate, String author, int size, Editor editor) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public Editor getEditor() {
        return editor;
    }

    public void setEditor(Editor editor) {
        this.editor = editor;
    }

    @Override
    public String toString() {
        return "Document{" +
                "name='" + name + '\'' +
                ", creationDate=" + creationDate +
                ", author='" + author + '\'' +
                ", size=" + size +
                ", editor=" + editor +
                '}';
    }
}

/**
 * Represents an editor in the file system.
 */
class Editor {
    private String name;
    private Set<Document> documents = new HashSet<>();

public Editor() {
    }
    public Editor(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(Set<Document> documents) {
        this.documents = documents;
    }

    public void addDocument(Document document) {
        documents.add(document);
        document.setEditor(this);
    }

    public void removeDocument(Document document) {
        documents.remove(document);
        document.setEditor(null);
    }

    @Override
    public String toString() {
        return "Editor{" +
                "name='" + name + '\'' +
                ", documents=" + documents +
                '}';
    }
}

/**
 * Represents the file system containing multiple documents.
 */
class FileSystem {
    private Set<Document> documents = new HashSet<>();

public FileSystem() {
    }
    public Set<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(Set<Document> documents) {
        this.documents = documents;
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return The total size of all documents.
     */
    public int calculateTotalSize() {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Compute the average document size for each editor in the file system.
     * @return A map of editors and their average document sizes.
     */
    public Map<Editor, Double> computeAverageDocumentSize() {
        Map<Editor, Double> averageSizeMap = new HashMap<>();
        for (Editor editor : documents.stream().map(Document::getEditor).distinct().collect(Collectors.toList())) {
            List<Document> documentsByEditor = documents.stream()
                    .filter(doc -> doc.getEditor().equals(editor))
                    .collect(Collectors.toList());
            averageSizeMap.put(editor, (double) documentsByEditor.stream().mapToInt(Document::getSize).sum() / documentsByEditor.size());
        }
        return averageSizeMap;
    }

    /**
     * Count the number of documents in the file system that were created after a specified date.
     * @param date The specified date.
     * @return The count of documents created after the specified date.
     */
    public long countDocumentsCreatedAfter(Date date) {
        return documents.stream().filter(doc -> doc.getCreationDate().after(date)).count();
    }

    /**
     * Count the number of documents for each editor in the file system.
     * @return A map of editors and their document counts.
     */
    public Map<Editor, Long> countDocumentsByEditor() {
        return documents.stream()
                .collect(Collectors.groupingBy(Document::getEditor, Collectors.counting()));
    }

    /**
     * Retrieve the names of all authors whose documents are edited with a specified editor in the file system.
     * @param editor The specified editor.
     * @return A set of author names.
     */
    public Set<String> getAuthorsForEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor().equals(editor))
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }

    @Override
    public String toString() {
        return "FileSystem{" +
                "documents=" + documents +
                '}';
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:55:44
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R10_FileManager_sample7\src\FJC.java:149: 错误: 找不到符号
        for (Editor editor : documents.stream().map(Document::getEditor).distinct().collect(Collectors.toList())) {
                                                                                            ^
  符号:   变量 Collectors
  位置: 类 FileSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R10_FileManager_sample7\src\FJC.java:152: 错误: 找不到符号
                    .collect(Collectors.toList());
                             ^
  符号:   变量 Collectors
  位置: 类 FileSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R10_FileManager_sample7\src\FJC.java:173: 错误: 找不到符号
                .collect(Collectors.groupingBy(Document::getEditor, Collectors.counting()));
                         ^
  符号:   变量 Collectors
  位置: 类 FileSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R10_FileManager_sample7\src\FJC.java:173: 错误: 找不到符号
                .collect(Collectors.groupingBy(Document::getEditor, Collectors.counting()));
                                                                    ^
  符号:   变量 Collectors
  位置: 类 FileSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R10_FileManager_sample7\src\FJC.java:185: 错误: 找不到符号
                .collect(Collectors.toSet());
                         ^
  符号:   变量 Collectors
  位置: 类 FileSystem
5 个错误
=== END COMPILE LOG ===*/
