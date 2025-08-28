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

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Date getCreationDate() { return creationDate; }
    public void setCreationDate(Date creationDate) { this.creationDate = creationDate; }
    
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    
    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }
    
    public Editor getEditor() { return editor; }
    public void setEditor(Editor editor) { this.editor = editor; }
}

/**
 * Abstract class representing a generic editor.
 */
abstract class Editor {
    protected String name;

public Editor() {
    }
    public Editor(String name) {
        this.name = name;
    }

    public String getName() { return name; }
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

/**
 * Represents a file system managing documents.
 */
class FileSystem {
    private List<Document> documents = new ArrayList<>();

    /**
     * Adds a document to the file system.
     * @param document The document to add.
     */
public FileSystem() {
    }
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Removes a document from the file system.
     * @param document The document to remove.
     * @return A message indicating the result of the operation.
     */
    public String removeDocument(Document document) {
        if (documents.remove(document)) {
            return "Document removed successfully.";
        } else {
            return "Document not found.";
        }
    }

    /**
     * Lists all documents in the file system.
     * @return A list of all document names.
     */
    public List<String> listDocuments() {
        return documents.stream().map(Document::getName).collect(Collectors.toList());
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The total size of all documents, or 0 if none exist.
     */
    public int calculateTotalSize() {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor.
     * @return A map with editor names and their average document sizes.
     */
    public Map<String, Double> averageSizePerEditor() {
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
     * Counts the number of documents for each editor.
     * @return A map with editor names and their document counts.
     */
    public Map<String, Long> countDocumentsByEditor() {
        return documents.stream()
            .collect(Collectors.groupingBy(doc -> doc.getEditor().getName(), 
                Collectors.counting()));
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editorName The name of the editor to filter documents.
     * @return A list of authors for documents edited by the specified editor.
     */
    public List<String> getAuthorsByEditor(String editorName) {
        return documents.stream()
            .filter(doc -> doc.getEditor().getName().equals(editorName))
            .map(Document::getAuthor)
            .distinct()
            .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:12:50
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
