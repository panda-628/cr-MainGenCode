import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.time.LocalDate;
import java.util.HashMap;

 class Document {
    private String name;
    private String creationDate;
    private String author;
    private int size;

    /**
     * @param name - Name of the document
     * @param creationDate - Date of creation
     * @param author - Author of the document
     * @param size - Size of the document
     */
public Document() {
    }
    public Document(String name, String creationDate, String author, int size) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.size = size;
    }

    /**
     * @return Name of the document
     */
    public String getName() {
        return name;
    }

    /**
     * @param name - Name of the document
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @param creationDate - Date of creation
     */
    public String getCreationDate() {
        return creationDate;
    }

    /**
     * @param creationDate - Date of creation
     */
    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }

    /**
     * @param author - Author of the document
     */
    public String getAuthor() {
        return author;
    }

    /**
     * @param author - Author of the document
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * @param size - Size of the document
     */
    public String getSize() {
        return Integer.toString(size);
    }

    /**
     * @param size - Size of the document
     */
    public void setSize(int size) {
        this.size = size;
    }
}

 class Editor {
    private String name;

    /**
     * @param name - Name of the editor
     */
public Editor() {
    }
    public Editor(String name) {
        this.name = name;
    }

    /**
     * @param name - Name of the editor
     */
    public String getName() {
        return name;
    }

    /**
     * @param name - Name of the editor
     */
    public void setName(String name) {
        this.name = name;
    }
}

 class FileSystem {
    private List<Document> documents;
    private Map<String, List<Document>> editorToDocuments = new HashMap<>();

    /**
     * @param name - Name of the editor
     */
    public FileSystem() {
        this.documents = new ArrayList<>();
        editorToDocuments = new HashMap<>();
    }

    /**
     * @param name - Name of the editor
     */
    public void addDocument(Document document, Editor editor) {
        editorToDocuments.computeIfAbsent(editor.getName(), e -> new ArrayList<>()).add(document);
        documents.add(document);
    }

    /**
     * @param name - Name of the editor
     */
    public void removeDocument(Document document, Editor editor) {
        editorToDocuments.get(editor.getName())
            .remove(document)
            .size();
    }

    /**
     * @param name - Name of the editor
     */
    public List<Document> getDocumentsByEditor(String editorName) {
        return editorToDocuments.get(editorName) == null ? new ArrayList<>() : new ArrayList<>(editorToDocuments.get(editorName));
    }

    /**
     * @param name - Name of the editor
     */
    public Map<String, Integer> getDocumentCountPerEditor() {
        Map<String, Integer> result = new HashMap<>();
        for (Map.Entry<String, List<Document>> entry : editorToDocuments.entrySet()) {
            result.put(entry.getKey(), entry.getValue().size());
        }
        return result;
    }

    /**
     * @param name - Name of the editor
     */
    public List<String> getAuthorsByEditor(String editorName) {
        List<Document> documents = getDocumentsByEditor(editorName);
        List<String> authors = new ArrayList<>();
        for (Document doc : documents) {
            authors.add(doc.getAuthor());
        }
        return authors;
    }

    /**
     * @param editorName - Name of the editor
     */
    public List<Document> getDocumentsByDate(String editorName, String date) {
        List<Document> filteredDocuments = new ArrayList<>();
        for (Document doc : getDocumentsByEditor(editorName)) {
            if (comparableDates(doc.getCreationDate(), date)) {
                filteredDocuments.add(doc);
            }
        }
        return filteredDocuments;
    }

    /**
     * @param editorName - Name of the editor
     */
    public int getTotalSize() {
        int total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    /**
     * @param editorName - Name of the editor
     */
    public double[] getAverageSizePerEditor(String editorName) {
        Map<String, Integer> editorCounts = getDocumentCountPerEditor();
        double[] averages = new double[3];
        averages[0] = calculateAverage(editorCounts.get("TextEditor"), editorCounts.getOrDefault("TextEditor", 0));
        averages[1] = calculateAverage(editorCounts.get("ImageEditor"), editorCounts.getOrDefault("ImageEditor", 0));
        averages[2] = calculateAverage(editorCounts.get("VideoEditor"), editorCounts.getOrDefault("VideoEditor", 0));
        return averages;
    }

    private double calculateAverage(int total, int count) {
        if (count == 0) {
            return 0;
        }
        return (double) total / count;
    }

    private boolean comparableDates(String date, String targetDate) {
        LocalDate d1 = LocalDate.parse(date);
        LocalDate d2 = LocalDate.parse(targetDate);
        return d1.isAfter(d2);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:31:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample5\src\FJC.java:134: 错误: 无法取消引用boolean
            .size();
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample5\src\FJC.java:186: 错误: 不兼容的类型: String无法转换为int
            total += doc.getSize();
                                ^
2 个错误
=== END COMPILE LOG ===*/
