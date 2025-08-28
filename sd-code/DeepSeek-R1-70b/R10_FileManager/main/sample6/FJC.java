/**
 * Represents the type of editor used for documents.
 */
enum Editor {
    TEXT,
    IMAGE,
    VIDEO
}

/**
 * Represents a document with associated metadata.
 */
class Document {
    private String name;
    private java.util.Date creationDate;
    private String author;
    private long size;
    private Editor editor;

public Document() {
    }
    public Document(String name, java.util.Date creationDate, String author, long size, Editor editor) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public java.util.Date getCreationDate() { return creationDate; }
    public void setCreationDate(java.util.Date creationDate) { this.creationDate = creationDate; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public long getSize() { return size; }
    public void setSize(long size) { this.size = size; }

    public Editor getEditor() { return editor; }
    public void setEditor(Editor editor) { this.editor = editor; }
}

/**
 * Manages a collection of documents and provides computational functionalities.
 */
class FileSystem {
    private java.util.List<Document> documents;

    public FileSystem() {
        this.documents = new java.util.ArrayList<>();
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
     * Retrieves a list of all documents in the file system.
     * @return An immutable list of documents.
     */
    public java.util.List<Document> listDocuments() {
        return java.util.Collections.unmodifiableList(this.documents);
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The sum of all document sizes, or 0 if there are no documents.
     */
    public long calculateTotalSize() {
        return this.documents.stream()
                .mapToLong(Document::getSize)
                .sum();
    }

    /**
     * Computes the average document size for each editor in the file system.
     * @return A map where the key is the editor type and the value is the average size.
     *         If an editor has no documents, the average is 0.
     */
    public java.util.Map<Editor, Double> computeAverageSizePerEditor() {
        java.util.Map<Editor, Double> averages = new java.util.HashMap<>();
        for (Editor editor : Editor.values()) {
            double sum = 0;
            int count = 0;
            for (Document document : this.documents) {
                if (document.getEditor() == editor) {
                    sum += document.getSize();
                    count++;
                }
            }
            averages.put(editor, count > 0 ? sum / count : 0.0);
        }
        return averages;
    }

    /**
     * Counts the number of documents created after the specified date.
     * @param date The date to compare against.
     * @return The number of documents created after the specified date.
     */
    public int countDocumentsAfterDate(java.util.Date date) {
        int count = 0;
        for (Document document : this.documents) {
            if (document.getCreationDate().after(date)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the number of documents for each editor in the file system.
     * @return A map where the key is the editor type and the value is the count of documents.
     */
    public java.util.Map<Editor, Integer> countDocumentsPerEditor() {
        java.util.Map<Editor, Integer> counts = new java.util.HashMap<>();
        for (Document document : this.documents) {
            Editor editor = document.getEditor();
            counts.put(editor, counts.getOrDefault(editor, 0) + 1);
        }
        return counts;
    }

    /**
     * Retrieves the names of all unique authors whose documents are edited with the specified editor.
     * @param editor The editor type to filter documents by.
     * @return A set of author names.
     */
    public java.util.Set<String> retrieveAuthorsForEditor(Editor editor) {
        java.util.Set<String> authors = new java.util.HashSet<>();
        for (Document document : this.documents) {
            if (document.getEditor() == editor) {
                authors.add(document.getAuthor());
            }
        }
        return authors;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:41:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
