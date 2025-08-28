import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents the file system that holds multiple documents.
 */
 class FileSystem {
    private List<Document> documents;

    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    /**
     * Adds a new document to the file system.
     * @param document The document to be added.
     */
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Removes a document from the file system.
     * @param document The document to be removed.
     * @return A message indicating the result of the operation.
     */
    public String removeDocument(Document document) {
        if (documents.remove(document)) {
            return "Document removed successfully.";
        } else {
            return "Document not found.";
        }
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
     * @return The total size of all documents or 0 if no documents exist.
     */
    public long calculateTotalSize() {
        return documents.stream().mapToLong(Document::getSize).sum();
    }

    /**
     * Computes the average size of documents for each editor.
     * @return A map with editor names as keys and average sizes as values.
     */
    public Map<String, Double> computeAverageDocumentSizePerEditor() {
        Map<String, List<Document>> editorDocsMap = new HashMap<>();

        for (Document doc : documents) {
            editorDocsMap.putIfAbsent(doc.getEditor().getName(), new ArrayList<>());
            editorDocsMap.get(doc.getEditor().getName()).add(doc);
        }

        Map<String, Double> averageSizes = new HashMap<>();
        for (Map.Entry<String, List<Document>> entry : editorDocsMap.entrySet()) {
            double averageSize = entry.getValue().stream().mapToLong(Document::getSize).average().orElse(0.0);
            averageSizes.put(entry.getKey(), averageSize);
        }

        return averageSizes;
    }

    /**
     * Counts documents created after a specified date.
     * @param date The date to compare against.
     * @return The count of documents created after the specified date.
     */
    public long countDocumentsCreatedAfter(Date date) {
        return documents.stream().filter(doc -> doc.getCreationDate().after(date)).count();
    }

    /**
     * Counts the number of documents for each editor.
     * @return A map with editor names as keys and document counts as values.
     */
    public Map<String, Long> countDocumentsPerEditor() {
        return documents.stream().collect(Collectors.groupingBy(doc -> doc.getEditor().getName(), Collectors.counting()));
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor to filter documents by.
     * @return A list of author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor().equals(editor))
                .map(Document::getAuthor)
                .distinct()
                .collect(Collectors.toList());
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
 * Represents an editor for documents.
 */
abstract class Editor {
    private String name;

public Editor() {
    }
    public Editor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

/**
 * Represents a text editor.
 */
class TextEditor extends Editor {
    public TextEditor() {
        super("Text Editor");
    }
}

/**
 * Represents an image editor.
 */
class ImageEditor extends Editor {
    public ImageEditor() {
        super("Image Editor");
    }
}

/**
 * Represents a video editor.
 */
class VideoEditor extends Editor {
    public VideoEditor() {
        super("Video Editor");
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:04:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
