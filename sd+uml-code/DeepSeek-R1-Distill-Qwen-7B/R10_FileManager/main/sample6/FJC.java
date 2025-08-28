import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

 class FileSystem {
    private List<Document> documents = new ArrayList<>();

    /**
     * Represents a file system containing documents.
     */
    public FileSystem() {
        // No constructor specified
    }

    /**
     * Adds a new document to the system.
     * @param doc the document to add
     * @throws NullPointerException if doc is null
     * @return the current instance
     */
    public FileSystem addDocument(Document doc) {
        if (doc != null) {
            this.documents.add(doc);
        }
        return this;
    }

    /**
     * Removes a document from the system.
     * @param doc the document to remove
     * @throws NullPointerException if doc is null or not found
     * @return the current instance
     */
    public FileSystem removeDocument(Document doc) {
        if (doc != null && this.documents.contains(doc)) {
            this.documents.remove(doc);
        }
        return this;
    }

    /**
     * Returns the list of documents in the system.
     * @param list the list to modify
     * @return a copy of the list
     */
    public List<Document> listDocuments() {
        return new ArrayList<>(this.documents);
    }

    /**
     * Calculates the total size of all documents in the file system.
     * @param totalSize the total size
     * @return true if calculated, false otherwise
     */
    public boolean calculateTotalDocumentSize() {
        int total = 0;
        for (Document doc : this.documents) {
            total += doc.getSize();
        }
        return true;
    }

    /**
     * Computes the average size of documents for each editor.
     * @param averageSizePerEditor the map to populate
     * @param editorName the name of the editor
     * @param averageSize the average size for the editor
     */
    public void findAverageSizePerEditor(Map<String, Float> averageSizePerEditor) {
        Map<String, Float> averages = new HashMap<>();
        if (this.documents.isEmpty()) {
            return averages;
        }
        Set<Editor> uniqueEditors = new HashSet<>();
        for (Document doc : this.documents) {
            uniqueEditors.add(doc.getEditor());
        }
        for (Editor editor : uniqueEditors) {
            List<Document> editorDocs = new ArrayList<>();
            for (Document doc : this.documents) {
                if (doc.getEditor() == editor) {
                    editorDocs.add(doc);
                }
            }
            float average = calculateAverageSize(editorDocs);
            averages.put(editor.getName(), average);
        }
        averageSizePerEditor.putAll(averages);
    }

    private void calculateAverageSize() {
        if (this.documents.isEmpty()) {
            return;
        }
        int sum = 0;
        for (Document doc : this.documents) {
            sum += doc.getSize();
        }
        float average = (float) sum / this.documents.size();
    }

    /**
     * Counts the number of documents per editor.
     * @param countPerEditor the map to populate
     * @param editorName the name of the editor
     * @param count the number of documents
     */
    public void countDocumentsPerEditor(Map<String, Integer> countPerEditor) {
        Map<String, Integer> counts = new HashMap<>();
        if (this.documents.isEmpty()) {
            return counts;
        }
        Set<Editor> uniqueEditors = new HashSet<>();
        for (Document doc : this.documents) {
            uniqueEditors.add(doc.getEditor());
        }
        for (Editor editor : uniqueEditors) {
            int count = 0;
            for (Document doc : this.documents) {
                if (doc.getEditor() == editor) {
                    count++;
                }
            }
            counts.put(editor.getName(), count);
        }
        countPerEditor.putAll(counts);
    }

    /**
     * Counts the number of documents per date added.
     * @param countPerDate the map to populate
     * @param date the date
     * @param count the number of documents
     */
    public void countDocumentsPerDate(Map<Date, Integer> countPerDate) {
        Map<Date, Integer> counts = new HashMap<>();
        if (this.documents.isEmpty()) {
            return counts;
        }
        for (Document doc : this.documents) {
            Date date = doc.getCreateDate();
            counts.put(date, counts.getOrDefault(date, 0) + 1);
        }
        countPerDate.putAll(counts);
    }

    /**
     * Retrieves the names of all authors for each editor.
     * @param names the map to populate
     * @param editorName the name of the editor
     * @param names the list of authors
     */
    public void getAuthorsByEditor(List<List<String>> names) {
        List<List<String>> authorList = new ArrayList<>();
        if (this.documents.isEmpty()) {
            return authorList;
        }
        Set<Editor> uniqueEditors = new HashSet<>();
        for (Document doc : this.documents) {
            uniqueEditors.add(doc.getEditor());
        }
        for (Editor editor : uniqueEditors) {
            List<Document> editorDocs = new ArrayList<>();
            for (Document doc : this.documents) {
                if (doc.getEditor() == editor) {
                    editorDocs.add(doc);
                }
            }
            List<String> authorNames = new ArrayList<>();
            for (Document doc : editorDocs) {
                authorNames.add(doc.getAuthor());
            }
            authorList.add(authorNames);
        }
        names.addAll(authorList);
    }
}

/**
 * Represents a document with attributes name, creation date, author, and size.
 */
 class Document {
    private String name;
    private String create_date;
    private String author;
    private int size;

    public Document(String name, String create_date, String author, int size) {
        this.name = name;
        this.create_date = create_date;
        this.author = author;
        this.size = size;
    }

    /**
     * Retrieves the name of the document.
     * @param name the name to return
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Retrieves the creation date of the document.
     * @param date the date to return
     */
    @Override
    public String getCreateDate() {
        return create_date;
    }

    /**
     * Retrieves the author of the document.
     * @param author the author to return
     */
    @Override
    public String getAuthor() {
        return author;
    }

    /**
     * Retrieves the size of the document.
     * @param size the size to return
     */
    @Override
    public int getSize() {
        return size;
    }
}