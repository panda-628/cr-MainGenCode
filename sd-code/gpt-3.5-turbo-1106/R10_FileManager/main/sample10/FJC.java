import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Document {
    private String name;
    private Date creationDate;
    private String author;
    private int size;

public Document() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getCreationDate() {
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
}

class TextEditor {
    private String name;
    private List<Document> documents;

public TextEditor() {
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

    public void addDocument(Document document) {
        documents.add(document);
    }

    public void removeDocument(Document document) {
        documents.remove(document);
    }
}

class ImageEditor {
    private String name;
    private List<Document> documents;

public ImageEditor() {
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

    public void addDocument(Document document) {
        documents.add(document);
    }

    public void removeDocument(Document document) {
        documents.remove(document);
    }
}

class VideoEditor {
    private String name;
    private List<Document> documents;

public VideoEditor() {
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

    public void addDocument(Document document) {
        documents.add(document);
    }

    public void removeDocument(Document document) {
        documents.remove(document);
    }
}

class FileSystem {
    private List<Document> documents;
    private Map<String, TextEditor> textEditors;
    private Map<String, ImageEditor> imageEditors;
    private Map<String, VideoEditor> videoEditors;

    public FileSystem() {
        documents = new ArrayList<>();
        textEditors = new HashMap<>();
        imageEditors = new HashMap<>();
        videoEditors = new HashMap<>();
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    public Map<String, TextEditor> getTextEditors() {
        return textEditors;
    }

    public void setTextEditors(Map<String, TextEditor> textEditors) {
        this.textEditors = textEditors;
    }

    public Map<String, ImageEditor> getImageEditors() {
        return imageEditors;
    }

    public void setImageEditors(Map<String, ImageEditor> imageEditors) {
        this.imageEditors = imageEditors;
    }

    public Map<String, VideoEditor> getVideoEditors() {
        return videoEditors;
    }

    public void setVideoEditors(Map<String, VideoEditor> videoEditors) {
        this.videoEditors = videoEditors;
    }

    public int calculateTotalSize() {
        int totalSize = 0;
        for (Document document : documents) {
            totalSize += document.getSize();
        }
        return totalSize;
    }

    public Map<String, Integer> averageDocumentSizeByEditor() {
        Map<String, Integer> averageSizeMap = new HashMap<>();
        for (TextEditor editor : textEditors.values()) {
            int totalSize = 0;
            for (Document document : editor.getDocuments()) {
                totalSize += document.getSize();
            }
            if (editor.getDocuments().size() > 0) {
                averageSizeMap.put(editor.getName(), totalSize / editor.getDocuments().size());
            } else {
                averageSizeMap.put(editor.getName(), 0);
            }
        }
        for (ImageEditor editor : imageEditors.values()) {
            int totalSize = 0;
            for (Document document : editor.getDocuments()) {
                totalSize += document.getSize();
            }
            if (editor.getDocuments().size() > 0) {
                averageSizeMap.put(editor.getName(), totalSize / editor.getDocuments().size());
            } else {
                averageSizeMap.put(editor.getName(), 0);
            }
        }
        for (VideoEditor editor : videoEditors.values()) {
            int totalSize = 0;
            for (Document document : editor.getDocuments()) {
                totalSize += document.getSize();
            }
            if (editor.getDocuments().size() > 0) {
                averageSizeMap.put(editor.getName(), totalSize / editor.getDocuments().size());
            } else {
                averageSizeMap.put(editor.getName(), 0);
            }
        }
        return averageSizeMap;
    }

    public int countDocumentsCreatedAfterDate(Date date) {
        int count = 0;
        for (Document document : documents) {
            if (document.getCreationDate().after(date)) {
                count++;
            }
        }
        return count;
    }

    public Map<String, Integer> countDocumentsByEditor() {
        Map<String, Integer> countMap = new HashMap<>();
        for (TextEditor editor : textEditors.values()) {
            countMap.put(editor.getName(), editor.getDocuments().size());
        }
        for (ImageEditor editor : imageEditors.values()) {
            countMap.put(editor.getName(), editor.getDocuments().size());
        }
        for (VideoEditor editor : videoEditors.values()) {
            countMap.put(editor.getName(), editor.getDocuments().size());
        }
        return countMap;
    }

    public List<String> getAuthorsByEditor(String editorName) {
        List<String> authors = new ArrayList<>();
        for (TextEditor editor : textEditors.values()) {
            if (editor.getName().equals(editorName)) {
                for (Document document : editor.getDocuments()) {
                    authors.add(document.getAuthor());
                }
                break;
            }
        }
        for (ImageEditor editor : imageEditors.values()) {
            if (editor.getName().equals(editorName)) {
                for (Document document : editor.getDocuments()) {
                    authors.add(document.getAuthor());
                }
                break;
            }
        }
        for (VideoEditor editor : videoEditors.values()) {
            if (editor.getName().equals(editorName)) {
                for (Document document : editor.getDocuments()) {
                    authors.add(document.getAuthor());
                }
                break;
            }
        }
        return authors;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:50:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
