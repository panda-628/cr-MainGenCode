import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Document {
    private String name;
    private Date creationDate;
    private String author;
    private int size;

    // Getter and Setter for name
public Document() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for creationDate
    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    // Getter and Setter for author
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    // Getter and Setter for size
    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}

class TextEditor {
    private String name;
    private List<Document> documents;

    // Getter and Setter for name
public TextEditor() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter for documents
    public List<Document> getDocuments() {
        return documents;
    }

    // Method to count the number of documents for this editor
    /**
     * Count the number of documents for this editor in the file system.
     * @return The number of documents for this editor.
     */
    public int countDocuments() {
        return documents.size();
    }
}

class ImageEditor {
    private String name;
    private List<Document> documents;

    // Getter and Setter for name
public ImageEditor() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter for documents
    public List<Document> getDocuments() {
        return documents;
    }

    // Method to count the number of documents for this editor
    /**
     * Count the number of documents for this editor in the file system.
     * @return The number of documents for this editor.
     */
    public int countDocuments() {
        return documents.size();
    }
}

class VideoEditor {
    private String name;
    private List<Document> documents;

    // Getter and Setter for name
public VideoEditor() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter for documents
    public List<Document> getDocuments() {
        return documents;
    }

    // Method to count the number of documents for this editor
    /**
     * Count the number of documents for this editor in the file system.
     * @return The number of documents for this editor.
     */
    public int countDocuments() {
        return documents.size();
    }
}

class FileSystem {
    private List<Document> documents;
    private Map<String, List<Document>> editorDocuments;

    // Getter for documents
public FileSystem() {
    }
    public List<Document> getDocuments() {
        return documents;
    }

    // Method to calculate the total size of all documents in the file system
    /**
     * Calculate the total size of all documents in the file system.
     * @return The sum of all document sizes. Return 0 if there is no document.
     */
    public int calculateTotalSize() {
        int totalSize = 0;
        for (Document doc : documents) {
            totalSize += doc.getSize();
        }
        return totalSize;
    }

    // Method to compute the average document size for each editor
    /**
     * Compute the average document size for each editor in the file system.
     * @return A map containing the average document size for each editor.
     */
    public Map<String, Double> computeAverageDocumentSize() {
        Map<String, Double> averageSizes = new HashMap<>();
        for (String editor : editorDocuments.keySet()) {
            List<Document> docs = editorDocuments.get(editor);
            int totalSize = 0;
            for (Document doc : docs) {
                totalSize += doc.getSize();
            }
            double averageSize = (double) totalSize / docs.size();
            averageSizes.put(editor, averageSize);
        }
        return averageSizes;
    }

    // Method to count the number of documents created after a specified date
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

    // Method to retrieve the names of all authors whose documents are edited with a specified editor
    /**
     * Retrieve the names of all authors whose documents are edited with a specified editor in the file system.
     * @param editorName The name of the editor.
     * @return A list of names of authors whose documents are edited with the specified editor.
     */
    public List<String> getAuthorsForEditor(String editorName) {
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
2025-06-29 14:55:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
