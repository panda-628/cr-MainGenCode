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
 * Represents the different types of editors available.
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
 * Manages a collection of documents and provides operations to compute document statistics.
 */
 class FileSystem {
    private List<Document> documents = new ArrayList<>();

    /**
     * Adds a document to the file system.
     * @param doc The document to add.
     */
public FileSystem() {
    }
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from the file system.
     * @param doc The document to remove.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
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
     * @return The sum of sizes of all documents. Returns 0 if there are no documents.
     */
    public long calculateTotalSize() {
        return documents.stream()
                .mapToLong(Document::getSize)
                .sum();
    }

    /**
     * Computes the average document size for each editor type.
     * @return A map where keys are editor types and values are the average sizes. 
     *         Returns 0.0 for editors with no documents.
     */
    public Map<Editor, Double> computeAverageSizePerEditor() {
        Map<Editor, List<Document>> groupedDocs = documents.stream()
                .collect(Collectors.groupingBy(Document::getEditor));
        
        Map<Editor, Double> averages = new EnumMap<>(Editor.class);
        for (Editor editor : Editor.values()) {
            List<Document> editorDocs = groupedDocs.getOrDefault(editor, Collections.emptyList());
            if (editorDocs.isEmpty()) {
                averages.put(editor, 0.0);
            } else {
                double avg = editorDocs.stream()
                        .mapToLong(Document::getSize)
                        .average()
                        .orElse(0.0);
                averages.put(editor, avg);
            }
        }
        return averages;
    }

    /**
     * Counts documents created after a specified date.
     * @param date The cutoff date (exclusive).
     * @return The count of documents created after the given date.
     */
    public int countDocumentsCreatedAfter(LocalDate date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreationDate().isAfter(date))
                .count();
    }

    /**
     * Counts the number of documents per editor type.
     * @return A map where keys are editor types and values are the document counts.
     */
    public Map<Editor, Integer> countDocumentsPerEditor() {
        Map<Editor, Integer> counts = new EnumMap<>(Editor.class);
        for (Editor editor : Editor.values()) {
            counts.put(editor, 0);
        }
        documents.forEach(doc -> 
            counts.put(doc.getEditor(), counts.get(doc.getEditor()) + 1)
        );
        return counts;
    }

    /**
     * Retrieves unique authors who have documents edited with a specified editor.
     * @param editor The editor type to filter by.
     * @return A set of author names. Returns an empty set if no matches are found.
     */
    public Set<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor() == editor)
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:33:34
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
