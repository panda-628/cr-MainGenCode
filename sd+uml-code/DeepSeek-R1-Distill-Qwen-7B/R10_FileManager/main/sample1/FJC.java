import java.util.ArrayList;
import java.util.List;

 class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private Map<Editor, List<Document>> editorToDocuments = new HashMap<>();

    public void addDocument(FileSystem fs, Document doc, Editor editor) {
        fs.documents.add(doc);
        editorToDocuments.put(editor, new ArrayList<>());
        editorToDocuments.get(editor).add(doc);
    }

    public void removeDocument(FileSystem fs, Document doc) {
        fs.documents.remove(doc);
        List<Document> docs = editorToDocuments.get(doc.getEditor());
        if (docs != null && !docs.isEmpty()) {
            docs.removeIf(d -> d == doc);
        }
    }

    public List<Document> listDocuments() {
        return new ArrayList<>(this.documents);
    }

    public Editor[] getEditors() {
        return this.editorToDocuments.keySet().toArray(new Editor[0]);
    }

    public Map<String, Integer> calculateTotalDocumentSize() {
        int total = 0;
        for (Document doc : this.documents) {
            total += Integer.parseInt(doc.getSize());
        }
        return total;
    }

    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> averages = new HashMap<>();
        for (Editor editor : this.get Editors()) {
            List<Document> docs = this.editorToDocuments.get(editor);
            if (docs.isEmpty()) {
                averages.put(editor.getName(), 0.0f);
                continue;
            }
            int sum = 0;
            for (Document doc : docs) {
                sum += Integer.parseInt(doc.getSize());
            }
            averages.put(editor.getName(), (float) sum / docs.size());
        }
        return averages;
    }

    public List<Document> countDocumentsAfterDate(Date date) {
        List<Document> count = new ArrayList<>();
        for (Document doc : this.documents) {
            if (doc.getCreateDate() > date) {
                count.add(doc);
            }
        }
        return count;
    }

    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        for (Editor editor : this.get Editors()) {
            List<Document> docs = this.editorToDocuments.get(editor);
            if (docs != null && !docs.isEmpty()) {
                counts.put(editor.getName(), docs.size());
            }
        }
        return counts;
    }

    public List<List<Author>> getAuthorsByEditor(Editor editor) {
        List<List<Author>> authorsByEditor = new ArrayList<>();
        for (Document doc : this.documents) {
            Author author = doc.getAuthor();
            if (doc.getEditor() == editor) {
                if (!authorsByEditor.contains(author)) {
                    authorsByEditor.add(new ArrayList<>());
                }
                authorsByEditor.get(authorsByEditor.size() - 1).add(author);
            }
        }
        return authorsByEditor;
    }

    public String getName() { return name; }
    public setName(String name) { this.name = name; }

    public Date getCreateDate() { return createDate; }
    public setCreateDate(Date date) { this.createDate = date; }

    public String getAuthor() { return author; }
    public setAuthor(String author) { this.author = author; }

    public String getSize() { return size; }
    public setSize(String size) { this.size = size; }
}

 class Document {
    private String name;
    private Date createDate;
    private String author;
    private String size;

    public Document(String name, Date createDate, String author, String size) {
        this.name = name;
        this.createDate = createDate;
        this.author = author;
        this.size = size;
    }

    public String getName() { return name; }
    public setName(String name) { this.name = name; }

    public Date getCreateDate() { return createDate; }
    public setCreateDate(Date date) { this.createDate = date; }

    public String getAuthor() { return author; }
    public setAuthor(String author) { this.author = author; }

    public String getSize() { return size; }
    public setSize(String size) { this.size = size; }
}

 class Editor implements Serializable {
    private String name;

    public Editor(String name) { this.name = name; }

    public String getName() { return name; }
    public setName(String name) { this.name = name; }
}