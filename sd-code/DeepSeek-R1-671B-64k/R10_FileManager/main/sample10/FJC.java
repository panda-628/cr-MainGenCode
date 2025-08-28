import java.time.LocalDate;
import java.util.*;

/**
 * Represents an editor used for document creation.
 * The system has three editors: TextEditor, ImageEditor, and VideoEditor.
 */
 class Editor {
    private String name;

    // Private constructor to prevent external instantiation
public Editor() {
    }
    private Editor(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the editor.
     * @return The editor's name.
     */
    public String getName() {
        return name;
    }

    // Static instances for the three system editors
    public static final Editor TEXT = new Editor("TextEditor");
    public static final Editor IMAGE = new Editor("ImageEditor");
    public static final Editor VIDEO = new Editor("VideoEditor");

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Editor editor = (Editor) o;
        return Objects.equals(name, editor.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

/**
 * Represents a document in the file system.
 */
 class Document {
    private String name;
    private LocalDate creationDate;
    private String author;
    private long size;
    private Editor editor;

    /**
     * Gets the document name.
     * @return The name of the document.
     */
public Document() {
    }
    public String getName() {
        return name;
    }

    /**
     * Sets the document name.
     * @param name The new name of the document.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the creation date.
     * @return The creation date.
     */
    public LocalDate getCreationDate() {
        return creationDate;
    }

    /**
     * Sets the creation date.
     * @param creationDate The new creation date.
     */
    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    /**
     * Gets the author information.
     * @return The author's name.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author information.
     * @param author The new author name.
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Gets the document size.
     * @return The size in bytes.
     */
    public long getSize() {
        return size;
    }

    /**
     * Sets the document size.
     * @param size The new size in bytes.
     */
    public void setSize(long size) {
        this.size = size;
    }

    /**
     * Gets the associated editor.
     * @return The editor instance.
     */
    public Editor getEditor() {
        return editor;
    }

    /**
     * Sets the associated editor.
     * @param editor The new editor instance.
     */
    public void setEditor(Editor editor) {
        this.editor = editor;
    }
}

/**
 * Manages a collection of documents and provides computational operations.
 */
 class FileSystem {
    private List<Document> documents = new ArrayList<>();

    /**
     * Adds a document to the file system.
     * @param doc The document to add.
     */
public FileSystem() {
    }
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
    public List<Document> listAllDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculates the total size of all documents.
     * @return Sum of sizes of all documents. Returns 0 if no documents exist.
     */
    public long calculateTotalSize() {
        return documents.stream()
                .mapToLong(Document::getSize)
                .sum();
    }

    /**
     * Computes the average document size for each system editor (TextEditor, ImageEditor, VideoEditor).
     * Editors with no documents will have an average size of 0.0.
     * @return A map where keys are editors and values are average document sizes.
     */
    public Map<Editor, Double> computeAverageSizePerEditor() {
        Map<Editor, Double> result = new HashMap<>();
        Map<Editor, Long> totalSize = new HashMap<>();
        Map<Editor, Integer> count = new HashMap<>();

        // Initialize system editors with zero values
        for (Editor editor : Arrays.asList(Editor.TEXT, Editor.IMAGE, Editor.VIDEO)) {
            totalSize.put(editor, 0L);
            count.put(editor, 0);
            result.put(editor, 0.0);
        }

        // Accumulate sizes and counts
        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (totalSize.containsKey(editor)) {
                totalSize.put(editor, totalSize.get(editor) + doc.getSize());
                count.put(editor, count.get(editor) + 1);
            }
        }

        // Compute averages
        for (Editor editor : Arrays.asList(Editor.TEXT, Editor.IMAGE, Editor.VIDEO)) {
            int cnt = count.get(editor);
            if (cnt > 0) {
                result.put(editor, (double) totalSize.get(editor) / cnt);
            }
        }
        return result;
    }

    /**
     * Counts documents created after a specified date.
     * @param date The threshold date (exclusive).
     * @return Number of documents created after the given date.
     */
    public int countDocumentsCreatedAfter(LocalDate date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreationDate().isAfter(date))
                .count();
    }

    /**
     * Counts documents for each system editor (TextEditor, ImageEditor, VideoEditor).
     * @return A map where keys are editors and values are document counts.
     */
    public Map<Editor, Integer> countDocumentsPerEditor() {
        Map<Editor, Integer> countMap = new HashMap<>();
        
        // Initialize system editors with zero counts
        for (Editor editor : Arrays.asList(Editor.TEXT, Editor.IMAGE, Editor.VIDEO)) {
            countMap.put(editor, 0);
        }

        // Count documents per editor
        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (countMap.containsKey(editor)) {
                countMap.put(editor, countMap.get(editor) + 1);
            }
        }
        return countMap;
    }

    /**
     * Retrieves author names of documents edited with a specified editor.
     * @param editorName The name of the editor to filter by.
     * @return Set of distinct author names. Returns empty set if no matches found.
     */
    public Set<String> getAuthorsByEditor(String editorName) {
        Set<String> authors = new HashSet<>();
        for (Document doc : documents) {
            if (doc.getEditor().getName().equals(editorName)) {
                authors.add(doc.getAuthor());
            }
        }
        return authors;
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:39:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
