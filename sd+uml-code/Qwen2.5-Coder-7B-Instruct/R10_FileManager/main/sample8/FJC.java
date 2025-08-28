import java.util.*;

/**
 * Represents a file system containing multiple documents.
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
        doc.setEditor(this); // Set the editor of the document to this file system
    }

    /**
     * Removes a document from the file system.
     * @param doc The document to remove.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
        doc.setEditor(null); // Clear the editor reference of the document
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
    public int calculateTotalDocumentSize() {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor in the file system.
     * @return A map where keys are editor names and values are average document sizes.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> averageSizes = new HashMap<>();
        editors.forEach(editor -> {
            List<Document> docs = documents.stream().filter(doc -> doc.getEditor() == editor).toList();
            if (!docs.isEmpty()) {
                averageSizes.put(editor.getName(), (float) docs.stream().mapToInt(Document::getSize).sum() / docs.size());
            } else {
                averageSizes.put(editor.getName(), 0.0f);
            }
        });
        return averageSizes;
    }

    /**
     * Counts the number of documents in the file system that were created after a specified date.
     * @param date The specified date.
     * @return The number of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        return (int) documents.stream().filter(doc -> doc.getCreateDate().after(date)).count();
    }

    /**
     * Counts the number of documents for each editor in the file system.
     * @return A map where keys are editor names and values are counts of documents per editor.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        documents.forEach(doc -> {
            Editor editor = doc.getEditor();
            if (editor != null && counts.containsKey(editor.getName())) {
                counts.put(editor.getName(), counts.get(editor.getName()) + 1);
            } else if (editor != null) {
                counts.put(editor.getName(), 1);
            }
        });
        return counts;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor in the file system.
     * @param editor The editor whose documents' authors to retrieve.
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
 * Represents a document with various attributes.
 */
class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

    public Document(String name, Date createDate, String author, int size) {
        this.name = name;
        this.createDate = createDate;
        this.author = author;
        this.size = size;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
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
 * Abstract editor class for document editing.
 */
abstract class Editor {
    private String name;

    public Editor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a text editor for editing text documents.
 */
class TextEditor extends Editor {
    public TextEditor(String name) {
        super(name);
    }
}

/**
 * Represents an image editor for editing image documents.
 */
class ImageEditor extends Editor {
    public ImageEditor(String name) {
        super(name);
    }
}

/**
 * Represents a video editor for editing video documents.
 */
class VideoEditor extends Editor {
    public VideoEditor(String name) {
        super(name);
    }
}