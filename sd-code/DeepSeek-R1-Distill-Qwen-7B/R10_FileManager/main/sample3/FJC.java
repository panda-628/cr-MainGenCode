import java.util.*;

 enum Editor {
    Text("Text Editor"),
    Image("Image Editor"),
    Video("Video Editor");

    Editor(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }
}

 class Document {
    private String name;
    private Date creationDate;
    private String author;
    private int size;
    private Editor editor;

public Document() {
    }
    public Document(String name, Date creationDate, String author, int size, Editor editor) {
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

    public int getSize() {
        return size;
    }

    public Editor getEditor() {
        return editor;
    }

    public void setEditor(Editor editor) {
        this.editor = editor;
    }
}

 class FileSystem {
    private final Set<Document> documents = new HashSet<>();
    private final Map<Editor, Set<Document>> editors = new HashMap<>();

public FileSystem() {
    }
    public void addDocument(Document document, Editor editor) {
        documents.add(document);
        editors.computeIfAbsent(editor, e -> new HashSet<>()).add(document);
    }

    public List<Document> identifyAvailableCars() {
        return new ArrayList<>(documents);
    }

    public double getTotalSize() {
        int total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    public double[] computeAveragePerEditor() {
        double[] averages = new double[3];
        Editor[] editors = {Editor.Text, Editor.Image, Editor.Video};

        for (Editor editor : editors) {
            List<Document> docs = getEditorList(editor);
            int totalSize = 0;
            int count = 0;
            for (Document doc : docs) {
                totalSize += doc.getSize();
                count++;
            }
            if (count != 0) {
                averages[editors.indexOf(editor)] = (double) totalSize / count;
            } else {
                averages[editors.indexOf(editor)] = 0;
            }
        }
        return averages;
    }

    public int countDocumentsAfterDate(Date afterDate) {
        int count = 0;
        for (Document doc : documents) {
            if (comparedDates(doc.getCreationDate(), afterDate)) {
                count++;
            }
        }
        return count;
    }

    public List<Editor> getEditors() {
        List<Editor> editorsList = new ArrayList<>();
        for (Editor editor : editors) {
            if (!editors.containsKey(editor)) {
                editorsList.add(editor);
            }
        }
        return editorsList;
    }

    public List<Document> getEditorList(Editor editor) {
        return editors.get(editor);
    }

    public Set<String> getAuthorList(Editor editor) {
        Set<String> authors = new HashSet<>();
        List<Document> docs = getEditorList(editor);
        for (Document doc : docs) {
            authors.add(doc.getAuthor());
        }
        return new ArrayList<>(authors);
    }

    private boolean comparedDates(Date date, Date afterDate) {
        return date.compareTo(afterDate) > 0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:31:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample3\src\FJC.java:9: 错误: name 在 Enum 中是 private 访问控制
        this.name = name;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample3\src\FJC.java:13: 错误: name 在 Enum 中是 private 访问控制
        return name;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample3\src\FJC.java:91: 错误: 找不到符号
                averages[editors.indexOf(editor)] = (double) totalSize / count;
                                ^
  符号:   方法 indexOf(Editor)
  位置: 类型为Editor[]的变量 editors
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample3\src\FJC.java:93: 错误: 找不到符号
                averages[editors.indexOf(editor)] = 0;
                                ^
  符号:   方法 indexOf(Editor)
  位置: 类型为Editor[]的变量 editors
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample3\src\FJC.java:102: 错误: 不兼容的类型: String无法转换为Date
            if (comparedDates(doc.getCreationDate(), afterDate)) {
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample3\src\FJC.java:111: 错误: for-each 不适用于表达式类型
        for (Editor editor : editors) {
                             ^
  要求: 数组或 java.lang.Iterable
  找到:    Map<Editor,Set<Document>>
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample3\src\FJC.java:120: 错误: 不兼容的类型: Set<Document>无法转换为List<Document>
        return editors.get(editor);
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample3\src\FJC.java:129: 错误: 不兼容的类型: 无法推断ArrayList<>的类型参数
        return new ArrayList<>(authors);
                            ^
    原因: 不存在类型变量E的实例, 以使ArrayList<E>与Set<String>一致
  其中, E是类型变量:
    E扩展已在类 ArrayList中声明的Object
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
8 个错误
=== END COMPILE LOG ===*/
