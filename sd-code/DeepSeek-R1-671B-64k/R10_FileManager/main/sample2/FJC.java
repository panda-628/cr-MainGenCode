import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents an editor type for documents in the file system.
 */
 enum Editor {
    TEXT_EDITOR("Text Editor"),
    IMAGE_EDITOR("Image Editor"),
    VIDEO_EDITOR("Video Editor");

    private final String name;

    Editor(String name) {
        this.name = name;
    }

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
 * Manages a collection of documents with file system operations.
 */
 class FileSystem {
    private List<Document> documents = new ArrayList<>();

    /**
     * Adds a document to the file system.
     * @param doc The document to add
     */
public FileSystem() {
    }
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from the file system.
     * @param doc The document to remove
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    /**
     * Lists all documents in the file system.
     * @return A list of all documents
     */
    public List<Document> listAllDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return Sum of all document sizes (0 if empty)
     */
    public long calculateTotalSize() {
        return documents.stream()
                .mapToLong(Document::getSize)
                .sum();
    }

    /**
     * Computes average document size for each editor type.
     * @return Map with editor as key and average size as value
     */
    public Map<Editor, Double> computeAverageDocumentSizePerEditor() {
        return Arrays.stream(Editor.values())
                .collect(Collectors.toMap(
                        editor -> editor,
                        editor -> documents.stream()
                                .filter(d -> d.getEditor() == editor)
                                .mapToLong(Document::getSize)
                                .average()
                                .orElse(0.0)
                ));
    }

    /**
     * Counts documents created after specified date.
     * @param dateThreshold Date to compare against
     * @return Count of documents created after given date
     */
    public long countDocumentsCreatedAfter(LocalDate dateThreshold) {
        return documents.stream()
                .filter(doc -> doc.getCreationDate().isAfter(dateThreshold))
                .count();
    }

    /**
     * Counts documents per editor type.
     * @return Map with editor as key and document count as value
     */
    public Map<Editor, Long> countDocumentsPerEditor() {
        return Arrays.stream(Editor.values())
                .collect(Collectors.toMap(
                        editor -> editor,
                        editor -> documents.stream()
                                .filter(d -> d.getEditor() == editor)
                                .count()
                ));
    }

    /**
     * Retrieves unique authors for documents using specified editor.
     * @param editor Editor type to filter by
     * @return Set of unique author names
     */
    public Set<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(d -> d.getEditor() == editor)
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:30:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
