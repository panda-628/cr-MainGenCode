import java.util.*;
import java.util.stream.Collectors;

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

    // Getter and Setter methods for each property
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
}

/**
 * Represents an editor for documents.
 */
class Editor {
    private String name;

public Editor() {
    }
    public Editor(String name) {
        this.name = name;
    }

    // Getter and Setter methods for editor name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Manages a collection of documents in the file system.
 */
class FileSystem {
    private List<Document> documents;

    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    /**
     * Adds a document to the file system.
     * @param document The document to be added.
     * @return A message indicating the result of the operation.
     */
    public String addDocument(Document document) {
        documents.add(document);
        return "Document added: " + document.getName();
    }

    /**
     * Removes a document from the file system.
     * @param document The document to be removed.
     * @return A message indicating the result of the operation.
     */
    public String removeDocument(Document document) {
        if (documents.remove(document)) {
            return "Document removed: " + document.getName();
        } else {
            return "Document not found: " + document.getName();
        }
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The total size of all documents, or 0 if no documents exist.
     */
    public int calculateTotalSize() {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor in the file system.
     * @return A map of editor names to their average document sizes.
     */
    public Map<String, Double> computeAverageSizeByEditor() {
        return documents.stream()
                .collect(Collectors.groupingBy(doc -> doc.getEditor().getName(),
                        Collectors.averagingInt(Document::getSize)));
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The date to compare against.
     * @return The count of documents created after the specified date.
     */
    public long countDocumentsAfterDate(Date date) {
        return documents.stream()
                .filter(doc -> doc.getCreationDate().after(date))
                .count();
    }

    /**
     * Counts the number of documents for each editor in the file system.
     * @return A map of editor names to their document counts.
     */
    public Map<String, Long> countDocumentsByEditor() {
        return documents.stream()
                .collect(Collectors.groupingBy(doc -> doc.getEditor().getName(), Collectors.counting()));
    }

    /**
     * Retrieves the names of all authors whose documents are edited by a specified editor.
     * @param editorName The name of the editor to filter by.
     * @return A set of author names whose documents are edited by the specified editor.
     */
    public Set<String> getAuthorsByEditor(String editorName) {
        return documents.stream()
                .filter(doc -> doc.getEditor().getName().equals(editorName))
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:04:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
