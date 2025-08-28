import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a document in the file system with attributes like name, creation date, author, size, and assigned editor.
 */
 class Document {
    private String name;
    private LocalDate creationDate;
    private String author;
    private long size;
    private Editor editor;

    public Document() {}

    public Document(String name, LocalDate creationDate, String author, long size, Editor editor) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
    }

    // Getters and setters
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
 * Represents the editors available for document creation.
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
 * Represents a file system that manages a collection of documents.
 */
 class FileSystem {
    private List<Document> documents = new ArrayList<>();

    public FileSystem() {}

    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return The total size of all documents. Returns 0 if there are no documents.
     */
    public long calculateTotalSize() {
        return documents.stream()
                .mapToLong(Document::getSize)
                .sum();
    }

    /**
     * Compute the average document size for each editor in the file system.
     * @return A map where keys are editor types and values are average sizes. 
     *         Returns 0.0 for editors with no documents.
     */
    public Map<Editor, Double> computeAverageDocumentSizePerEditor() {
        Map<Editor, Double> result = new EnumMap<>(Editor.class);
        Map<Editor, Long> sizeSums = new EnumMap<>(Editor.class);
        Map<Editor, Long> counts = new EnumMap<>(Editor.class);

        // Initialize with zeros for all editors
        for (Editor editor : Editor.values()) {
            sizeSums.put(editor, 0L);
            counts.put(editor, 0L);
            result.put(editor, 0.0);
        }

        // Aggregate sizes and counts
        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            sizeSums.put(editor, sizeSums.get(editor) + doc.getSize());
            counts.put(editor, counts.get(editor) + 1);
        }

        // Calculate averages
        for (Editor editor : Editor.values()) {
            long count = counts.get(editor);
            if (count > 0) {
                result.put(editor, (double) sizeSums.get(editor) / count);
            }
        }

        return result;
    }

    /**
     * Count documents created after a specified date.
     * @param date The threshold date (exclusive)
     * @return Count of documents with creation dates after the specified date.
     * @throws NullPointerException if the date parameter is null.
     */
    public int countDocumentsCreatedAfter(LocalDate date) {
        Objects.requireNonNull(date, "Date must not be null");
        return (int) documents.stream()
                .filter(doc -> doc.getCreationDate().isAfter(date))
                .count();
    }

    /**
     * Count documents per editor type in the file system.
     * @return A map where keys are editors and values are document counts.
     */
    public Map<Editor, Integer> countDocumentsPerEditor() {
        Map<Editor, Integer> counts = new EnumMap<>(Editor.class);
        for (Editor editor : Editor.values()) {
            counts.put(editor, 0);
        }
        for (Document doc : documents) {
            counts.put(doc.getEditor(), counts.get(doc.getEditor()) + 1);
        }
        return counts;
    }

    /**
     * Retrieve author names for documents using a specified editor.
     * @param editor The editor to filter by
     * @return Unique set of author names using the specified editor.
     * @throws NullPointerException if the editor parameter is null.
     */
    public Set<String> getAuthorsByEditor(Editor editor) {
        Objects.requireNonNull(editor, "Editor must not be null");
        return documents.stream()
                .filter(doc -> doc.getEditor() == editor)
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:33:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
