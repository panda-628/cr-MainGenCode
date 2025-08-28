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
     * @param doc the document to be added
     */
    public void addDocument(Document doc) {
        documents.add(doc);
        if (doc.getEditor() != null && !editors.contains(doc.getEditor())) {
            editors.add(doc.getEditor());
        }
    }

    /**
     * Removes a document from the file system.
     * @param doc the document to be removed
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    /**
     * Lists all documents in the file system.
     * @return a list of all documents
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return the sum of all document sizes, or 0 if there are no documents
     */
    public int calculateTotalDocumentSize() {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor.
     * @return a map of editor names to average sizes
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, List<Integer>> sizeMap = new HashMap<>();
        for (Document doc : documents) {
            String editorName = doc.getEditor().getName();
            sizeMap.putIfAbsent(editorName, new ArrayList<>());
            sizeMap.get(editorName).add(doc.getSize());
        }
        Map<String, Float> averageSizeMap = new HashMap<>();
        for (Map.Entry<String, List<Integer>> entry : sizeMap.entrySet()) {
            float average = entry.getValue().stream().mapToInt(Integer::intValue).average().orElse(0);
            averageSizeMap.put(entry.getKey(), average);
        }
        return averageSizeMap;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date the date to check against
     * @return the count of documents created after the specified date
     */
    public int countDocumentsAfterDate(Date date) {
        return (int) documents.stream().filter(doc -> doc.getCreateDate().after(date)).count();
    }

    /**
     * Counts the number of documents for each editor type.
     * @return a map of editor names to document counts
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
     * Retrieves the names of all authors whose documents are edited by a specified editor.
     * @param editor the editor to filter by
     * @return a list of author names
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        Set<String> authors = new HashSet<>();
        for (Document doc : documents) {
            if (doc.getEditor() == editor) {
                authors.add(doc.getAuthor());
            }
        }
        return new ArrayList<>(authors);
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

class TextEditor extends Editor {
    public TextEditor() {
        super("Text Editor");
    }
}

class ImageEditor extends Editor {
    public ImageEditor() {
        super("Image Editor");
    }
}

class VideoEditor extends Editor {
    public VideoEditor() {
        super("Video Editor");
    }
}