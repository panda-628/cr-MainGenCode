/**
 * Represents a Document in the file system.
 */
class Document {
    private String name;
    private Date creationDate;
    private int size;

    // Getter and setter methods
    // ...

    /**
     * Calculate the total size of all documents in the file system.
     * 
     * @return The sum of all document sizes. Return 0 if there is no document.
     */
public Document() {
    }
    public static int calculateTotalSize() {
        int totalSize = 0;
        for (Document document : documents) {
            totalSize += document.getSize();
        }
        return totalSize;
    }
}

/**
 * Represents an Editor for creating and managing documents.
 */
class Editor {
    private String name;

    // Getter and setter methods
    // ...

    /**
     * Retrieve the names of all authors whose documents are edited with a specified
     * editor in the file system.
     * 
     * @param editor    The specified editor
     * @param documents The list of documents in the file system
     * @return The names of all authors whose documents are edited with the
     *         specified editor
     */
public Editor() {
    }
    public static List<String> getAuthorsForEditor(String editor, List<Document> documents) {
        List<String> authors = new ArrayList<>();
        for (Document document : documents) {
            if (document.getEditor().equals(editor)) {
                authors.add(document.getAuthor());
            }
        }
        return authors;
    }
}

/**
 * Represents a Text Editor for creating and managing text documents.
 */
class TextEditor extends Editor {
    // Additional methods and fields specific to TextEditor
    // ...
public TextEditor() {
    }
}

/**
 * Represents an Image Editor for creating and managing image documents.
 */
class ImageEditor extends Editor {
    // Additional methods and fields specific to ImageEditor
    // ...
public ImageEditor() {
    }
}

/**
 * Represents a Video Editor for creating and managing video documents.
 */
class VideoEditor extends Editor {
    // Additional methods and fields specific to VideoEditor
    // ...
public VideoEditor() {
    }
}