import java.util.*;

 class FileSystem {
    private List<Document> documents;
    private List<Editor> editors;

    public FileSystem() {
        documents = new ArrayList<>();
        editors = new ArrayList<>();
    }

    /**
     * Add a document to the file system.
     * @param doc The document to add
     */
    public void addDocument(Document doc) {
        documents.add(doc);
        doc.setEditor(doc.getEditor());
    }

    /**
     * Remove a document from the file system.
     * @param doc The document to remove
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
        doc.setEditor(null);
    }

    /**
     * List all documents in the file system.
     * @return List of all documents
     */
    public List<Document> listDocuments() {
        return documents;
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return The total size of all documents
     */
    public int calculateTotalDocumentSize() {
        int totalSize = 0;
        for (Document doc : documents) {
            totalSize += doc.getSize();
        }
        return totalSize;
    }

    /**
     * Compute the average document size for each editor in the file system.
     * @return Map where key is editor name and value is average size
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Integer> editorSizeSum = new HashMap<>();
        Map<String, Integer> editorDocumentCount = new HashMap<>();

        for (Document doc : documents) {
            String editorName = doc.getEditor().getName();
            editorSizeSum.put(editorName, editorSizeSum.getOrDefault(editorName, 0) + doc.getSize());
            editorDocumentCount.put(editorName, editorDocumentCount.getOrDefault(editorName, 0) + 1);
        }

        Map<String, Float> averageSizePerEditor = new HashMap<>();
        for (String editorName : editorSizeSum.keySet()) {
            int totalSize = editorSizeSum.get(editorName);
            int documentCount = editorDocumentCount.get(editorName);
            float averageSize = (float) totalSize / documentCount;
            averageSizePerEditor.put(editorName, averageSize);
        }

        return averageSizePerEditor;
    }

    /**
     * Count the number of documents in the file system that were created after a specified date.
     * @param date The specified date
     * @return The number of documents created after the specified date
     */
    public int countDocumentsAfterDate(Date date) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getCreateDate().after(date)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Count the number of documents for each editor in the file system.
     * @return Map where key is editor name and value is number of documents
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> editorDocumentCount = new HashMap<>();

        for (Document doc : documents) {
            String editorName = doc.getEditor().getName();
            editorDocumentCount.put(editorName, editorDocumentCount.getOrDefault(editorName, 0) + 1);
        }

        return editorDocumentCount;
    }

    /**
     * Retrieve the names of all authors whose documents are edited with a specified editor in the file system.
     * @param editor The specified editor
     * @return List of author names
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        List<String> authors = new ArrayList<>();
        for (Document doc : documents) {
            if (doc.getEditor().equals(editor)) {
                authors.add(doc.getAuthor());
            }
        }
        return authors;
    }
}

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
        if (this.editor == editor) {
            return;
        }

        Editor prevEditor = this.editor;
        this.editor = editor;

        if (prevEditor != null) {
            prevEditor.removeDocument(this);
        }
        if (editor != null) {
            editor.addDocument(this);
        }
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

    public abstract void addDocument(Document doc);
    public abstract void removeDocument(Document doc);
}

class TextEditor extends Editor {
    public TextEditor(String name) {
        super(name);
    }

    @Override
    public void addDocument(Document doc) {
        // Text editor specific logic for adding document
    }

    @Override
    public void removeDocument(Document doc) {
        // Text editor specific logic for removing document
    }
}

class ImageEditor extends Editor {
    public ImageEditor(String name) {
        super(name);
    }

    @Override
    public void addDocument(Document doc) {
        // Image editor specific logic for adding document
    }

    @Override
    public void removeDocument(Document doc) {
        // Image editor specific logic for removing document
    }
}

class VideoEditor extends Editor {
    public VideoEditor(String name) {
        super(name);
    }

    @Override
    public void addDocument(Document doc) {
        // Video editor specific logic for adding document
    }

    @Override
    public void removeDocument(Document doc) {
        // Video editor specific logic for removing document
    }
}