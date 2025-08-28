import java.util.*;
import java.util.stream.Collectors;

 class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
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

    public Editor getEditor() {
        return editor;
    }

    public void setEditor(Editor editor) {
        if (this.editor == editor) {
            return;
        }
        Editor oldEditor = this.editor;
        this.editor = editor;

        if (oldEditor != null) {
            oldEditor.removeDocument(this);
        }

        if (editor != null) {
            editor.addDocument(this);
        }
    }
}

public abstract class Editor {
    private String name;
    private List<Document> documents = new ArrayList<>();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Document> getDocuments() {
        return Collections.unmodifiableList(documents);
    }

    public void addDocument(Document doc) {
        if (doc != null && !documents.contains(doc)) {
            documents.add(doc);
        }
    }

    public void removeDocument(Document doc) {
        if (doc != null) {
            documents.remove(doc);
        }
    }
}

 class TextEditor extends Editor {}
 class ImageEditor extends Editor {}
 class VideoEditor extends Editor {}

 class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private List<Editor> editors = new ArrayList<>();

    public void addDocument(Document doc) {
        if (doc != null && !documents.contains(doc)) {
            documents.add(doc);
        }
    }

    public void removeDocument(Document doc) {
        if (doc != null && documents.remove(doc)) {
            doc.setEditor(null);
        }
    }

    public List<Document> listDocuments() {
        return Collections.unmodifiableList(documents);
    }

    public void addEditor(Editor editor) {
        if (editor != null && !editors.contains(editor)) {
            editors.add(editor);
        }
    }

    public void removeEditor(Editor editor) {
        if (editor != null && editors.remove(editor)) {
            List<Document> editorDocuments = new ArrayList<>(editor.getDocuments());
            for (Document doc : editorDocuments) {
                doc.setEditor(null);
            }
        }
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return The sum of all document sizes. Returns 0 if there are no documents.
     */
    public int calculateTotalDocumentSize() {
        int total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    /**
     * Compute the average document size for each editor type (TextEditor, ImageEditor, VideoEditor).
     * @return A map where keys are editor type names and values are the average sizes. 
     *         If there are no documents for an editor type, the average is 0.0f.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> result = new LinkedHashMap<>();
        Class<?>[] editorTypes = {TextEditor.class, ImageEditor.class, VideoEditor.class};
        for (Class<?> type : editorTypes) {
            List<Document> docs = documents.stream()
                .filter(doc -> doc.getEditor() != null && type.isInstance(doc.getEditor()))
                .collect(Collectors.toList());
            if (docs.isEmpty()) {
                result.put(type.getSimpleName(), 0.0f);
            } else {
                float totalSize = 0;
                for (Document doc : docs) {
                    totalSize += doc.getSize();
                }
                float avg = totalSize / docs.size();
                result.put(type.getSimpleName(), avg);
            }
        }
        return result;
    }

    /**
     * Count the number of documents in the file system that were created after a specified date.
     * @param date The date to compare against.
     * @return The count of documents created after the specified date.
     */
    public int countDocumentsAfterDate(Date date) {
        int count = 0;
        for (Document doc : documents) {
            if (doc.getCreateDate().after(date)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Count the number of documents for each editor type (TextEditor, ImageEditor, VideoEditor).
     * @return A map where keys are editor type names and values are the counts.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> result = new LinkedHashMap<>();
        Class<?>[] editorTypes = {TextEditor.class, ImageEditor.class, VideoEditor.class};
        for (Class<?> type : editorTypes) {
            long count = documents.stream()
                .filter(doc -> doc.getEditor() != null && type.isInstance(doc.getEditor()))
                .count();
            result.put(type.getSimpleName(), (int) count);
        }
        return result;
    }

    /**
     * Retrieve the names of all authors whose documents are edited with a specified editor.
     * @param editor The editor to query.
     * @return A list of author names. If no documents are associated with the editor, returns an empty list.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
            .filter(doc -> editor.equals(doc.getEditor()))
            .map(Document::getAuthor)
            .collect(Collectors.toList());
    }
}