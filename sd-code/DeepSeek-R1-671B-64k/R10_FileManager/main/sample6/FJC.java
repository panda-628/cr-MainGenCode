import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a document in the file system.
 */
 class FileSystem {

    /**
     * Represents the available document editors.
     */
 enum Editor {
        TEXT_EDITOR("Text Editor"),
        IMAGE_EDITOR("Image Editor"),
        VIDEO_EDITOR("Video Editor");

        private final String name;

public FileSystem() {
        }
        Editor(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    /**
     * Represents a document with metadata and assigned editor.
     */
    public static class Document {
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

    private final List<Document> documents = new ArrayList<>();

    /**
     * Adds a document to the file system.
     * @param doc Document to add
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from the file system.
     * @param doc Document to remove
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    /**
     * Lists all documents in the file system.
     * @return List of documents
     */
    public List<Document> listAllDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return Sum of all document sizes. Returns 0 if there are no documents.
     */
    public long calculateTotalSize() {
        return documents.stream().mapToLong(Document::getSize).sum();
    }

    /**
     * Compute the average document size for each editor in the file system.
     * @return Map where keys are editors and values are average sizes.
     *         Returns 0.0 for editors with no documents.
     */
    public Map<Editor, Double> computeAverageSizePerEditor() {
        Map<Editor, Double> averages = new EnumMap<>(Editor.class);
        
        // Initialize all editors with 0.0
        for (Editor editor : Editor.values()) {
            averages.put(editor, 0.0);
        }
        
        // Group documents by editor
        Map<Editor, List<Document>> grouped = documents.stream()
                .collect(Collectors.groupingBy(Document::getEditor));
        
        // Calculate average for each group
        for (Map.Entry<Editor, List<Document>> entry : grouped.entrySet()) {
            Editor editor = entry.getKey();
            List<Document> docs = entry.getValue();
            double average = docs.stream().mapToLong(Document::getSize).average().orElse(0.0);
            averages.put(editor, average);
        }
        
        return averages;
    }

    /**
     * Count documents created after a specified date.
     * @param date Threshold date (exclusive)
     * @return Number of documents created after the specified date
     */
    public long countDocumentsCreatedAfter(LocalDate date) {
        return documents.stream()
                .filter(doc -> doc.getCreationDate().isAfter(date))
                .count();
    }

    /**
     * Count documents per editor type.
     * @return Map with editor counts. Includes all editors (count=0 if none).
     */
    public Map<Editor, Long> countDocumentsPerEditor() {
        Map<Editor, Long> counts = new EnumMap<>(Editor.class);
        
        // Initialize all editors with 0
        for (Editor editor : Editor.values()) {
            counts.put(editor, 0L);
        }
        
        // Update counts from documents
        documents.forEach(doc -> 
            counts.put(doc.getEditor(), counts.get(doc.getEditor()) + 1)
        );
        
        return counts;
    }

    /**
     * Retrieve unique author names using a specific editor.
     * @param editor Editor type to filter by
     * @return Set of distinct author names
     */
    public Set<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor() == editor)
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:38:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
