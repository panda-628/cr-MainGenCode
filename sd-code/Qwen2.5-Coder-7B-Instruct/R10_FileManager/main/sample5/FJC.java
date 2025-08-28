import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Represents a document in the file system.
 */
class Document {
    private String name;
    private Date creationDate;
    private String author;
    private int size;
    private Editor editor;

    /**
     * Gets the name of the document.
     * @return The name of the document.
     */
public Document() {
    }
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the document.
     * @param name The name of the document.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the creation date of the document.
     * @return The creation date of the document.
     */
    public Date getCreationDate() {
        return creationDate;
    }

    /**
     * Sets the creation date of the document.
     * @param creationDate The creation date of the document.
     */
    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    /**
     * Gets the author of the document.
     * @return The author of the document.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author of the document.
     * @param author The author of the document.
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Gets the size of the document.
     * @return The size of the document.
     */
    public int getSize() {
        return size;
    }

    /**
     * Sets the size of the document.
     * @param size The size of the document.
     */
    public void setSize(int size) {
        this.size = size;
    }

    /**
     * Gets the editor of the document.
     * @return The editor of the document.
     */
    public Editor getEditor() {
        return editor;
    }

    /**
     * Sets the editor of the document.
     * @param editor The editor of the document.
     */
    public void setEditor(Editor editor) {
        this.editor = editor;
    }
}

/**
 * Represents an editor in the file system.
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

    /**
     * Gets the name of the editor.
     * @return The name of the editor.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the editor.
     * @param name The name of the editor.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Adds a document to the editor's list of documents.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        documents.add(document);
        document.setEditor(this);
    }

    /**
     * Removes a document from the editor's list of documents.
     * @param document The document to remove.
     */
    public void removeDocument(Document document) {
        documents.remove(document);
        document.setEditor(null);
    }

    /**
     * Gets the list of documents managed by the editor.
     * @return The list of documents.
     */
    public List<Document> getDocuments() {
        return documents;
    }
}

/**
 * Represents the file system that manages documents and editors.
 */
class FileSystem {
    private List<Document> documents;
    private List<Editor> editors;

    public FileSystem() {
        this.documents = new ArrayList<>();
        this.editors = new ArrayList<>();
        // Initialize default editors
        editors.add(new Editor("Text Editor"));
        editors.add(new Editor("Image Editor"));
        editors.add(new Editor("Video Editor"));
    }

    /**
     * Adds a document to the file system.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        documents.add(document);
        String editorName = document.getEditor().getName();
        for (Editor editor : editors) {
            if (editor.getName().equals(editorName)) {
                editor.addDocument(document);
                break;
            }
        }
    }

    /**
     * Removes a document from the file system.
     * @param document The document to remove.
     */
    public void removeDocument(Document document) {
        documents.remove(document);
        String editorName = document.getEditor().getName();
        for (Editor editor : editors) {
            if (editor.getName().equals(editorName)) {
                editor.removeDocument(document);
                break;
            }
        }
    }

    /**
     * Lists all documents in the file system.
     * @return A list of all documents.
     */
    public List<Document> listDocuments() {
        return documents;
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The total size of all documents.
     */
    public int calculateTotalSize() {
        int totalSize = 0;
        for (Document document : documents) {
            totalSize += document.getSize();
        }
        return totalSize;
    }

    /**
     * Computes the average document size for each editor in the file system.
     * @return A map where keys are editor names and values are average sizes.
     */
    public Map<String, Double> computeAverageDocumentSizePerEditor() {
        Map<String, Double> averageSizes = new HashMap<>();
        for (Editor editor : editors) {
            List<Document> editorDocuments = editor.getDocuments();
            int totalSize = 0;
            for (Document document : editorDocuments) {
                totalSize += document.getSize();
            }
            averageSizes.put(editor.getName(), editorDocuments.isEmpty() ? 0.0 : (double) totalSize / editorDocuments.size());
        }
        return averageSizes;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The date to compare against.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsCreatedAfterDate(Date date) {
        int count = 0;
        for (Document document : documents) {
            if (document.getCreationDate().after(date)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the number of documents for each editor in the file system.
     * @return A map where keys are editor names and values are counts of documents.
     */
    public Map<String, Integer> countDocumentsPerEditor() {
        Map<String, Integer> counts = new HashMap<>();
        for (Editor editor : editors) {
            counts.put(editor.getName(), editor.getDocuments().size());
        }
        return counts;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editorName The name of the editor.
     * @return A list of author names.
     */
    public List<String> getAuthorsWhoUseEditor(String editorName) {
        List<String> authors = new ArrayList<>();
        for (Editor editor : editors) {
            if (editor.getName().equals(editorName)) {
                for (Document document : editor.getDocuments()) {
                    if (!authors.contains(document.getAuthor())) {
                        authors.add(document.getAuthor());
                    }
                }
                break;
            }
        }
        return authors;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:20:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
