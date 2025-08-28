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
    private long size; // Size in bytes
    private Editor editor;

    /**
     * Constructs a new Document.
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

    public Editor getEditor() {
        return editor;
    }

    /**
     * Sets the editor for this document and updates the editor's document list.
     * @param editor The editor to assign to this document.
     */
    public void setEditor(Editor editor) {
        if (this.editor != null) {
            this.editor.removeDocument(this);
        }
        this.editor = editor;
        if (editor != null) {
            editor.addDocument(this);
        }
    }
}

/**
 * Represents an editor used to manage documents.
 */
class Editor {
    private String name;
    private List<Document> documents;

    /**
     * Constructs a new Editor.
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
        return Collections.unmodifiableList(documents);
    }

    /**
     * Adds a document to this editor's list.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        if (!documents.contains(document)) {
            documents.add(document);
        }
    }

    /**
     * Removes a document from this editor's list.
     * @param document The document to remove.
     */
    public void removeDocument(Document document) {
        documents.remove(document);
    }
}

/**
 * Represents the file system that manages documents and editors.
 */
class FileSystem {
    private List<Document> documents;
    private List<Editor> editors;

    /**
     * Constructs a new FileSystem with predefined editors.
     */
    public FileSystem() {
        this.documents = new ArrayList<>();
        this.editors = Arrays.asList(
                new Editor("Text Editor"),
                new Editor("Image Editor"),
                new Editor("Video Editor")
        );
    }

    // Getters
    public List<Document> getDocuments() {
        return Collections.unmodifiableList(documents);
    }

    public List<Editor> getEditors() {
        return Collections.unmodifiableList(editors);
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
        if (documents.contains(document)) {
            documents.remove(document);
            if (document.getEditor() != null) {
                document.getEditor().removeDocument(document);
            }
        }
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The sum of all document sizes. Returns 0 if there are no documents.
     */
    public long calculateTotalSize() {
        return documents.stream().mapToLong(Document::getSize).sum();
    }

    /**
     * Computes the average size of documents for each editor.
     * @return A map where the key is the editor name and the value is the average size.
     */
    public Map<String, Double> computeAverageSizePerEditor() {
        Map<String, Double> averageSizes = new HashMap<>();
        for (Editor editor : editors) {
            List<Document> editorDocuments = editor.getDocuments();
            double averageSize = editorDocuments.isEmpty() ? 0 :
                    editorDocuments.stream().mapToLong(Document::getSize).average().orElse(0);
            averageSizes.put(editor.getName(), averageSize);
        }
        return averageSizes;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The specified date.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsAfterDate(LocalDate date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreationDate().isAfter(date))
                .count();
    }

    /**
     * Counts the number of documents for each editor.
     * @return A map where the key is the editor name and the value is the document count.
     */
    public Map<String, Integer> countDocumentsPerEditor() {
        Map<String, Integer> documentCounts = new HashMap<>();
        for (Editor editor : editors) {
            documentCounts.put(editor.getName(), editor.getDocuments().size());
        }
        return documentCounts;
    }

    /**
     * Retrieves the names of authors whose documents are edited by a specified editor.
     * @param editor The specified editor.
     * @return A set of author names.
     */
    public Set<String> retrieveAuthorsByEditor(Editor editor) {
        return editor.getDocuments().stream()
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:59:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
