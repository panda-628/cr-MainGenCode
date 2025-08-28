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

    // Getter and setter methods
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

    // Getter and setter methods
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
    private List<Editor> editors;

    // Getter and setter methods
public FileSystem() {
    }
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

    /**
     * Calculate the total size of all documents in the file system.
     * @return The sum of all document sizes. Return 0 if there is no document.
     */
    public int calculateTotalSize() {
        int totalSize = 0;
        for (Document document : documents) {
            totalSize += document.getSize();
        }
        return totalSize;
    }

    /**
     * Compute the average document size for each editor in the file system.
     * @return A map containing the average document size for each editor.
     */
    public Map<String, Double> computeAverageSizePerEditor() {
        Map<String, Double> averageSizes = new HashMap<>();
        Map<String, Integer> editorCount = new HashMap<>();
        
        for (Document document : documents) {
            String editorName = getEditorNameForDocument(document);
            if (editorCount.containsKey(editorName)) {
                editorCount.put(editorName, editorCount.get(editorName) + 1);
            } else {
                editorCount.put(editorName, 1);
            }
            
            if (averageSizes.containsKey(editorName)) {
                double currentAverage = averageSizes.get(editorName);
                averageSizes.put(editorName, (currentAverage + document.getSize()) / 2);
            } else {
                averageSizes.put(editorName, (double) document.getSize());
            }
        }
        
        for (String editor : averageSizes.keySet()) {
            double average = averageSizes.get(editor);
            int count = editorCount.get(editor);
            averageSizes.put(editor, average / count);
        }
        
        return averageSizes;
    }

    // Helper method to get the name of the editor for a given document
    private String getEditorNameForDocument(Document document) {
        // Assume there is a method to retrieve the editor name for a document
        return "SomeEditor";
    }

    /**
     * Count the number of documents in the file system that were created after a specified date.
     * @param date The specified date.
     * @return The number of documents created after the specified date.
     */
    public int countDocumentsCreatedAfterDate(Date date) {
        int count = 0;
        for (Document document : documents) {
            if (document.getCreationDate().after(date)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Count the number of documents for each editor in the file system.
     * @return A map containing the count of documents for each editor.
     */
    public Map<String, Integer> countDocumentsPerEditor() {
        Map<String, Integer> documentCountPerEditor = new HashMap<>();
        for (Document document : documents) {
            String editorName = getEditorNameForDocument(document);
            if (documentCountPerEditor.containsKey(editorName)) {
                documentCountPerEditor.put(editorName, documentCountPerEditor.get(editorName) + 1);
            } else {
                documentCountPerEditor.put(editorName, 1);
            }
        }
        return documentCountPerEditor;
    }

    /**
     * Retrieve the names of all authors whose documents are edited with a specified editor in the file system.
     * @param editorName The specified editor's name.
     * @return A list of names of authors whose documents are edited with the specified editor.
     */
    public List<String> getAuthorsForEditor(String editorName) {
        List<String> authors = new ArrayList<>();
        for (Document document : documents) {
            if (getEditorNameForDocument(document).equals(editorName)) {
                authors.add(document.getAuthor());
            }
        }
        return authors;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:46:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
