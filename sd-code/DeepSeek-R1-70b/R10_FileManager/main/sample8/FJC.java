import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

 enum Editor {
    TEXT_EDITOR("Text Editor"),
    IMAGE_EDITOR("Image Editor"),
    VIDEO_EDITOR("Video Editor");

    private final String name;

    Editor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Document {
    private String name;
    private LocalDate creationDate;
    private String author;
    private long size;
    private Editor editor;

public Document() {
    }
    public Document(String name, LocalDate creationDate, String author, long size, Editor editor) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public long getSize() {
        return size;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public Editor getEditor() {
        return editor;
    }

    public void setEditor(Editor editor) {
        this.editor = editor;
    }
}

 class FileSystem {
    private List<Document> documents;

    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    public void addDocument(Document document) {
        this.documents.add(document);
    }

    public void removeDocument(Document document) {
        this.documents.remove(document);
    }

    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return The sum of all document sizes, or 0 if there are no documents.
     */
    public long calculateTotalSize() {
        long total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    /**
     * Compute the average document size for each editor.
     * @return A map where the key is the editor type and the value is the average size.
     */
    public Map<Editor, Double> computeAverageDocumentSizePerEditor() {
        Map<Editor, Double> averages = new HashMap<>();
        Map<Editor, Long> sumSizes = new HashMap<>();
        Map<Editor, Integer> counts = new HashMap<>();

        // Initialize all editors with 0
        for (Editor editor : Editor.values()) {
            sumSizes.put(editor, 0L);
            counts.put(editor, 0);
        }

        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            sumSizes.put(editor, sumSizes.get(editor) + doc.getSize());
            counts.put(editor, counts.get(editor) + 1);
        }

        for (Editor editor : Editor.values()) {
            int count = counts.get(editor);
            if (count == 0) {
                averages.put(editor, 0.0);
            } else {
                double average = (double) sumSizes.get(editor) / count;
                averages.put(editor, average);
            }
        }

        return averages;
    }

    /**
     * Count the number of documents created after a specified date.
     * @param date The date to compare against.
     * @return The number of documents created after the specified date.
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
     * Count the number of documents for each editor.
     * @return A map where the key is the editor type and the value is the count.
     */
    public Map<Editor, Integer> countDocumentsPerEditor() {
        Map<Editor, Integer> counts = new HashMap<>();
        // Initialize all editors with 0
        for (Editor editor : Editor.values()) {
            counts.put(editor, 0);
        }
        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            counts.put(editor, counts.get(editor) + 1);
        }
        return counts;
    }

    /**
     * Retrieve the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor type to filter by.
     * @return A list of unique author names.
     */
    public List<String> getAuthorsForEditor(Editor editor) {
        Set<String> authors = new HashSet<>();
        for (Document doc : documents) {
            if (doc.getEditor() == editor) {
                authors.add(doc.getAuthor());
            }
        }
        return new ArrayList<>(authors);
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:43:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
