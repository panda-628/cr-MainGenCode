import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

 enum Editor {
    TEXT_EDITOR("Text Editor"),
    IMAGE_EDITOR("Image Editor"),
    VIDEO_EDITOR("Video Editor");

    private final String displayName;

    Editor(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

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

 class FileSystem {
    private final List<Document> documents = new ArrayList<>();

public FileSystem() {
    }
    public void addDocument(Document doc) {
        if (doc == null) {
            throw new NullPointerException("Document cannot be null");
        }
        documents.add(doc);
    }

    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    public List<Document> getAllDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return The sum of all document sizes. If there are no documents, returns 0.
     */
    public long calculateTotalSize() {
        return documents.stream()
                .mapToLong(Document::getSize)
                .sum();
    }

    /**
     * Compute the average document size for each editor (TextEditor, ImageEditor, VideoEditor) in the file system.
     * @return A map where the key is the editor and the value is the average document size for that editor.
     *         If there are no documents for a particular editor, the average is set to 0.0.
     */
    public Map<Editor, Double> computeAverageSizePerEditor() {
        Map<Editor, Double> result = new EnumMap<>(Editor.class);
        for (Editor editor : Editor.values()) {
            double average = documents.stream()
                    .filter(doc -> doc.getEditor() == editor)
                    .mapToLong(Document::getSize)
                    .average()
                    .orElse(0.0);
            result.put(editor, average);
        }
        return result;
    }

    /**
     * Count the number of documents in the file system that were created after a specified date.
     * @param date The specified date (must not be null)
     * @return The count of documents created after the specified date.
     * @throws NullPointerException if date is null
     */
    public long countDocumentsCreatedAfter(LocalDate date) {
        if (date == null) {
            throw new NullPointerException("Date cannot be null");
        }
        return documents.stream()
                .filter(doc -> doc.getCreationDate().isAfter(date))
                .count();
    }

    /**
     * Count the number of documents for each editor (TextEditor, ImageEditor, VideoEditor) in the file system.
     * @return A map with the count per editor (for all three editors).
     */
    public Map<Editor, Long> countDocumentsPerEditor() {
        Map<Editor, Long> result = new EnumMap<>(Editor.class);
        for (Editor editor : Editor.values()) {
            long count = documents.stream()
                    .filter(doc -> doc.getEditor() == editor)
                    .count();
            result.put(editor, count);
        }
        return result;
    }

    /**
     * Retrieve the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor to filter by (must not be null)
     * @return A set of author names (strings) for documents that use the specified editor.
     * @throws NullPointerException if editor is null
     */
    public Set<String> getAuthorsByEditor(Editor editor) {
        if (editor == null) {
            throw new NullPointerException("Editor cannot be null");
        }
        return documents.stream()
                .filter(doc -> doc.getEditor() == editor)
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:34:16
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
