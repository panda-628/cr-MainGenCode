import java.util.*;
import java.util.stream.Collectors;

 class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private List<Editor> editors = new ArrayList<>();

    /**
     * Adds a document to the file system.
     * @param doc The document to add
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from the file system and clears its editor reference.
     * @param doc The document to remove
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
        if (doc.getEditor() != null) {
            doc.getEditor().removeDocument(doc);
        }
    }

    /**
     * Lists all documents in the file system.
     * @return A list of all documents
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return Sum of all document sizes; 0 if no documents exist
     */
    public int calculateTotalDocumentSize() {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor type (TextEditor, ImageEditor, VideoEditor).
     * @return Map where keys are editor type names and values are average sizes
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, List<Document>> grouped = documents.stream()
            .filter(doc -> doc.getEditor() != null)
            .collect(Collectors.groupingBy(doc -> 
                doc.getEditor().getClass().getSimpleName()
            ));

        Map<String, Float> averages = new HashMap<>();
        for (String type : Arrays.asList("TextEditor", "ImageEditor", "VideoEditor")) {
            List<Document> docs = grouped.getOrDefault(type, Collections.emptyList());
            if (docs.isEmpty()) {
                averages.put(type, 0.0f);
            } else {
                float avg = (float) docs.stream().mapToInt(Document::getSize).average().getAsDouble();
                averages.put(type, avg);
            }
        }
        return averages;
    }

    /**
     * Counts documents created after a specified date.
     * @param date The cutoff date
     * @return Number of documents created after the specified date
     */
    public int countDocumentsAfterDate(Date date) {
        return (int) documents.stream()
            .filter(doc -> doc.getCreateDate().after(date))
            .count();
    }

    /**
     * Counts documents per editor type.
     * @return Map where keys are editor types and values are counts
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        for (Document doc : documents) {
            if (doc.getEditor() != null) {
                String type = doc.getEditor().getClass().getSimpleName();
                counts.put(type, counts.getOrDefault(type, 0) + 1);
            }
        }
        for (String type : Arrays.asList("TextEditor", "ImageEditor", "VideoEditor")) {
            counts.putIfAbsent(type, 0);
        }
        return counts;
    }

    /**
     * Retrieves authors of documents edited by a specific editor.
     * @param editor The editor to query
     * @return List of distinct author names
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
            .filter(doc -> doc.getEditor() == editor)
            .map(Document::getAuthor)
            .distinct()
            .collect(Collectors.toList());
    }

    // Getters and setters for collections
    public List<Document> getDocuments() { return documents; }
    public void setDocuments(List<Document> documents) { this.documents = documents; }
    public List<Editor> getEditors() { return editors; }
    public void setEditors(List<Editor> editors) { this.editors = editors; }
}

 class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

    // Getter and setter for editor with bidirectional reference management
    public Editor getEditor() { return editor; }
    public void setEditor(Editor newEditor) {
        if (this.editor == newEditor) return;
        if (this.editor != null) this.editor.removeDocument(this);
        this.editor = newEditor;
        if (newEditor != null) newEditor.addDocument(this);
    }

    // Standard getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Date getCreateDate() { return createDate; }
    public void setCreateDate(Date createDate) { this.createDate = createDate; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }
}

public abstract class Editor {
    private String name;
    private List<Document> documents = new ArrayList<>();

    // Document list management
    public void addDocument(Document doc) {
        if (!documents.contains(doc)) documents.add(doc);
    }
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }
    public List<Document> getDocuments() {
        return Collections.unmodifiableList(documents);
    }

    // Standard getter and setter
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

 class TextEditor extends Editor {}
 class ImageEditor extends Editor {}
 class VideoEditor extends Editor {}