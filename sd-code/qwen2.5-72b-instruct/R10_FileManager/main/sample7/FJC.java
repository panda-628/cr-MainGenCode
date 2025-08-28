import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents an editor used for managing documents.
 */
class Editor {
    private String name;
    private List<Document> documents;

public Editor() {
        this.documents = new ArrayList<>();
    }
    public Editor(String name) {
        this.name = name;
        this.documents = new ArrayList<>();
    }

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
     * Adds a document to the editor's list of managed documents.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        if (!documents.contains(document)) {
            documents.add(document);
        }
    }

    /**
     * Removes a document from the editor's list of managed documents.
     * @param document The document to remove.
     */
    public void removeDocument(Document document) {
        documents.remove(document);
    }
}

/**
 * Represents a document with properties such as name, creation date, author, size, and editor.
 */
class Document {
    private String name;
    private LocalDate creationDate;
    private String author;
    private long size; // in bytes
    private Editor editor;

public Document() {
    }
    public Document(String name, LocalDate creationDate, String author, long size) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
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

    /**
     * Assigns an editor to the document and updates the editor's document list.
     * @param editor The editor to assign.
     */
    public void setEditor(Editor editor) {
        if (this.editor != null) {
            this.editor.removeDocument(this);
        }
        this.editor = editor;
        if (editor != null) {
            editor.addDocument(this);
        }
    }
}

/**
 * Represents the file system that manages documents and performs computations.
 */
class FileSystem {
    private List<Document> documents;

    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    public List<Document> getDocuments() {
        return Collections.unmodifiableList(documents);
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
            document.getEditor().removeDocument(document);
        }
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The sum of all document sizes in bytes. Returns 0 if no documents exist.
     */
    public long calculateTotalSize() {
        return documents.stream().mapToLong(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor.
     * @return A map where the key is the editor name and the value is the average size.
     */
    public Map<String, Double> computeAverageSizePerEditor() {
        Map<Editor, List<Document>> groupedByEditor = documents.stream()
                .filter(doc -> doc.getEditor() != null)
                .collect(Collectors.groupingBy(Document::getEditor));

        Map<String, Double> result = new HashMap<>();
        for (Map.Entry<Editor, List<Document>> entry : groupedByEditor.entrySet()) {
            double averageSize = entry.getValue().stream()
                    .mapToLong(Document::getSize)
                    .average()
                    .orElse(0.0);
            result.put(entry.getKey().getName(), averageSize);
        }
        return result;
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
     * @return A map where the key is the editor name and the value is the count of documents.
     */
    public Map<String, Integer> countDocumentsPerEditor() {
        Map<Editor, Long> groupedByEditor = documents.stream()
                .filter(doc -> doc.getEditor() != null)
                .collect(Collectors.groupingBy(Document::getEditor, Collectors.counting()));

        Map<String, Integer> result = new HashMap<>();
        for (Map.Entry<Editor, Long> entry : groupedByEditor.entrySet()) {
            result.put(entry.getKey().getName(), entry.getValue().intValue());
        }
        return result;
    }

    /**
     * Retrieves the names of authors whose documents are edited with a specified editor.
     * @param editor The specified editor.
     * @return A set of author names.
     */
    public Set<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor() == editor)
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:57:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
