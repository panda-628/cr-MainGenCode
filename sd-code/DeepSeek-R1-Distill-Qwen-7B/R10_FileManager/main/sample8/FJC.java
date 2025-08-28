import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

 class Document {
    private String name;
    private Date creationDate;
    private String author;
    private int size;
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
        this.documents = documents;
    }
}

 class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private List<Editor> editors = new ArrayList<>();

public FileSystem() {
    }
    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    public List<Editor> getEditors() {
        return editors;
    }

    public void setEditors(List<Editor> editors) {
        this.editors = editors;
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return The total size of all documents.
     */
    public int getTotalSize() {
        int total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    /**
     * Compute the average document size for each editor.
     * @return A map where keys are editor names and values are the average sizes.
     */
    public Map<String, Double> averagePerEditor() {
        Map<String, Double> averages = new HashMap<>();
        for (Editor editor : editors) {
            double sum = 0;
            int count = 0;
            for (Document doc : editor.getDocuments()) {
                sum += doc.getSize();
                count++;
            }
            if (count == 0) {
                averages.put(editor.getName(), 0.0);
            } else {
                averages.put(editor.getName(), sum / count);
            }
        }
        return averages;
    }

    /**
     * Count the number of documents created after a specified date.
     * @param date The date to compare against.
     * @return The count of documents created after the specified date.
     */
    public int countAfterDate(Date date) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getCreationDate() > date) {
                count++;
            }
        }
        return count;
    }

    /**
     * Count the number of documents for each editor.
     * @return A map where keys are editor names and values are the count of documents.
     */
    public Map<String, Integer> countPerEditor() {
        Map<String, Integer> counts = new HashMap<>();
        for (Editor editor : editors) {
            counts.put(editor.getName(), editor.getDocuments().size());
        }
        return counts;
    }

    /**
     * Retrieve the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor to query.
     * @return A set containing the names of all authors.
     */
    public Set<String> getAuthorsForEditor(Editor editor) {
        Set<String> authors = new HashSet<>();
        for (Document doc : editor.getDocuments()) {
            authors.add(doc.getAuthor());
        }
        return authors;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:31:44
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample8\src\FJC.java:9: 错误: 找不到符号
    private Date creationDate;
            ^
  符号:   类 Date
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample8\src\FJC.java:26: 错误: 找不到符号
    public void setCreationDate(Date creationDate) {
                                ^
  符号:   类 Date
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample8\src\FJC.java:135: 错误: 找不到符号
    public int countAfterDate(Date date) {
                              ^
  符号:   类 Date
  位置: 类 FileSystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample8\src\FJC.java:163: 错误: 找不到符号
        Set<String> authors = new HashSet<>();
                                  ^
  符号:   类 HashSet
  位置: 类 FileSystem
4 个错误
=== END COMPILE LOG ===*/
