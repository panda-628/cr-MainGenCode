import java.util.*;
import java.util.stream.Collectors;

 class FileSystem {
    private List<Document> documents;
    private List<Editor> editors;

    public FileSystem() {
        this.documents = new ArrayList<>();
        this.editors = new ArrayList<>();
        initializeEditors();
    }

    private void initializeEditors() {
        editors.add(new TextEditor("Text Editor"));
        editors.add(new ImageEditor("Image Editor"));
        editors.add(new VideoEditor("Video Editor"));
    }

    /**
     * Adds a document to the file system and associates it with the correct editor.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
        for (Editor editor : editors) {
            if (editor.getName().equals(doc.getEditor().getName())) {
                editor.addDocument(doc);
                break;
            }
        }
    }

    /**
     * Removes a document from the file system and disassociates it from its editor.
     * @param doc The document to be removed.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
        for (Editor editor : editors) {
            if (editor.getName().equals(doc.getEditor().getName())) {
                editor.removeDocument(doc);
                break;
            }
        }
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
     * Computes the average document size for each editor type.
     * @return A map where the key is the editor name and the value is the average document size.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, List<Document>> documentsByEditor = documents.stream()
                .collect(Collectors.groupingBy(doc -> doc.getEditor().getName()));

        Map<String, Float> averageSizes = new HashMap<>();
        for (Map.Entry<String, List<Document>> entry : documentsByEditor.entrySet()) {
            float totalSize = entry.getValue().stream().mapToInt(Document::getSize).sum();
            float averageSize = totalSize / entry.getValue().size();
            averageSizes.put(entry.getKey(), averageSize);
        }

        return averageSizes;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The date to compare against.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreateDate().after(date))
                .count();
    }

    /**
     * Counts the number of documents for each editor type.
     * @return A map where the key is the editor name and the value is the count of documents.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> documentCount = new HashMap<>();
        for (Editor editor : editors) {
            documentCount.put(editor.getName(), editor.getDocuments().size());
        }
        return documentCount;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor to filter by.
     * @return A list of author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        return editor.getDocuments().stream()
                .map(Document::getAuthor)
                .distinct()
                .collect(Collectors.toList());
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

public abstract class Editor {
    private String name;
    private List<Document> documents;

    public Editor(String name) {
        this.name = name;
        this.documents = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Adds a document to the editor's list of documents.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
        doc.setEditor(this);
    }

    /**
     * Removes a document from the editor's list of documents.
     * @param doc The document to be removed.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
        doc.setEditor(null);
    }

    /**
     * Gets the list of documents associated with this editor.
     * @return A list of documents.
     */
    public List<Document> getDocuments() {
        return new ArrayList<>(documents);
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