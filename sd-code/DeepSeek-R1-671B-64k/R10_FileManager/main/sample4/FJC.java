import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Represents an editor used for creating documents.
 */
 class Editor {
    private String name;

    // Private constructor to control instance creation
public Editor() {
    }
    private Editor(String name) {
        this.name = name;
    }

    // Static instances for the three editor types
    public static final Editor TEXT_EDITOR = new Editor("Text Editor");
    public static final Editor IMAGE_EDITOR = new Editor("Image Editor");
    public static final Editor VIDEO_EDITOR = new Editor("Video Editor");

    /**
     * Retrieves all available editor instances.
     * @return List of all editors in the system.
     */
    public static List<Editor> getAllEditors() {
        return List.of(TEXT_EDITOR, IMAGE_EDITOR, VIDEO_EDITOR);
    }

    /**
     * Gets the name of the editor.
     * @return Editor's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the editor.
     * @param name New name for the editor.
     */
    public void setName(String name) {
        this.name = name;
    }

    // Equals and hashCode for proper comparison in collections
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Editor editor = (Editor) o;
        return name.equals(editor.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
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
     * @return Name of the document.
     */
public Document() {
    }
    public String getName() {
        return name;
    }

    /**
     * Sets the document name.
     * @param name New document name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the creation date of the document.
     * @return Creation date.
     */
    public LocalDate getCreationDate() {
        return creationDate;
    }

    /**
     * Sets the creation date of the document.
     * @param creationDate New creation date.
     */
    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    /**
     * Gets the author of the document.
     * @return Author name.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author of the document.
     * @param author New author name.
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Gets the size of the document in bytes.
     * @return Document size.
     */
    public long getSize() {
        return size;
    }

    /**
     * Sets the size of the document.
     * @param size New document size in bytes.
     */
    public void setSize(long size) {
        this.size = size;
    }

    /**
     * Gets the editor assigned to the document.
     * @return Editor instance.
     */
    public Editor getEditor() {
        return editor;
    }

    /**
     * Sets the editor for the document.
     * @param editor New editor instance.
     */
    public void setEditor(Editor editor) {
        this.editor = editor;
    }
}

/**
 * Manages a collection of documents and provides computational operations.
 */
 class FileSystem {
    private List<Document> documents;

    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    /**
     * Adds a document to the file system.
     * @param document Document to add.
     */
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Removes a document from the file system.
     * @param document Document to remove.
     */
    public void removeDocument(Document document) {
        documents.remove(document);
    }

    /**
     * Lists all documents in the file system.
     * @return Unmodifiable list of documents.
     */
    public List<Document> listDocuments() {
        return List.copyOf(documents);
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return Sum of all document sizes. Returns 0 if there are no documents.
     */
    public long calculateTotalSize() {
        long total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    /**
     * Computes the average document size for each editor type.
     * Includes all editor types even if they have no documents (average = 0.0).
     * @return Map where keys are editors and values are average sizes.
     */
    public Map<Editor, Double> computeAverageDocumentSizePerEditor() {
        Map<Editor, Double> averages = new HashMap<>();
        Map<Editor, Long> sizeSums = new HashMap<>();
        Map<Editor, Integer> counts = new HashMap<>();
        
        // Initialize all editors with 0 values
        for (Editor editor : Editor.getAllEditors()) {
            sizeSums.put(editor, 0L);
            counts.put(editor, 0);
        }
        
        // Accumulate sizes and counts per editor
        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            sizeSums.put(editor, sizeSums.get(editor) + doc.getSize());
            counts.put(editor, counts.get(editor) + 1);
        }
        
        // Calculate averages
        for (Editor editor : Editor.getAllEditors()) {
            int count = counts.get(editor);
            double average = count > 0 ? (double) sizeSums.get(editor) / count : 0.0;
            averages.put(editor, average);
        }
        
        return averages;
    }

    /**
     * Counts documents created after a specified date.
     * @param date Threshold date (exclusive).
     * @return Number of documents created after the given date.
     */
    public int countDocumentsCreatedAfter(LocalDate date) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getCreationDate().isAfter(date)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts documents per editor type.
     * @return Map where keys are editors and values are document counts.
     */
    public Map<Editor, Integer> countDocumentsPerEditor() {
        Map<Editor, Integer> counts = new HashMap<>();
        
        // Initialize all editors with 0 counts
        for (Editor editor : Editor.getAllEditors()) {
            counts.put(editor, 0);
        }
        
        // Count documents per editor
        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            counts.put(editor, counts.get(editor) + 1);
        }
        
        return counts;
    }

    /**
     * Retrieves unique author names for documents using a specified editor.
     * @param editor Editor to filter by.
     * @return Set of author names (empty set if no matches found).
     */
    public Set<String> retrieveAuthorsForEditor(Editor editor) {
        Set<String> authors = new HashSet<>();
        for (Document doc : documents) {
            if (doc.getEditor().equals(editor)) {
                authors.add(doc.getAuthor());
            }
        }
        return authors;
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:37:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
