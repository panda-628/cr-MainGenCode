import java.util.*;
import java.util.stream.Collectors;

 class FileSystem {
    private List<Document> documents;
    private List<Editor> editors;

    public FileSystem() {
        this.documents = new ArrayList<>();
        this.editors = new ArrayList<>();
    }

    /**
     * Adds a document to the file system.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
        doc.setEditor(doc.getEditor()); // Ensure the editor's document list is updated
    }

    /**
     * Removes a document from the file system.
     * @param doc The document to be removed.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
        doc.getEditor().removeDocument(doc); // Ensure the editor's document list is updated
    }

    /**
     * Lists all documents in the file system.
     * @return A list of all documents.
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The total size of all documents. Returns 0 if there are no documents.
     */
    public int calculateTotalDocumentSize() {
        return documents.stream().mapToInt(Document::getSize).sum();
    }

    /**
     * Finds the average document size for each editor in the file system.
     * @return A map where the key is the editor name and the value is the average document size.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, List<Document>> documentsByEditor = documents.stream()
                .collect(Collectors.groupingBy(doc -> doc.getEditor().getName()));

        Map<String, Float> averageSizes = new HashMap<>();
        for (Map.Entry<String, List<Document>> entry : documentsByEditor.entrySet()) {
            int totalSize = entry.getValue().stream().mapToInt(Document::getSize).sum();
            int documentCount = entry.getValue().size();
            averageSizes.put(entry.getKey(), (float) totalSize / documentCount);
        }

        return averageSizes;
    }

    /**
     * Counts the number of documents in the file system that were created after a specified date.
     * @param date The date to compare against.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreateDate().after(date))
                .count();
    }

    /**
     * Counts the number of documents for each editor type in the file system.
     * @return A map where the key is the editor name and the value is the count of documents.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        return documents.stream()
                .collect(Collectors.groupingBy(doc -> doc.getEditor().getName(), Collectors.summingInt(doc -> 1)));
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor to filter documents by.
     * @return A list of author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor().equals(editor))
                .map(Document::getAuthor)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Adds an editor to the file system.
     * @param editor The editor to be added.
     */
    public void addEditor(Editor editor) {
        editors.add(editor);
    }

    /**
     * Removes an editor from the file system.
     * @param editor The editor to be removed.
     */
    public void removeEditor(Editor editor) {
        editors.remove(editor);
        documents.stream()
                .filter(doc -> doc.getEditor().equals(editor))
                .forEach(doc -> doc.setEditor(null)); // Remove the editor reference from the documents
    }

    /**
     * Lists all editors in the file system.
     * @return A list of all editors.
     */
    public List<Editor> listEditors() {
        return new ArrayList<>(editors);
    }
}

 class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

    public Document(String name, Date createDate, String author, int size) {
        this.name = name;
        this.createDate = createDate;
        this.author = author;
        this.size = size;
    }

    /**
     * Gets the name of the document.
     * @return The name of the document.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the document.
     * @param name The new name of the document.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the creation date of the document.
     * @return The creation date of the document.
     */
    public Date getCreateDate() {
        return createDate;
    }

    /**
     * Sets the creation date of the document.
     * @param createDate The new creation date of the document.
     */
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    /**
     * Gets the author of the document.
     * @return The author of the document.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author of the document.
     * @param author The new author of the document.
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Gets the size of the document.
     * @return The size of the document.
     */
    public int getSize() {
        return size;
    }

    /**
     * Sets the size of the document.
     * @param size The new size of the document.
     */
    public void setSize(int size) {
        this.size = size;
    }

    /**
     * Gets the editor associated with the document.
     * @return The editor associated with the document.
     */
    public Editor getEditor() {
        return editor;
    }

    /**
     * Sets the editor for the document and updates the editor's document list.
     * @param editor The new editor for the document.
     */
    public void setEditor(Editor editor) {
        if (this.editor != null) {
            this.editor.removeDocument(this); // Remove the document from the current editor's list
        }
        this.editor = editor;
        if (editor != null) {
            editor.addDocument(this); // Add the document to the new editor's list
        }
    }
}

public abstract class Editor {
    private String name;
    private List<Document> documents;

    public Editor(String name) {
        this.name = name;
        this.documents = new ArrayList<>();
    }

    /**
     * Gets the name of the editor.
     * @return The name of the editor.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the editor.
     * @param name The new name of the editor.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Adds a document to the editor's list.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from the editor's list.
     * @param doc The document to be removed.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    /**
     * Lists all documents managed by the editor.
     * @return A list of all documents.
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }
}

 class TextEditor extends Editor {
    public TextEditor() {
        super("Text Editor");
    }
}

 class ImageEditor extends Editor {
    public ImageEditor() {
        super("Image Editor");
    }
}

 class VideoEditor extends Editor {
    public VideoEditor() {
        super("Video Editor");
    }
}