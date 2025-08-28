import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

 enum Editor {
    TEXT,
    IMAGE,
    VIDEO
}

 class Document {
    private Editor editor;
    private String name;
    private Date creationDate;
    private String author;
    private double size;

public Document() {
    }
    public Editor getEditor() {
        return editor;
    }

    public void setEditor(Editor editor) {
        this.editor = editor;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getCreationDate() {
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

    public Document(String name, Date creationDate, String author, double size, Editor editor) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
    }
}

 class FileSystem {
    private List<Document> documents = new ArrayList<>();

    public FileSystem() {
        // Constructor can be used to initialize if needed
    }

    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    /**
     * Retrieves the total size of all documents.
     * @return The total size as a double. Returns 0 if no documents.
     */
    public double totalSize() {
        double total = 0;
        for (Document d : documents) {
            total += d.getSize();
        }
        return total;
    }

    /**
     * Computes the average size for each editor.
     * @param editor the specific editor for which to compute the average
     * @return A map where the key is the editor and the value is the average size
     */
    public Map(Editor, Double> averagePerEditor() {
        Map(Editor, Double> averages = new HashMap<>();
        Set<Editor> editors = new HashSet<>(Arrays.asList(getAllEditors()));
        for (Editor e : editors) {
            double total = 0;
            int count = 0;
            for (Document d : documents) {
                if (d.getEditor().equals(e)) {
                    total += d.getSize();
                    count++;
                }
            }
            if (count == 0) {
                averages.put(e, 0.0);
            } else {
                averages.put(e, total / count);
            }
        }
        return averages;
    }

    private static Set<Editor> getAllEditors() {
        Set<Editor> editors = new HashSet<>();
        for (Document d : documents) {
            editors.add(d.getEditor());
        }
        return editors;
    }

    /**
     * Counts the number of documents created after a specified date.
     * @param cutoff the cutoff date
     * @return The count of documents created after the cutoff date
     */
    public int countAfter(Date cutoff) {
        int count = 0;
        for (Document d : documents) {
            if (d.getCreationDate() > cutoff) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the number of documents for each editor.
     * @return A map where the key is the editor and the value is the count
     */
    public Map(Editor, Integer> countPerEditor() {
        Map(Editor, Integer> counts = new HashMap<>();
        Set<Editor> editors = new HashSet<>(Arrays.asList(getAllEditors()));
        for (Editor e : editors) {
            int count = 0;
            for (Document d : documents) {
                if (d.getEditor().equals(e)) {
                    count++;
                }
            }
            counts.put(e, count);
        }
        return counts;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with a specified editor.
     * @param editor the specific editor
     * @return A list of author names
     */
    public List<String> getAuthorsForEditor(Editor editor) {
        List<String> authors = new ArrayList<>();
        for (Document d : documents) {
            if (d.getEditor().equals(editor)) {
                authors.add(d.getAuthor());
            }
        }
        return authors;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:31:31
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample2\src\FJC.java:102: 错误: 方法声明无效; 需要返回类型
    public Map(Editor, Double> averagePerEditor() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample2\src\FJC.java:102: 错误: 需要<标识符>
    public Map(Editor, Double> averagePerEditor() {
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample2\src\FJC.java:102: 错误: 需要<标识符>
    public Map(Editor, Double> averagePerEditor() {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample2\src\FJC.java:103: 错误: 需要')'或','
        Map(Editor, Double> averages = new HashMap<>();
                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample2\src\FJC.java:150: 错误: 方法声明无效; 需要返回类型
    public Map(Editor, Integer> countPerEditor() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample2\src\FJC.java:150: 错误: 需要<标识符>
    public Map(Editor, Integer> countPerEditor() {
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample2\src\FJC.java:150: 错误: 需要<标识符>
    public Map(Editor, Integer> countPerEditor() {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample2\src\FJC.java:151: 错误: 需要')'或','
        Map(Editor, Integer> counts = new HashMap<>();
                                                     ^
8 个错误
=== END COMPILE LOG ===*/
