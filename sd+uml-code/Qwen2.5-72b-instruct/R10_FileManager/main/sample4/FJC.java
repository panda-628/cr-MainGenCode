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
     * Adds a document to the file system and associates it with the appropriate editor.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
        doc.setEditor(getEditorByName(doc.getEditorName()));
    }

    /**
     * Removes a document from the file system and updates the editor's back-reference.
     * @param doc The document to be removed.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
        if (doc.getEditor() != null) {
            doc.getEditor().removeDocument(doc);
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
     * @return The total size of all documents in bytes.
     */
    public int calculateTotalDocumentSize() {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor in the file system.
     * @return A map where the key is the editor name and the value is the average document size.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, List<Document>> documentsByEditor = documents.stream()
                .collect(Collectors.groupingBy(doc -> doc.getEditor().getName()));

        Map<String, Float> averageSizes = new HashMap<>();
        for (Map.Entry<String, List<Document>> entry : documentsByEditor.entrySet()) {
            int totalSize = entry.getValue().stream().mapToInt(Document::getSize).sum();
            int documentCount = entry.getValue().size();
            averageSizes.put(entry.getKey(), documentCount > 0 ? (float) totalSize / documentCount : 0.0f);
        }
        return averageSizes;
    }

    /**
     * Counts the number of documents in the file system that were created after a specified date.
     * @param date The specified date.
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
        for (Document doc : documents) {
            String editorName = doc.getEditor().getName();
            documentCount.put(editorName, documentCount.getOrDefault(editorName, 0) + 1);
        }
        return documentCount;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor The specified editor.
     * @return A list of author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor() == editor)
                .map(Document::getAuthor)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Finds an editor by its name.
     * @param name The name of the editor.
     * @return The editor with the specified name, or null if not found.
     */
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

    public Document(String name, Date createDate, String author, int size, String editorName) {
        this.name = name;
        this.createDate = createDate;
        this.author = author;
        this.size = size;
        this.editor = null; // Set by FileSystem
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
        if (this.editor != null) {
            this.editor.removeDocument(this);
        }
        this.editor = editor;
        if (editor != null) {
            editor.addDocument(this);
        }
    }

    public String getEditorName() {
        return editor != null ? editor.getName() : null;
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
     * Adds a document to the editor's list of documents.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from the editor's list of documents.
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