import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents the file system containing documents.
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
        doc.setEditor(getEditor(doc.getEditor().getName()));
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
        return new ArrayList<>(documents);
    }

    /**
     * Calculates the total size of all documents.
     * @return The total size of all documents.
     */
    public int calculateTotalDocumentSize() {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor.
     * @return A map where keys are editor names and values are average sizes.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, List<Document>> documentsByEditor = documents.stream()
                .collect(Collectors.groupingBy(Document::getEditorName));
        return documentsByEditor.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().stream().mapToInt(Document::getSize).average().orElse(0)
                ));
    }

    /**
     * Counts documents created after a specified date.
     * @param date The date to compare against.
     * @return The number of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreateDate().after(date))
                .count();
    }

    /**
     * Counts documents for each editor type.
     * @return A map where keys are editor names and values are counts.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        return documents.stream()
                .collect(Collectors.groupingBy(Document::getEditorName, Collectors.counting()));
    }

    /**
     * Retrieves the names of authors whose documents are edited with a specified editor.
     * @param editor The editor to filter by.
     * @return A list of author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor().equals(editor))
                .map(Document::getAuthor)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Retrieves all editors.
     * @return A list of editors.
     */
    public List<Editor> getEditors() {
        return new ArrayList<>(editors);
    }

    /**
     * Adds an editor to the file system.
     * @param editor The editor to add.
     */
    public void addEditor(Editor editor) {
        editors.add(editor);
    }

    /**
     * Retrieves an editor by name.
     * @param name The name of the editor.
     * @return The editor, or null if not found.
     */
    public Editor getEditor(String name) {
        return editors.stream()
                .filter(e -> e.getName().equals(name))
                .findFirst()
                .orElse(null);
    }
}

/**
 * Represents a document in the file system.
 */
class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

    /**
     * Constructs a new document.
     * @param name The document's name.
     * @param createDate The creation date of the document.
     * @param author The author of the document.
     * @param size The size of the document.
     * @param editor The editor used for the document.
     */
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
     * @param name The new document's name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the creation date of the document.
     * @return The creation date of the document.
     */
    public Date getCreateDate() {
        return createDate;
    }

    /**
     * Sets the creation date of the document.
     * @param createDate The new creation date of the document.
     */
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    /**
     * Returns the author of the document.
     * @return The author of the document.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author of the document.
     * @param author The new author of the document.
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Returns the size of the document.
     * @return The size of the document.
     */
    public int getSize() {
        return size;
    }

    /**
     * Sets the size of the document.
     * @param size The new size of the document.
     */
    public void setSize(int size) {
        this.size = size;
    }

    /**
     * Returns the editor used for the document.
     * @return The editor used for the document.
     */
    public Editor getEditor() {
        return editor;
    }

    /**
     * Sets the editor used for the document.
     * @param editor The new editor used for the document.
     */
    public void setEditor(Editor editor) {
        this.editor = editor;
    }

    /**
     * Returns the name of the editor used for the document.
     * @return The name of the editor used for the document.
     */
    public String getEditorName() {
        return editor.getName();
    }
}

/**
 * Represents an editor.
 */
abstract class Editor {
    private String name;

    /**
     * Constructs a new editor.
     * @param name The editor's name.
     */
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
     * @param name The new editor's name.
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
     * Constructs a new text editor.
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
     * Constructs a new image editor.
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
     * Constructs a new video editor.
     */
    public VideoEditor() {
        super("VideoEditor");
    }
}