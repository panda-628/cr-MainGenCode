import java.util.*;

/**
 * Represents an editor type with specific name.
 */
enum Editor {
    TEXT("Text Editor"),
    IMAGE("Image Editor"),
    VIDEO("Video Editor");

    private final String name;

    Editor(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the editor.
     * @return The editor's name.
     */
    public String getName() {
        return name;
    }
}

/**
 * Represents a document with properties and associated editor.
 */
class Document {
    private String name;
    private Date creationDate;
    private String author;
    private int size;
    private Editor editor;

    /**
     * Constructs a new Document.
     * @param name The document's name.
     * @param creationDate The document's creation date.
     * @param author The document's author.
     * @param size The document's size.
     * @param editor The document's editor.
     */
public Document() {
    }
    public Document(String name, Date creationDate, String author, int size, Editor editor) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Date getCreationDate() { return creationDate; }
    public void setCreationDate(Date creationDate) { this.creationDate = creationDate; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }
    public Editor getEditor() { return editor; }
    public void setEditor(Editor editor) { this.editor = editor; }
}

/**
 * Manages a file system containing various documents and provides computational functionalities.
 */
 class FileSystem {
    private List<Document> documents;

    /**
     * Constructs a new FileSystem with an empty list of documents.
     */
    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    /**
     * Adds a document to the file system.
     * @param document The document to be added.
     */
    public void addDocument(Document document) {
        this.documents.add(document);
    }

    /**
     * Removes a document from the file system.
     * @param document The document to be removed.
     */
    public void removeDocument(Document document) {
        this.documents.remove(document);
    }

    /**
     * Lists all documents in the file system.
     * @return A list of all documents.
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(this.documents);
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return The sum of all document sizes, or 0 if there are no documents.
     */
    public int calculateTotalSize() {
        int total = 0;
        for (Document document : documents) {
            total += document.getSize();
        }
        return total;
    }

    /**
     * Compute the average document size for each editor in the file system.
     * @return A map where keys are editors and values are their average document sizes.
     */
    public Map<Editor, Double> computeAverageSizePerEditor() {
        Map<Editor, Double> averages = new HashMap<>();
        Map<Editor, Integer> sums = new HashMap<>();
        Map<Editor, Integer> counts = new HashMap<>();

        for (Document document : documents) {
            Editor editor = document.getEditor();
            int size = document.getSize();

            sums.put(editor, sums.getOrDefault(editor, 0) + size);
            counts.put(editor, counts.getOrDefault(editor, 0) + 1);
        }

        for (Editor editor : sums.keySet()) {
            double average = (double) sums.get(editor) / counts.get(editor);
            averages.put(editor, average);
        }

        return averages;
    }

    /**
     * Counts the number of documents created after the specified date.
     * @param date The date to compare against.
     * @return The number of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        int count = 0;
        for (Document document : documents) {
            if (document.getCreationDate().after(date)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the number of documents for each editor in the file system.
     * @return A map where keys are editors and values are their document counts.
     */
    public Map<Editor, Integer> countDocumentsPerEditor() {
        Map<Editor, Integer> counts = new HashMap<>();
        for (Document document : documents) {
            Editor editor = document.getEditor();
            counts.put(editor, counts.getOrDefault(editor, 0) + 1);
        }
        return counts;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with the specified editor.
     * @param editor The editor to filter by.
     * @return A set of author names.
     */
    public Set<String> retrieveAuthorsByEditor(Editor editor) {
        Set<String> authors = new HashSet<>();
        for (Document document : documents) {
            if (document.getEditor() == editor) {
                authors.add(document.getAuthor());
            }
        }
        return authors;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:43:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
