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

    /**
     * Calculate the total size of all documents in the file system.
     * @return The sum of all document sizes.
     */
public Document() {
    }
    public static int calculateTotalSize(List<Document> documents) {
        int totalSize = 0;
        for (Document doc : documents) {
            totalSize += doc.getSize();
        }
        return totalSize;
    }

    /**
     * Count the number of documents in the file system that were created after a specified date.
     * @param date The specified date.
     * @return The number of documents created after the specified date.
     */
    public static int countDocumentsAfterDate(List<Document> documents, Date date) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getCreationDate().after(date)) {
                count++;
            }
        }
        return count;
    }
}

/**
 * Represents an editor for creating and managing documents.
 */
 class Editor {
    private String name;

    // Getter and setter methods

    /**
     * Retrieve the names of all authors whose documents are edited with a specified editor in the file system.
     * @param editorName The specified editor name.
     * @param documents The list of documents in the file system.
     * @return The list of names of authors whose documents are edited with the specified editor.
     */
public Editor() {
    }
    public static List<String> getAuthorsForEditor(String editorName, List<Document> documents) {
        List<String> authors = new ArrayList<>();
        for (Document doc : documents) {
            if (doc.getEditor().equals(editorName)) {
                authors.add(doc.getAuthor());
            }
        }
        return authors;
    }
}

/**
 * Represents a text editor for creating and managing text documents.
 */
 class TextEditor extends Editor {
    // Additional methods and fields specific to TextEditor
public TextEditor() {
    }
}

/**
 * Represents an image editor for creating and managing image documents.
 */
 class ImageEditor extends Editor {
    // Additional methods and fields specific to ImageEditor
public ImageEditor() {
    }
}

/**
 * Represents a video editor for creating and managing video documents.
 */
 class VideoEditor extends Editor {
    // Additional methods and fields specific to VideoEditor
public VideoEditor() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample6\src\FJC.java:25: 错误: 找不到符号
            totalSize += doc.getSize();
                            ^
  符号:   方法 getSize()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample6\src\FJC.java:38: 错误: 找不到符号
            if (doc.getCreationDate().after(date)) {
                   ^
  符号:   方法 getCreationDate()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample6\src\FJC.java:63: 错误: 找不到符号
            if (doc.getEditor().equals(editorName)) {
                   ^
  符号:   方法 getEditor()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample6\src\FJC.java:64: 错误: 找不到符号
                authors.add(doc.getAuthor());
                               ^
  符号:   方法 getAuthor()
  位置: 类型为Document的变量 doc
4 个错误
=== END COMPILE LOG ===*/
