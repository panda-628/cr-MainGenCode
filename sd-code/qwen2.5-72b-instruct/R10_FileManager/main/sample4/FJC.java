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

public Editor() {
    }
    public Editor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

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
 * Represents the file system that manages documents and editors.
 */
class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private static final Editor TEXT_EDITOR = new Editor("TextEditor");
    private static final Editor IMAGE_EDITOR = new Editor("ImageEditor");
    private static final Editor VIDEO_EDITOR = new Editor("VideoEditor");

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
        Map<Editor, List<Document>> groupedByEditor = documents.stream()
                .collect(Collectors.groupingBy(Document::getEditor));

        Map<String, Double> result = new HashMap<>();
        for (Map.Entry<Editor, List<Document>> entry : groupedByEditor.entrySet()) {
            double averageSize = entry.getValue().stream()
                    .mapToLong(Document::getSize)
                    .average()
                    .orElse(0.0);
            result.put(entry.getKey().getName(), averageSize);
        }
        return result;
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
     * @return A map where the key is the editor name and the value is the count of documents.
     */
    public Map<String, Integer> countDocumentsPerEditor() {
        Map<Editor, Long> groupedByEditor = documents.stream()
                .collect(Collectors.groupingBy(Document::getEditor, Collectors.counting()));

        Map<String, Integer> result = new HashMap<>();
        for (Map.Entry<Editor, Long> entry : groupedByEditor.entrySet()) {
            result.put(entry.getKey().getName(), entry.getValue().intValue());
        }
        return result;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor The specified editor.
     * @return A set of author names.
     */
    public Set<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor().equals(editor))
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:59:50
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
