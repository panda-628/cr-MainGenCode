import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class FileSystem {
    private List<Document> documents;

    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    public void addDocument(Document document) {
        documents.add(document);
    }

    public void removeDocument(Document document) {
        documents.remove(document);
    }

    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return The total size of all documents, or 0 if there are no documents.
     */
    public long calculateTotalSize() {
        long totalSize = 0;
        for (Document doc : documents) {
            totalSize += doc.getSize();
        }
        return totalSize;
    }

    /**
     * Compute the average document size for each editor.
     * @return A map where the key is the editor's name and the value is the average document size.
     */
    public Map<String, Double> computeAverageSizeByEditor() {
        Map<String, Long> totalSizeMap = new HashMap<>();
        Map<String, Integer> countMap = new HashMap<>();

        for (Document doc : documents) {
            String editorName = doc.getEditor().getName();
            totalSizeMap.put(editorName, totalSizeMap.getOrDefault(editorName, 0L) + doc.getSize());
            countMap.put(editorName, countMap.getOrDefault(editorName, 0) + 1);
        }

        Map<String, Double> averageSizeMap = new HashMap<>();
        for (String editor : totalSizeMap.keySet()) {
            long totalSize = totalSizeMap.get(editor);
            int count = countMap.get(editor);
            averageSizeMap.put(editor, count > 0 ? (double) totalSize / count : 0);
        }
        return averageSizeMap;
    }

    /**
     * Count the number of documents created after a specified date.
     * @param date The date after which documents are counted.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsCreatedAfter(Date date) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getCreationDate().after(date)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Count the number of documents for each editor.
     * @return A map where the key is the editor's name and the value is the count of documents.
     */
    public Map<String, Integer> countDocumentsByEditor() {
        Map<String, Integer> countMap = new HashMap<>();
        for (Document doc : documents) {
            String editorName = doc.getEditor().getName();
            countMap.put(editorName, countMap.getOrDefault(editorName, 0) + 1);
        }
        return countMap;
    }

    /**
     * Retrieve the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor whose authors are to be retrieved.
     * @return A list of author names whose documents are edited with the specified editor.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        List<String> authors = new ArrayList<>();
        for (Document doc : documents) {
            if (doc.getEditor().equals(editor) && !authors.contains(doc.getAuthor())) {
                authors.add(doc.getAuthor());
            }
        }
        return authors;
    }
}

class Document {
    private String name;
    private Date creationDate;
    private String author;
    private long size;
    private Editor editor;

public Document() {
    }
    public Document(String name, Date creationDate, String author, long size, Editor editor) {
        this.name = name;
        this.creationDate = creationDate;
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

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public long getSize() {
        return size;
    }

    public void setSize(long size) {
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
    protected String name;

public Editor() {
    }
    public Editor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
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
/*=== COMPILE LOG ===
2025-06-30 09:09:00
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
