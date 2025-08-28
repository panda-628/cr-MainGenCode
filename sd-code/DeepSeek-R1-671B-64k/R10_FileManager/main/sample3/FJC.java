import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Enum representing document editor types with display names.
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
     * Get the display name of the editor.
     * @return Editor's display name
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
 * Represents a file system containing documents.
 */
 class FileSystem {
    private final List<Document> documents = new ArrayList<>();

    /**
     * Add a document to the file system.
     * @param document Document to add
     */
public FileSystem() {
    }
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Remove a document from the file system.
     * @param document Document to remove
     */
    public void removeDocument(Document document) {
        documents.remove(document);
    }

    /**
     * List all documents in the file system.
     * @return List of documents
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculate total size of all documents.
     * @return Sum of all document sizes, 0 if no documents exist
     */
    public long calculateTotalSize() {
        return documents.stream()
                .mapToLong(Document::getSize)
                .sum();
    }

    /**
     * Compute average document size for each editor type.
     * @return Map of editors to their average document size (Double.NaN if no documents for editor)
     */
    public Map<Editor, Double> computeAverageDocumentSizePerEditor() {
        Map<Editor, Double> result = new EnumMap<>(Editor.class);
        
        for (Editor editor : Editor.values()) {
            List<Document> editorDocs = documents.stream()
                    .filter(d -> d.getEditor() == editor)
                    .collect(Collectors.toList());
                    
            if (editorDocs.isEmpty()) {
                result.put(editor, Double.NaN);
            } else {
                double avg = editorDocs.stream()
                        .mapToLong(Document::getSize)
                        .average()
                        .getAsDouble();
                result.put(editor, avg);
            }
        }
        
        return result;
    }

    /**
     * Count documents created after specified date.
     * @param date Threshold date (exclusive)
     * @return Number of documents created after given date
     */
    public int countDocumentsCreatedAfter(LocalDate date) {
        return (int) documents.stream()
                .filter(d -> d.getCreationDate().isAfter(date))
                .count();
    }

    /**
     * Count documents per editor type.
     * @return Map of editors to their document counts
     */
    public Map<Editor, Integer> countDocumentsPerEditor() {
        Map<Editor, Integer> result = new EnumMap<>(Editor.class);
        
        for (Editor editor : Editor.values()) {
            int count = (int) documents.stream()
                    .filter(d -> d.getEditor() == editor)
                    .count();
            result.put(editor, count);
        }
        
        return result;
    }

    /**
     * Retrieve distinct author names for documents using specified editor.
     * @param editor Editor type to filter by
     * @return Set of author names (empty set if no matches)
     */
    public Set<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(d -> d.getEditor() == editor)
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:31:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
