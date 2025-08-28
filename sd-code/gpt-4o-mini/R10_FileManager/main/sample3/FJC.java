import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Represents an editor for documents in the file system.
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
    private int size; // in bytes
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
 * Manages a collection of documents in the file system.
 */
class FileSystem {
    private List<Document> documents;

    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    /**
     * Adds a document to the file system.
     * @param document The document to add.
     * @return A message indicating the document was added.
     */
    public String addDocument(Document document) {
        documents.add(document);
        return "Document \"" + document.getName() + "\" added successfully.";
    }

    /**
     * Removes a document from the file system.
     * @param document The document to remove.
     * @return A message indicating the document was removed.
     */
    public String removeDocument(Document document) {
        if (documents.remove(document)) {
            return "Document \"" + document.getName() + "\" removed successfully.";
        } else {
            return "Document not found.";
        }
    }

    /**
     * Lists all documents in the file system.
     * @return A list of names of all documents.
     */
    public List<String> listDocuments() {
        return documents.stream().map(Document::getName).collect(Collectors.toList());
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The total size of all documents, or 0 if there are no documents.
     */
    public int calculateTotalSize() {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor.
     * @return A map with editor names as keys and average sizes as values.
     */
    public Map<String, Double> computeAverageSizeByEditor() {
        Map<String, List<Integer>> sizesByEditor = new HashMap<>();
        for (Document doc : documents) {
            sizesByEditor
                .computeIfAbsent(doc.getEditor().getName(), k -> new ArrayList<>())
                .add(doc.getSize());
        }

        Map<String, Double> averageSizes = new HashMap<>();
        for (Map.Entry<String, List<Integer>> entry : sizesByEditor.entrySet()) {
            double average = entry.getValue().stream().mapToInt(size -> size).average().orElse(0.0);
            averageSizes.put(entry.getKey(), average);
        }
        return averageSizes;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The date to compare against.
     * @return The count of documents created after the specified date.
     */
    public long countDocumentsAfter(Date date) {
        return documents.stream().filter(doc -> doc.getCreationDate().after(date)).count();
    }

    /**
     * Counts the number of documents for each editor.
     * @return A map with editor names as keys and document counts as values.
     */
    public Map<String, Long> countDocumentsByEditor() {
        return documents.stream()
                .collect(Collectors.groupingBy(doc -> doc.getEditor().getName(), Collectors.counting()));
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editorName The name of the editor.
     * @return A list of author names.
     */
    public List<String> retrieveAuthorsByEditor(String editorName) {
        return documents.stream()
                .filter(doc -> doc.getEditor().getName().equals(editorName))
                .map(Document::getAuthor)
                .distinct()
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:00:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
