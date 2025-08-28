import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents the different types of editors available in the system.
 */
 enum Editor {
    TEXT_EDITOR("Text Editor"),
    IMAGE_EDITOR("Image Editor"),
    VIDEO_EDITOR("Video Editor");

    private final String name;

    Editor(String name) {
        this.name = name;
    }

    /**
     * Gets the display name of the editor.
     * @return The name of the editor.
     */
    public String getName() {
        return name;
    }
}

/**
 * Represents a document in the file system.
 */
 class Document {
    private String name;
    private LocalDate creationDate;
    private String author;
    private long size;
    private Editor editor;

public Document() {
    }
    public Document(String name, LocalDate creationDate, String author, long size, Editor editor) {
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
 * Manages a collection of documents and provides various computational operations.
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
     * @return Sum of all document sizes, or 0 if there are no documents.
     */
    public long getTotalSize() {
        return documents.stream().mapToLong(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor type.
     * @return A map where keys are editor types and values are the average sizes.
     */
    public Map<Editor, Double> getAverageSizePerEditor() {
        Map<Editor, Double> averages = new EnumMap<>(Editor.class);
        for (Editor editor : Editor.values()) {
            double average = documents.stream()
                .filter(doc -> doc.getEditor() == editor)
                .mapToLong(Document::getSize)
                .average()
                .orElse(0.0);
            averages.put(editor, average);
        }
        return averages;
    }

    /**
     * Counts documents created after a specified date.
     * @param date The cutoff date (exclusive).
     * @return Count of documents created after the specified date.
     */
    public int countDocumentsCreatedAfter(LocalDate date) {
        return (int) documents.stream()
            .filter(doc -> doc.getCreationDate().isAfter(date))
            .count();
    }

    /**
     * Counts the number of documents for each editor type.
     * @return A map where keys are editor types and values are document counts.
     */
    public Map<Editor, Integer> countDocumentsPerEditor() {
        Map<Editor, Integer> counts = new EnumMap<>(Editor.class);
        for (Editor editor : Editor.values()) {
            int count = (int) documents.stream()
                .filter(doc -> doc.getEditor() == editor)
                .count();
            counts.put(editor, count);
        }
        return counts;
    }

    /**
     * Retrieves unique author names for documents using a specified editor.
     * @param editor The editor type to filter by.
     * @return Set of unique author names.
     */
    public Set<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
            .filter(doc -> doc.getEditor() == editor)
            .map(Document::getAuthor)
            .collect(Collectors.toSet());
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:31:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
