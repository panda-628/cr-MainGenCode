import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a document in the file system.
 */
class Document {
    private String name;
    private Date creationDate;
    private String author;
    private long size; // Size in bytes
    private Editor editor;

    /**
     * Constructor for Document.
     * @param name The name of the document.
     * @param creationDate The creation date of the document.
     * @param author The author of the document.
     * @param size The size of the document in bytes.
     * @param editor The editor assigned to the document.
     */
public Document() {
    }
    public Document(String name, Date creationDate, String author, long size, Editor editor) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
        editor.addDocument(this); // Maintain bidirectional relationship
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
 * Represents an editor used to manage documents.
 */
class Editor {
    private String name;
    private List<Document> documents;

    /**
     * Constructor for Editor.
     * @param name The name of the editor.
     */
public Editor() {
        this.documents = new ArrayList<>();
    }
    public Editor(String name) {
        this.name = name;
        this.documents = new ArrayList<>();
    }

    /**
     * Add a document to the editor's list.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Remove a document from the editor's list.
     * @param document The document to remove.
     */
    public void removeDocument(Document document) {
        documents.remove(document);
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Document> getDocuments() {
        return documents;
    }
}

/**
 * Represents the file system managing documents and editors.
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
     * Add a document to the file system.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Remove a document from the file system.
     * @param document The document to remove.
     */
    public void removeDocument(Document document) {
        documents.remove(document);
        document.getEditor().removeDocument(document); // Maintain bidirectional relationship
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return The sum of all document sizes. Returns 0 if no documents exist.
     */
    public long calculateTotalSize() {
        return documents.stream().mapToLong(Document::getSize).sum();
    }

    /**
     * Compute the average document size for each editor in the file system.
     * @return A map where keys are editor names and values are the average sizes.
     */
    public Map<String, Double> computeAverageSizePerEditor() {
        Map<String, List<Long>> sizeMap = documents.stream()
            .collect(Collectors.groupingBy(
                doc -> doc.getEditor().getName(),
                Collectors.mapping(Document::getSize, Collectors.toList())
            ));

        Map<String, Double> averageMap = new HashMap<>();
        for (Map.Entry<String, List<Long>> entry : sizeMap.entrySet()) {
            double average = entry.getValue().stream().mapToLong(Long::longValue).average().orElse(0.0);
            averageMap.put(entry.getKey(), average);
        }
        return averageMap;
    }

    /**
     * Count the number of documents created after a specified date.
     * @param date The specified date.
     * @return The count of documents created after the given date.
     */
    public int countDocumentsAfterDate(Date date) {
        return (int) documents.stream()
            .filter(doc -> doc.getCreationDate().after(date))
            .count();
    }

    /**
     * Count the number of documents for each editor in the file system.
     * @return A map where keys are editor names and values are the counts.
     */
    public Map<String, Long> countDocumentsPerEditor() {
        return documents.stream()
            .collect(Collectors.groupingBy(
                doc -> doc.getEditor().getName(),
                Collectors.counting()
            ));
    }

    /**
     * Retrieve the names of authors whose documents are edited with a specified editor.
     * @param editorName The name of the editor.
     * @return A list of author names.
     */
    public List<String> retrieveAuthorsByEditor(String editorName) {
        return documents.stream()
            .filter(doc -> doc.getEditor().getName().equals(editorName))
            .map(Document::getAuthor)
            .distinct()
            .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:04:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
