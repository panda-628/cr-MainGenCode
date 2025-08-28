import java.util.*;

/**
 * Represents a file system containing multiple documents.
 */
 class FileSystem {
    private List<Document> documents;
    private Map<String, Editor> editors;

    public FileSystem() {
        this.documents = new ArrayList<>();
        this.editors = new HashMap<>();
        editors.put("TextEditor", new TextEditor());
        editors.put("ImageEditor", new ImageEditor());
        editors.put("VideoEditor", new VideoEditor());
    }

    /**
     * Adds a document to the file system.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from the file system.
     * @param doc The document to be removed.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    /**
     * Lists all documents in the file system.
     * @return A list of documents.
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculates the total size of all documents.
     * @return The total size of all documents.
     */
    public int calculateTotalDocumentSize() {
        int totalSize = 0;
        for (Document doc : documents) {
            totalSize += doc.getSize();
        }
        return totalSize;
    }

    /**
     * Computes the average document size for each editor.
     * @return A map of editor names to their average document size.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> averageSizes = new HashMap<>();
        Map<String, Integer> editorCounts = new HashMap<>();

        for (Document doc : documents) {
            String editorName = doc.getEditor().getName();
            averageSizes.put(editorName, (averageSizes.getOrDefault(editorName, 0f) + doc.getSize()) / (editorCounts.getOrDefault(editorName, 0) + 1));
            editorCounts.put(editorName, editorCounts.getOrDefault(editorName, 0) + 1);
        }

        return averageSizes;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The date after which to count documents.
     * @return The number of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getCreateDate().after(date)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the number of documents for each editor type.
     * @return A map of editor names to their count.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        for (Document doc : documents) {
            String editorName = doc.getEditor().getName();
            counts.put(editorName, counts.getOrDefault(editorName, 0) + 1);
        }
        return counts;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor whose documents to check.
     * @return A list of author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        List<String> authors = new ArrayList<>();
        for (Document doc : documents) {
            if (doc.getEditor().equals(editor)) {
                authors.add(doc.getAuthor());
            }
        }
        return authors;
    }
}

/**
 * Represents a document with a name, creation date, author, and size.
 */
 class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

    public Document(String name, Date createDate, String author, int size, Editor editor) {
        this.name = name;
        this.createDate = createDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
    }

    /**
     * Returns the document's name.
     * @return The document's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the document's name.
     * @param name The document's name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the document's creation date.
     * @return The document's creation date.
     */
    public Date getCreateDate() {
        return createDate;
    }

    /**
     * Sets the document's creation date.
     * @param createDate The document's creation date.
     */
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    /**
     * Returns the document's author.
     * @return The document's author.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the document's author.
     * @param author The document's author.
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Returns the document's size.
     * @return The document's size.
     */
    public int getSize() {
        return size;
    }

    /**
     * Sets the document's size.
     * @param size The document's size.
     */
    public void setSize(int size) {
        this.size = size;
    }

    /**
     * Returns the editor used for this document.
     * @return The editor used for this document.
     */
    public Editor getEditor() {
        return editor;
    }

    /**
     * Sets the editor used for this document.
     * @param editor The editor used for this document.
     */
    public void setEditor(Editor editor) {
        this.editor = editor;
    }
}

/**
 * Abstract base class for editors.
 */
abstract public class Editor {
    private String name;

    public Editor(String name) {
        this.name = name;
    }

    /**
     * Returns the editor's name.
     * @return The editor's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the editor's name.
     * @param name The editor's name.
     */
    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a text editor.
 */
 class TextEditor extends Editor {
    public TextEditor() {
        super("TextEditor");
    }
}

/**
 * Represents an image editor.
 */
 class ImageEditor extends Editor {
    public ImageEditor() {
        super("ImageEditor");
    }
}

/**
 * Represents a video editor.
 */
 class VideoEditor extends Editor {
    public VideoEditor() {
        super("VideoEditor");
    }
}