```class Document {
    private String name;
    private java.util.Date createDate;
    private String author;
    private int size;
    private Editor editor;

    public Document(String name, java.util.Date createDate, String author, int size) {
        this.name = name;
        this.createDate = createDate;
        this.author = author;
        this.size = size;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public java.util.Date getCreateDate() { return createDate; }
    public void setCreateDate(java.util.Date createDate) { this.createDate = createDate; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }
    public Editor getEditor() { return editor; }
    public void setEditor(Editor editor) { this.editor = editor; }
}

abstract class Editor {
    private String name;

    public Editor(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

class FileSystem {
    private List<Document> documents;
    private List<Editor> editors;

    public FileSystem() {
        this.documents = new ArrayList<>();
        this.editors = new ArrayList<>();
        // Initialize with the three editors
        this.editors.add(new TextEditor());
        this.editors.add(new ImageEditor());
        this.editors.add(new VideoEditor());
    }

    public void addDocument(Document doc) {
        documents.add(doc);
        // Ensure the editor is in the editors list
        if (!editors.contains(doc.getEditor())) {
            editors.add(doc.getEditor());
        }
    }

    public void removeDocument(Document doc) {
        documents.remove(doc);
        // Optionally, check if the editor can be removed if no documents use it
    }

    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return The sum of all document sizes, or 0 if there are no documents.
     */
    public int calculateTotalDocumentSize() {
        int total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    /**
     * Compute the average document size for each editor type.
     * @return A map where keys are editor names and values are the average sizes.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> averages = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        Map<String, Integer> totals = new HashMap<>();

        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            String editorName = editor.getName();
            totals.put(editorName, totals.getOrDefault(editorName, 0) + doc.getSize());
            counts.put(editorName, counts.getOrDefault(editorName, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : totals.entrySet()) {
            String editorName = entry.getKey();
            int totalSize = entry.getValue();
            int count = counts.get(editorName);
            averages.put(editorName, (float) totalSize / count);
        }

        return averages;
    }

    /**
     * Count the number of documents created after the specified date.
     * @param date The reference date to compare.
     * @return The number of documents created after the given date.
     */
    public int countDocumentsAfterDate(java.util.Date date) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getCreateDate().after(date)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Count the number of documents for each editor type.
     * @return A map with editor names as keys and document counts as values.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        for (Document doc : documents) {
            String editorName = doc.getEditor().getName();
            counts.put(editorName, counts.getOrDefault(editorName, 0) + 1);
        }
        return counts;
    }

    /**
     * Retrieve the names of all authors whose documents are edited with the specified editor.
     * @param editor The editor to filter documents by.
     * @return A list of unique author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        Set<String> authors = new java.util.HashSet<>();
        for (Document doc : documents) {
            if (doc.getEditor() == editor) { // Using == since editors are single instances
                authors.add(doc.getAuthor());
            }
        }
        return new ArrayList<>(authors);
    }
}