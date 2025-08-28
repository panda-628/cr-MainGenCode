import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a document with attributes like name, creation date, author, size, and editor.
 */
 class Document {
    private String name;
    private Date creationDate;
    private String author;
    private long size;
    private Editor editor;

    /**
     * Constructor to initialize a document.
     * @param name The name of the document.
     * @param creationDate The creation date of the document.
     * @param author The author of the document.
     * @param size The size of the document.
     */
public Document() {
    }
    public Document(String name, Date creationDate, String author, long size) {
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
 * Represents an editor with a name, and manages documents created by it.
 */
 class Editor {
    private String name;
    private List<Document> documents;

    /**
     * Constructor to initialize an editor.
     * @param name The name of the editor.
     */
public Editor() {
        this.documents = new ArrayList<>();
    }
    public Editor(String name) {
        this.name = name;
        this.documents = new ArrayList<>();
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

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    // Methods to manage documents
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

    // Methods to manage documents
    public void addDocument(Document document) {
        documents.add(document);
    }

    public void removeDocument(Document document) {
        documents.remove(document);
    }

    public List<Document> listDocuments() {
        return documents;
    }
}

/**
 * Manages documents and provides functionality to calculate total size, average size per editor, count documents created after a date, count documents per editor, and retrieve authors for a specific editor.
 */
 class DocumentManager {
    private List<Document> documents;

public DocumentManager() {
    }
    public DocumentManager(List<Document> documents) {
        this.documents = documents;
    }

    /**
     * Calculates the total size of all documents.
     * @return The total size of all documents.
     */
    public long calculateTotalSize() {
        return documents.stream().mapToLong(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor.
     * @return A map where keys are editor names and values are average document sizes.
     */
    public Map<String, Double> averageSizePerEditor() {
        return documents.stream()
                .collect(Collectors.groupingBy(
                        document -> document.getEditor().getName(),
                        Collectors.averagingLong(Document::getSize)
                ));
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The date to check.
     * @return The count of documents created after the specified date.
     */
    public long countDocumentsCreatedAfter(Date date) {
        return documents.stream()
                .filter(document -> document.getCreationDate().after(date))
                .count();
    }

    /**
     * Counts the number of documents for each editor.
     * @return A map where keys are editor names and values are counts of documents.
     */
    public Map<String, Long> countDocumentsPerEditor() {
        return documents.stream()
                .collect(Collectors.groupingBy(
                        document -> document.getEditor().getName(),
                        Collectors.counting()
                ));
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor whose documents are to be retrieved.
     * @return A set of author names.
     */
    public Set<String> retrieveAuthorsForEditor(Editor editor) {
        return documents.stream()
                .filter(document -> document.getEditor() == editor)
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:20:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
