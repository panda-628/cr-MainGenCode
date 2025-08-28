import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

 class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private List<Editor> editors = new ArrayList<>();

    public void addDocument(Document doc, Editor editor) {
        documents.add(doc);
        editor.assignDocument(doc);
    }

    public void removeDocument(int index, Editor editor) {
        if (index >= 0 && index < documents.size()) {
            Document doc = documents.get(index);
            if (doc.getEditor() == editor) {
                editor.removeDocument(doc);
                documents.remove(doc);
            }
        }
    }

    public List<Document> listDocuments() {
        return documents;
    }

    public int calculateTotalDocumentSize() {
        int total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> averages = new HashMap<>();
        for (Editor editor : editors) {
            int count = 0;
            int sum = 0;
            for (Document doc : documents) {
                if (doc.getEditor() == editor) {
                    count++;
                    sum += doc.getSize();
                }
            }
            if (count > 0) {
                averages.put(editor.getName(), (float) sum / count);
            } else {
                averages.put(editor.getName(), 0.0f);
            }
        }
        return averages;
    }

    public int countDocumentsAfterDate(Date date) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getCreateDate() > date) {
                count++;
            }
        }
        return count;
    }

    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        for (Editor editor : editors) {
            int count = 0;
            for (Document doc : documents) {
                if (doc.getEditor() == editor) {
                    count++;
                }
            }
            counts.put(editor.getName(), count);
        }
        return counts;
    }

    public List<String> getAuthorsByEditor(Editor editor) {
        List<String> authors = new ArrayList<>();
        for (Document doc : documents) {
            if (doc.getEditor() == editor && doc.getAuthor() != null) {
                authors.add(doc.getAuthor());
            }
        }
        return authors;
    }
}

 class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;

    public Document(String name, Date createDate, String author, int size) {
        this.name = name;
        this.createDate = createDate;
        this.author = author;
        this.size = size;
    }

    public String getName() {
        return name;
    }

    public String setName(String name) {
        this.name = name;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public Date setCreateDate(Date create) {
        this.createDate = create;
    }

    public String getAuthor() {
        return author;
    }

    public String setAuthor(String a) {
        this.author = a;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}

 class Editor {
    private String name;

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