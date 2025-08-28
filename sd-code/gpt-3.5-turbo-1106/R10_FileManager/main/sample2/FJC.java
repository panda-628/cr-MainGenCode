import java.util.Date;
import java.util.HashMap;
import java.util.Map;

// Class representing a Document
 class Document {
    private String name;
    private Date creationDate;
    private String author;
    private int size;

    // Getter and setter methods for private properties

    /**
     * Calculate the total size of all documents in the file system.
     * @return The sum of all document sizes.
     */
public Document() {
    }
    public int getSize() {
        return size;
    }
}

// Class representing an Editor
 class Editor {
    private String name;

    // Getter and setter methods for private properties
public Editor() {
    }
}

// Class representing the File System
 class FileSystem {
    private Map<String, Document> documents = new HashMap<>();
    private Map<String, Editor> editors = new HashMap<>();

    // Method to add a document to the file system
public FileSystem() {
    }
    public void addDocument(String name, Date creationDate, String author, int size, String editorName) {
        Document document = new Document();
        document.setName(name);
        document.setCreationDate(creationDate);
        document.setAuthor(author);
        document.setSize(size);
        documents.put(name, document);

        Editor editor = editors.get(editorName);
        if (editor != null) {
            editor.addDocument(document);
        }
    }

    // Method to remove a document from the file system
    public void removeDocument(String name) {
        Document document = documents.get(name);
        if (document != null) {
            Editor editor = editors.get(document.getEditor().getName());
            if (editor != null) {
                editor.removeDocument(document);
            }
            documents.remove(name);
        }
    }

    // Method to list all documents in the file system
    public Map<String, Document> listDocuments() {
        return documents;
    }

    // Method to add an editor to the file system
    public void addEditor(String name) {
        Editor editor = new Editor();
        editor.setName(name);
        editors.put(name, editor);
    }

    // Method to remove an editor from the file system
    public void removeEditor(String name) {
        editors.remove(name);
    }

    // Method to calculate the total size of all documents in the file system
    public int calculateTotalSize() {
        int totalSize = 0;
        for (Document document : documents.values()) {
            totalSize += document.getSize();
        }
        return totalSize;
    }

    // Method to compute the average document size for each editor
    public Map<String, Double> computeAverageSizePerEditor() {
        Map<String, Integer> editorDocumentCount = new HashMap<>();
        Map<String, Integer> editorTotalSize = new HashMap<>();
        for (Document document : documents.values()) {
            String editorName = document.getEditor().getName();
            editorDocumentCount.put(editorName, editorDocumentCount.getOrDefault(editorName, 0) + 1);
            editorTotalSize.put(editorName, editorTotalSize.getOrDefault(editorName, 0) + document.getSize());
        }
        Map<String, Double> averageSizePerEditor = new HashMap<>();
        for (String editorName : editorDocumentCount.keySet()) {
            int count = editorDocumentCount.get(editorName);
            int totalSize = editorTotalSize.get(editorName);
            averageSizePerEditor.put(editorName, (double) totalSize / count);
        }
        return averageSizePerEditor;
    }

    // Method to count the number of documents created after a specified date
    public int countDocumentsCreatedAfterDate(Date specifiedDate) {
        int count = 0;
        for (Document document : documents.values()) {
            if (document.getCreationDate().after(specifiedDate)) {
                count++;
            }
        }
        return count;
    }

    // Method to count the number of documents for each editor
    public Map<String, Integer> countDocumentsPerEditor() {
        Map<String, Integer> documentCountPerEditor = new HashMap<>();
        for (Document document : documents.values()) {
            String editorName = document.getEditor().getName();
            documentCountPerEditor.put(editorName, documentCountPerEditor.getOrDefault(editorName, 0) + 1);
        }
        return documentCountPerEditor;
    }

    // Method to retrieve the names of all authors whose documents are edited with a specified editor
    public Map<String, String> getAuthorsForEditor(String editorName) {
        Map<String, String> authorsForEditor = new HashMap<>();
        for (Document document : documents.values()) {
            if (document.getEditor().getName().equals(editorName)) {
                authorsForEditor.put(document.getAuthor(), document.getAuthor());
            }
        }
        return authorsForEditor;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample2\src\FJC.java:38: 错误: 找不到符号
        document.setName(name);
                ^
  符号:   方法 setName(String)
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample2\src\FJC.java:39: 错误: 找不到符号
        document.setCreationDate(creationDate);
                ^
  符号:   方法 setCreationDate(Date)
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample2\src\FJC.java:40: 错误: 找不到符号
        document.setAuthor(author);
                ^
  符号:   方法 setAuthor(String)
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample2\src\FJC.java:41: 错误: 找不到符号
        document.setSize(size);
                ^
  符号:   方法 setSize(int)
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample2\src\FJC.java:46: 错误: 找不到符号
            editor.addDocument(document);
                  ^
  符号:   方法 addDocument(Document)
  位置: 类型为Editor的变量 editor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample2\src\FJC.java:54: 错误: 找不到符号
            Editor editor = editors.get(document.getEditor().getName());
                                                ^
  符号:   方法 getEditor()
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample2\src\FJC.java:56: 错误: 找不到符号
                editor.removeDocument(document);
                      ^
  符号:   方法 removeDocument(Document)
  位置: 类型为Editor的变量 editor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample2\src\FJC.java:70: 错误: 找不到符号
        editor.setName(name);
              ^
  符号:   方法 setName(String)
  位置: 类型为Editor的变量 editor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample2\src\FJC.java:93: 错误: 找不到符号
            String editorName = document.getEditor().getName();
                                        ^
  符号:   方法 getEditor()
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample2\src\FJC.java:110: 错误: 找不到符号
            if (document.getCreationDate().after(specifiedDate)) {
                        ^
  符号:   方法 getCreationDate()
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample2\src\FJC.java:121: 错误: 找不到符号
            String editorName = document.getEditor().getName();
                                        ^
  符号:   方法 getEditor()
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample2\src\FJC.java:131: 错误: 找不到符号
            if (document.getEditor().getName().equals(editorName)) {
                        ^
  符号:   方法 getEditor()
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample2\src\FJC.java:132: 错误: 找不到符号
                authorsForEditor.put(document.getAuthor(), document.getAuthor());
                                             ^
  符号:   方法 getAuthor()
  位置: 类型为Document的变量 document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R10_FileManager_sample2\src\FJC.java:132: 错误: 找不到符号
                authorsForEditor.put(document.getAuthor(), document.getAuthor());
                                                                   ^
  符号:   方法 getAuthor()
  位置: 类型为Document的变量 document
14 个错误
=== END COMPILE LOG ===*/
