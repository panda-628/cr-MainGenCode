import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a document in the file system.
 */
 class Document {
    private String name;
    private LocalDate creationDate;
    private String author;
    private int size;
    private Editor editor;

    /**
     * Constructor to initialize a document.
     * @param name The name of the document.
     * @param creationDate The creation date of the document.
     * @param author The author of the document.
     * @param size The size of the document.
     * @param editor The editor used for the document.
     */
public Document() {
    }
    public Document(String name, LocalDate creationDate, String author, int size, Editor editor) {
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
 * Represents an editor for documents.
 */
 interface Editor {
    String getName();
}

/**
 * Represents a text editor.
 */
 class TextEditor implements Editor {
    @Override
public TextEditor() {
    }
    public String getName() {
        return "TextEditor";
    }
}

/**
 * Represents an image editor.
 */
 class ImageEditor implements Editor {
    @Override
public ImageEditor() {
    }
    public String getName() {
        return "ImageEditor";
    }
}

/**
 * Represents a video editor.
 */
 class VideoEditor implements Editor {
    @Override
public VideoEditor() {
    }
    public String getName() {
        return "VideoEditor";
    }
}

/**
 * Represents the file system containing documents.
 */
 class FileSystem {
    private List<Document> documents;

    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    /**
     * Adds a document to the file system.
     * @param document The document to add.
     */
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
     * @return A list of all documents.
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The total size of all documents.
     */
    public int calculateTotalSize() {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor.
     * @return A map where keys are editor names and values are average document sizes.
     */
    public Map<String, Double> computeAverageSizePerEditor() {
        Map<String, List<Document>> documentsByEditor = new HashMap<>();
        for (Document doc : documents) {
            documentsByEditor.computeIfAbsent(doc.getEditor().getName(), k -> new ArrayList<>()).add(doc);
        }
        Map<String, Double> averageSizes = new HashMap<>();
        for (Map.Entry<String, List<Document>> entry : documentsByEditor.entrySet()) {
            averageSizes.put(entry.getKey(), entry.getValue().stream().mapToInt(Document::getSize).average().orElse(0.0));
        }
        return averageSizes;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The date to compare against.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsCreatedAfterDate(LocalDate date) {
        return (int) documents.stream().filter(doc -> doc.getCreationDate().isAfter(date)).count();
    }

    /**
     * Counts the number of documents for each editor.
     * @return A map where keys are editor names and values are counts of documents.
     */
    public Map<String, Integer> countDocumentsPerEditor() {
        Map<String, Integer> countByEditor = new HashMap<>();
        for (Document doc : documents) {
            countByEditor.merge(doc.getEditor().getName(), 1, Integer::sum);
        }
        return countByEditor;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editorName The name of the editor.
     * @return A list of author names.
     */
    public List<String> getAuthorsForEditor(String editorName) {
        return documents.stream()
                .filter(doc -> doc.getEditor().getName().equals(editorName))
                .map(Document::getAuthor)
                .distinct()
                .toList();
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:15:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
