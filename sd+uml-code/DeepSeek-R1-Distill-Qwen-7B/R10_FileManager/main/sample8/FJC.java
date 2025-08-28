import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Date;

 class FileSystem {
    private List<Document> allDocuments = new ArrayList<>();
    private Map<String, List<Document>> editorLists = new HashMap<>();

    public void addDocument(Document doc) {
        allDocuments.add(doc);
        String editorName = doc.getEditor().getName();
        List<Document> editorList = editorLists.get(editorName);
        if (editorList == null) {
            editorList = new ArrayList<>();
        }
        editorList.add(doc);
        editorLists.put(editorName, editorList);
    }

    public void removeDocument(Document doc) {
        allDocuments.remove(doc);
        String editorName = doc.getEditor().getName();
        List<Document> editorList = editorLists.get(editorName);
        if (editorList != null && editorList.contains(doc)) {
            editorList.remove(doc);
        }
    }

    public int calculateTotalDocumentSize() {
        int total = 0;
        for (Document doc : allDocuments) {
            total += doc.getSize();
        }
        return total;
    }

    public Map<String, Float> computeAverageSizePerEditor() {
        Map<String, Float> averages = new HashMap<>();
        for (String editorName : editorLists.keySet()) {
            List<Document> docs = editorLists.get(editorName);
            int sum = 0;
            int count = 0;
            for (Document doc : docs) {
                sum += doc.getSize();
                count++;
            }
            if (count == 0) {
                averages.put(editorName, 0f);
            } else {
                averages.put(editorName, (float) sum / count);
            }
        }
        return averages;
    }

    public int countDocumentsAfterDate(Date date) {
        int count = 0;
        for (Document doc : allDocuments) {
            if (doc.getCreateDate() > date) {
                count++;
            }
        }
        return count;
    }

    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        for (String editorName : editorLists.keySet()) {
            List<Document> docs = editorLists.get(editorName);
            counts.put(editorName, docs.size());
        }
        return counts;
    }

    public List<String> getAuthorsByEditor(Editor editor) {
        List<String> authors = new ArrayList<>();
        List<Document> docs = editorLists.get(editor.getName());
        for (Document doc : docs) {
            authors.addAll(doc.getAuthors());
        }
        return authors;
    }
}

 class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

    public Document(String name, Date createDate, String author, int size, Editor editor) {
        this.name = name;
        this.createDate = createDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
    }

    public String getName() { return name; }
    public Date getCreateDate() { return createDate; }
    public String getAuthor() { return author; }
    public int getSize() { return size; }
    public Editor getEditor() { return editor; }
}

public abstract class Editor {
    private String name;
    private String setName;
    private int size;
    private Editor[] types;

    public Editor() {
        setName(name);
    }

    public void setName(String name) { this.setName(name); }
    public String getName() { return name; }
    public int getSize() { return size; }
    public String getDocumentation() { return ""; }
    public void setDocumentation(String doc) { this.getDocumentation() = doc; }
    public void setEditor(Editor editor) { this.setEditor(editor); }
    public Editor getEditor() { return editor; }
}