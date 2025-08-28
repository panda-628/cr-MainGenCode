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
    private double size; // Size in KB
    private Editor editor;

    /**
     * Constructor for Document.
     * @param name The name of the document.
     * @param creationDate The creation date of the document.
     * @param author The author of the document.
     * @param size The size of the document in KB.
     * @param editor The editor associated with the document.
     */
public Document() {
    }
    public Document(String name, LocalDate creationDate, String author, double size, Editor editor) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
        setEditor(editor); // Ensure bidirectional relationship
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

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    public Editor getEditor() {
        return editor;
    }

    /**
     * Sets the editor for the document and updates the editor's document list.
     * @param editor The editor to be assigned to the document.
     */
    public void setEditor(Editor editor) {
        if (this.editor != null) {
            this.editor.removeDocument(this); // Remove from old editor
        }
        this.editor = editor;
        if (editor != null) {
            editor.addDocument(this); // Add to new editor
        }
    }
}

/**
 * Represents an editor in the file system.
 */
class Editor {
    private String name;
    private List<Document> documents;

    /**
     * Constructor for Editor.
     * @param name The name of the editor.
     */
public Editor() {
        this.documents = new ArrayList<>();
    }
    public Editor(String name) {
        this.name = name;
        this.documents = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Document> getDocuments() {
        return Collections.unmodifiableList(documents);
    }

    /**
     * Adds a document to the editor's document list.
     * @param document The document to be added.
     */
    public void addDocument(Document document) {
        if (!documents.contains(document)) {
            documents.add(document);
        }
    }

    /**
     * Removes a document from the editor's document list.
     * @param document The document to be removed.
     */
    public void removeDocument(Document document) {
        documents.remove(document);
    }
}

/**
 * Represents the file system managing documents and editors.
 */
class FileSystem {
    private List<Document> documents;

    /**
     * Constructor for FileSystem.
     */
    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    /**
     * Adds a document to the file system.
     * @param document The document to be added.
     */
    public void addDocument(Document document) {
        if (!documents.contains(document)) {
            documents.add(document);
        }
    }

    /**
     * Removes a document from the file system.
     * @param document The document to be removed.
     */
    public void removeDocument(Document document) {
        documents.remove(document);
        document.setEditor(null); // Update bidirectional relationship
    }

    /**
     * Lists all documents in the file system.
     * @return A list of all documents.
     */
    public List<Document> listDocuments() {
        return Collections.unmodifiableList(documents);
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The total size of all documents (0 if no documents exist).
     */
    public double calculateTotalSize() {
        return documents.stream().mapToDouble(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor.
     * @return A map where the key is the editor name and the value is the average size.
     */
    public Map<String, Double> computeAverageSizePerEditor() {
        Map<String, List<Document>> groupedByEditor = documents.stream()
                .collect(Collectors.groupingBy(doc -> doc.getEditor().getName()));

        Map<String, Double> averages = new HashMap<>();
        for (Map.Entry<String, List<Document>> entry : groupedByEditor.entrySet()) {
            double average = entry.getValue().stream()
                    .mapToDouble(Document::getSize)
                    .average()
                    .orElse(0.0);
            averages.put(entry.getKey(), average);
        }
        return averages;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The specified date.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsAfterDate(LocalDate date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreationDate().isAfter(date))
                .count();
    }

    /**
     * Counts the number of documents for each editor.
     * @return A map where the key is the editor name and the value is the count.
     */
    public Map<String, Integer> countDocumentsPerEditor() {
        return documents.stream()
                .collect(Collectors.groupingBy(
                        doc -> doc.getEditor().getName(),
                        Collectors.summingInt(doc -> 1)
                ));
    }

    /**
     * Retrieves the names of authors whose documents are edited with a specified editor.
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
2025-06-29 08:59:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
