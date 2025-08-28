import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

 enum Editor {
    TEXT("Text Editor"),
    IMAGE("Image Editor"),
    VIDEO("Video Editor");

    private final String name;

    Editor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Document {
    private String name;
    private LocalDate creationDate;
    private String author;
    private long size;
    private Editor editor;
    private FileSystem fileSystem;

public Document() {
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

    public FileSystem getFileSystem() {
        return fileSystem;
    }

    public void setFileSystem(FileSystem fileSystem) {
        this.fileSystem = fileSystem;
    }
}

class FileSystem {
    private List<Document> documents = new ArrayList<>();

public FileSystem() {
    }
    public void addDocument(Document doc) {
        if (doc == null || documents.contains(doc)) {
            return;
        }
        documents.add(doc);
        if (doc.getFileSystem() != this) {
            doc.setFileSystem(this);
        }
    }

    public void removeDocument(Document doc) {
        if (doc == null) {
            return;
        }
        if (documents.remove(doc)) {
            if (doc.getFileSystem() == this) {
                doc.setFileSystem(null);
            }
        }
    }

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
     * Computes the average document size for each editor.
     * @return A map where keys are editors and values are average document sizes. 
     *         If no documents exist for an editor, the average is 0.0.
     */
    public Map<Editor, Double> computeAverageSizePerEditor() {
        Map<Editor, Double> averages = documents.stream()
            .collect(Collectors.groupingBy(
                Document::getEditor,
                Collectors.averagingDouble(Document::getSize)
            ));
        
        Map<Editor, Double> result = new EnumMap<>(Editor.class);
        for (Editor editor : Editor.values()) {
            result.put(editor, averages.getOrDefault(editor, 0.0));
        }
        return result;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The date to compare against. Must not be null.
     * @return The count of documents created after the specified date.
     * @throws NullPointerException If the date parameter is null.
     */
    public long countDocumentsCreatedAfter(LocalDate date) {
        Objects.requireNonNull(date, "Date must not be null");
        return documents.stream()
            .filter(doc -> doc.getCreationDate().isAfter(date))
            .count();
    }

    /**
     * Counts the number of documents for each editor.
     * @return A map where keys are editors and values are document counts.
     */
    public Map<Editor, Long> countDocumentsPerEditor() {
        Map<Editor, Long> counts = documents.stream()
            .collect(Collectors.groupingBy(
                Document::getEditor,
                Collectors.counting()
            ));
        
        Map<Editor, Long> result = new EnumMap<>(Editor.class);
        for (Editor editor : Editor.values()) {
            result.put(editor, counts.getOrDefault(editor, 0L));
        }
        return result;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor to filter by. Must not be null.
     * @return A set of unique author names.
     * @throws NullPointerException If the editor parameter is null.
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
2025-06-30 21:36:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
