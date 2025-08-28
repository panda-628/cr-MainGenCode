import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Represents an abstract editor with a name and a list of documents.
 */
abstract class Editor {
    private String name;
    private List<Document> documents;

    /**
     * Constructs an Editor with the specified name.
     * @param name The name of the editor.
     */
    public Editor(String name) {
        this.name = name;
        this.documents = new CopyOnWriteArrayList<>();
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
     * @param name The new name for the editor.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Adds a document to this editor's list of documents.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        this.documents.add(document);
    }

    /**
     * Removes a document from this editor's list of documents.
     * @param document The document to remove.
     */
    public void removeDocument(Document document) {
        this.documents.remove(document);
    }

    /**
     * Gets the list of documents associated with this editor.
     * @return An unmodifiable list of documents.
     */
    public List<Document> getDocuments() {
        return Collections.unmodifiableList(documents);
    }
}

/**
 * Represents a text editor.
 */
class TextEditor extends Editor {
    /**
     * Constructs a TextEditor with the name "Text".
     */
    public TextEditor() {
        super("Text");
    }
}

/**
 * Represents an image editor.
 */
class ImageEditor extends Editor {
    /**
     * Constructs an ImageEditor with the name "Image".
     */
    public ImageEditor() {
        super("Image");
    }
}

/**
 * Represents a video editor.
 */
class VideoEditor extends Editor {
    /**
     * Constructs a VideoEditor with the name "Video".
     */
    public VideoEditor() {
        super("Video");
    }
}

/**
 * Represents a document with properties and an associated editor.
 */
class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

    /**
     * Constructs a Document with the specified properties.
     * @param name The name of the document.
     * @param createDate The creation date of the document.
     * @param author The author of the document.
     * @param size The size of the document.
     */
    public Document(String name, Date createDate, String author, int size) {
        this.name = name;
        this.createDate = createDate;
        this.author = author;
        this.size = size;
        this.editor = null;
    }

    /**
     * Gets the name of the document.
     * @return The name of the document.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the document.
     * @param name The new name for the document.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the creation date of the document.
     * @return The creation date of the document.
     */
    public Date getCreateDate() {
        return createDate;
    }

    /**
     * Sets the creation date of the document.
     * @param createDate The new creation date for the document.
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
     * @param author The new author for the document.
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
     * @param size The new size for the document.
     */
    public void setSize(int size) {
        this.size = size;
    }

    /**
     * Gets the editor associated with the document.
     * @return The editor associated with the document, or null if none.
     */
    public Editor getEditor() {
        return editor;
    }

    /**
     * Sets the editor for the document and updates the editor's document list.
     * @param editor The new editor for the document.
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
 * Represents a file system that manages documents and their associated editors.
 */
class FileSystem {
    private List<Document> documents;
    private List<Editor> editors;

    /**
     * Constructs a FileSystem with the three default editors.
     */
    public FileSystem() {
        this.documents = new ArrayList<>();
        this.editors = new ArrayList<>();
        this.editors.add(new TextEditor());
        this.editors.add(new ImageEditor());
        this.editors.add(new VideoEditor());
    }

    /**
     * Adds a document to the file system.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        this.documents.add(document);
    }

    /**
     * Removes a document from the file system and disassociates it from its editor.
     * @param document The document to remove.
     */
    public void removeDocument(Document document) {
        this.documents.remove(document);
        document.setEditor(null);
    }

    /**
     * Lists all documents in the file system.
     * @return A list of all documents in the file system.
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The total size of all documents, or 0 if there are no documents.
     */
    public int calculateTotalDocumentSize() {
        int total = 0;
        for (Document document : documents) {
            total += document.getSize();
        }
        return total;
    }

    /**
     * Computes the average document size for each editor type.
     * @return A map where the key is the editor name and the value is the average size.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> averages = new HashMap<>();
        for (Editor editor : editors) {
            List<Document> docs = editor.getDocuments();
            if (docs.isEmpty()) {
                averages.put(editor.getName(), 0f);
                continue;
            }
            float sum = 0;
            for (Document doc : docs) {
                sum += doc.getSize();
            }
            float average = sum / docs.size();
            averages.put(editor.getName(), average);
        }
        return averages;
    }

    /**
     * Counts the number of documents created after the specified date.
     * @param date The date to compare against.
     * @return The number of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        int count = 0;
        for (Document document : documents) {
            if (document.getCreateDate().after(date)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the number of documents for each editor type.
     * @return A map where the key is the editor name and the value is the count of documents.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        for (Editor editor : editors) {
            counts.put(editor.getName(), editor.getDocuments().size());
        }
        return counts;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with the specified editor.
     * @param editor The editor to query.
     * @return A list of author names associated with the specified editor.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        List<String> authors = new ArrayList<>();
        for (Document document : editor.getDocuments()) {
            authors.add(document.getAuthor());
        }
        return authors;
    }
}