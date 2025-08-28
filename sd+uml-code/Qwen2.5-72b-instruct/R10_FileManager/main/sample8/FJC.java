import java.util.*;
import java.util.stream.Collectors;

 class FileSystem {
    private List<Document> documents;
    private List<Editor> editors;

    public FileSystem() {
        this.documents = new ArrayList<>();
        this.editors = new ArrayList<>();
        // Initialize the three editors
        editors.add(new TextEditor("Text Editor"));
        editors.add(new ImageEditor("Image Editor"));
        editors.add(new VideoEditor("Video Editor"));
    }

    /**
     * Adds a document to the file system.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
        Editor editor = getEditorByName(doc.getEditor().getName());
        if (editor != null) {
            editor.addDocument(doc);
        }
    }

    /**
     * Removes a document from the file system.
     * @param doc The document to be removed.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
        Editor editor = getEditorByName(doc.getEditor().getName());
        if (editor != null) {
            editor.removeDocument(doc);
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
     * Finds the average document size for each editor in the file system.
     * @return A map where the key is the editor name and the value is the average document size.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, List<Document>> documentsByEditor = documents.stream()
                .collect(Collectors.groupingBy(doc -> doc.getEditor().getName()));

        Map<String, Float> averageSizes = new HashMap<>();
        for (Map.Entry<String, List<Document>> entry : documentsByEditor.entrySet()) {
            String editorName = entry.getKey();
            List<Document> editorDocuments = entry.getValue();
            float averageSize = editorDocuments.stream().mapToInt(Document::getSize).average().orElse(0.0f);
            averageSizes.put(editorName, averageSize);
        }
        return averageSizes;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The date to compare against.
     * @return The number of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreateDate().after(date))
                .count();
    }

    /**
     * Counts the number of documents for each editor type in the file system.
     * @return A map where the key is the editor name and the value is the number of documents.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> documentCount = new HashMap<>();
        for (Editor editor : editors) {
            documentCount.put(editor.getName(), (int) documents.stream()
                    .filter(doc -> doc.getEditor().getName().equals(editor.getName()))
                    .count());
        }
        return documentCount;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor to filter documents by.
     * @return A list of author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor().getName().equals(editor.getName()))
                .map(Document::getAuthor)
                .distinct()
                .collect(Collectors.toList());
    }

    private Editor getEditorByName(String name) {
        return editors.stream()
                .filter(editor -> editor.getName().equals(name))
                .findFirst()
                .orElse(null);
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

    public List<Document> getDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Adds a document to the editor's document list.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from the editor's document list.
     * @param doc The document to be removed.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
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