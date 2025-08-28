/**
 * Represents an editor in the file system. This is an abstract class with specific implementations for each editor type.
 */
abstract class Editor {
    private String name;

    /**
     * Constructs an Editor with the specified name.
     * @param name The name of the editor.
     */
    public Editor(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the editor.
     * @return The editor's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the editor.
     * @param name The new name for the editor.
     */
    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a Text Editor.
 */
class TextEditor extends Editor {
    /**
     * Constructs a TextEditor with the specified name.
     * @param name The name of the text editor.
     */
    public TextEditor(String name) {
        super(name);
    }
}

/**
 * Represents an Image Editor.
 */
class ImageEditor extends Editor {
    /**
     * Constructs an ImageEditor with the specified name.
     * @param name The name of the image editor.
     */
    public ImageEditor(String name) {
        super(name);
    }
}

/**
 * Represents a Video Editor.
 */
class VideoEditor extends Editor {
    /**
     * Constructs a VideoEditor with the specified name.
     * @param name The name of the video editor.
     */
    public VideoEditor(String name) {
        super(name);
    }
}

/**
 * Represents a document in the file system. It contains metadata such as name, creation date, author, size, and the assigned editor.
 */
class Document {
    private String name;
    private Date createDate;
    private String author;
    private int size;
    private Editor editor;

    /**
     * Gets the name of the document.
     * @return The document's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the document.
     * @param name The new name for the document.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the creation date of the document.
     * @return The document's creation date.
     */
    public Date getCreateDate() {
        return createDate;
    }

    /**
     * Sets the creation date of the document.
     * @param createDate The new creation date for the document.
     */
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    /**
     * Gets the author of the document.
     * @return The document's author.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author of the document.
     * @param author The new author for the document.
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Gets the size of the document.
     * @return The document's size.
     */
    public int getSize() {
        return size;
    }

    /**
     * Sets the size of the document.
     * @param size The new size for the document.
     */
    public void setSize(int size) {
        this.size = size;
    }

    /**
     * Gets the editor assigned to the document.
     * @return The document's editor.
     */
    public Editor getEditor() {
        return editor;
    }

    /**
     * Sets the editor for the document.
     * @param editor The new editor for the document.
     */
    public void setEditor(Editor editor) {
        this.editor = editor;
    }
}

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

/**
 * Represents the file system that manages documents and editors. It provides methods to add/remove documents, list documents, and perform various computations.
 */
class FileSystem {
    private List<Document> documents;
    private List<Editor> editors;

    /**
     * Constructs a FileSystem with initial lists for documents and editors.
     */
    public FileSystem() {
        this.documents = new ArrayList<>();
        this.editors = new ArrayList<>();
    }

    /**
     * Adds a document to the file system.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        this.documents.add(doc);
    }

    /**
     * Removes a document from the file system.
     * @param doc The document to be removed.
     */
    public void removeDocument(Document doc) {
        this.documents.remove(doc);
    }

    /**
     * Lists all documents in the file system.
     * @return A list of all documents.
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @return The sum of all document sizes, or 0 if there are no documents.
     */
    public int calculateTotalDocumentSize() {
        int total = 0;
        for (Document doc : documents) {
            total += doc.getSize();
        }
        return total;
    }

    /**
     * Computes the average document size for each editor type in the file system.
     * @return A map where the key is the editor's name and the value is the average size.
     * If an editor has no documents, the average is 0.0f.
     */
    public Map<String, Float> findAverageSizePerEditor() {
        Map<String, Float> averages = new HashMap<>();
        for (Editor editor : editors) {
            float sum = 0;
            int count = 0;
            for (Document doc : documents) {
                if (doc.getEditor() != null && doc.getEditor().getName().equals(editor.getName())) {
                    sum += doc.getSize();
                    count++;
                }
            }
            if (count > 0) {
                averages.put(editor.getName(), sum / count);
            } else {
                averages.put(editor.getName(), 0.0f);
            }
        }
        return averages;
    }

    /**
     * Counts the number of documents created after the specified date.
     * @param date The date to compare against.
     * @return The number of documents created after the specified date.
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
     * Counts the number of documents for each editor type in the file system.
     * @return A map where the key is the editor's name and the value is the count of documents.
     */
    public Map<String, Integer> countDocumentsPerEditorType() {
        Map<String, Integer> counts = new HashMap<>();
        for (Editor editor : editors) {
            int count = 0;
            for (Document doc : documents) {
                if (doc.getEditor() != null && doc.getEditor().getName().equals(editor.getName())) {
                    count++;
                }
            }
            counts.put(editor.getName(), count);
        }
        return counts;
    }

    /**
     * Retrieves the names of all authors whose documents are edited with the specified editor.
     * @param editor The editor to filter documents by.
     * @return A list of unique author names.
     */
    public List<String> getAuthorsByEditor(Editor editor) {
        Set<String> authors = new HashSet<>();
        String editorName = editor.getName();
        for (Document doc : documents) {
            if (doc.getEditor() != null && doc.getEditor().getName().equals(editorName)) {
                authors.add(doc.getAuthor());
            }
        }
        return new ArrayList<>(authors);
    }

    /**
     * Adds an editor to the file system.
     * @param editor The editor to be added.
     */
    public void addEditor(Editor editor) {
        this.editors.add(editor);
    }
}