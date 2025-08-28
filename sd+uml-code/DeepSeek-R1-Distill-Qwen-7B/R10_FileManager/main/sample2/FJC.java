import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private Map<Editor, List<Document>> editorToDocuments = new HashMap<>();

    public void addDocument(Editor editor, Document doc) {
        if (editor == null || doc == null) {
            throw new IllegalArgumentException("editor and doc cannot be null");
        }
        documents.add(doc);
        editorToDocuments.put(editor, doc);
    }

    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    public void setDocumentName(String newName, Document doc) {
        if (newName == null) {
            throw new IllegalArgumentException("New name cannot be null");
        }
        doc.setName(newName);
    }

    public void setCreateDate(Date newDate, Document doc) {
        if (newDate == null) {
            throw new IllegalArgumentException("New date cannot be null");
        }
        doc.setCreateDate(newDate);
    }

    public void setAuthor(String newAuthor, Document doc) {
        if (newAuthor == null) {
            throw new IllegalArgumentException("New author cannot be null");
        }
        doc.setAuthor(newAuthor);
    }

    public void setSize(int newSize, Document doc) {
        if (newSize < 0) {
            throw new IllegalArgumentException("Size cannot be negative");
        }
        doc setSize(newSize);
    }

    public int getTotalDocumentSize() {
        int total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> averages = new HashMap<>();
        if (editorToDocuments.isEmpty()) {
            return averages;
        }
        for (Editor editor : editorToDocuments.keySet()) {
            List<Document> docs = editorToDocuments.get(editor);
            int total = 0;
            for (Document doc : docs) {
                total += doc.getSize();
            }
            averages.put(editor.getName(), (float) total / docs.size());
        }
        return averages;
    }

    public int countDocumentsAfterDate(Date date) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getCreateDate().compareTo(date) > 0) {
                count++;
            }
        }
        return count;
    }

    public Map<String, Integer> countDocumentsPerEditor() {
        Map<String, Integer> counts = new HashMap<>();
        if (editorToDocuments.isEmpty()) {
            return counts;
        }
        for (Editor editor : editorToDocuments.keySet()) {
            List<Document> docs = editorToDocuments.get(editor);
            counts.put(editor.getName(), docs.size());
        }
        return counts;
    }

    public List<String> getAuthorsByEditor(Editor editor) {
        List<String> authors = new ArrayList<>();
        List<Document> docs = editorToDocuments.get(editor);
        for (Document doc : docs) {
            authors.add(doc.getAuthor());
        }
        return authors;
    }
}