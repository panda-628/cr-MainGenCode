import java.util.*;
import java.text.SimpleDateFormat;

/**
 * Represents a document with attributes like name, creation date, author, and size.
 * It also has a reference to the editor.
 */
class Document {
    private String name;
    private Date creationDate;
    private String author;
    private long size;
    private Editor editor;

    /**
     * Constructor for Document.
     * @param name The name of the document.
     * @param creationDate The creation date of the document.
     * @param author The author of the document.
     * @param size The size of the document.
     * @param editor The editor used to create the document.
     */
public Document() {
    }
    public Document(String name, Date creationDate, String author, long size, Editor editor) {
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

/**
 * Represents an editor with attributes like name.
 */
abstract class Editor {
    private String name;

    /**
     * Constructor for Editor.
     * @param name The name of the editor.
     */
public Editor() {
    }
    public Editor(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Subclass of Editor representing a TextEditor.
 */
class TextEditor extends Editor {
    public TextEditor() {
        super("TextEditor");
    }
}

/**
 * Subclass of Editor representing an ImageEditor.
 */
class ImageEditor extends Editor {
    public ImageEditor() {
        super("ImageEditor");
    }
}

/**
 * Subclass of Editor representing a VideoEditor.
 */
class VideoEditor extends Editor {
    public VideoEditor() {
        super("VideoEditor");
    }
}

/**
 * Manages the list of documents.
 */
class FileSystem {
    private List<Document> documents;

    public FileSystem() {
        this.documents = new ArrayList<>();
    }

    /**
     * Adds a document to the file system.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from the file system.
     * @param doc The document to be removed.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    /**
     * Lists all documents in the file system.
     * @return A list of documents.
     */
    public List<Document> listDocuments() {
        return documents;
    }

    /**
     * Calculates the total size of all documents.
     * @return The total size of all documents.
     */
    public long calculateTotalSize() {
        long totalSize = 0;
        for (Document doc : documents) {
            totalSize += doc.getSize();
        }
        return totalSize;
    }

    /**
     * Computes the average document size for each editor.
     * @param editorName The name of the editor.
     * @return The average document size for the specified editor.
     */
    public double averageDocumentSizeByEditor(String editorName) {
        long totalSize = 0;
        int count = 0;
        for (Document doc : documents) {
            if (doc.getEditor().getName().equals(editorName)) {
                totalSize += doc.getSize();
                count++;
            }
        }
        return count > 0 ? (double) totalSize / count : 0;
    }

    /**
     * Counts documents created after a specified date.
     * @param date The specified date.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsCreatedAfter(Date date) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getCreationDate().after(date)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts documents for each editor.
     * @param editorName The name of the editor.
     * @return The count of documents for the specified editor.
     */
    public int countDocumentsByEditor(String editorName) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getEditor().getName().equals(editorName)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editorName The name of the editor.
     * @return A list of author names.
     */
    public List<String> authorsByEditor(String editorName) {
        Set<String> authors = new HashSet<>();
        for (Document doc : documents) {
            if (doc.getEditor().getName().equals(editorName)) {
                authors.add(doc.getAuthor());
            }
        }
        return new ArrayList<>(authors);
    }
}

// Example usage
 class Main {
public Main() {
    }
    public static void main(String[] args) {
        FileSystem fs = new FileSystem();

        Date date1 = new SimpleDateFormat("yyyy-MM-dd").parse("2023-01-01");
        Date date2 = new SimpleDateFormat("yyyy-MM-dd").parse("2023-01-02");

        Document doc1 = new Document("Document1", date1, "Author1", 100, new TextEditor());
        Document doc2 = new Document("Document2", date2, "Author2", 200, new ImageEditor());

        fs.addDocument(doc1);
        fs.addDocument(doc2);

        System.out.println("Total size: " + fs.calculateTotalSize());
        System.out.println("Average size for TextEditor: " + fs.averageDocumentSizeByEditor("TextEditor"));
        System.out.println("Documents created after 2023-01-01: " + fs.countDocumentsCreatedAfter(date1));
        System.out.println("Documents for TextEditor: " + fs.countDocumentsByEditor("TextEditor"));
        System.out.println("Authors using TextEditor: " + fs.authorsByEditor("TextEditor"));
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:55:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R10_FileManager_sample9\src\FJC.java:238: 错误: 未报告的异常错误ParseException; 必须对其进行捕获或声明以便抛出
        Date date1 = new SimpleDateFormat("yyyy-MM-dd").parse("2023-01-01");
                                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R10_FileManager_sample9\src\FJC.java:239: 错误: 未报告的异常错误ParseException; 必须对其进行捕获或声明以便抛出
        Date date2 = new SimpleDateFormat("yyyy-MM-dd").parse("2023-01-02");
                                                             ^
2 个错误
=== END COMPILE LOG ===*/
