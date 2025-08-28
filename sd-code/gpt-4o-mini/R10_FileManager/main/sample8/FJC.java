import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Represents a document in the file system.
 */
class Document {
    private String name;
    private Date creationDate;
    private String author;
    private int size; // Size in bytes
    private Editor editor;

public Document() {
    }
    public Document(String name, Date creationDate, String author, int size, Editor editor) {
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

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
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
 * Represents an editor type for documents.
 */
class Editor {
    private String name;

public Editor() {
    }
    public Editor(String name) {
        this.name = name;
    }

    // Getter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Manages a collection of documents in the file system.
 */
class FileSystem {
    private List<Document> documents = new ArrayList<>();

    /**
     * Adds a document to the file system.
     * @param document The document to be added.
     */
public FileSystem() {
    }
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Removes a document from the file system.
     * @param document The document to be removed.
     * @return A message indicating success or failure.
     */
    public String removeDocument(Document document) {
        if (documents.remove(document)) {
            return "Document removed successfully.";
        }
        return "Document not found.";
    }

    /**
     * Lists all documents in the file system.
     * @return A list of document names.
     */
    public List<String> listDocuments() {
        return documents.stream().map(Document::getName).collect(Collectors.toList());
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The total size in bytes, or 0 if there are no documents.
     */
    public int calculateTotalSize() {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor type.
     * @return A map of editor names to their average document sizes.
     */
    public Map<String, Double> computeAverageSizePerEditor() {
        Map<String, List<Integer>> editorSizes = new HashMap<>();
        for (Document doc : documents) {
            editorSizes
                .computeIfAbsent(doc.getEditor().getName(), k -> new ArrayList<>())
                .add(doc.getSize());
        }

        Map<String, Double> averages = new HashMap<>();
        for (Map.Entry<String, List<Integer>> entry : editorSizes.entrySet()) {
            double average = entry.getValue().stream().mapToInt(i -> i).average().orElse(0);
            averages.put(entry.getKey(), average);
        }
        return averages;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The date to compare against.
     * @return The count of documents created after the specified date.
     */
    public long countDocumentsCreatedAfter(Date date) {
        return documents.stream().filter(doc -> doc.getCreationDate().after(date)).count();
    }

    /**
     * Counts the number of documents for each editor type.
     * @return A map of editor names to their document counts.
     */
    public Map<String, Long> countDocumentsByEditor() {
        return documents.stream()
                .collect(Collectors.groupingBy(doc -> doc.getEditor().getName(), Collectors.counting()));
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editorName The name of the editor to filter by.
     * @return A list of unique author names.
     */
    public List<String> getAuthorsByEditor(String editorName) {
        return documents.stream()
                .filter(doc -> doc.getEditor().getName().equals(editorName))
                .map(Document::getAuthor)
                .distinct()
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:11:34
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
