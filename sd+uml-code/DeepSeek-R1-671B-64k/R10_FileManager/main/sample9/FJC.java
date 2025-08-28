import java.util.*;
import java.util.stream.Collectors;

 class FileSystem {
    private List<Document> documents;
    private List<Editor> editors;

    public FileSystem() {
        this.documents = new ArrayList<>();
        this.editors = new ArrayList<>();
        // Initialize default editors
        editors.add(new TextEditor("Text Editor"));
        editors.add(new ImageEditor("Image Editor"));
        editors.add(new VideoEditor("Video Editor"));
    }

    // Getters and Setters
    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    public List<Editor> getEditors() {
        return editors;
    }

    public void setEditors(List<Editor> editors) {
        this.editors = editors;
    }

    // Document Management
    public void addDocument(Document doc) {
        if (doc != null && !documents.contains(doc)) {
            documents.add(doc);
        }
    }

    public void removeDocument(Document doc) {
        if (doc != null) {
            documents.remove(doc);
            if (doc.getEditor() != null) {
                doc.getEditor().removeDocument(doc);
            }
        }
    }

    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    // Computational Methods

    /**
     * Calculate the total size of all documents in the file system.
     * @return Sum of all document sizes. Returns 0 if no documents exist.
     */
    public int calculateTotalDocumentSize() {
        return documents.stream()
                .mapToInt(Document::getSize)
                .sum();
    }

    /**
     * Compute the average document size for each editor type (Text, Image, Video).
     * @return Map with editor type as key and average size as value. 
     *         If no documents exist for a type, average is 0.0.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> averages = new HashMap<>();
        long textTotal = 0, imageTotal = 0, videoTotal = 0;
        int textCount = 0, imageCount = 0, videoCount = 0;

        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor instanceof TextEditor) {
                textTotal += doc.getSize();
                textCount++;
            } else if (editor instanceof ImageEditor) {
                imageTotal += doc.getSize();
                imageCount++;
            } else if (editor instanceof VideoEditor) {
                videoTotal += doc.getSize();
                videoCount++;
            }
        }

        averages.put("TextEditor", textCount > 0 ? (float) textTotal / textCount : 0.0f);
        averages.put("ImageEditor", imageCount > 0 ? (float) imageTotal / imageCount : 0.0f);
        averages.put("VideoEditor", videoCount > 0 ? (float) videoTotal / videoCount : 0.0f);
        return averages;
    }

    /**
     * Count documents created after a specified date.
     * @param date The cutoff date (documents created after this date are counted).
     * @return Number of documents meeting the criteria.
     */
    public int countDocumentsAfterDate(Date date) {
        if (date == null) return 0;
        return (int) documents.stream()
                .filter(doc -> doc.getCreateDate() != null && doc.getCreateDate().after(date))
                .count();
    }

    /**
     * Count the number of documents for each editor type.
     * @return Map with editor type as key and document count as value.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        counts.put("TextEditor", 0);
        counts.put("ImageEditor", 0);
        counts.put("VideoEditor", 0);

        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor instanceof TextEditor) {
                counts.put("TextEditor", counts.get("TextEditor") + 1);
            } else if (editor instanceof ImageEditor) {
                counts.put("ImageEditor", counts.get("ImageEditor") + 1);
            } else if (editor instanceof VideoEditor) {
                counts.put("VideoEditor", counts.get("VideoEditor") + 1);
            }
        }
        return counts;
    }

    /**
     * Retrieve distinct author names for documents using a specific editor.
     * @param editor The editor instance to filter by.
     * @return List of distinct author names. Returns empty list if no matches.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        if (editor == null) return new ArrayList<>();
        return documents.stream()
                .filter(doc -> editor.equals(doc.getEditor()))
                .map(Document::getAuthor)
                .distinct()
                .collect(Collectors.toList());
    }
}

 class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

    // Getters and Setters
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
     * Sets the editor for this document and updates bidirectional association.
     * @param editor The editor to associate (can be null to remove association).
     */
    public void setEditor(Editor editor) {
        if (this.editor == editor) return; // No change
        if (this.editor != null) {
            this.editor.removeDocument(this);
        }
        this.editor = editor;
        if (editor != null) {
            editor.addDocument(this);
        }
    }
}

public abstract class Editor {
    private String name;
    private List<Document> documents = new ArrayList<>();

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

    public List<Document> getDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Adds a document to this editor's list and updates the document's editor reference.
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        if (doc != null && !documents.contains(doc)) {
            documents.add(doc);
            if (doc.getEditor() != this) {
                doc.setEditor(this);
            }
        }
    }

    /**
     * Removes a document from this editor's list and updates the document's editor reference.
     * @param doc The document to remove.
     */
    public void removeDocument(Document doc) {
        if (doc != null && documents.remove(doc)) {
            if (doc.getEditor() == this) {
                doc.setEditor(null);
            }
        }
    }
}

 class TextEditor extends Editor {
    public TextEditor(String name) {
        super(name);
    }
}

 class ImageEditor extends Editor {
    public ImageEditor(String name) {
        super(name);
    }
}

 class VideoEditor extends Editor {
    public VideoEditor(String name) {
        super(name);
    }
}