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

    // Getter and Setter methods

    /**
     * Calculate the total size of all documents in the file system.
     * @return The sum of all document sizes. Return 0 if there is no document.
     */
public Document() {
    }
    public static int getTotalSize(List<Document> documents) {
        int totalSize = 0;
        for (Document doc : documents) {
            totalSize += doc.getSize();
        }
        return totalSize;
    }

    /**
     * Compute the average document size for each editor in the file system.
     * @param editorDocumentsMap A map containing editor as key and list of documents as value
     * @return A map containing editor as key and average size as value
     */
    public static Map<String, Double> getAverageDocumentSizeForEditors(Map<String, List<Document>> editorDocumentsMap) {
        Map<String, Double> averageSizeMap = new HashMap<>();
        for (Map.Entry<String, List<Document>> entry : editorDocumentsMap.entrySet()) {
            int totalSize = 0;
            List<Document> documents = entry.getValue();
            for (Document doc : documents) {
                totalSize += doc.getSize();
            }
            double average = (double) totalSize / documents.size();
            averageSizeMap.put(entry.getKey(), average);
        }
        return averageSizeMap;
    }
}

/**
 * Represents an editor for creating and managing documents.
 */
 class Editor {
    private String name;

    // Getter and Setter methods

    /**
     * Retrieve the names of all authors whose documents are edited with a specified editor in the file system.
     * @param documents List of all documents in the file system
     * @param editorName Name of the editor
     * @return List of author names
     */
public Editor() {
    }
    public static List<String> getAuthorsForEditor(List<Document> documents, String editorName) {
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
 * Represents a Text Editor for creating and managing text documents.
 */
 class TextEditor extends Editor {
    // Additional methods or fields specific to TextEditor can be added here if required
public TextEditor() {
    }
}

/**
 * Represents an Image Editor for creating and managing image documents.
 */
 class ImageEditor extends Editor {
    // Additional methods or fields specific to ImageEditor can be added here if required
public ImageEditor() {
    }
}

/**
 * Represents a Video Editor for creating and managing video documents.
 */
 class VideoEditor extends Editor {
    // Additional methods or fields specific to VideoEditor can be added here if required
public VideoEditor() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:14
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample3\src\FJC.java:25: 错误: 找不到符号
            totalSize += doc.getSize();
                            ^
  符号:   方法 getSize()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample3\src\FJC.java:41: 错误: 找不到符号
                totalSize += doc.getSize();
                                ^
  符号:   方法 getSize()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample3\src\FJC.java:67: 错误: 找不到符号
            if (doc.getEditor().equals(editorName)) {
                   ^
  符号:   方法 getEditor()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample3\src\FJC.java:68: 错误: 找不到符号
                authors.add(doc.getAuthor());
                               ^
  符号:   方法 getAuthor()
  位置: 类型为Document的变量 doc
4 个错误
=== END COMPILE LOG ===*/
