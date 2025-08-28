import java.util.*;

 class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private List<Editor> editors = new ArrayList<>();

    /**
     * Adds a document to the file system.
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        if (doc != null && !documents.contains(doc)) {
            documents.add(doc);
        }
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
     * @return A list of documents.
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The sum of all document sizes. Returns 0 if there are no documents.
     */
    public int calculateTotalDocumentSize() {
        int total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    /**
     * Computes the average document size for each editor type (TextEditor, ImageEditor, VideoEditor).
     * @return A map where keys are editor type names and values are average sizes. 
     *         If no documents exist for a type, the average is 0.0f.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> result = new HashMap<>();
        result.put("TextEditor", 0.0f);
        result.put("ImageEditor", 0.0f);
        result.put("VideoEditor", 0.0f);

        Map<String, List<Document>> grouped = new HashMap<>();
        grouped.put("TextEditor", new ArrayList<>());
        grouped.put("ImageEditor", new ArrayList<>());
        grouped.put("VideoEditor", new ArrayList<>());

        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor == null) continue;

            if (editor instanceof TextEditor) {
                grouped.get("TextEditor").add(doc);
            } else if (editor instanceof ImageEditor) {
                grouped.get("ImageEditor").add(doc);
            } else if (editor instanceof VideoEditor) {
                grouped.get("VideoEditor").add(doc);
            }
        }

        for (Map.Entry<String, List<Document>> entry : grouped.entrySet()) {
            List<Document> docs = entry.getValue();
            if (!docs.isEmpty()) {
                float totalSize = 0;
                for (Document doc : docs) {
                    totalSize += doc.getSize();
                }
                result.put(entry.getKey(), totalSize / docs.size());
            }
        }
        return result;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The cutoff date (exclusive).
     * @return The count of documents created after the specified date.
     * @throws NullPointerException if the date parameter is null.
     */
    public int countDocumentsAfterDate(Date date) {
        if (date == null) {
            throw new NullPointerException("Date cannot be null");
        }
        int count = 0;
        for (Document doc : documents) {
            if (doc.getCreateDate().after(date)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the number of documents for each editor type (TextEditor, ImageEditor, VideoEditor).
     * @return A map where keys are editor type names and values are counts.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> result = new HashMap<>();
        result.put("TextEditor", 0);
        result.put("ImageEditor", 0);
        result.put("VideoEditor", 0);

        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor == null) continue;

            if (editor instanceof TextEditor) {
                result.put("TextEditor", result.get("TextEditor") + 1);
            } else if (editor instanceof ImageEditor) {
                result.put("ImageEditor", result.get("ImageEditor") + 1);
            } else if (editor instanceof VideoEditor) {
                result.put("VideoEditor", result.get("VideoEditor") + 1);
            }
        }
        return result;
    }

    /**
     * Retrieves names of all authors whose documents are edited by a specified editor.
     * @param editor The editor instance to match.
     * @return A list of author names (duplicates allowed). Returns an empty list if no matches.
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

    // Getters and setters for documents and editors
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
}

class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

    // Getter and setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and setter for createDate
    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    // Getter and setter for author
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    // Getter and setter for size
    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    // Getter and setter for editor (maintains bidirectional relationship)
    public Editor getEditor() {
        return editor;
    }

    public void setEditor(Editor editor) {
        if (this.editor == editor) {
            return;
        }
        Editor oldEditor = this.editor;
        this.editor = editor;

        // Remove from old editor's document list
        if (oldEditor != null) {
            oldEditor.getDocuments().remove(this);
        }

        // Add to new editor's document list
        if (editor != null) {
            editor.getDocuments().add(this);
        }
    }
}

abstract class Editor {
    private String name;
    private List<Document> documents = new ArrayList<>();

    // Getter and setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and setter for documents
    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }
}

class TextEditor extends Editor {
    // Concrete implementation for TextEditor
}

class ImageEditor extends Editor {
    // Concrete implementation for ImageEditor
}

class VideoEditor extends Editor {
    // Concrete implementation for VideoEditor
}