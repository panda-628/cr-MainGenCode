import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Represents a file system that contains multiple documents.
 */
 class FileSystem {
    private List<Document> documents;

    /**
     * Initializes a new FileSystem.
     */
    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    /**
     * Adds a document to the file system.
     * @param document The document to be added.
     * @return A confirmation message indicating success.
     */
    public String addDocument(Document document) {
        documents.add(document);
        return "Document added: " + document.getName();
    }

    /**
     * Removes a document from the file system.
     * @param document The document to be removed.
     * @return A confirmation message indicating success.
     */
    public String removeDocument(Document document) {
        documents.remove(document);
        return "Document removed: " + document.getName();
    }

    /**
     * Lists all documents in the file system.
     * @return A list of document names.
     */
    public List<String> listDocuments() {
        return documents.stream().map(Document::getName).collect(Collectors.toList());
    }

    /**
     * Calculates the total size of all documents.
     * @return The total size of all documents. Returns 0 if no documents exist.
     */
    public long calculateTotalSize() {
        return documents.stream().mapToLong(Document::getSize).sum();
    }

    /**
     * Computes the average document size for a specified editor type.
     * @param editorType The class of the editor to filter documents.
     * @return The average size of documents edited by the specified editor type.
     */
    public double averageDocumentSizeByEditor(Class<? extends Editor> editorType) {
        List<Document> filteredDocuments = documents.stream()
                .filter(doc -> doc.getEditor().getClass().equals(editorType))
                .collect(Collectors.toList());
        return filteredDocuments.isEmpty() ? 0 : filteredDocuments.stream().mapToLong(Document::getSize).average().orElse(0);
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The date to compare against.
     * @return The number of documents created after the specified date.
     */
    public long countDocumentsAfterDate(Date date) {
        return documents.stream().filter(doc -> doc.getCreationDate().after(date)).count();
    }

    /**
     * Counts documents managed by a specified editor type.
     * @param editorType The class of the editor to filter documents.
     * @return The count of documents managed by the specified editor type.
     */
    public long countDocumentsByEditor(Class<? extends Editor> editorType) {
        return documents.stream().filter(doc -> doc.getEditor().getClass().equals(editorType)).count();
    }

    /**
     * Retrieves the names of all authors whose documents are edited by a specified editor.
     * @param editorType The class of the editor to filter authors.
     * @return A list of author names whose documents are edited by the specified editor type.
     */
    public List<String> getAuthorsByEditor(Class<? extends Editor> editorType) {
        return documents.stream()
                .filter(doc -> doc.getEditor().getClass().equals(editorType))
                .map(Document::getAuthor)
                .distinct()
                .collect(Collectors.toList());
    }
}

/**
 * Represents a document in the file system.
 */
class Document {
    private String name;
    private Date creationDate;
    private String author;
    private long size;
    private Editor editor;

public Document() {
    }
    public Document(String name, Date creationDate, String author, long size, Editor editor) {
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

    public long getSize() { return size; }
    public void setSize(long size) { this.size = size; }

    public Editor getEditor() { return editor; }
    public void setEditor(Editor editor) { this.editor = editor; }
}

/**
 * Abstract base class for different types of editors.
 */
abstract class Editor {
    private String name;

public Editor() {
    }
    public Editor(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

/**
 * Represents a Text Editor.
 */
class TextEditor extends Editor {
    public TextEditor() {
        super("Text Editor");
    }
}

/**
 * Represents an Image Editor.
 */
class ImageEditor extends Editor {
    public ImageEditor() {
        super("Image Editor");
    }
}

/**
 * Represents a Video Editor.
 */
class VideoEditor extends Editor {
    public VideoEditor() {
        super("Video Editor");
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:04:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
