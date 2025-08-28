import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;

// Assuming necessary imports for Date and other object creation
public class FileSystemRetrieveAuthorsTest {
    // Do not generate @Before public void setUp() {...}

    @Test
    public void testRetrieveAuthorsForTextEditorDocuments() {
        FileSystem fileSystem = new FileSystem();

        Editor textEditor = new TextEditor();
        Editor imageEditor = new ImageEditor();

        Document doc1 = new Document("Report.doc", new Date(2023, 10, 1), "Alice", 100, textEditor);
        Document doc2 = new Document("Essay.doc", new Date(2023, 10, 2), "Bob", 150, textEditor);
        Document doc3 = new Document("Image.png", new Date(2023, 10, 3), "Charlie", 200, imageEditor);

        fileSystem.addDocument(doc1);
        fileSystem.addDocument(doc2);
        fileSystem.addDocument(doc3);

        List<String> authors = fileSystem.getAuthorsByEditor(textEditor);

        assertEquals("Authors mismatch", Arrays.asList("Alice", "Bob"), authors);
    }

    @Test
    public void testRetrieveAuthorsForImageEditorDocuments() {
        FileSystem fileSystem = new FileSystem();

        Editor imageEditor = new ImageEditor();
        Editor videoEditor = new VideoEditor();

        Document doc1 = new Document("Photo.jpg", new Date(2023, 9, 15), "Dave", 250, imageEditor);
        Document doc2 = new Document("Diagram.svg", new Date(2023, 9, 20), "Eve", 300, imageEditor);
        Document doc3 = new Document("Video.mp4", new Date(2023, 9, 25), "Frank", 500000, videoEditor);

        fileSystem.addDocument(doc1);
        fileSystem.addDocument(doc2);
        fileSystem.addDocument(doc3);

        List<String> authors = fileSystem.getAuthorsByEditor(imageEditor);

        assertEquals("Authors mismatch", Arrays.asList("Dave", "Eve"), authors);
    }

    @Test
    public void testNoAuthorsForVideoEditor() {
        FileSystem fileSystem = new FileSystem();

        Editor textEditor = new TextEditor();
        Editor imageEditor = new ImageEditor();
        Editor videoEditor = new VideoEditor();

        Document doc1 = new Document("Document.txt", new Date(2023, 10, 5), "Grace", 50, textEditor);
        Document doc2 = new Document("Drawing.png", new Date(2023, 10, 6), "Heidi", 80, imageEditor);

        fileSystem.addDocument(doc1);
        fileSystem.addDocument(doc2);

        List<String> authors = fileSystem.getAuthorsByEditor(videoEditor);

        assertEquals("Authors list should be empty", Collections.emptyList(), authors);
    }

    @Test
    public void testRetrievingAuthorsFromMixedEditorDocuments() {
        FileSystem fileSystem = new FileSystem();

        Editor textEditor = new TextEditor();
        Editor imageEditor = new ImageEditor();
        Editor videoEditor = new VideoEditor();

        Document doc1 = new Document("Notes.txt", new Date(2023, 10, 7), "Ivy", 30, textEditor);
        Document doc2 = new Document("Video.mp4", new Date(2023, 10, 8), "Jack", 400000, videoEditor);
        Document doc3 = new Document("Image.JPG", new Date(2023, 10, 9), "Kathy", 120, imageEditor);

        fileSystem.addDocument(doc1);
        fileSystem.addDocument(doc2);
        fileSystem.addDocument(doc3);

        List<String> authors = fileSystem.getAuthorsByEditor(textEditor);

        assertEquals("Authors mismatch", Arrays.asList("Ivy"), authors);
    }

    @Test
    public void testMultipleAuthorsForSingleDocumentType() {
        FileSystem fileSystem = new FileSystem();

        Editor imageEditor = new ImageEditor();
        Editor textEditor = new TextEditor();

        Document doc1 = new Document("Portfolio.jpg", new Date(2023, 9, 30), "Leo", 600, imageEditor);
        Document doc2 = new Document("Banner.png", new Date(2023, 10, 1), "Mona", 300, imageEditor);
        Document doc3 = new Document("Presentation.ppt", new Date(2023, 10, 2), "Nina", 150, textEditor);

        fileSystem.addDocument(doc1);
        fileSystem.addDocument(doc2);
        fileSystem.addDocument(doc3);

        List<String> authors = fileSystem.getAuthorsByEditor(imageEditor);

        assertEquals("Authors mismatch", Arrays.asList("Leo", "Mona"), authors);
    }
}

/*
 * compile_result:
 * 注: D:\eclipse-workshop\testCase\src\test\java\FileSystemTest.java使用或覆盖了已过时的
 * API。
 * 注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
 * 
 * 
 * 
 * run_result:
 * JUnit version 4.13.2
 * .....
 * Time: 0.018
 * 
 * OK (5 tests)
 * 
 * 
 */