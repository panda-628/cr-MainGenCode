import java.util.*;
import java.time.LocalDate;

/**
 * Represents a document in the file system.
 */
class Document {
    private String name;
    private LocalDate creationDate;
    private String author;
    private double size; // in KB
    private Editor editor;

public Document() {
    }
    public Document(String name, LocalDate creationDate, String author, double size, Editor editor) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDate creationDate) { this.creationDate = creationDate; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public double getSize() { return size; }
    public void setSize(double size) { this.size = size; }

    public Editor getEditor() { return editor; }
    public void setEditor(Editor editor) { this.editor = editor; }
}

/**
 * Represents an editor used to manage documents.
 */
class Editor {
    private String name;

public Editor() {
    }
    public Editor(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Editor editor = (Editor) o;
        return Objects.equals(name, editor.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

/**
 * Represents the file system managing documents and editors.
 */
class FileSystem {
    private List<Document> documents;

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
     * @return True if the document was removed, false otherwise.
     */
    public boolean removeDocument(Document document) {
        return documents.remove(document);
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
     * @return The sum of all document sizes. Returns 0 if there are no documents.
     */
    public double calculateTotalSize() {
        return documents.stream().mapToDouble(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor.
     * @return A map where keys are editor names and values are average sizes.
     */
    public Map<String, Double> computeAverageSizePerEditor() {
        Map<String, List<Double>> editorSizes = new HashMap<>();
        for (Document doc : documents) {
            editorSizes.computeIfAbsent(doc.getEditor().getName(), k -> new ArrayList<>()).add(doc.getSize());
        }

        Map<String, Double> averages = new HashMap<>();
        for (Map.Entry<String, List<Double>> entry : editorSizes.entrySet()) {
            double average = entry.getValue().stream().mapToDouble(Double::doubleValue).average().orElse(0);
            averages.put(entry.getKey(), average);
        }
        return averages;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The specified date.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsAfterDate(LocalDate date) {
        return (int) documents.stream().filter(doc -> doc.getCreationDate().isAfter(date)).count();
    }

    /**
     * Counts the number of documents for each editor.
     * @return A map where keys are editor names and values are document counts.
     */
    public Map<String, Integer> countDocumentsPerEditor() {
        Map<String, Integer> editorCounts = new HashMap<>();
        for (Document doc : documents) {
            editorCounts.put(doc.getEditor().getName(), editorCounts.getOrDefault(doc.getEditor().getName(), 0) + 1);
        }
        return editorCounts;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editorName The name of the specified editor.
     * @return A set of author names.
     */
    public Set<String> retrieveAuthorsByEditor(String editorName) {
        return documents.stream()
                .filter(doc -> doc.getEditor().getName().equals(editorName))
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:43:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R10_FileManager_sample9\src\FJC.java:158: 错误: 找不到符号
                .collect(Collectors.toSet());
                         ^
  符号:   变量 Collectors
  位置: 类 FileSystem
1 个错误
=== END COMPILE LOG ===*/
