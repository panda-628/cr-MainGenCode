import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

 enum EditorType {
    TEXT_EDITOR("Text Editor"),
    IMAGE_EDITOR("Image Editor"),
    VIDEO_EDITOR("Video Editor");

    private final String name;

    EditorType(String name) {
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
    private int size;
    private EditorType editorType;

    public Document() {}

    public Document(String name, LocalDate creationDate, String author, int size, EditorType editorType) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
        this.editorType = editorType;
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

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public EditorType getEditorType() {
        return editorType;
    }

    public void setEditorType(EditorType editorType) {
        this.editorType = editorType;
    }
}

 class FileSystem {
    private List<Document> documents;

    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    public void addDocument(Document document) {
        documents.add(document);
    }

    public void removeDocument(Document document) {
        documents.remove(document);
    }

    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return The sum of all document sizes, or 0 if there are no documents.
     */
    public long calculateTotalSize() {
        return documents.stream()
                .mapToLong(Document::getSize)
                .sum();
    }

    /**
     * Compute the average document size for each editor in the file system.
     * @return A map where the key is the editor type and the value is the average size.
     */
    public Map<EditorType, Double> computeAverageSizePerEditor() {
        Map<EditorType, Double> averages = new HashMap<>();
        for (EditorType type : EditorType.values()) {
            double average = documents.stream()
                    .filter(doc -> doc.getEditorType() == type)
                    .mapToInt(Document::getSize)
                    .average()
                    .orElse(0.0);
            averages.put(type, average);
        }
        return averages;
    }

    /**
     * Count the number of documents created after the specified date.
     * @param date The date to compare against.
     * @return The number of documents created after the specified date.
     */
    public int countDocumentsAfterDate(LocalDate date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreationDate().isAfter(date))
                .count();
    }

    /**
     * Count the number of documents for each editor in the file system.
     * @return A map where the key is the editor type and the value is the count of documents.
     */
    public Map<EditorType, Long> countDocumentsPerEditor() {
        return documents.stream()
                .collect(Collectors.groupingBy(
                        Document::getEditorType,
                        Collectors.counting()
                ));
    }

    /**
     * Retrieve the names of all authors whose documents are edited with the specified editor.
     * @param editor The editor type to filter by.
     * @return A list of unique author names.
     */
    public List<String> retrieveAuthorsByEditor(EditorType editor) {
        return documents.stream()
                .filter(doc -> doc.getEditorType() == editor)
                .map(Document::getAuthor)
                .distinct()
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:43:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
