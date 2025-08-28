import java.util.*;
import java.util.stream.Collectors;

 class FileSystem {
    private List<Document> documents;
    private Map<String, Editor> editors;

    public FileSystem() {
        this.documents = new ArrayList<>();
        this.editors = new HashMap<>();
        initializeEditors();
    }

    /**
     * Initialize the three editors: TextEditor, ImageEditor, and VideoEditor.
     */
    private void initializeEditors() {
        editors.put("TextEditor", new TextEditor());
        editors.put("ImageEditor", new ImageEditor());
        editors.put("VideoEditor", new VideoEditor());
    }

    /**
     * Add a document to the file system.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
        if (doc.getEditor() != null) {
            doc.getEditor().addDocument(doc);
        }
    }

    /**
     * Remove a document from the file system.
     * @param doc The document to be removed.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
        if (doc.getEditor() != null) {
            doc.getEditor().removeDocument(doc);
        }
    }

    /**
     * List all documents in the file system.
     * @return A list of all documents.
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return The total size of all documents, or 0 if there are no documents.
     */
    public int calculateTotalDocumentSize() {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Compute the average document size for each editor in the file system.
     * @return A map where the key is the editor name and the value is the average size of documents edited by that editor.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, List<Document>> documentsByEditor = documents.stream()
                .collect(Collectors.groupingBy(doc -> doc.getEditor().getName()));

        Map<String, Float> averageSizes = new HashMap<>();
        for (Map.Entry<String, List<Document>> entry : documentsByEditor.entrySet()) {
            float totalSize = entry.getValue().stream().mapToInt(Document::getSize).sum();
            int count = entry.getValue().size();
            averageSizes.put(entry.getKey(), count > 0 ? totalSize / count : 0);
        }
        return averageSizes;
    }

    /**
     * Count the number of documents in the file system that were created after a specified date.
     * @param date The date to compare against.
     * @return The number of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreateDate().after(date))
                .count();
    }

    /**
     * Count the number of documents for each editor type in the file system.
     * @return A map where the key is the editor name and the value is the number of documents edited by that editor.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> countMap = new HashMap<>();
        for (Document doc : documents) {
            String editorName = doc.getEditor().getName();
            countMap.put(editorName, countMap.getOrDefault(editorName, 0) + 1);
        }
        return countMap;
    }

    /**
     * Retrieve the names of all authors whose documents are edited with a specified editor in the file system.
     * @param editor The editor to filter by.
     * @return A list of author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor() == editor)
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
        if (this.editor != null) {
            this.editor.removeDocument(this);
        }
        this.editor = editor;
        if (editor != null) {
            editor.addDocument(this);
        }
    }
}

abstract class Editor {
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
     * Add a document to the editor's list of documents.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Remove a document from the editor's list of documents.
     * @param doc The document to be removed.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    /**
     * Get the list of documents edited by this editor.
     * @return A list of documents.
     */
    public List<Document> getDocuments() {
        return new ArrayList<>(documents);
    }
}

class TextEditor extends Editor {
    public TextEditor() {
        super("TextEditor");
    }
}

class ImageEditor extends Editor {
    public ImageEditor() {
        super("ImageEditor");
    }
}

class VideoEditor extends Editor {
    public VideoEditor() {
        super("VideoEditor");
    }
}