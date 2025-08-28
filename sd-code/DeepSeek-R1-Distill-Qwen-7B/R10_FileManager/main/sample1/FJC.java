import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.text.SimpleDateFormat;
import java.util.Date;

 class Document {
    private String name;
    private Date creationDate;
    private String author;
    private Integer size;
    private Editor editor;

public Document() {
    }
    public Document(String name, Date creationDate, String author, Integer size, Editor editor) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
    }

    public String getName() {
        return name;
    }

    public String getCreationDate() {
        return creationDate.toString();
    }

    public String getAuthor() {
        return author;
    }

    public Integer getSize() {
        return size;
    }

    public Editor getEditor() {
        return editor;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public void setEditor(Editor editor) {
        this.editor = editor;
    }
}

 enum Editor {
    Text,
    Image,
    Video;

    private Editor(String editor) {
        switch(editor) {
            case Text: this.name = "Text Editor"; break;
            case Image: this.name = "Image Editor"; break;
            case Video: this.name = "Video Editor"; break;
        }
    }

    public String getName() {
        return name;
    }
}

 class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private Map<Editor, List<Document>> editorDocuments = new HashMap<>();
    private Map<Editor, Integer> editorCounts = new HashMap<>();
    private Map<Editor, Set<String>> editorAuthors = new HashMap<>();

public FileSystem() {
    }
    public void addDocument(Editor editor, Document document) {
        if (editor == null) {
            throw new IllegalArgumentException("Editor cannot be null");
        }
        if (document == null) {
            throw new IllegalArgumentException("Document cannot be null");
        }

        List<Document> docs = editorDocuments.computeIfAbsent(editor, k -> new ArrayList<>());
        if (docs != null) {
            docs.add(document);
            editorCounts.put(editor, editorCounts.getOrDefault(editor, 0) + 1);
            editorAuthors.computeIfAbsent(editor, k -> new HashSet<>()).add(document.getAuthor());
        }
    }

    public void removeDocument(int index, Editor editor) {
        if (index < 0 || index >= editorDocuments.get(editor).size()) {
            throw new IndexOutOfBoundsException();
        }
        List<Document> docs = editorDocuments.get(editor);
        if (docs == null) {
            throw new IllegalArgumentException("Editor has no documents");
        }
        docs.remove(index);
        editorCounts.put(editor, editorCounts.get(editor) - 1);
        if (editorCounts.get(editor) == 0) {
            editorDocuments.remove(editor);
        }
    }

    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    public int getTotalSize() {
        int total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    public Map<Editor, Double> getAveragePerEditor() {
        Map<Editor, Double> averages = new HashMap<>();
        for (Editor editor : editorCounts.keySet()) {
            int total = 0;
            for (Document doc : editorDocuments.get(editor)) {
                total += doc.getSize();
            }
            averages.put(editor, total / editorCounts.get(editor));
        }
        return averages;
    }

    public int countDocumentsAfter(String date) {
        Date dateObj = new Date(date);
        int count = 0;
        for (Document doc : documents) {
            if (doc.getCreationDate().compareTo(dateObj) > 0) {
                count++;
            }
        }
        return count;
    }

    public Map<Editor, Integer> countPerEditor() {
        Map<Editor, Integer> counts = new HashMap<>();
        for (Editor editor : editorDocuments.keySet()) {
            counts.put(editor, editorDocuments.get(editor).size());
        }
        return counts;
    }

    public Set<String> getAuthorsForEditor(Editor editor) {
        return editorAuthors.get(editor);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:31:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample1\src\FJC.java:66: 错误: 无法将枚举 Editor中的构造器 Editor应用到给定类型;
    Text,
    ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample1\src\FJC.java:67: 错误: 无法将枚举 Editor中的构造器 Editor应用到给定类型;
    Image,
    ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample1\src\FJC.java:68: 错误: 无法将枚举 Editor中的构造器 Editor应用到给定类型;
    Video;
    ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample1\src\FJC.java:72: 错误: 初始化程序中对静态字段的引用不合法
            case Text: this.name = "Text Editor"; break;
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample1\src\FJC.java:72: 错误: name 在 Enum 中是 private 访问控制
            case Text: this.name = "Text Editor"; break;
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample1\src\FJC.java:73: 错误: 初始化程序中对静态字段的引用不合法
            case Image: this.name = "Image Editor"; break;
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample1\src\FJC.java:73: 错误: name 在 Enum 中是 private 访问控制
            case Image: this.name = "Image Editor"; break;
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample1\src\FJC.java:74: 错误: 初始化程序中对静态字段的引用不合法
            case Video: this.name = "Video Editor"; break;
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample1\src\FJC.java:74: 错误: name 在 Enum 中是 private 访问控制
            case Video: this.name = "Video Editor"; break;
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample1\src\FJC.java:79: 错误: name 在 Enum 中是 private 访问控制
        return name;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample1\src\FJC.java:101: 错误: 找不到符号
            editorAuthors.computeIfAbsent(editor, k -> new HashSet<>()).add(document.getAuthor());
                                                           ^
  符号:   类 HashSet
  位置: 类 FileSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample1\src\FJC.java:139: 错误: 不兼容的类型: int无法转换为Double
            averages.put(editor, total / editorCounts.get(editor));
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample1\src\FJC.java:148: 错误: 不兼容的类型: Date无法转换为String
            if (doc.getCreationDate().compareTo(dateObj) > 0) {
                                                ^
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample1\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
13 个错误
=== END COMPILE LOG ===*/
