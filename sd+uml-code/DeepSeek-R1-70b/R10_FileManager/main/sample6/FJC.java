public abstract class Editor {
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

class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

    public Document() {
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

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class FileSystem {
    private List<Document> documents;
    private List<Editor> editors;

    public FileSystem() {
        this.documents = new ArrayList<>();
        this.editors = new ArrayList<>();

        this.editors.add(new TextEditor());
        this.editors.add(new ImageEditor());
        this.editors.add(new VideoEditor());
    }

    public void addDocument(Document doc) {
        this.documents.add(doc);
    }

    public void removeDocument(Document doc) {
        this.documents.remove(doc);
    }

    public List<Document> listDocuments() {
        return new ArrayList<>(this.documents);
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The total size in bytes; returns 0 if there are no documents.
     */
    public int calculateTotalDocumentSize() {
        int total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    /**
     * Computes the average document size for each editor type in the file system.
     * @return A map where keys are editor names and values are the average sizes.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Integer> sums = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();

        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor != null) {
                String editorName = editor.getName();
                sums.put(editorName, sums.getOrDefault(editorName, 0) + doc.getSize());
                counts.put(editorName, counts.getOrDefault(editorName, 0) + 1);
            }
        }

        Map<String, Float> averages = new HashMap<>();
        for (Map.Entry<String, Integer> entry : sums.entrySet()) {
            String editorName = entry.getKey();
            int sum = entry.getValue();
            int count = counts.getOrDefault(editorName, 0);
            averages.put(editorName, count > 0 ? (float) sum / count : 0f);
        }

        return averages;
    }

    /**
     * Counts the number of documents created after the specified date.
     * @param date The date to compare against.
     * @return The number of documents created after the specified date.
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
     * Counts the number of documents for each editor type in the file system.
     * @return A map where keys are editor names and values are document counts.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();

        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor != null) {
                String editorName = editor.getName();
                counts.put(editorName, counts.getOrDefault(editorName, 0) + 1);
            }
        }

        return counts;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with the specified editor.
     * @param editor The editor to find authors for.
     * @return A list of author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        List<String> authors = new ArrayList<>();
        for (Document doc : documents) {
            if (doc.getEditor() == editor) {
                authors.add(doc.getAuthor());
            }
        }
        return authors;
    }
}