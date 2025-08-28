import java.util.*;

/**
 * Represents a file system that manages documents and editors.
 */
class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private List<Editor> editors = new ArrayList<>();

    /**
     * Adds a document to the file system.
     * 
     * @param doc The document to add
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from the file system.
     * 
     * @param doc The document to remove
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    /**
     * Lists all documents in the file system.
     * 
     * @return A list of all documents
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Adds an editor to the file system.
     * 
     * @param editor The editor to add
     */
    public void addEditor(Editor editor) {
        editors.add(editor);
    }

    /**
     * Removes an editor from the file system and clears references in documents.
     * 
     * @param editor The editor to remove
     */
    public void removeEditor(Editor editor) {
        editors.remove(editor);
        for (Document doc : documents) {
            if (editor.equals(doc.getEditor())) {
                doc.setEditor(null);
            }
        }
    }

    /**
     * Calculates the total size of all documents in the file system.
     * 
     * @return The total size of all documents, or 0 if there are no documents
     */
    public int calculateTotalDocumentSize() {
        int totalSize = 0;
        for (Document doc : documents) {
            totalSize += doc.getSize();
        }
        return totalSize;
    }

    /**
     * Computes the average document size for each editor type.
     * 
     * @return A map where keys are editor class names and values are average sizes
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Integer> sizeSums = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();

        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor != null) {
                String editorType = editor.getClass().getSimpleName();
                sizeSums.put(editorType, sizeSums.getOrDefault(editorType, 0) + doc.getSize());
                counts.put(editorType, counts.getOrDefault(editorType, 0) + 1);
            }
        }

        Map<String, Float> averages = new HashMap<>();
        for (String editorType : sizeSums.keySet()) {
            int total = sizeSums.get(editorType);
            int count = counts.get(editorType);
            averages.put(editorType, (float) total / count);
        }
        return averages;
    }

    /**
     * Counts documents created after a specified date.
     * 
     * @param date The cutoff date
     * @return The number of documents created after the specified date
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
     * 
     * @return A map where keys are editor class names and values are counts
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor != null) {
                String editorType = editor.getClass().getSimpleName();
                counts.put(editorType, counts.getOrDefault(editorType, 0) + 1);
            }
        }
        return counts;
    }

    /**
     * Retrieves unique author names using a specified editor instance.
     * 
     * @param editor The editor instance to match
     * @return A list of unique author names
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        Set<String> authors = new HashSet<>();
        for (Document doc : documents) {
            if (editor.equals(doc.getEditor())) {
                authors.add(doc.getAuthor());
            }
        }
        return new ArrayList<>(authors);
    }
}

/**
 * Represents a document in the file system.
 */
class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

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
 * Abstract base class for document editors.
 */
public abstract class Editor {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a text editor.
 */
class TextEditor extends Editor {
}

/**
 * Represents an image editor.
 */
class ImageEditor extends Editor {
}

/**
 * Represents a video editor.
 */
class VideoEditor extends Editor {
}