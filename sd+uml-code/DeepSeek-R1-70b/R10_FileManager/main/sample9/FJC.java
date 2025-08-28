import java.util.*;

/**
 * Represents a file system that manages documents and their associated editors.
 */
 class FileSystem {
    private List<Document> documents;
    private List<Editor> editors;

    /**
     * Constructs a FileSystem with the three default editors: TextEditor, ImageEditor, and VideoEditor.
     */
    public FileSystem() {
        this.documents = new ArrayList<>();
        this.editors = new ArrayList<>();
        editors.add(new TextEditor("TextEditor"));
        editors.add(new ImageEditor("ImageEditor"));
        editors.add(new VideoEditor("VideoEditor"));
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
     * @return An unmodifiable list of documents.
     */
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

        for (Editor editor : editors) {
            String name = editor.getName();
            averages.put(name, 0.0f);
            counts.put(name, 0);
            totals.put(name, 0);
        }

        for (Document doc : documents) {
            Editor docEditor = doc.getEditor();
            if (docEditor != null) {
                String editorName = docEditor.getName();
                if (averages.containsKey(editorName)) {
                    totals.put(editorName, totals.get(editorName) + doc.getSize());
                    counts.put(editorName, counts.get(editorName) + 1);
                }
            }
        }

        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            String editorName = entry.getKey();
            int count = entry.getValue();
            if (count == 0) {
                averages.put(editorName, 0.0f);
            } else {
                float average = (float) totals.get(editorName) / count;
                averages.put(editorName, average);
            }
        }

        return averages;
    }

    /**
     * Count the number of documents created after a specified date.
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
     * Count the number of documents for each editor type.
     * @return A map where keys are editor names and values are document counts.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        for (Editor editor : editors) {
            counts.put(editor.getName(), 0);
        }

        for (Document doc : documents) {
            Editor docEditor = doc.getEditor();
            if (docEditor != null) {
                String editorName = docEditor.getName();
                if (counts.containsKey(editorName)) {
                    counts.put(editorName, counts.get(editorName) + 1);
                }
            }
        }

        return counts;
    }

    /**
     * Retrieve the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor to find authors for.
     * @return A list of unique author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        Set<String> authors = new HashSet<>();
        String editorName = editor.getName();

        for (Document doc : documents) {
            Editor docEditor = doc.getEditor();
            if (docEditor != null && docEditor.getName().equals(editorName)) {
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

/**
 * Abstract base class for editors with a name property.
 */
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Editor editor = (Editor) obj;
        return Objects.equals(getName(), editor.getName());
    }
}

/**
 * Editor specialized for text documents.
 */
class TextEditor extends Editor {
    public TextEditor(String name) {
        super(name);
    }
}

/**
 * Editor specialized for image documents.
 */
class ImageEditor extends Editor {
    public ImageEditor(String name) {
        super(name);
    }
}

/**
 * Editor specialized for video documents.
 */
class VideoEditor extends Editor {
    public VideoEditor(String name) {
        super(name);
    }
}