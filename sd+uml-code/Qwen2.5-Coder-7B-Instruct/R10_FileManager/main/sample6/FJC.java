import java.util.*;
import java.util.stream.Collectors;

 class FileSystem {
    private List<Document> documents;
    private List<Editor> editors;

    public FileSystem() {
        this.documents = new ArrayList<>();
        this.editors = new ArrayList<>();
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
     * @return A map with editor names as keys and average sizes as values.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        return documents.stream()
                .collect(Collectors.groupingBy(doc -> doc.getEditor().getName(), 
                        Collectors.averagingInt(Document::getSize)));
    }

    /**
     * Counts documents created after a specified date.
     * @param date The specified date.
     * @return The count of documents created after the date.
     */
    public int countDocumentsAfterDate(Date date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreateDate().after(date))
                .count();
    }

    /**
     * Counts documents per editor type.
     * @return A map with editor types as keys and counts as values.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        return documents.stream()
                .collect(Collectors.groupingBy(doc -> doc.getEditor().getClass().getSimpleName(), 
                        Collectors.summingInt(d -> 1)));
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor The specified editor.
     * @return A list of author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor().equals(editor))
                .map(Document::getAuthor)
                .distinct()
                .collect(Collectors.toList());
    }

    // Getters and Setters for FileSystem
    public List<Document> getDocuments() {
        return new ArrayList<>(documents);
    }

    public void setDocuments(List<Document> documents) {
        this.documents = new ArrayList<>(documents);
    }

    public List<Editor> getEditors() {
        return new ArrayList<>(editors);
    }

    public void setEditors(List<Editor> editors) {
        this.editors = new ArrayList<>(editors);
    }
}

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

    // Getters and Setters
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

abstract class Editor {
    private String name;

    public Editor(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class TextEditor extends Editor {
    public TextEditor(String name) {
        super(name);
    }
}

class ImageEditor extends Editor {
    public ImageEditor(String name) {
        super(name);
    }
}

class VideoEditor extends Editor {
    public VideoEditor(String name) {
        super(name);
    }
}