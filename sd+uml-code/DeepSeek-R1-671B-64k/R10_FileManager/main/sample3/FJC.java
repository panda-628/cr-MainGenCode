import java.util.*;

 class FileSystem {

    private List<Document> documents = new ArrayList<>();
    private List<Editor> editors = new ArrayList<>();

    public FileSystem() {
        // Initialize with default editors
        editors.add(new TextEditor("Text Editor"));
        editors.add(new ImageEditor("Image Editor"));
        editors.add(new VideoEditor("Video Editor"));
    }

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
     * @return A list containing all documents.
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
     * Averages are calculated per editor type regardless of specific editor instances.
     * If no documents exist for an editor type, returns 0 for that type.
     * @return A map where keys are editor type names (e.g., "TextEditor") 
     *         and values are average document sizes for that type.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> result = new HashMap<>();
        Map<String, Integer> countMap = new HashMap<>();
        Map<String, Integer> sumMap = new HashMap<>();
        
        // Initialize for known editor types
        String[] editorTypes = {"TextEditor", "ImageEditor", "VideoEditor"};
        for (String type : editorTypes) {
            countMap.put(type, 0);
            sumMap.put(type, 0);
        }
        
        // Aggregate sizes and counts per editor type
        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor != null) {
                String editorType = editor.getClass().getSimpleName();
                if (countMap.containsKey(editorType)) {
                    countMap.put(editorType, countMap.get(editorType) + 1);
                    sumMap.put(editorType, sumMap.get(editorType) + doc.getSize());
                }
            }
        }
        
        // Compute averages
        for (String type : editorTypes) {
            int count = countMap.get(type);
            float avg = (count > 0) ? (float) sumMap.get(type) / count : 0;
            result.put(type, avg);
        }
        
        return result;
    }

    /**
     * Counts documents created after a specified date.
     * @param date The cutoff date (documents created after this date are counted).
     * @return The number of documents with creation dates after the specified date.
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
     * Counts the number of documents per editor type (TextEditor, ImageEditor, VideoEditor).
     * @return A map where keys are editor type names (e.g., "TextEditor") 
     *         and values are counts of documents using that editor type.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> result = new HashMap<>();
        
        // Initialize for known editor types
        String[] editorTypes = {"TextEditor", "ImageEditor", "VideoEditor"};
        for (String type : editorTypes) {
            result.put(type, 0);
        }
        
        // Count documents per editor type
        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor != null) {
                String editorType = editor.getClass().getSimpleName();
                if (result.containsKey(editorType)) {
                    result.put(editorType, result.get(editorType) + 1);
                }
            }
        }
        
        return result;
    }

    /**
     * Retrieves author names for documents using a specified editor.
     * @param editor The editor to filter by.
     * @return A list of author names (may contain duplicates if an author has multiple documents).
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        List<String> authors = new ArrayList<>();
        for (Document doc : documents) {
            if (editor.equals(doc.getEditor())) {
                authors.add(doc.getAuthor());
            }
        }
        return authors;
    }

    // Nested Classes
    public static class Document {
        private String name;
        private Date createDate;
        private String author;
        private int size;
        private Editor editor;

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

    public static abstract class Editor {
        private String name;

        public Editor(String name) {
            this.name = name;
        }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
    }

    public static class TextEditor extends Editor {
        public TextEditor(String name) {
            super(name);
        }
    }

    public static class ImageEditor extends Editor {
        public ImageEditor(String name) {
            super(name);
        }
    }

    public static class VideoEditor extends Editor {
        public VideoEditor(String name) {
            super(name);
        }
    }
}