import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

 class Document {
    private String name;
    private Date creationDate;
    private String author;
    private double size;
    private Editor editor;

public Document() {
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getCreationDate() {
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

 class Editor {
    private String name;
    private List<Document> documents;

public Editor() {
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public List<Document> getDocuments() {
        return documents;
    }
    public void setDocuments(List<Document> documents) {
        if (documents == null) {
            this.documents = new ArrayList<>();
        } else {
            this.documents = documents;
        }
    }
}

 class FileSystem {
    private List<Editor> editors = new ArrayList<>();

public FileSystem() {
    }
    public void addDocument(Editor editor, Document document) {
        editor.setDocuments(editor.getDocuments().add(document));
    }

    public void removeDocument(Editor editor, Document document) {
        editor.setDocuments(editor.getDocuments().remove(document));
    }

    public double totalSize() {
        double sum = 0;
        for (Editor editor : editors) {
            for (Document doc : editor.getDocuments()) {
                sum += doc.getSize();
            }
        }
        return sum;
    }

    public Map<String, Double> averagePerEditor() {
        Map<String, Double> averages = new HashMap<>();
        for (Editor editor : editors) {
            List<Document> docs = editor.getDocuments();
            double sum = 0;
            for (Document doc : docs) {
                sum += doc.getSize();
            }
            int count = docs.size();
            if (count == 0) {
                averages.put(editor.getName(), 0.0);
            } else {
                averages.put(editor.getName(), sum / count);
            }
        }
        return averages;
    }

    public int countAfterDate(String date) {
        try {
            Date cutoff = Date.parse(date);
            int count = 0;
            for (Editor editor : editors) {
                for (Document doc : editor.getDocuments()) {
                    if (doc.getCreationDate() > cutoff) {
                        count++;
                    }
                }
            }
            return count;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public Map<String, Integer> countPerEditor() {
        Map<String, Integer> counts = new HashMap<>();
        for (Editor editor : editors) {
            counts.put(editor.getName(), editor.getDocuments().size());
        }
        return counts;
    }

    public List<String> getAuthors(Editor editor) {
        List<String> authors = new ArrayList<>();
        for (Document doc : editor.getDocuments()) {
            authors.add(doc.getAuthor());
        }
        return authors;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:31:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample9\src\FJC.java:27: 错误: 不兼容的类型: Date无法转换为String
        return creationDate;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample9\src\FJC.java:82: 错误: 不兼容的类型: boolean无法转换为List<Document>
        editor.setDocuments(editor.getDocuments().add(document));
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample9\src\FJC.java:86: 错误: 不兼容的类型: boolean无法转换为List<Document>
        editor.setDocuments(editor.getDocuments().remove(document));
                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample9\src\FJC.java:119: 错误: 不兼容的类型: long无法转换为Date
            Date cutoff = Date.parse(date);
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample9\src\FJC.java:123: 错误: 二元运算符 '>' 的操作数类型错误
                    if (doc.getCreationDate() > cutoff) {
                                              ^
  第一个类型:  String
  第二个类型: Date
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample9\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
5 个错误
=== END COMPILE LOG ===*/
