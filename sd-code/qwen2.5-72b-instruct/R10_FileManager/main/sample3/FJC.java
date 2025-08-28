import java.time.LocalDate;
import java.util.*;

/**
 * Represents a document in the file system.
 */
class Document {
    private String name;
    private LocalDate creationDate;
    private String author;
    private double size; // in KB
    private Editor editor;

public Document() {
    }
    public Document(String name, LocalDate creationDate, String author, double size) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
    }

    // Getters and Setters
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

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    public Editor getEditor() {
        return editor;
    }

    /**
     * Sets the editor for this document and updates the editor's document list.
     * @param editor The editor to assign to this document.
     */
    public void setEditor(Editor editor) {
        if (this.editor != null) {
            this.editor.removeDocument(this);
        }
        this.editor = editor;
        if (editor != null) {
            editor.addDocument(this);
        }
    }
}

/**
 * Represents an editor used to manage documents.
 */
abstract class Editor {
    private String name;
    private List<Document> documents;

public Editor() {
        this.documents = new ArrayList<>();
    }
    public Editor(String name) {
        this.name = name;
        this.documents = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Document> getDocuments() {
        return Collections.unmodifiableList(documents);
    }

    /**
     * Adds a document to this editor's list of managed documents.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        if (!documents.contains(document)) {
            documents.add(document);
        }
    }

    /**
     * Removes a document from this editor's list of managed documents.
     * @param document The document to remove.
     */
    public void removeDocument(Document document) {
        documents.remove(document);
    }

    /**
     * Calculates the total size of all documents managed by this editor.
     * @return The total size of all documents managed by this editor.
     */
    public double calculateTotalSize() {
        return documents.stream().mapToDouble(Document::getSize).sum();
    }

    /**
     * Calculates the average size of all documents managed by this editor.
     * @return The average size of all documents managed by this editor.
     */
    public double calculateAverageSize() {
        if (documents.isEmpty()) {
            return 0;
        }
        return calculateTotalSize() / documents.size();
    }
}

/**
 * Represents a text editor.
 */
class TextEditor extends Editor {
public TextEditor() {
    }
    public TextEditor(String name) {
        super(name);
    }
}

/**
 * Represents an image editor.
 */
class ImageEditor extends Editor {
public ImageEditor() {
    }
    public ImageEditor(String name) {
        super(name);
    }
}

/**
 * Represents a video editor.
 */
class VideoEditor extends Editor {
public VideoEditor() {
    }
    public VideoEditor(String name) {
        super(name);
    }
}

/**
 * Represents the file system managing documents and editors.
 */
class FileSystem {
    private List<Document> documents;

    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    // Getters and Setters
    public List<Document> getDocuments() {
        return Collections.unmodifiableList(documents);
    }

    /**
     * Adds a document to the file system.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        if (!documents.contains(document)) {
            documents.add(document);
        }
    }

    /**
     * Removes a document from the file system.
     * @param document The document to remove.
     */
    public void removeDocument(Document document) {
        documents.remove(document);
        if (document.getEditor() != null) {
            document.getEditor().removeDocument(document);
        }
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The sum of all document sizes. Returns 0 if there are no documents.
     */
    public double calculateTotalSize() {
        return documents.stream().mapToDouble(Document::getSize).sum();
    }

    /**
     * Computes the average document size for each editor in the file system.
     * @return A map where the key is the editor name and the value is the average size.
     */
    public Map<String, Double> computeAverageSizePerEditor() {
        Map<String, Double> result = new HashMap<>();
        for (Document document : documents) {
            Editor editor = document.getEditor();
            if (editor != null) {
                result.put(editor.getName(), editor.calculateAverageSize());
            }
        }
        return result;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param date The specified date.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsAfterDate(LocalDate date) {
        return (int) documents.stream()
                .filter(doc -> doc.getCreationDate().isAfter(date))
                .count();
    }

    /**
     * Counts the number of documents for each editor in the file system.
     * @return A map where the key is the editor name and the value is the document count.
     */
    public Map<String, Integer> countDocumentsPerEditor() {
        Map<String, Integer> result = new HashMap<>();
        for (Document document : documents) {
            Editor editor = document.getEditor();
            if (editor != null) {
                result.put(editor.getName(), result.getOrDefault(editor.getName(), 0) + 1);
            }
        }
        return result;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor The specified editor.
     * @return A set of author names.
     */
    public Set<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> doc.getEditor() == editor)
                .map(Document::getAuthor)
                .collect(Collectors.toSet());
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:43:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R10_FileManager_sample3\src\FJC.java:257: 错误: 找不到符号
                .collect(Collectors.toSet());
                         ^
  符号:   变量 Collectors
  位置: 类 FileSystem
1 个错误
=== END COMPILE LOG ===*/
