import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a document in the file system.
 */
 class Document {
    private String name;
    private LocalDate creationDate;
    private String author;
    private long size;
    private Editor editor;

public Document() {
    }
    public Document(String name, LocalDate creationDate, String author, long size, Editor editor) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
    }

    // Getter and Setter methods
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public long getSize() {
        return size;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public Editor getEditor() {
        return editor;
    }

    public void setEditor(Editor editor) {
        this.editor = editor;
    }
}

/**
 * Represents an editor that can create documents.
 */
 class Editor {
    private String name;
    private List<Document> documents;

public Editor() {
        this.documents = new ArrayList<>();
    }
    public Editor(String name) {
        this.name = name;
        this.documents = new ArrayList<>();
    }

    // Getter and Setter methods
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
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
}

/**
 * Represents a file system containing multiple documents.
 */
 class FileSystem {
    private List<Document> documents;

    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    // Getter and Setter methods
    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    public void addDocument(Document document) {
        documents.add(document);
    }

    public void removeDocument(Document document) {
        documents.remove(document);
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return The total size of all documents.
     */
    public long calculateTotalSize() {
        return documents.stream().mapToLong(Document::getSize).sum();
    }

    /**
     * Compute the average document size for each editor in the file system.
     * @return A map with editor names as keys and average document sizes as values.
     */
    public Map<String, Double> computeAverageDocumentSizePerEditor() {
        return documents.stream()
                .collect(Collectors.groupingBy(Document::getEditor, Collectors.averagingLong(Document::getSize)));
    }

    /**
     * Count the number of documents in the file system that were created after a specified date.
     * @param date The date after which documents were created.
     * @return The number of documents created after the specified date.
     */
    public long countDocumentsCreatedAfter(LocalDate date) {
        return documents.stream().filter(doc -> doc.getCreationDate().isAfter(date)).count();
    }

    /**
     * Count the number of documents for each editor in the file system.
     * @return A map with editor names as keys and counts of documents as values.
     */
    public Map<String, Long> countDocumentsPerEditor() {
        return documents.stream()
                .collect(Collectors.groupingBy(Document::getEditor, Collectors.counting()));
    }

    /**
     * Retrieve the names of all authors whose documents are edited with a specified editor in the file system.
     * @param editorName The name of the editor.
     * @return A set of author names.
     */
    public Set<String> getAuthorsForEditor(String editorName) {
        return documents.stream()
                .filter(doc -> doc.getEditor().getName().equals(editorName))
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:55:43
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R10_FileManager_sample1\src\FJC.java:146: 错误: 不兼容的类型: 推论变量 K 具有不兼容的上限
                .collect(Collectors.groupingBy(Document::getEditor, Collectors.averagingLong(Document::getSize)));
                        ^
    等式约束条件：String
    下限：Editor
  其中, K,T,A,D是类型变量:
    K扩展已在方法 <T,K,A,D>groupingBy(Function<? super T,? extends K>,Collector<? super T,A,D>)中声明的Object
    T扩展已在方法 <T,K,A,D>groupingBy(Function<? super T,? extends K>,Collector<? super T,A,D>)中声明的Object
    A扩展已在方法 <T,K,A,D>groupingBy(Function<? super T,? extends K>,Collector<? super T,A,D>)中声明的Object
    D扩展已在方法 <T,K,A,D>groupingBy(Function<? super T,? extends K>,Collector<? super T,A,D>)中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R10_FileManager_sample1\src\FJC.java:164: 错误: 不兼容的类型: 推论变量 K 具有不兼容的上限
                .collect(Collectors.groupingBy(Document::getEditor, Collectors.counting()));
                        ^
    等式约束条件：String
    下限：Editor
  其中, K,T,A,D是类型变量:
    K扩展已在方法 <T,K,A,D>groupingBy(Function<? super T,? extends K>,Collector<? super T,A,D>)中声明的Object
    T扩展已在方法 <T,K,A,D>groupingBy(Function<? super T,? extends K>,Collector<? super T,A,D>)中声明的Object
    A扩展已在方法 <T,K,A,D>groupingBy(Function<? super T,? extends K>,Collector<? super T,A,D>)中声明的Object
    D扩展已在方法 <T,K,A,D>groupingBy(Function<? super T,? extends K>,Collector<? super T,A,D>)中声明的Object
2 个错误
=== END COMPILE LOG ===*/
