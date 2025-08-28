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

    // Getters and Setters

    /**
     * Calculate the total size of all documents in the file system.
     * @return The sum of all document sizes. Return 0 if there is no document.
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
     * Compute the average document size for each editor in the file system.
     * @param editorName The name of the editor (TextEditor, ImageEditor, VideoEditor)
     * @param documents The list of documents in the file system
     * @return The average document size for the specified editor
     */
    public static double computeAverageDocumentSizeForEditor(String editorName, List<Document> documents) {
        int totalSize = 0;
        int count = 0;
        for (Document doc : documents) {
            if (doc.getEditorName().equals(editorName)) {
                totalSize += doc.getSize();
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return (double) totalSize / count;
    }
}

 class TextEditor {
    private String name;

    // Getters and Setters

    /**
     * Count the number of documents for this text editor in the file system.
     * @param documents The list of documents in the file system
     * @return The number of documents for this text editor
     */
public TextEditor() {
    }
    public static int countDocuments(List<Document> documents) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getEditorName().equals(this.name)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Retrieve the names of all authors whose documents are edited with this text editor in the file system.
     * @param documents The list of documents in the file system
     * @return The list of author names
     */
    public static List<String> retrieveAuthorNames(List<Document> documents) {
        List<String> authors = new ArrayList<>();
        for (Document doc : documents) {
            if (doc.getEditorName().equals(this.name)) {
                authors.add(doc.getAuthor());
            }
        }
        return authors;
    }
}

 class ImageEditor {
    private String name;

    // Getters and Setters

    /**
     * Count the number of documents for this image editor in the file system.
     * @param documents The list of documents in the file system
     * @return The number of documents for this image editor
     */
public ImageEditor() {
    }
    public static int countDocuments(List<Document> documents) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getEditorName().equals(this.name)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Retrieve the names of all authors whose documents are edited with this image editor in the file system.
     * @param documents The list of documents in the file system
     * @return The list of author names
     */
    public static List<String> retrieveAuthorNames(List<Document> documents) {
        List<String> authors = new ArrayList<>();
        for (Document doc : documents) {
            if (doc.getEditorName().equals(this.name)) {
                authors.add(doc.getAuthor());
            }
        }
        return authors;
    }
}

 class VideoEditor {
    private String name;

    // Getters and Setters

    /**
     * Count the number of documents for this video editor in the file system.
     * @param documents The list of documents in the file system
     * @return The number of documents for this video editor
     */
public VideoEditor() {
    }
    public static int countDocuments(List<Document> documents) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getEditorName().equals(this.name)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Retrieve the names of all authors whose documents are edited with this video editor in the file system.
     * @param documents The list of documents in the file system
     * @return The list of author names
     */
    public static List<String> retrieveAuthorNames(List<Document> documents) {
        List<String> authors = new ArrayList<>();
        for (Document doc : documents) {
            if (doc.getEditorName().equals(this.name)) {
                authors.add(doc.getAuthor());
            }
        }
        return authors;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:22: 错误: 找不到符号
            totalSize += doc.getSize();
                            ^
  符号:   方法 getSize()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:37: 错误: 找不到符号
            if (doc.getEditorName().equals(editorName)) {
                   ^
  符号:   方法 getEditorName()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:38: 错误: 找不到符号
                totalSize += doc.getSize();
                                ^
  符号:   方法 getSize()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:62: 错误: 无法从静态上下文中引用非静态 变量 this
            if (doc.getEditorName().equals(this.name)) {
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:62: 错误: 找不到符号
            if (doc.getEditorName().equals(this.name)) {
                   ^
  符号:   方法 getEditorName()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:77: 错误: 无法从静态上下文中引用非静态 变量 this
            if (doc.getEditorName().equals(this.name)) {
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:77: 错误: 找不到符号
            if (doc.getEditorName().equals(this.name)) {
                   ^
  符号:   方法 getEditorName()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:78: 错误: 找不到符号
                authors.add(doc.getAuthor());
                               ^
  符号:   方法 getAuthor()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:98: 错误: 无法从静态上下文中引用非静态 变量 this
            if (doc.getEditorName().equals(this.name)) {
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:98: 错误: 找不到符号
            if (doc.getEditorName().equals(this.name)) {
                   ^
  符号:   方法 getEditorName()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:113: 错误: 无法从静态上下文中引用非静态 变量 this
            if (doc.getEditorName().equals(this.name)) {
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:113: 错误: 找不到符号
            if (doc.getEditorName().equals(this.name)) {
                   ^
  符号:   方法 getEditorName()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:114: 错误: 找不到符号
                authors.add(doc.getAuthor());
                               ^
  符号:   方法 getAuthor()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:134: 错误: 无法从静态上下文中引用非静态 变量 this
            if (doc.getEditorName().equals(this.name)) {
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:134: 错误: 找不到符号
            if (doc.getEditorName().equals(this.name)) {
                   ^
  符号:   方法 getEditorName()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:149: 错误: 无法从静态上下文中引用非静态 变量 this
            if (doc.getEditorName().equals(this.name)) {
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:149: 错误: 找不到符号
            if (doc.getEditorName().equals(this.name)) {
                   ^
  符号:   方法 getEditorName()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample5\src\FJC.java:150: 错误: 找不到符号
                authors.add(doc.getAuthor());
                               ^
  符号:   方法 getAuthor()
  位置: 类型为Document的变量 doc
18 个错误
=== END COMPILE LOG ===*/
