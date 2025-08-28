import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Collections;
import java.util stream.Collectors;
import java.util.stream.IntStream;

 class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private Map<Editor, EditorStats> editorStats = new HashMap<>();
    private long totalSize = 0;

public FileSystem() {
    }
    public void addDocument(Document document) {
        Editor editor = document.getEditor();
        EditorStat stat;
        if (editorStats.containsKey(editor)) {
            stat = editorStats.get(editor);
        } else {
            stat = new EditorStats();
            editorStats.put(editor, stat);
        }
        stat.sum += document.getSize();
        stat.count++;
        totalSize += document.getSize();
        documents.add(document);
    }

    public void removeDocument(Document document) {
        if (documents.contains(document)) {
            documents.remove(document);
            Editor editor = document.getEditor();
            EditorStat stat = editorStats.get(editor);
            if (stat != null) {
                stat.sum -= document.getSize();
                stat.count--;
            }
            totalSize -= document.getSize();
        }
    }

    public long getTotalSize() {
        return totalSize;
    }

    public Map<Editor, Double> getAveragePerEditor() {
        Map<Editor, Double> averages = new HashMap<>();
        for (Editor editor : editorStats.keySet()) {
            EditorStat stat = editorStats.get(editor);
            if (stat.getCount() == 0) {
                averages.put(editor, 0.0);
            } else {
                averages.put(editor, (double) stat.getSum() / stat.getCount());
            }
        }
        return averages;
    }

    public List<Document> filterDocumentsAfter(Date cutoff) {
        List<Document> filtered = new ArrayList<>();
        for (Document doc : documents) {
            if (doc.getCreationDate() > cutoff) {
                filtered.add(doc);
            }
        }
        return filtered;
    }

    public List<String> getAuthorsForEditor(Editor editor) {
        List<String> authors = new ArrayList<>();
        for (Document doc : documents) {
            if (doc.getEditor() == editor) {
                authors.add(doc.getAuthor());
            }
        }
        return authors;
    }
}

interface EditorStats {
    int getSum();
    int getCount();
}

enum Editor {
    TextEditor("Text Editor"),
    ImageEditor("Image Editor"),
    VideoEditor("Video Editor");

    private String name;

    Editor(String name) {
        this.name = name;
    }
}

 class Document {
    private String name;
    private Date creationDate;
    private String author;
    private String editor;
    private int size;

public Document() {
    }
    public Document(String name, Date creationDate, String author, String editor, int size) {
        this.name = name;
        this.creationDate = creationDate;
        this.author = author;
        this.editor = editor;
        this.size = size;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public String getEditor() {
        return editor;
    }

    public int getSize() {
        return size;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:31:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R10_FileManager_sample7\src\FJC.java:6: 错误: 需要';'
import java.util stream.Collectors;
                ^
1 个错误
=== END COMPILE LOG ===*/
