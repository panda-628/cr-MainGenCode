import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private List<Editor> editors = new ArrayList<>();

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
     * Calculates the total size of all documents in the file system.
     * @return The total size of all documents, or 0 if there are no documents.
     */
    public int calculateTotalDocumentSize() {
        int totalSize = 0;
        for (Document doc : documents) {
            totalSize += doc.getSize();
        }
        return totalSize;
    }

    /**
     * Computes the average document size for each editor.
     * @return A map where keys are editor names and values are average sizes.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, List<Integer>> editorSizes = new HashMap<>();
        for (Document doc : documents) {
            String editorName = doc.getEditor().getName();
            editorSizes.putIfAbsent(editorName, new ArrayList<>());
            editorSizes.get(editorName).add(doc.getSize());
        }

        Map<String, Float> averageSizes = new HashMap<>();
        for (Map.Entry<String, List<Integer>> entry : editorSizes.entrySet()) {
            List<Integer> sizes = entry.getValue();
            float average = sizes.stream().mapToInt(Integer::intValue).average().orElse(0);
            averageSizes.put(entry.getKey(), average);
        }
        return averageSizes;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The date to compare against.
     * @return The count of documents created after the specified date.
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
     * Counts the number of documents for each editor type.
     * @return A map where keys are editor names and values are the counts of documents.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> editorCounts = new HashMap<>();
        for (Document doc : documents) {
            String editorName = doc.getEditor().getName();
            editorCounts.put(editorName, editorCounts.getOrDefault(editorName, 0) + 1);
        }
        return editorCounts;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor to filter documents by.
     * @return A list of author names whose documents are edited with the specified editor.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        List<String> authors = new ArrayList<>();
        for (Document doc : documents) {
            if (doc.getEditor().getName().equals(editor.getName())) {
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

    /**
     * Constructor to initialize a Document instance.
     * @param name The name of the document.
     * @param createDate The creation date of the document.
     * @param author The author of the document.
     * @param size The size of the document.
     * @param editor The editor assigned to the document.
     */
    public Document(String name, Date createDate, String author, int size, Editor editor) {
        this.name = name;
        this.createDate = createDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
    }

    // Getters and setters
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
        setName("Text Editor");
    }
}

class ImageEditor extends Editor {
    public ImageEditor() {
        setName("Image Editor");
    }
}

class VideoEditor extends Editor {
    public VideoEditor() {
        setName("Video Editor");
    }
}