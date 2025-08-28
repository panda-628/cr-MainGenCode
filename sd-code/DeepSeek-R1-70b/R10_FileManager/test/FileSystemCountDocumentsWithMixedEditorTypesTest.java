import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
public class FileSystemCountDocumentsWithMixedEditorTypesTest {

    @Test
    public void testCase1_CountDocumentsWithMixedEditorTypes() {
        FileSystem fileSystem = new FileSystem();
        TextEditor textEditor = new TextEditor();
        ImageEditor imageEditor = new ImageEditor();
        VideoEditor videoEditor = new VideoEditor();

        Document doc1 = new Document("Report.docx", new Date(), "Alice", 1200, textEditor);
        Document doc2 = new Document("Image.png", new Date(), "Bob", 15000, imageEditor);
        Document doc3 = new Document("Video.mp4", new Date(), "Charlie", 50000, videoEditor);

        fileSystem.addDocument(doc1);
        fileSystem.addDocument(doc2);
        fileSystem.addDocument(doc3);

        Map<String, Integer> docCount = fileSystem.countDocumentsPerEditorType();

        assertEquals("TextEditor document count mismatch", 1, (int) docCount.get("TextEditor"));
        assertEquals("ImageEditor document count mismatch", 1, (int) docCount.get("ImageEditor"));
        assertEquals("VideoEditor document count mismatch", 1, (int) docCount.get("VideoEditor"));
    }

    @Test
    public void testCase2_CountDocumentsWithSingleEditorType() {
        FileSystem fileSystem = new FileSystem();
        TextEditor textEditor = new TextEditor();

        Document doc1 = new Document("Essay.docx", new Date(), "Alice", 1200, textEditor);
        Document doc2 = new Document("Notes.txt", new Date(), "Bob", 800, textEditor);

        fileSystem.addDocument(doc1);
        fileSystem.addDocument(doc2);

        Map<String, Integer> docCount = fileSystem.countDocumentsPerEditorType();

        assertEquals("TextEditor document count mismatch", 2, (int) docCount.get("TextEditor"));
        assertEquals("ImageEditor document count mismatch", 0, (int) docCount.getOrDefault("ImageEditor", 0));
        assertEquals("VideoEditor document count mismatch", 0, (int) docCount.getOrDefault("VideoEditor", 0));
    }

    @Test
    public void testCase3_CountDocumentsAfterRemoval() {
        FileSystem fileSystem = new FileSystem();
        ImageEditor imageEditor = new ImageEditor();
        VideoEditor videoEditor = new VideoEditor();
        TextEditor textEditor = new TextEditor();

        Document doc1 = new Document("Image1.png", new Date(), "Alice", 15000, imageEditor);
        Document doc2 = new Document("Video1.mp4", new Date(), "Bob", 50000, videoEditor);
        Document doc3 = new Document("Text1.docx", new Date(), "Charlie", 1200, textEditor);

        fileSystem.addDocument(doc1);
        fileSystem.addDocument(doc2);
        fileSystem.addDocument(doc3);

        fileSystem.removeDocument(doc1);

        Map<String, Integer> docCount = fileSystem.countDocumentsPerEditorType();

        assertEquals("TextEditor document count mismatch", 1, (int) docCount.get("TextEditor"));
        assertEquals("ImageEditor document count mismatch", 0, (int) docCount.getOrDefault("ImageEditor", 0));
        assertEquals("VideoEditor document count mismatch", 1, (int) docCount.get("VideoEditor"));
    }

    @Test
    public void testCase4_CountDocumentsWithNoEditors() {
        FileSystem fileSystem = new FileSystem();

        Map<String, Integer> docCount = fileSystem.countDocumentsPerEditorType();

        assertEquals("TextEditor document count mismatch", 0, (int) docCount.getOrDefault("TextEditor", 0));
        assertEquals("ImageEditor document count mismatch", 0, (int) docCount.getOrDefault("ImageEditor", 0));
        assertEquals("VideoEditor document count mismatch", 0, (int) docCount.getOrDefault("VideoEditor", 0));
    }

    @Test
    public void testCase5_CountDocumentsWithAllEditorsUsed() {
        FileSystem fileSystem = new FileSystem();
        TextEditor textEditor = new TextEditor();
        ImageEditor imageEditor = new ImageEditor();
        VideoEditor videoEditor = new VideoEditor();

        Document doc1 = new Document("Doc1.txt", new Date(), "Alice", 1200, textEditor);
        Document doc2 = new Document("Pic1.jpg", new Date(), "Bob", 15000, imageEditor);
        Document doc3 = new Document("Clip1.mpg", new Date(), "Charlie", 50000, videoEditor);
        Document doc4 = new Document("Doc2.txt", new Date(), "Dave", 800, textEditor);

        fileSystem.addDocument(doc1);
        fileSystem.addDocument(doc2);
        fileSystem.addDocument(doc3);
        fileSystem.addDocument(doc4);

        Map<String, Integer> docCount = fileSystem.countDocumentsPerEditorType();

        assertEquals("TextEditor document count mismatch", 2, (int) docCount.get("TextEditor"));
        assertEquals("ImageEditor document count mismatch", 1, (int) docCount.get("ImageEditor"));
        assertEquals("VideoEditor document count mismatch", 1, (int) docCount.get("VideoEditor"));
    }
}

/*
 * compile_result:
 * 
 * 
 * 
 * run_result:
 * JUnit version 4.13.2
 * .....
 * Time: 0.012
 * 
 * OK (5 tests)
 * 
 * 
 */