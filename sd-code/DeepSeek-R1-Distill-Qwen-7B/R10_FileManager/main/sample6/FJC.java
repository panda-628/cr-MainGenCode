package com.example.filesystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.time.Date;

class Editor {
    private String name;

public Editor() {
    }
    public Editor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCreationDate() {
        return creationDate.toString();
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

class FileSystem {
    private List<Document> documents = new ArrayList<>();

public FileSystem() {
    }
    public void addDocument(Document document) {
        if (document == null) {
            throw new NullPointerException("Document cannot be null");
        }
        documents.add(document);
    }

    public void removeDocument(Document document) {
        if (document == null) {
            throw new NullPointerException("Document cannot be null");
        }
        documents.remove(document);
    }

    public int getTotalSize() {
        int total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    public double getAveragePerEditor() {
        Map<Editor, Integer> editorCounts = new HashMap<>();
        Map<Editor, Double> editorTotals = new HashMap<>();
        
        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor != null) {
                editorCounts.put(editor, editorCounts.getOrDefault(editor, 0) + 1);
                editorTotals.put(editor, editorTotals.getOrDefault(editor, 0.0) + doc.getSize());
            }
        }

        Map<Editor, Double> averages = new HashMap<>();
        for (Editor editor : editorCounts.keySet()) {
            averages.put(editor, editorTotals.get(editor) / editorCounts.get(editor));
        }

        return averages.values().stream().findFirst().orElse(0.0);
    }

    public int countDocumentsAfterDate(Date cutoffDate) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getCreationDate() != null && doc.getCreationDate() > cutoffDate) {
                count++;
            }
        }
        return count;
    }

    public Map<Editor, Integer> countPerEditor() {
        Map<Editor, Integer> editorCounts = new HashMap<>();
        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor != null) {
                editorCounts.put(editor, editorCounts.getOrDefault(editor, 0) + 1);
            }
        }
        return editorCounts;
    }

    public List<String> getAuthorsForEditor(Editor editor) {
        List<String> authors = new ArrayList<>();
        for (Document doc : documents) {
            Editor currentEditor = doc.getEditor();
            if (currentEditor == editor) {
                if (doc.getAuthor() != null) {
                    authors.add(doc.getAuthor());
                }
            }
        }
        return authors;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:31:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample6\src\FJC.java:6: 错误: 找不到符号
import java.time.Date;
                ^
  符号:   类 Date
  位置: 程序包 java.time
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample6\src\FJC.java:26: 错误: 找不到符号
    private Date creationDate;
            ^
  符号:   类 Date
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample6\src\FJC.java:31: 错误: 找不到符号
    public Document(String name, Date creationDate, String author, double size, Editor editor) {
                                 ^
  符号:   类 Date
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample6\src\FJC.java:51: 错误: 找不到符号
    public void setCreationDate(Date creationDate) {
                                ^
  符号:   类 Date
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample6\src\FJC.java:125: 错误: 找不到符号
    public int countDocumentsAfterDate(Date cutoffDate) {
                                       ^
  符号:   类 Date
  位置: 类 FileSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample6\src\FJC.java:106: 错误: 找不到符号
        Map<Editor, Integer> editorCounts = new HashMap<>();
                                                ^
  符号:   类 HashMap
  位置: 类 FileSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample6\src\FJC.java:107: 错误: 找不到符号
        Map<Editor, Double> editorTotals = new HashMap<>();
                                               ^
  符号:   类 HashMap
  位置: 类 FileSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample6\src\FJC.java:117: 错误: 找不到符号
        Map<Editor, Double> averages = new HashMap<>();
                                           ^
  符号:   类 HashMap
  位置: 类 FileSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample6\src\FJC.java:136: 错误: 找不到符号
        Map<Editor, Integer> editorCounts = new HashMap<>();
                                                ^
  符号:   类 HashMap
  位置: 类 FileSystem
9 个错误
=== END COMPILE LOG ===*/
