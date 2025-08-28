import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a document in the file system.
 */
class Document {
    private String name;
    private LocalDate creationDate;
    private String author;
    private long size;
    private Editor editor;

    /**
     * Constructor for Document.
     * @param name The name of the document.
     * @param creationDate The creation date of the document.
     * @param author The author of the document.
     * @param size The size of the document.
     * @param editor The editor used for the document.
     */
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
 * Represents a file system containing documents.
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
     * @return A list of documents.
     */
    public List<Document> listDocuments() {
        return documents;
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The total size of all documents.
     */
    public long calculateTotalSize() {
        return documents.stream().mapToLong(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor.
     * @return A map of editors to their average document sizes.
     */
    public Map<Editor, Double> computeAverageDocumentSizePerEditor() {
        Map<Editor, List<Document>> editorDocuments = new HashMap<>();
        for (Document document : documents) {
            editorDocuments.computeIfAbsent(document.getEditor(), k -> new ArrayList<>()).add(document);
        }
        Map<Editor, Double> averageSizes = new HashMap<>();
        for (Map.Entry<Editor, List<Document>> entry : editorDocuments.entrySet()) {
            averageSizes.put(entry.getKey(), entry.getValue().stream().mapToLong(Document::getSize).average().orElse(0.0));
        }
        return averageSizes;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The date to compare against.
     * @return The count of documents created after the specified date.
     */
    public long countDocumentsCreatedAfterDate(LocalDate date) {
        return documents.stream().filter(document -> document.getCreationDate().isAfter(date)).count();
    }

    /**
     * Counts the number of documents for each editor.
     * @return A map of editors to the count of their documents.
     */
    public Map<Editor, Long> countDocumentsPerEditor() {
        Map<Editor, Long> documentCounts = new HashMap<>();
        for (Document document : documents) {
            documentCounts.merge(document.getEditor(), 1L, Long::sum);
        }
        return documentCounts;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor to filter by.
     * @return A list of author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(document -> document.getEditor().equals(editor))
                .map(Document::getAuthor)
                .distinct()
                .toList();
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

    // Getter and Setter method
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:14:47
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
