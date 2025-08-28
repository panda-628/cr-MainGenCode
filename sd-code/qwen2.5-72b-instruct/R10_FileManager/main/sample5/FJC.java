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
    private double size; // in KB
    private Editor editor;

    /**
     * Constructs a new Document.
     * @param name The name of the document.
     * @param creationDate The creation date of the document.
     * @param author The author of the document.
     * @param size The size of the document in KB.
     * @param editor The editor assigned to the document.
     */
public Document() {
    }
    public Document(String name, LocalDate creationDate, String author, double size, Editor editor) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
        if (editor != null) {
            editor.addDocument(this); // Maintain bidirectional relationship
        }
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDate creationDate) { this.creationDate = creationDate; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public double getSize() { return size; }
    public void setSize(double size) { this.size = size; }

    public Editor getEditor() { return editor; }
    public void setEditor(Editor editor) {
        if (this.editor != null) {
            this.editor.removeDocument(this); // Remove from previous editor
        }
        this.editor = editor;
        if (editor != null) {
            editor.addDocument(this); // Add to new editor
        }
    }
}

/**
 * Represents an editor used for managing documents.
 */
class Editor {
    private String name;
    private List<Document> documents;

    /**
     * Constructs a new Editor.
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
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Document> getDocuments() { return Collections.unmodifiableList(documents); }

    /**
     * Adds a document to the editor's list.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        if (!documents.contains(document)) {
            documents.add(document);
        }
    }

    /**
     * Removes a document from the editor's list.
     * @param document The document to remove.
     */
    public void removeDocument(Document document) {
        documents.remove(document);
    }
}

/**
 * Represents the file system containing documents.
 */
class FileSystem {
    private List<Document> documents;

    /**
     * Constructs a new FileSystem.
     */
    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    /**
     * Adds a document to the file system.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        if (!documents.contains(document)) {
            documents.add(document);
        }
    }

    /**
     * Removes a document from the file system.
     * @param document The document to remove.
     */
    public void removeDocument(Document document) {
        documents.remove(document);
        if (document.getEditor() != null) {
            document.getEditor().removeDocument(document); // Maintain consistency
        }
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
     * @return The sum of all document sizes. Returns 0 if there are no documents.
     */
    public double calculateTotalSize() {
        return documents.stream().mapToDouble(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor.
     * @return A map where keys are editor names and values are average sizes.
     */
    public Map<String, Double> computeAverageSizePerEditor() {
        Map<String, List<Double>> editorSizes = new HashMap<>();
        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor != null) {
                editorSizes.computeIfAbsent(editor.getName(), k -> new ArrayList<>()).add(doc.getSize());
            }
        }
        return editorSizes.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().stream().mapToDouble(Double::doubleValue).average().orElse(0.0)
                ));
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The specified date.
     * @return The count of documents created after the date.
     */
    public int countDocumentsAfterDate(LocalDate date) {
        return (int) documents.stream().filter(doc -> doc.getCreationDate().isAfter(date)).count();
    }

    /**
     * Counts the number of documents for each editor.
     * @return A map where keys are editor names and values are document counts.
     */
    public Map<String, Integer> countDocumentsPerEditor() {
        Map<String, Integer> editorCounts = new HashMap<>();
        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor != null) {
                editorCounts.put(editor.getName(), editorCounts.getOrDefault(editor.getName(), 0) + 1);
            }
        }
        return editorCounts;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editorName The name of the editor.
     * @return A set of author names.
     */
    public Set<String> getAuthorsByEditor(String editorName) {
        return documents.stream()
                .filter(doc -> doc.getEditor() != null && doc.getEditor().getName().equals(editorName))
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:00:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
