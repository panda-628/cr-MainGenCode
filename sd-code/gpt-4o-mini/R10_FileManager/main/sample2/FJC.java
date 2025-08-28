import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Document {
    private String name;
    private Date creationDate;
    private String author;
    private double size;
    private Editor editor;

public Document() {
    }
    public Document(String name, Date creationDate, String author, double size, Editor editor) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
    }

    // Getters and Setters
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

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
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

public Editor() {
    }
    public Editor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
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

class FileSystem {
    private List<Document> documents;

    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    /**
     * Add a document to the file system.
     * @param document the document to be added.
     * @return A message indicating the document has been added.
     */
    public String addDocument(Document document) {
        documents.add(document);
        return "Document added: " + document.getName();
    }

    /**
     * Remove a document from the file system.
     * @param document the document to be removed.
     * @return A message indicating the document has been removed.
     */
    public String removeDocument(Document document) {
        if (documents.remove(document)) {
            return "Document removed: " + document.getName();
        } else {
            return "Document not found.";
        }
    }

    /**
     * List all documents in the file system.
     * @return A list of document names.
     */
    public List<String> listDocuments() {
        List<String> documentNames = new ArrayList<>();
        for (Document doc : documents) {
            documentNames.add(doc.getName());
        }
        return documentNames;
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return The total size of documents, or 0 if none exist.
     */
    public double calculateTotalSize() {
        double totalSize = 0;
        for (Document doc : documents) {
            totalSize += doc.getSize();
        }
        return totalSize;
    }

    /**
     * Compute the average document size for each editor.
     * @return A map with editor names as keys and average sizes as values.
     */
    public Map<String, Double> computeAverageSizePerEditor() {
        Map<String, List<Double>> editorSizes = new HashMap<>();
        for (Document doc : documents) {
            editorSizes.computeIfAbsent(doc.getEditor().getName(), k -> new ArrayList<>()).add(doc.getSize());
        }

        Map<String, Double> averageSizes = new HashMap<>();
        for (Map.Entry<String, List<Double>> entry : editorSizes.entrySet()) {
            double sum = 0;
            for (double size : entry.getValue()) {
                sum += size;
            }
            averageSizes.put(entry.getKey(), sum / entry.getValue().size());
        }
        return averageSizes;
    }

    /**
     * Count the number of documents created after a specified date.
     * @param date the date to compare against.
     * @return The count of documents created after the specified date.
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
     * Count the number of documents for each editor.
     * @return A map with editor names as keys and document counts as values.
     */
    public Map<String, Integer> countDocumentsPerEditor() {
        Map<String, Integer> editorCounts = new HashMap<>();
        for (Document doc : documents) {
            editorCounts.put(doc.getEditor().getName(), editorCounts.getOrDefault(doc.getEditor().getName(), 0) + 1);
        }
        return editorCounts;
    }

    /**
     * Retrieve the names of all authors whose documents are edited with a specified editor.
     * @param editorName the name of the editor to filter authors.
     * @return A list of unique author names.
     */
    public List<String> getAuthorsByEditor(String editorName) {
        List<String> authors = new ArrayList<>();
        for (Document doc : documents) {
            if (doc.getEditor().getName().equals(editorName) && !authors.contains(doc.getAuthor())) {
                authors.add(doc.getAuthor());
            }
        }
        return authors;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:04:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
