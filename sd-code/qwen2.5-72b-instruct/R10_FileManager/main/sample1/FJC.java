import java.util.*;

/**
 * Represents a document in the file system.
 */
class Document {
    private String name;
    private Date creationDate;
    private String author;
    private double size; // in KB
    private Editor editor;

    /**
     * Constructs a new Document.
     * @param name The name of the document.
     * @param creationDate The creation date of the document.
     * @param author The author of the document.
     * @param size The size of the document in KB.
     * @param editor The editor assigned to the document.
     */
public Document() {
    }
    public Document(String name, Date creationDate, String author, double size, Editor editor) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getCreationDate() { return creationDate; }
    public void setCreationDate(Date creationDate) { this.creationDate = creationDate; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public double getSize() { return size; }
    public void setSize(double size) { this.size = size; }

    public Editor getEditor() { return editor; }
    public void setEditor(Editor editor) { this.editor = editor; }
}

/**
 * Represents an editor used for managing documents.
 */
class Editor {
    private String name;

    /**
     * Constructs a new Editor.
     * @param name The name of the editor.
     */
public Editor() {
    }
    public Editor(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

/**
 * Represents the file system that manages documents and editors.
 */
class FileSystem {
    private List<Document> documents;

    /**
     * Constructs a new FileSystem.
     */
    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    /**
     * Adds a document to the file system.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        if (!documents.contains(document)) {
            documents.add(document);
        }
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
    public List<Document> listAllDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The sum of all document sizes. Returns 0 if no documents exist.
     */
    public double calculateTotalSize() {
        return documents.stream().mapToDouble(Document::getSize).sum();
    }

    /**
     * Computes the average size of documents for each editor.
     * @return A map where keys are editor names and values are average sizes.
     */
    public Map<String, Double> computeAverageSizePerEditor() {
        Map<String, List<Double>> editorSizes = new HashMap<>();
        for (Document doc : documents) {
            String editorName = doc.getEditor().getName();
            editorSizes.computeIfAbsent(editorName, k -> new ArrayList<>()).add(doc.getSize());
        }

        Map<String, Double> averages = new HashMap<>();
        for (Map.Entry<String, List<Double>> entry : editorSizes.entrySet()) {
            double average = entry.getValue().stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
            averages.put(entry.getKey(), average);
        }
        return averages;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The specified date.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreationDate().after(date))
                .count();
    }

    /**
     * Counts the number of documents for each editor.
     * @return A map where keys are editor names and values are document counts.
     */
    public Map<String, Integer> countDocumentsPerEditor() {
        Map<String, Integer> editorCounts = new HashMap<>();
        for (Document doc : documents) {
            String editorName = doc.getEditor().getName();
            editorCounts.put(editorName, editorCounts.getOrDefault(editorName, 0) + 1);
        }
        return editorCounts;
    }

    /**
     * Retrieves the names of authors whose documents are edited with a specified editor.
     * @param editor The specified editor.
     * @return A set of author names.
     */
    public Set<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor().getName().equals(editor.getName()))
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:43:36
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R10_FileManager_sample1\src\FJC.java:164: 错误: 找不到符号
                .collect(Collectors.toSet());
                         ^
  符号:   变量 Collectors
  位置: 类 FileSystem
1 个错误
=== END COMPILE LOG ===*/
