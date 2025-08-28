import java.util.*;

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
    }

    /**
     * Removes a document from the file system.
     * @param doc The document to remove.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    /**
     * Returns a list of all documents in the file system.
     * @return A list of documents.
     */
    public List<Document> listDocuments() {
        return documents;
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
        Map<String, List<Document>> documentsByEditor = documents.stream()
                .collect(Collectors.groupingBy(Document::getEditor));
        Map<String, Float> averageSizes = new HashMap<>();
        for (Map.Entry<String, List<Document>> entry : documentsByEditor.entrySet()) {
            int totalSize = entry.getValue().stream().mapToInt(Document::getSize).sum();
            averageSizes.put(entry.getKey(), (float) totalSize / entry.getValue().size());
        }
        return averageSizes;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The specified date.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreateDate().after(date))
                .count();
    }

    /**
     * Counts the number of documents per editor type.
     * @return A map with editor names as keys and counts as values.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        return documents.stream()
                .collect(Collectors.groupingBy(doc -> doc.getEditor(), Collectors.summingInt(doc -> 1)));
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor The specified editor.
     * @return A list of author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor().equals(editor.getName()))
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
    private String editor;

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

    public String getEditor() {
        return editor;
    }

    public void setEditor(String editor) {
        this.editor = editor;
    }
}

public abstract class Editor {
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
        super.setName("TextEditor");
    }
}

 class ImageEditor extends Editor {
    public ImageEditor() {
        super.setName("ImageEditor");
    }
}

 class VideoEditor extends Editor {
    public VideoEditor() {
        super.setName("VideoEditor");
    }
}