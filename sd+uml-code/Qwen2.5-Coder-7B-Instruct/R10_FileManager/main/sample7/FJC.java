import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a file system containing multiple documents.
 */
 class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private List<Editor> editors = new ArrayList<>();

    /**
     * Adds a document to the file system.
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
        if (doc.getEditor() != null) {
            editors.add(doc.getEditor());
        }
    }

    /**
     * Removes a document from the file system.
     * @param doc The document to remove.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
        if (doc.getEditor() != null) {
            editors.remove(doc.getEditor());
        }
    }

    /**
     * Lists all documents in the file system.
     * @return A list of documents.
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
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
     * @return A map where keys are editor names and values are average sizes.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        return documents.stream()
                .collect(Collectors.groupingBy(
                        doc -> doc.getEditor().getName(),
                        Collectors.averagingInt(Document::getSize)
                ));
    }

    /**
     * Counts the number of documents in the file system that were created after a specified date.
     * @param date The specified date.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreateDate().after(date))
                .count();
    }

    /**
     * Counts the number of documents for each editor type in the file system.
     * @return A map where keys are editor types and values are counts.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        return documents.stream()
                .collect(Collectors.groupingBy(
                        doc -> doc.getEditor().getClass().getSimpleName(),
                        Collectors.summingInt(d -> 1)
                ));
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor in the file system.
     * @param editor The specified editor.
     * @return A list of author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor().equals(editor))
                .map(Document::getAuthor)
                .collect(Collectors.toList());
    }
}

/**
 * Represents a document with details such as name, creation date, author, and size.
 */
class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

    /**
     * Constructs a Document with the specified details.
     * @param name The document's name.
     * @param createDate The document's creation date.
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
     * Gets the name of the document.
     * @return The document's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the document.
     * @param name The document's name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the creation date of the document.
     * @return The document's creation date.
     */
    public Date getCreateDate() {
        return createDate;
    }

    /**
     * Sets the creation date of the document.
     * @param createDate The document's creation date.
     */
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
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
     * Gets the editor used to create the document.
     * @return The editor used to create the document.
     */
    public Editor getEditor() {
        return editor;
    }

    /**
     * Sets the editor used to create the document.
     * @param editor The editor used to create the document.
     */
    public void setEditor(Editor editor) {
        this.editor = editor;
    }
}

/**
 * Represents an abstract editor with a name.
 */
abstract class Editor {
    private String name;

    /**
     * Constructs an Editor with the specified name.
     * @param name The name of the editor.
     */
    public Editor(String name) {
        this.name = name;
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
}

/**
 * Represents a text editor.
 */
class TextEditor extends Editor {
    /**
     * Constructs a TextEditor.
     */
    public TextEditor() {
        super("TextEditor");
    }
}

/**
 * Represents an image editor.
 */
class ImageEditor extends Editor {
    /**
     * Constructs an ImageEditor.
     */
    public ImageEditor() {
        super("ImageEditor");
    }
}

/**
 * Represents a video editor.
 */
class VideoEditor extends Editor {
    /**
     * Constructs a VideoEditor.
     */
    public VideoEditor() {
        super("VideoEditor");
    }
}