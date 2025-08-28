import java.util.*;

class FileSystem {
    private List<Document> documents;
    private Map<String, Editor> editors;

    public FileSystem() {
        this.documents = new ArrayList<>();
        this.editors = new HashMap<>();
        this.editors.put("TextEditor", new TextEditor());
        this.editors.put("ImageEditor", new ImageEditor());
        this.editors.put("VideoEditor", new VideoEditor());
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
     * @return A list of documents.
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculates the total size of all documents.
     * @return The total document size.
     */
    public int calculateTotalDocumentSize() {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor.
     * @return A map with editor names and their average sizes.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> averageSizes = new HashMap<>();
        for (Map.Entry<String, Editor> entry : editors.entrySet()) {
            String editorName = entry.getKey();
            List<Document> docsForEditor = documents.stream()
                    .filter(doc -> doc.getEditor().getName().equals(editorName))
                    .toList();
            float averageSize = docsForEditor.isEmpty() ? 0 : (float) docsForEditor.stream().mapToInt(Document::getSize).sum() / docsForEditor.size();
            averageSizes.put(editorName, averageSize);
        }
        return averageSizes;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The date after which documents are counted.
     * @return The number of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreateDate().after(date))
                .count();
    }

    /**
     * Counts the number of documents for each editor type.
     * @return A map with editor types and their counts.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, Editor> entry : editors.entrySet()) {
            String editorName = entry.getKey();
            counts.put(editorName, (int) documents.stream()
                    .filter(doc -> doc.getEditor().getName().equals(editorName))
                    .count());
        }
        return counts;
    }

    /**
     * Retrieves the names of authors whose documents are edited with the specified editor.
     * @param editor The editor used to edit the documents.
     * @return A list of author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor().equals(editor))
                .map(Document::getAuthor)
                .distinct()
                .toList();
    }
}

class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class TextEditor extends Editor {
    public TextEditor() {
        setName("TextEditor");
    }
}

class ImageEditor extends Editor {
    public ImageEditor() {
        setName("ImageEditor");
    }
}

class VideoEditor extends Editor {
    public VideoEditor() {
        setName("VideoEditor");
    }
}