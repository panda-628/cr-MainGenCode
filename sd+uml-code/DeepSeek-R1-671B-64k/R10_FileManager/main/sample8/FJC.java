import java.util.*;

/**
 * Represents a document in the file system with properties for name,
 * creation date, author, size, and associated editor.
 */
 class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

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

    /**
     * Sets the editor for this document. Handles bidirectional relationship.
     * @param editor The editor to associate with this document.
     */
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
}

/**
 * Concrete editor implementation for text documents.
 */
class TextEditor extends Editor {
    public TextEditor(String name) {
        super(name);
    }
}

/**
 * Concrete editor implementation for image documents.
 */
class ImageEditor extends Editor {
    public ImageEditor(String name) {
        super(name);
    }
}

/**
 * Concrete editor implementation for video documents.
 */
class VideoEditor extends Editor {
    public VideoEditor(String name) {
        super(name);
    }
}

/**
 * Manages a collection of documents and editors in a file system.
 */
 class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private List<Editor> editors = new ArrayList<>(Arrays.asList(
        new TextEditor("Text Editor"),
        new ImageEditor("Image Editor"),
        new VideoEditor("Video Editor")
    ));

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
     * Lists all documents in the file system.
     * @return A copy of the document list.
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Gets the list of available editors.
     * @return Unmodifiable list of editors.
     */
    public List<Editor> getEditors() {
        return Collections.unmodifiableList(editors);
    }

    /**
     * Calculates the total size of all documents.
     * @return Sum of document sizes, or 0 if no documents exist.
     */
    public int calculateTotalDocumentSize() {
        int total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    /**
     * Computes average document size for each editor type.
     * @return Map with editor type names as keys and average sizes as values.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> averages = new HashMap<>();
        String[] types = {"TextEditor", "ImageEditor", "VideoEditor"};

        for (String type : types) {
            int totalSize = 0;
            int docCount = 0;
            for (Document doc : documents) {
                Editor editor = doc.getEditor();
                if (editor != null && editor.getClass().getSimpleName().equals(type)) {
                    totalSize += doc.getSize();
                    docCount++;
                }
            }
            averages.put(type, docCount > 0 ? (float) totalSize / docCount : 0.0f);
        }
        return averages;
    }

    /**
     * Counts documents created after a specified date.
     * @param date The cutoff date (exclusive).
     * @return Number of documents created after the given date.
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
     * Counts documents per editor type.
     * @return Map with editor type names as keys and document counts as values.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        String[] types = {"TextEditor", "ImageEditor", "VideoEditor"};

        for (String type : types) {
            int count = 0;
            for (Document doc : documents) {
                Editor editor = doc.getEditor();
                if (editor != null && editor.getClass().getSimpleName().equals(type)) {
                    count++;
                }
            }
            counts.put(type, count);
        }
        return counts;
    }

    /**
     * Retrieves authors using a specific editor.
     * @param editor The editor to filter by.
     * @return List of distinct author names.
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