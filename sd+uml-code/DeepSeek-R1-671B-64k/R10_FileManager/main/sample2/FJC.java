import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a document in the file system.
 */
 class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

    public Document() {}

    public Document(String name, Date createDate, String author, int size) {
        this.name = name;
        this.createDate = createDate;
        this.author = author;
        this.size = size;
    }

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

/**
 * Abstract base class for all editors.
 */
public abstract class Editor {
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

/**
 * Text editor implementation.
 */
 class TextEditor extends Editor {
    public TextEditor(String name) {
        super(name);
    }
}

/**
 * Image editor implementation.
 */
 class ImageEditor extends Editor {
    public ImageEditor(String name) {
        super(name);
    }
}

/**
 * Video editor implementation.
 */
 class VideoEditor extends Editor {
    public VideoEditor(String name) {
        super(name);
    }
}

/**
 * Represents a file system managing documents and editors.
 */
 class FileSystem {
    private List<Document> documents = new ArrayList<>();
    private List<Editor> editors = new ArrayList<>();
    private static final List<String> EDITOR_TYPES = Arrays.asList("TextEditor", "ImageEditor", "VideoEditor");

    public FileSystem() {
        // Initialize with default editors
        editors.add(new TextEditor("TextEditor"));
        editors.add(new ImageEditor("ImageEditor"));
        editors.add(new VideoEditor("VideoEditor"));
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
        return Collections.unmodifiableList(editors);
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
     * The average is computed for documents that have an editor of the given type. 
     * If there are no documents for a particular editor type, the average for that type is 0.
     * @return A map where the key is the editor type (as a String) and the value is the average document size for that editor type.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, List<Integer>> sizeMap = new HashMap<>();
        
        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor != null) {
                String editorType = editor.getClass().getSimpleName();
                if (EDITOR_TYPES.contains(editorType)) {
                    sizeMap.computeIfAbsent(editorType, k -> new ArrayList<>()).add(doc.getSize());
                }
            }
        }

        Map<String, Float> result = new HashMap<>();
        for (String type : EDITOR_TYPES) {
            List<Integer> sizes = sizeMap.getOrDefault(type, Collections.emptyList());
            if (sizes.isEmpty()) {
                result.put(type, 0.0f);
            } else {
                float avg = (float) sizes.stream().mapToInt(Integer::intValue).average().orElse(0.0);
                result.put(type, avg);
            }
        }
        
        return result;
    }

    /**
     * Count the number of documents that were created after the specified date.
     * @param date The date to compare against. If a document's creation date is after this date, it is counted.
     * @return The count of documents created after the specified date.
     * @throws NullPointerException if the date is null.
     */
    public int countDocumentsAfterDate(Date date) {
        if (date == null) {
            throw new NullPointerException("Date parameter must not be null");
        }
        int count = 0;
        for (Document doc : documents) {
            if (doc.getCreateDate() != null && doc.getCreateDate().after(date)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Count the number of documents for each editor type (TextEditor, ImageEditor, VideoEditor).
     * Only documents that have an editor assigned are counted. 
     * If there are no documents for a particular editor type, the count for that type is 0.
     * @return A map where the key is the editor type (as a String) and the value is the count of documents for that editor type.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> countMap = new HashMap<>();
        for (String type : EDITOR_TYPES) {
            countMap.put(type, 0);
        }
        
        for (Document doc : documents) {
            Editor editor = doc.getEditor();
            if (editor != null) {
                String editorType = editor.getClass().getSimpleName();
                if (countMap.containsKey(editorType)) {
                    countMap.put(editorType, countMap.get(editorType) + 1);
                }
            }
        }
        
        return countMap;
    }

    /**
     * Retrieve the distinct names of all authors whose documents are edited with the specified editor.
     * @param editor The editor to match. Only documents that have this editor (by reference) are considered.
     * @return A list of distinct author names. If no documents are found for the specified editor, an empty list is returned.
     * @throws NullPointerException if editor is null.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        if (editor == null) {
            throw new NullPointerException("Editor parameter must not be null");
        }
        return documents.stream()
                         .filter(doc -> editor.equals(doc.getEditor()))
                         .map(Document::getAuthor)
                         .distinct()
                         .collect(Collectors.toList());
    }
}