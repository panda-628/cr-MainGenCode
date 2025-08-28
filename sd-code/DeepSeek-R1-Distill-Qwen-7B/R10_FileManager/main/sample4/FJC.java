import java.util.*;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

 class Document {
    private String name;
    private LocalDate creationDate;
    private String author;
    private int size;
    private Editor editor;

public Document() {
    }
    public Document(String name, LocalDate creationDate, String author, int size, Editor editor) {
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

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public Editor getEditor() {
        return editor;
    }

    public void setEditor(Editor editor) {
        this.editor = editor;
    }
}

enum Editor {
    TEXT("Text Editor"),
    IMAGE("Image Editor"),
    VIDEO("Video Editor");

    public static Editor name() {
        return (Editor) this;
    }
}

 class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private Map<Editor, List<Document>> editorDocuments = new HashMap<>();

    public FileSystem() {
        this.editorDocuments.put(Editor.TEXT.value, new ArrayList<>());
        this.editorDocuments.put(Editor.IMAGE.value, new ArrayList<>());
        this.editorDocuments.put(Editor.VIDEO.value, new ArrayList<>());
    }

    public void addDocument(Document document) {
        documents.add(document);
        editorDocuments.get(document.getEditor().name()).add(document);
    }

    public List<Document> getDocuments() {
        return new ArrayList<>(documents);
    }

    public List<Document> getDocumentsByEditor(Editor editor) {
        return editorDocuments.get(editor.name());
    }

    public int getTotalSize() {
        int total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    public double computeEditorAverages() {
        Map<Editor, Double> averages = new HashMap<>();
        for (Editor editor : editorDocuments.keySet()) {
            List<Document> docs = editorDocuments.get(editor);
            int sum = 0;
            for (Document doc : docs) {
                sum += doc.getSize();
            }
            averages.put(editor, sum == 0 ? 0 : (double) sum / docs.size());
        }
        return averages;
    }

    public int countDocumentsAfterDate(LocalDate date) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getCreationDate() >= date) {
                count++;
            }
        }
        return count;
    }

    public Map<Editor, Integer> countEditorsPerEditor() {
        Map<Editor, Integer> counts = new HashMap<>();
        for (Editor editor : editorDocuments.keySet()) {
            counts.put(editor, editorDocuments.get(editor).size());
        }
        return counts;
    }

    public List<String> retrieveAuthorsByEditor(Editor editor) {
        List<String> authors = new ArrayList<>();
        List<Document> docs = getDocumentsByEditor(editor);
        for (Document doc : docs) {
            authors.add(doc.getAuthor());
        }
        return authors;
    }

    public static boolean isAssignedToEditor(Document doc, Editor editor) {
        return doc.getEditor().name().equals(editor.name());
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:31:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample4\src\FJC.java:65: 错误: 无法将枚举 Editor中的构造器 Editor应用到给定类型;
    TEXT("Text Editor"),
        ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample4\src\FJC.java:66: 错误: 无法将枚举 Editor中的构造器 Editor应用到给定类型;
    IMAGE("Image Editor"),
         ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample4\src\FJC.java:67: 错误: 无法将枚举 Editor中的构造器 Editor应用到给定类型;
    VIDEO("Video Editor");
         ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample4\src\FJC.java:69: 错误: Editor中的name()无法覆盖Enum中的name()
    public static Editor name() {
                         ^
  覆盖的方法为 static
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample4\src\FJC.java:70: 错误: 无法从静态上下文中引用非静态 变量 this
        return (Editor) this;
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample4\src\FJC.java:79: 错误: 找不到符号
        this.editorDocuments.put(Editor.TEXT.value, new ArrayList<>());
                                            ^
  符号:   变量 value
  位置: 类型为Editor的变量 TEXT
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample4\src\FJC.java:80: 错误: 找不到符号
        this.editorDocuments.put(Editor.IMAGE.value, new ArrayList<>());
                                             ^
  符号:   变量 value
  位置: 类型为Editor的变量 IMAGE
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample4\src\FJC.java:81: 错误: 找不到符号
        this.editorDocuments.put(Editor.VIDEO.value, new ArrayList<>());
                                             ^
  符号:   变量 value
  位置: 类型为Editor的变量 VIDEO
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample4\src\FJC.java:115: 错误: 不兼容的类型: Map<Editor,Double>无法转换为double
        return averages;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample4\src\FJC.java:121: 错误: 二元运算符 '>=' 的操作数类型错误
            if (doc.getCreationDate() >= date) {
                                      ^
  第一个类型:  LocalDate
  第二个类型: LocalDate
10 个错误
=== END COMPILE LOG ===*/
