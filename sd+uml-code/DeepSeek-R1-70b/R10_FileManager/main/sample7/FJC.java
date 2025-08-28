/**
 * Represents a file system that manages documents and their associated editors.
 */
 class FileSystem {
    private List<Document> documents;
    private List<Editor> editors;

    /**
     * Constructs a new FileSystem with the three default editors: TextEditor, ImageEditor, and VideoEditor.
     */
    public FileSystem() {
        this.documents = new ArrayList<>();
        this.editors = new ArrayList<>();
        // Initialize the three editors
        Editor textEditor = new TextEditor("TextEditor");
        Editor imageEditor = new ImageEditor("ImageEditor");
        Editor videoEditor = new VideoEditor("VideoEditor");
        editors.add(textEditor);
        editors.add(imageEditor);
        editors.add(videoEditor);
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
     * @return A list of all documents in the file system.
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents); // Return a copy to avoid external modification
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The sum of all document sizes. Returns 0 if there are no documents.
     */
    public int calculateTotalDocumentSize() {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor type in the file system.
     * @return A map where the key is the editor name and the value is the average size of documents edited with that editor.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> averages = new HashMap<>();
        for (Editor editor : editors) {
            List<Document> docs = documents.stream()
                    .filter(doc -> doc.getEditor() == editor)
                    .collect(Collectors.toList());
            int sum = docs.stream().mapToInt(Document::getSize).sum();
            float avg = docs.isEmpty() ? 0f : (float) sum / docs.size();
            averages.put(editor.getName(), avg);
        }
        return averages;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The date to compare against.
     * @return The number of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreateDate().after(date))
                .count();
    }

    /**
     * Counts the number of documents for each editor type in the file system.
     * @return A map where the key is the editor name and the value is the count of documents edited with that editor.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        for (Editor editor : editors) {
            long count = documents.stream()
                    .filter(doc -> doc.getEditor() == editor)
                    .count();
            counts.put(editor.getName(), (int) count);
        }
        return counts;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor for which to retrieve authors.
     * @return A list of author names whose documents are edited with the specified editor.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        String editorName = editor.getName();
        Set<String> authors = new HashSet<>();
        for (Document doc : documents) {
            if (doc.getEditor() != null && doc.getEditor().getName().equals(editorName)) {
                authors.add(doc.getAuthor());
            }
        }
        return new ArrayList<>(authors);
    }
}

/**
 * Represents a document with properties and associated editor.
 */
class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

    public Document() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Date getCreateDate() { return createDate; }
    public void setCreateDate(Date createDate) { this.createDate = createDate; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }
    public Editor getEditor() { return editor; }
    public void setEditor(Editor editor) { this.editor = editor; }
}

/**
 * Abstract base class for all editors.
 */
abstract class Editor {
    private String name;

    public Editor(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

/**
 * Represents a TextEditor.
 */
class TextEditor extends Editor {
    public TextEditor(String name) {
        super(name);
    }
}

/**
 * Represents an ImageEditor.
 */
class ImageEditor extends Editor {
    public ImageEditor(String name) {
        super(name);
    }
}

/**
 * Represents a VideoEditor.
 */
class VideoEditor extends Editor {
    public VideoEditor(String name) {
        super(name);
    }
}