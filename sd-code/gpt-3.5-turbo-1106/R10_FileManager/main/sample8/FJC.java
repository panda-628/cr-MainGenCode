import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class Document {
    private String name;
    private Date creationDate;
    private String author;
    private int size;

    // Getter and setter methods for all private properties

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
     * @param date The specified date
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

 class TextEditor {
    private String name;

    // Getter and setter methods for all private properties
public TextEditor() {
    }
}

 class ImageEditor {
    private String name;

    // Getter and setter methods for all private properties
public ImageEditor() {
    }
}

 class VideoEditor {
    private String name;

    // Getter and setter methods for all private properties

    /**
     * Count the number of documents for this video editor in the file system.
     * @param documents The list of documents in the file system
     * @return The number of documents for this video editor.
     */
public VideoEditor() {
    }
    public int countDocumentsForEditor(List<Document> documents) {
        int count = 0;
        for (Document doc : documents) {
            // Assuming each document has an assigned editor
            if (doc.getEditor() instanceof VideoEditor && doc.getEditor().getName().equals(this.getName())) {
                count++;
            }
        }
        return count;
    }

    /**
     * Retrieve the names of all authors whose documents are edited with this video editor in the file system.
     * @param documents The list of documents in the file system
     * @return The list of names of authors whose documents are edited with this video editor.
     */
    public List<String> getAuthorsForEditor(List<Document> documents) {
        List<String> authors = new ArrayList<>();
        for (Document doc : documents) {
            // Assuming each document has an assigned editor
            if (doc.getEditor() instanceof VideoEditor && doc.getEditor().getName().equals(this.getName())) {
                authors.add(doc.getAuthor());
            }
        }
        return authors;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample8\src\FJC.java:20: 错误: 找不到符号
            totalSize += doc.getSize();
                            ^
  符号:   方法 getSize()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample8\src\FJC.java:33: 错误: 找不到符号
            if (doc.getCreationDate().after(date)) {
                   ^
  符号:   方法 getCreationDate()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample8\src\FJC.java:67: 错误: 找不到符号
            if (doc.getEditor() instanceof VideoEditor && doc.getEditor().getName().equals(this.getName())) {
                   ^
  符号:   方法 getEditor()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample8\src\FJC.java:67: 错误: 找不到符号
            if (doc.getEditor() instanceof VideoEditor && doc.getEditor().getName().equals(this.getName())) {
                                                             ^
  符号:   方法 getEditor()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample8\src\FJC.java:67: 错误: 找不到符号
            if (doc.getEditor() instanceof VideoEditor && doc.getEditor().getName().equals(this.getName())) {
                                                                                               ^
  符号: 方法 getName()
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample8\src\FJC.java:83: 错误: 找不到符号
            if (doc.getEditor() instanceof VideoEditor && doc.getEditor().getName().equals(this.getName())) {
                   ^
  符号:   方法 getEditor()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample8\src\FJC.java:83: 错误: 找不到符号
            if (doc.getEditor() instanceof VideoEditor && doc.getEditor().getName().equals(this.getName())) {
                                                             ^
  符号:   方法 getEditor()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample8\src\FJC.java:83: 错误: 找不到符号
            if (doc.getEditor() instanceof VideoEditor && doc.getEditor().getName().equals(this.getName())) {
                                                                                               ^
  符号: 方法 getName()
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample8\src\FJC.java:84: 错误: 找不到符号
                authors.add(doc.getAuthor());
                               ^
  符号:   方法 getAuthor()
  位置: 类型为Document的变量 doc
9 个错误
=== END COMPILE LOG ===*/
