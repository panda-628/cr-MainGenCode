import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Represents an editor for documents.
 */
class Editor {
    private String name;

public Editor() {
    }
    public Editor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a document in the file system.
 */
class Document {
    private String name;
    private Date creationDate;
    private String author;
    private long size;
    private Editor editor;

public Document() {
    }
    public Document(String name, Date creationDate, String author, long size, Editor editor) {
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
 * Represents a file system that manages documents.
 */
class FileSystem {
    private List<Document> documents;

    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    /**
     * Adds a document to the file system.
     * @param document the document to be added
     */
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Removes a document from the file system.
     * @param document the document to be removed
     * @return success message if removed; error message if document not found
     */
    public String removeDocument(Document document) {
        if (documents.remove(document)) {
            return "Document removed successfully.";
        }
        return "Document not found.";
    }

    /**
     * Lists all documents in the file system.
     * @return a list of document names
     */
    public List<String> listDocuments() {
        return documents.stream().map(Document::getName).collect(Collectors.toList());
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return the total size of documents, or 0 if no documents exist
     */
    public long calculateTotalSize() {
        return documents.stream().mapToLong(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor.
     * @return a map of editor names to their average document sizes
     */
    public Map<String, Double> computeAverageSizePerEditor() {
        Map<String, List<Long>> editorSizes = new HashMap<>();
        for (Document doc : documents) {
            editorSizes.computeIfAbsent(doc.getEditor().getName(), k -> new ArrayList<>()).add(doc.getSize());
        }

        Map<String, Double> averageSizes = new HashMap<>();
        for (Map.Entry<String, List<Long>> entry : editorSizes.entrySet()) {
            averageSizes.put(entry.getKey(), entry.getValue().stream().mapToLong(Long::longValue).average().orElse(0.0));
        }
        return averageSizes;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date the date to compare against
     * @return the number of documents created after the specified date
     */
    public long countDocumentsAfterDate(Date date) {
        return documents.stream().filter(doc -> doc.getCreationDate().after(date)).count();
    }

    /**
     * Counts the number of documents for each editor.
     * @return a map of editor names to their document counts
     */
    public Map<String, Long> countDocumentsPerEditor() {
        return documents.stream().collect(Collectors.groupingBy(doc -> doc.getEditor().getName(), Collectors.counting()));
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editorName the name of the editor to filter by
     * @return a list of author names
     */
    public List<String> retrieveAuthorsByEditor(String editorName) {
        return documents.stream()
                .filter(doc -> doc.getEditor().getName().equalsIgnoreCase(editorName))
                .map(Document::getAuthor)
                .distinct()
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:06:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
