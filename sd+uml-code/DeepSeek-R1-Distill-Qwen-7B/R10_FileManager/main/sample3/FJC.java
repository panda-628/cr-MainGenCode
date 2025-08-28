import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

 class FileSystem {
    private List<Document> documents = new ArrayList<>();

    public void addDocument(Document doc, Editor editor) {
        documents.add(doc);
        doc.setEditor(editor);
    }

    public int calculateTotalDocumentSize() {
        int total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    public Map<String, Float> findAverageSizePerEditor() {
        Set<Editor> uniqueEditors = new HashSet<>();
        for (Document doc : documents) {
            uniqueEditors.add(doc.getEditor());
        }
        Map<String, Float> editorSizes = new HashMap<>();
        for (Editor editor : uniqueEditors) {
            float sum = 0f;
            int count = 0;
            for (Document doc : documents) {
                if (doc.getEditor() == editor) {
                    sum += doc.getSize();
                    count++;
                }
            }
            if (count == 0) {
                editorSizes.put(editor.getName(), 0f);
            } else {
                editorSizes.put(editor.getName(), sum / count);
            }
        }
        return editorSizes;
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
        Set<Editor> uniqueEditors = new HashSet<>();
        for (Document doc : documents) {
            uniqueEditors.add(doc.getEditor());
        }
        Map<String, Integer> editorCounts = new HashMap<>();
        for (Editor editor : uniqueEditors) {
            int count = 0;
            for (Document doc : documents) {
                if (doc.getEditor() == editor) {
                    count++;
                }
            }
            editorCounts.put(editor.getName(), count);
        }
        return editorCounts;
    }

    public List<String> getAuthorsByEditor(Editor editor) {
        List<String> authors = new ArrayList<>();
        for (Document doc : documents) {
            if (doc.getEditor() == editor) {
                String author = doc.getAuthor();
                if (!authors.contains(author)) {
                    authors.add(author);
                }
            }
        }
        return authors;
    }
}

 class Document {
    private String name;
    private Date createDate;
    private int size;
    private String author;
    private Editor editor;

    public String getName() { return name; }
    public setName(name) { this.name = name; }
    public String getCreateDate() { return createDate; }
    public setCreateDate(createDate) { this.createDate = createDate; }
    public int getSize() { return size; }
    public setSize(size) { this.size = size; }
    public String getAuthor() { return author; }
    public setAuthor(author) { this.author = author; }
    public Editor getEditor() { return editor; }
    public setEditor(editor) { this.editor = editor; }
}

public abstract class Editor {
    private String name;

    public String getName() { return name; }
    public setName(name) { this.name = name; }
}