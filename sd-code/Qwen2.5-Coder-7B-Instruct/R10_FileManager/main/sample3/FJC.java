import java.util.*;
import java.time.LocalDate;

/**
 * Represents a document in the file system.
 */
class Document {
    private String name;
    private LocalDate creationDate;
    private String author;
    private long size;

    /**
     * Constructor for Document.
     * @param name The name of the document.
     * @param creationDate The creation date of the document.
     * @param author The author of the document.
     * @param size The size of the document in bytes.
     */
public Document() {
    }
    public Document(String name, LocalDate creationDate, String author, long size) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
    }

    // Getters and Setters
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
}

/**
 * Represents a text document.
 */
class TextDocument extends Document {
    private Editor editor;

    /**
     * Constructor for TextDocument.
     * @param name The name of the document.
     * @param creationDate The creation date of the document.
     * @param author The author of the document.
     * @param size The size of the document in bytes.
     * @param editor The editor associated with the document.
     */
public TextDocument() {
    }
    public TextDocument(String name, LocalDate creationDate, String author, long size, Editor editor) {
        super(name, creationDate, author, size);
        this.editor = editor;
    }

    // Getters and Setters
    public Editor getEditor() {
        return editor;
    }

    public void setEditor(Editor editor) {
        this.editor = editor;
    }
}

/**
 * Represents an image document.
 */
class ImageDocument extends Document {
    private Editor editor;

    /**
     * Constructor for ImageDocument.
     * @param name The name of the document.
     * @param creationDate The creation date of the document.
     * @param author The author of the document.
     * @param size The size of the document in bytes.
     * @param editor The editor associated with the document.
     */
public ImageDocument() {
    }
    public ImageDocument(String name, LocalDate creationDate, String author, long size, Editor editor) {
        super(name, creationDate, author, size);
        this.editor = editor;
    }

    // Getters and Setters
    public Editor getEditor() {
        return editor;
    }

    public void setEditor(Editor editor) {
        this.editor = editor;
    }
}

/**
 * Represents a video document.
 */
class VideoDocument extends Document {
    private Editor editor;

    /**
     * Constructor for VideoDocument.
     * @param name The name of the document.
     * @param creationDate The creation date of the document.
     * @param author The author of the document.
     * @param size The size of the document in bytes.
     * @param editor The editor associated with the document.
     */
public VideoDocument() {
    }
    public VideoDocument(String name, LocalDate creationDate, String author, long size, Editor editor) {
        super(name, creationDate, author, size);
        this.editor = editor;
    }

    // Getters and Setters
    public Editor getEditor() {
        return editor;
    }

    public void setEditor(Editor editor) {
        this.editor = editor;
    }
}

/**
 * Represents an editor.
 */
class Editor {
    private String name;

    /**
     * Constructor for Editor.
     * @param name The name of the editor.
     */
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
}

/**
 * Manages documents in the file system.
 */
class FileSystem {
    private List<Document> documents;

    /**
     * Constructor for FileSystem.
     */
    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    /**
     * Adds a document to the file system.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Removes a document from the file system.
     * @param document The document to remove.
     */
    public void removeDocument(Document document) {
        documents.remove(document);
    }

    /**
     * Lists all documents in the file system.
     * @return A list of all documents.
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The total size of all documents in bytes.
     */
    public long calculateTotalSize() {
        return documents.stream().mapToLong(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor in the file system.
     * @return A map where the key is the editor's name and the value is the average size.
     */
    public Map<String, Double> calculateAverageSizePerEditor() {
        Map<String, List<Document>> documentsByEditor = documents.stream()
                .collect(Collectors.groupingBy(document -> document.getEditor().getName()));

        Map<String, Double> averageSizes = new HashMap<>();
        documentsByEditor.forEach((editorName, editorDocuments) -> {
            long totalSize = editorDocuments.stream().mapToLong(Document::getSize).sum();
            averageSizes.put(editorName, (double) totalSize / editorDocuments.size());
        });

        return averageSizes;
    }

    /**
     * Counts the number of documents in the file system created after a specified date.
     * @param date The date after which documents were created.
     * @return The number of documents created after the specified date.
     */
    public int countDocumentsCreatedAfterDate(LocalDate date) {
        return (int) documents.stream()
                .filter(document -> document.getCreationDate().isAfter(date))
                .count();
    }

    /**
     * Counts the number of documents for each editor in the file system.
     * @return A map where the key is the editor's name and the value is the count of documents.
     */
    public Map<String, Long> countDocumentsPerEditor() {
        return documents.stream()
                .collect(Collectors.groupingBy(document -> document.getEditor().getName(), Collectors.counting()));
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor in the file system.
     * @param editorName The name of the editor.
     * @return A list of author names.
     */
    public List<String> getAuthorsForEditor(String editorName) {
        return documents.stream()
                .filter(document -> document.getEditor().getName().equals(editorName))
                .map(Document::getAuthor)
                .distinct()
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:55:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R10_FileManager_sample3\src\FJC.java:223: 错误: 找不到符号
                .collect(Collectors.groupingBy(document -> document.getEditor().getName()));
                         ^
  符号:   变量 Collectors
  位置: 类 FileSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R10_FileManager_sample3\src\FJC.java:251: 错误: 找不到符号
                .collect(Collectors.groupingBy(document -> document.getEditor().getName(), Collectors.counting()));
                         ^
  符号:   变量 Collectors
  位置: 类 FileSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R10_FileManager_sample3\src\FJC.java:251: 错误: 找不到符号
                .collect(Collectors.groupingBy(document -> document.getEditor().getName(), Collectors.counting()));
                                                                                           ^
  符号:   变量 Collectors
  位置: 类 FileSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R10_FileManager_sample3\src\FJC.java:261: 错误: 找不到符号
                .filter(document -> document.getEditor().getName().equals(editorName))
                                            ^
  符号:   方法 getEditor()
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R10_FileManager_sample3\src\FJC.java:264: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 FileSystem
5 个错误
=== END COMPILE LOG ===*/
