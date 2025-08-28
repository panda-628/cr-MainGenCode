import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

 interface Editor {
    String getName();
}

class TextEditor extends Editor {
    String name;
    TextEditor(String name) {
        this.name = name;
    }
}

class ImageEditor extends Editor {
    String name;
    ImageEditor(String name) {
        this.name = name;
    }
}

class VideoEditor extends Editor {
    String name;
    VideoEditor(String name) {
        this.name = name;
    }
}

 class Document {
    String name;
    Date create Date;
    String author;
    int size;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getCreateDate() {
        return create Date;
    }

    public void setCreateDate(Date create Date) {
        this.create Date = create Date;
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
}

 class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private Map<String, EditorData> editorDataMap = new HashMap<>();

    public List<Document> getDocuments() {
        return documents;
    }

    public void addDocument(String editor, Document doc) throws Exception {
        EditorData editorData = editorDataMap.get(editor);
        if (editorData == null) {
            editorDataMap.put(editor, new EditorData(editor));
        }
        editorData.count++;
        editorData.totalSize += doc.getSize();
    }

    public int calculateTotalDocumentSize() {
        int totalSize = 0;
        for (Document d : documents) {
            totalSize += d.getSize();
        }
        return totalSize;
    }

    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> averages = new HashMap<>();
        for (EditorData ed : editorDataMap.values()) {
            if (ed.count == 0) {
                averages.put(ed.name, 0.0f);
            } else {
                averages.put(ed.name, (float) ed.totalSize / ed.count);
            }
        }
        return averages;
    }

    public int countDocumentsAfterDate(Date date) {
        int count = 0;
        for (Document d : documents) {
            if (d.getCreateDate() > date) {
                count++;
            }
        }
        return count;
    }

    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        for (EditorData ed : editorDataMap.values()) {
            counts.put(ed.name, ed.count);
        }
        return counts;
    }

    public List<String> getAuthorsByEditor(String editor) {
        List<Document> editorDocuments = getEditorDocuments(editor);
        List<String> authors = new ArrayList<>();
        for (Document d : editorDocuments) {
            authors.add(d.getAuthor());
        }
        Collections.addAll(authors, Collections.unmodifiableList(authors).asSet());
        return authors;
    }

    private List<Document> getEditorDocuments(String editor) {
        List<Document> docs = new ArrayList<>();
        for (Document d : documents) {
            EditorData editorData = editorDataMap.get(d.getEditor());
            if (editorData != null && editorData.name.equals(editor)) {
                docs.add(d);
            }
        }
        return docs;
    }

    private static class EditorData {
        String name;
        int totalSize;
        int count;

        public EditorData(String name) {
            this.name = name;
            this.totalSize = 0;
            this.count = 0;
        }
    }
}