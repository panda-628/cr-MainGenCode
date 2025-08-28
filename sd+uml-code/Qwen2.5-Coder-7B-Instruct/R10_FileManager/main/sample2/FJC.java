import java.util.*;

/**
 * FileSystem class that manages documents and editors.
 */
 class FileSystem {
    private List<Document> documents;
    private List<Editor> editors;

    public FileSystem() {
        this.documents = new ArrayList<>();
        this.editors = new ArrayList<>();
    }

    /**
     * Adds a document to the file system.
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from the file system.
     * @param doc The document to remove.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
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
    public int calculateTotalDocumentSize() {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor in the file system.
     * @return A map with editor names as keys and average sizes as values.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> averageSizes = new HashMap<>();
        for (Editor editor : editors) {
            List<Document> editorDocuments = documents.stream()
                    .filter(doc -> doc.getEditor() == editor)
                    .toList();
            float averageSize = editorDocuments.isEmpty() ? 0 : editorDocuments.stream()
                    .mapToInt(Document::getSize)
                    .average()
                    .orElse(0);
            averageSizes.put(editor.getName(), averageSize);
        }
        return averageSizes;
    }

    /**
     * Counts the number of documents in the file system that were created after a specified date.
     * @param date The date after which to count documents.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreateDate().after(date))
                .count();
    }

    /**
     * Counts the number of documents for each editor in the file system.
     * @return A map with editor names as keys and counts as values.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        for (Editor editor : editors) {
            counts.put(editor.getName(), documents.stream()
                    .filter(doc -> doc.getEditor() == editor)
                    .mapToInt(doc -> 1)
                    .sum());
        }
        return counts;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor in the file system.
     * @param editor The editor to filter documents by.
     * @return A list of author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor() == editor)
                .map(Document::getAuthor)
                .distinct()
                .toList();
    }
}

/**
 * Document class representing a document in the file system.
 */
class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

    /**
     * Constructor for Document class.
     * @param name The name of the document.
     * @param createDate The creation date of the document.
     * @param author The author of the document.
     * @param size The size of the document.
     * @param editor The editor used to create the document.
     */
    public Document(String name, Date createDate, String author, int size, Editor editor) {
        this.name = name;
        this.createDate = createDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
    }

    /**
     * Getter for name.
     * @return The name of the document.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for name.
     * @param name The new name of the document.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter for createDate.
     * @return The creation date of the document.
     */
    public Date getCreateDate() {
        return createDate;
    }

    /**
     * Setter for createDate.
     * @param createDate The new creation date of the document.
     */
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    /**
     * Getter for author.
     * @return The author of the document.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Setter for author.
     * @param author The new author of the document.
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Getter for size.
     * @return The size of the document.
     */
    public int getSize() {
        return size;
    }

    /**
     * Setter for size.
     * @param size The new size of the document.
     */
    public void setSize(int size) {
        this.size = size;
    }

    /**
     * Getter for editor.
     * @return The editor used to create the document.
     */
    public Editor getEditor() {
        return editor;
    }

    /**
     * Setter for editor.
     * @param editor The new editor used to create the document.
     */
    public void setEditor(Editor editor) {
        this.editor = editor;
    }
}

/**
 * Abstract Editor class representing an editor.
 */
abstract class Editor {
    private String name;

    /**
     * Constructor for Editor class.
     * @param name The name of the editor.
     */
    public Editor(String name) {
        this.name = name;
    }

    /**
     * Getter for name.
     * @return The name of the editor.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for name.
     * @param name The new name of the editor.
     */
    public void setName(String name) {
        this.name = name;
    }
}

/**
 * TextEditor class representing a text editor.
 */
class TextEditor extends Editor {
    public TextEditor(String name) {
        super(name);
    }
}

/**
 * ImageEditor class representing an image editor.
 */
class ImageEditor extends Editor {
    public ImageEditor(String name) {
        super(name);
    }
}

/**
 * VideoEditor class representing a video editor.
 */
class VideoEditor extends Editor {
    public VideoEditor(String name) {
        super(name);
    }
}