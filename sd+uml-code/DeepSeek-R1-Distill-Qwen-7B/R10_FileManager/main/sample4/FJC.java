import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class FileSystem {
    private List<Document> documents = new ArrayList<>();

    @Override
    public List<Document> addDocument<Document> (Document doc) {
        this.documents.add((Document) doc);
    }

    @Override
    public void removeDocument<Document> (Document doc) {
        this.documents.remove(doc);
    }

    public List<Document> listDocuments() {
        return this.documents;
    }

    public int calculateTotalDocumentSize() {
        int total = 0;
        for (Document doc : this.documents) {
            total += doc.getSize();
        }
        return total;
    }

    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> averages = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Document doc : this.documents) {
            Editor editor = doc.getEditor();
            if (editor == null) continue;
            String name = editor.getName();
            if (averages.containsKey(name)) {
                averages.put(name, averages.get(name) + doc.getSize());
            } else {
                averages.put(name, doc.getSize());
            }
            if (counts.containsKey(name)) {
                counts.put(name, counts.get(name) + 1);
            } else {
                counts.put(name, 1);
            }
        }
        for (String name : counts.keySet()) {
            averages.put(name, (float) averages.get(name) / counts.get(name));
        }
        return averages;
    }

    public int countDocumentsAfterDate(Date date) {
        int count = 0;
        for (Document doc : this.documents) {
            if (doc.getCreateDate() > date) {
                count++;
            }
        }
        return count;
    }

    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        for (Document doc : this.documents) {
            Editor editor = doc.getEditor();
            if (editor == null) continue;
            String name = editor.getName();
            counts.put(name, counts.getOrDefault(name, 0) + 1);
        }
        return counts;
    }

    public List<String> getAuthorsByEditor(Editor editor) {
        List<String> authors = new ArrayList<>();
        for (Document doc : this.documents) {
            Editor e = doc.getEditor();
            if (e == null || !e.getName().equals(editor.getName())) continue;
            if (!authors.contains(doc.getAuthor())) {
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
    private Editor editor;

    public Document(String name, Date createDate, String author, int size, Editor editor) {
        this.name = name;
        this.createDate = createDate;
        this.author = author;
        this.size = size;
        this.editor = editor;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String setName(String name) {
        this.name = name;
    }

    @Override
    public Date getCreateDate() {
        return createDate;
    }

    @Override
    public Date setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    @Override
    public String getAuthor() {
        return author;
    }

    @Override
    public String setAuthor(String author) {
        this.author = author;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public void setSize(int size) {
        this.size = size;
    }

    @Override
    public Editor getEditor() {
        return editor;
    }

    @Override
    public void setEditor(Editor editor) {
        this.editor = editor;
    }
}

abstract class Editor implements java.util.Listable {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

 class TextEditor extends Editor {
    public TextEditor() {
        this.name = "Text Editor";
    }
}

 class ImageEditor extends Editor {
    public ImageEditor() {
        this.name = "Image Editor";
    }
}

 class VideoEditor extends Editor {
    public VideoEditor() {
        this.name = "Video Editor";
    }
}