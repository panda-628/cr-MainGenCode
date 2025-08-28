import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a document with properties like name, creation date, author, and size.
 */
class Document {
    private String name;
    private LocalDate creationDate;
    private String author;
    private int size;
    private Editor editor;

    /**
     * Constructor to initialize the document.
     * @param name The name of the document.
     * @param creationDate The creation date of the document.
     * @param author The author of the document.
     * @param size The size of the document.
     */
public Document() {
    }
    public Document(String name, LocalDate creationDate, String author, int size) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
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
        editor.addDocument(this);
    }

    /**
     * Calculates the total size of all documents.
     * @param documents The list of documents.
     * @return The total size of all documents.
     */
    public static int calculateTotalSize(List<Document> documents) {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor.
     * @param documents The list of documents.
     * @return A map of editors to their average document size.
     */
    public static Map<Editor, Double> computeAverageSizePerEditor(List<Document> documents) {
        return documents.stream()
                .collect(Collectors.groupingBy(Document::getEditor, Collectors.averagingInt(Document::getSize)));
    }
}

/**
 * Represents an editor with a name and manages documents created with it.
 */
class Editor {
    private String name;
    private List<Document> documents = new ArrayList<>();

    /**
     * Constructor to initialize the editor.
     * @param name The name of the editor.
     */
public Editor() {
    }
    public Editor(String name) {
        this.name = name;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    /**
     * Adds a document to the editor's list and updates the document's editor reference.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Removes a document from the editor's list and updates the document's editor reference.
     * @param document The document to remove.
     */
    public void removeDocument(Document document) {
        documents.remove(document);
        document.setEditor(null);
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param documents The list of documents.
     * @param date The specified date.
     * @return The count of documents created after the specified date.
     */
    public static int countDocumentsCreatedAfter(List<Document> documents, LocalDate date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreationDate().isAfter(date))
                .count();
    }

    /**
     * Counts the number of documents for each editor.
     * @param documents The list of documents.
     * @return A map of editors to their count of documents.
     */
    public static Map<Editor, Long> countDocumentsPerEditor(List<Document> documents) {
        return documents.stream()
                .collect(Collectors.groupingBy(Document::getEditor, Collectors.counting()));
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param documents The list of documents.
     * @param editor The specified editor.
     * @return A set of author names.
     */
    public static Set<String> getAuthorsForEditor(List<Document> documents, Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor() == editor)
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }
}

/**
 * Represents the file system that manages documents.
 */
class FileSystem {
    private List<Document> documents = new ArrayList<>();

    /**
     * Adds a document to the file system.
     * @param document The document to add.
     */
public FileSystem() {
    }
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Removes a document from the file system.
     * @param document The document to remove.
     */
    public void removeDocument(Document document) {
        documents.remove(document);
    }

    /**
     * Lists all documents in the file system.
     * @return A list of documents.
     */
    public List<Document> listDocuments() {
        return documents;
    }

    /**
     * Computes the total size of all documents in the file system.
     * @return The total size of all documents.
     */
    public int calculateTotalSize() {
        return Document.calculateTotalSize(documents);
    }

    /**
     * Computes the average document size for each editor in the file system.
     * @return A map of editors to their average document size.
     */
    public Map<Editor, Double> computeAverageSizePerEditor() {
        return Document.computeAverageSizePerEditor(documents);
    }

    /**
     * Counts the number of documents created after a specified date in the file system.
     * @param date The specified date.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsCreatedAfter(LocalDate date) {
        return Editor.countDocumentsCreatedAfter(documents, date);
    }

    /**
     * Counts the number of documents for each editor in the file system.
     * @return A map of editors to their count of documents.
     */
    public Map<Editor, Long> countDocumentsPerEditor() {
        return Editor.countDocumentsPerEditor(documents);
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor in the file system.
     * @param editor The specified editor.
     * @return A set of author names.
     */
    public Set<String> getAuthorsForEditor(Editor editor) {
        return Editor.getAuthorsForEditor(documents, editor);
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:15:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
