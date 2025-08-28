import java.util.*;

class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private List<Editor> editors = new ArrayList<>();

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
     * @return A message indicating the result of the operation.
     */
    public String removeDocument(Document doc) {
        if (documents.remove(doc)) {
            return "Document removed successfully.";
        } else {
            return "Document not found.";
        }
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
     * @return The total size of all documents, or 0 if there are no documents.
     */
    public int calculateTotalDocumentSize() {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor in the file system.
     * @return A map of editor names to their average document size.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, List<Integer>> editorSizes = new HashMap<>();
        
        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor != null) {
                editorSizes.putIfAbsent(editor.getName(), new ArrayList<>());
                editorSizes.get(editor.getName()).add(doc.getSize());
            }
        }

        Map<String, Float> averageSizes = new HashMap<>();
        for (Map.Entry<String, List<Integer>> entry : editorSizes.entrySet()) {
            List<Integer> sizes = entry.getValue();
            float average = sizes.stream().mapToInt(Integer::intValue).average().orElse(0);
            averageSizes.put(entry.getKey(), average);
        }
        
        return averageSizes;
    }

    /**
     * Counts the number of documents created after the specified date.
     * @param date The date to compare against.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        return (int) documents.stream().filter(doc -> doc.getCreateDate().after(date)).count();
    }

    /**
     * Counts the number of documents for each editor type in the file system.
     * @return A map of editor names to their document count.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> editorCount = new HashMap<>();
        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor != null) {
                editorCount.put(editor.getName(), editorCount.getOrDefault(editor.getName(), 0) + 1);
            }
        }
        return editorCount;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor for which to retrieve author names.
     * @return A list of author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        Set<String> authors = new HashSet<>();
        for (Document doc : documents) {
            if (doc.getEditor() != null && doc.getEditor().getName().equals(editor.getName())) {
                authors.add(doc.getAuthor());
            }
        }
        return new ArrayList<>(authors);
    }
}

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

abstract class Editor {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class TextEditor extends Editor {
    public TextEditor() {
        setName("Text Editor");
    }
}

class ImageEditor extends Editor {
    public ImageEditor() {
        setName("Image Editor");
    }
}

class VideoEditor extends Editor {
    public VideoEditor() {
        setName("Video Editor");
    }
}