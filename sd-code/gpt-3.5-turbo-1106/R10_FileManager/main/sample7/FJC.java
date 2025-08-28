import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a document in the file system.
 */
 class Document {
    private String name;
    private Date creationDate;
    private String author;
    private int size;

    // Getters and Setters
public Document() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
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
}

/**
 * Represents an editor for creating documents.
 */
 class Editor {
    private String name;

    // Getters and Setters
public Editor() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents the file system containing documents and editors.
 */
 class FileSystem {
    private List<Document> documents;
    private Map<String, List<Document>> editorDocuments;

    // Constructor
    public FileSystem() {
        documents = new ArrayList<>();
        editorDocuments = new HashMap<>();
    }

    // Method to add a document to the file system
    public void addDocument(Document document, Editor editor) {
        documents.add(document);
        if (editorDocuments.containsKey(editor.getName())) {
            editorDocuments.get(editor.getName()).add(document);
        } else {
            List<Document> docList = new ArrayList<>();
            docList.add(document);
            editorDocuments.put(editor.getName(), docList);
        }
    }

    // Method to remove a document from the file system
    public void removeDocument(Document document, Editor editor) {
        documents.remove(document);
        if (editorDocuments.containsKey(editor.getName())) {
            editorDocuments.get(editor.getName()).remove(document);
        }
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return The sum of all document sizes.
     */
    public int calculateTotalSize() {
        int totalSize = 0;
        for (Document doc : documents) {
            totalSize += doc.getSize();
        }
        return totalSize;
    }

    /**
     * Compute the average document size for each editor in the file system.
     * @return A map of editor names to their average document size.
     */
    public Map<String, Double> computeAverageDocumentSize() {
        Map<String, Double> averageSizes = new HashMap<>();
        for (String editor : editorDocuments.keySet()) {
            List<Document> docs = editorDocuments.get(editor);
            int totalSize = 0;
            for (Document doc : docs) {
                totalSize += doc.getSize();
            }
            double average = (double) totalSize / docs.size();
            averageSizes.put(editor, average);
        }
        return averageSizes;
    }

    /**
     * Count the number of documents in the file system that were created after a specified date.
     * @param date The specified date to compare with.
     * @return The number of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getCreationDate().after(date)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Count the number of documents for each editor in the file system.
     * @return A map of editor names to the number of documents they have.
     */
    public Map<String, Integer> countDocumentsByEditor() {
        Map<String, Integer> docCounts = new HashMap<>();
        for (String editor : editorDocuments.keySet()) {
            List<Document> docs = editorDocuments.get(editor);
            docCounts.put(editor, docs.size());
        }
        return docCounts;
    }

    /**
     * Retrieve the names of all authors whose documents are edited with a specified editor in the file system.
     * @param editorName The specified editor name.
     * @return A list of author names whose documents are edited with the specified editor.
     */
    public List<String> getAuthorsByEditor(String editorName) {
        List<String> authors = new ArrayList<>();
        if (editorDocuments.containsKey(editorName)) {
            List<Document> docs = editorDocuments.get(editorName);
            for (Document doc : docs) {
                authors.add(doc.getAuthor());
            }
        }
        return authors;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:44:58
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
