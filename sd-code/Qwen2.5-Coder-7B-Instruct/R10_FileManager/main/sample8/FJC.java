import java.util.*;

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

    // Getters and Setters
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

 class Editor {
    private String name;

public Editor() {
    }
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
}

 class FileSystem {
    private List<Document> documents;
    private Map<Editor, List<Document>> documentsByEditor;
    private Map<String, List<Document>> documentsByAuthor;

    public FileSystem() {
        documents = new ArrayList<>();
        documentsByEditor = new HashMap<>();
        documentsByAuthor = new HashMap<>();
    }

    /**
     * Adds a document to the file system.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
        documentsByEditor.computeIfAbsent(doc.getEditor(), k -> new ArrayList<>()).add(doc);
        documentsByAuthor.computeIfAbsent(doc.getAuthor(), k -> new ArrayList<>()).add(doc);
    }

    /**
     * Removes a document from the file system.
     * @param doc The document to be removed.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
        documentsByEditor.get(doc.getEditor()).remove(doc);
        documentsByAuthor.get(doc.getAuthor()).remove(doc);
    }

    /**
     * Lists all documents in the file system.
     * @return A list of all documents.
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculates the total size of all documents.
     * @return The total size of all documents.
     */
    public long calculateTotalSize() {
        return documents.stream().mapToLong(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor.
     * @return A map of editors to their average document size.
     */
    public Map<Editor, Double> averageDocumentSizePerEditor() {
        Map<Editor, List<Document>> editorDocuments = documentsByEditor;
        Map<Editor, Double> averageSizes = new HashMap<>();
        for (Map.Entry<Editor, List<Document>> entry : editorDocuments.entrySet()) {
            Editor editor = entry.getKey();
            List<Document> docs = entry.getValue();
            double totalSize = docs.stream().mapToLong(Document::getSize).sum();
            averageSizes.put(editor, totalSize / docs.size());
        }
        return averageSizes;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The date after which to count documents.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsCreatedAfterDate(Date date) {
        return (int) documents.stream().filter(doc -> doc.getCreationDate().after(date)).count();
    }

    /**
     * Counts the number of documents for each editor.
     * @return A map of editors to their document count.
     */
    public Map<Editor, Integer> countDocumentsPerEditor() {
        Map<Editor, List<Document>> editorDocuments = documentsByEditor;
        Map<Editor, Integer> counts = new HashMap<>();
        for (Map.Entry<Editor, List<Document>> entry : editorDocuments.entrySet()) {
            Editor editor = entry.getKey();
            List<Document> docs = entry.getValue();
            counts.put(editor, docs.size());
        }
        return counts;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor whose documents are to be retrieved.
     * @return A list of author names.
     */
    public List<String> getAuthorsForEditor(Editor editor) {
        List<Document> docs = documentsByEditor.get(editor);
        Set<String> authors = new HashSet<>();
        for (Document doc : docs) {
            authors.add(doc.getAuthor());
        }
        return new ArrayList<>(authors);
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:15:28
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
