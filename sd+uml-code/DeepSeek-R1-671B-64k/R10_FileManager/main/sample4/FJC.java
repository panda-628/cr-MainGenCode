import java.util.*;
import java.util.stream.Collectors;

 class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private List<Editor> editors = new ArrayList<>();

    public FileSystem() {
        // Initialize with the three required editors
        editors.add(new TextEditor());
        editors.add(new ImageEditor());
        editors.add(new VideoEditor());
    }

    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    public List<Editor> getEditors() {
        return new ArrayList<>(editors);
    }

    public void setEditors(List<Editor> editors) {
        this.editors = editors;
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    /**
     * Calculate the total size of all documents in the file system.
     * @return The sum of the sizes of all documents. Returns 0 if there are no documents.
     */
    public int calculateTotalDocumentSize() {
        return documents.stream()
                .mapToInt(Document::getSize)
                .sum();
    }

    /**
     * Compute the average document size for each editor type (TextEditor, ImageEditor, VideoEditor).
     * Only documents associated with these editor types are considered. Returns 0.0 for editor types with no documents.
     * @return Map with editor class names as keys and average sizes as values.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, List<Integer>> sizeMap = new HashMap<>();
        sizeMap.put("TextEditor", new ArrayList<>());
        sizeMap.put("ImageEditor", new ArrayList<>());
        sizeMap.put("VideoEditor", new ArrayList<>());

        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor != null) {
                String className = editor.getClass().getSimpleName();
                if (sizeMap.containsKey(className)) {
                    sizeMap.get(className).add(doc.getSize());
                }
            }
        }

        Map<String, Float> result = new HashMap<>();
        for (String editorType : sizeMap.keySet()) {
            List<Integer> sizes = sizeMap.get(editorType);
            if (sizes.isEmpty()) {
                result.put(editorType, 0.0f);
            } else {
                float average = (float) sizes.stream().mapToInt(Integer::intValue).sum() / sizes.size();
                result.put(editorType, average);
            }
        }
        return result;
    }

    /**
     * Count documents created after the specified date.
     * @param date The cutoff date (non-null).
     * @return Count of documents created after the given date.
     * @throws NullPointerException if date is null.
     */
    public int countDocumentsAfterDate(Date date) {
        if (date == null) {
            throw new NullPointerException("Date parameter cannot be null");
        }
        return (int) documents.stream()
                .filter(doc -> doc.getCreateDate().after(date))
                .count();
    }

    /**
     * Count documents per editor type (TextEditor, ImageEditor, VideoEditor).
     * Only documents associated with these editor types are counted.
     * @return Map with editor class names as keys and document counts as values.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> countMap = new HashMap<>();
        countMap.put("TextEditor", 0);
        countMap.put("ImageEditor", 0);
        countMap.put("VideoEditor", 0);

        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor != null) {
                String className = editor.getClass().getSimpleName();
                countMap.computeIfPresent(className, (k, v) -> v + 1);
            }
        }
        return countMap;
    }

    /**
     * Retrieve authors of documents edited by the specified editor.
     * @param editor The editor to match (null matches documents without an editor).
     * @return List of author names (may contain duplicates).
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        return documents.stream()
                .filter(doc -> Objects.equals(doc.getEditor(), editor))
                .map(Document::getAuthor)
                .collect(Collectors.toList());
    }
}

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
        this.editor = editor;
    }
}

abstract class Editor {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class TextEditor extends Editor { }
class ImageEditor extends Editor { }
class VideoEditor extends Editor { }