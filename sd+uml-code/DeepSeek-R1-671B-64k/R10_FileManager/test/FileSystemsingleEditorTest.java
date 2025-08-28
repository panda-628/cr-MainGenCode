import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;

// Test class for checking average document size calculation by editor
public class FileSystemsingleEditorTest {

    @Test
    public void tc1_singleEditorWithMultipleDocuments() {
        // Set up
        FileSystem fileSystem = new FileSystem();
        TextEditor textEditor = new TextEditor();

        Document doc1 = new Document("Report", new Date(), "Author1", 150, textEditor);
        Document doc2 = new Document("Essay", new Date(), "Author2", 200, textEditor);
        Document doc3 = new Document("Proposal", new Date(), "Author3", 250, textEditor);

        fileSystem.addDocument(doc1);
        fileSystem.addDocument(doc2);
        fileSystem.addDocument(doc3);

        // Testing: findAverageSizePerEditor()
        Map<String, Float> averageSizeMap = fileSystem.findAverageSizePerEditor();

        // Assertions
        assertEquals("Average size for TextEditor mismatch", 200.0f, averageSizeMap.get(textEditor.getName()), 0.01f);
    }

    @Test
    public void tc2_noDocumentsForAnEditor() {
        // Set up
        FileSystem fileSystem = new FileSystem();
        ImageEditor imageEditor = new ImageEditor();

        // No documents added for ImageEditor

        // Testing: findAverageSizePerEditor()
        Map<String, Float> averageSizeMap = fileSystem.findAverageSizePerEditor();

        // Assertions
        assertEquals("Average size for ImageEditor mismatch when no documents are present", 0.0f,
                averageSizeMap.getOrDefault(imageEditor.getName(), 0.0f), 0.01f);
    }

    @Test
    public void tc3_editorWithDocumentsOfVaryingSizes() {
        // Set up
        FileSystem fileSystem = new FileSystem();
        VideoEditor videoEditor = new VideoEditor();

        Document doc1 = new Document("Video1", new Date(), "Author1", 500, videoEditor);
        Document doc2 = new Document("Video2", new Date(), "Author2", 1000, videoEditor);
        Document doc3 = new Document("Video3", new Date(), "Author3", 750, videoEditor);
        Document doc4 = new Document("Video4", new Date(), "Author4", 300, videoEditor);

        fileSystem.addDocument(doc1);
        fileSystem.addDocument(doc2);
        fileSystem.addDocument(doc3);
        fileSystem.addDocument(doc4);

        // Testing: findAverageSizePerEditor()
        Map<String, Float> averageSizeMap = fileSystem.findAverageSizePerEditor();

        // Assertions
        assertEquals("Average size for VideoEditor mismatch", 637.5f, averageSizeMap.get(videoEditor.getName()), 0.01f);
    }

    @Test
    public void tc4_multipleEditorsWithDocumentDistribution() {
        // Set up
        FileSystem fileSystem = new FileSystem();
        TextEditor textEditor = new TextEditor();
        ImageEditor imageEditor = new ImageEditor();
        VideoEditor videoEditor = new VideoEditor();

        fileSystem.addDocument(new Document("TextDoc1", new Date(), "Author1", 100, textEditor));
        fileSystem.addDocument(new Document("TextDoc2", new Date(), "Author2", 200, textEditor));
        fileSystem.addDocument(new Document("ImageDoc1", new Date(), "Author3", 1024, imageEditor));
        fileSystem.addDocument(new Document("ImageDoc2", new Date(), "Author4", 1536, imageEditor));
        fileSystem.addDocument(new Document("ImageDoc3", new Date(), "Author5", 512, imageEditor));
        fileSystem.addDocument(new Document("VideoDoc1", new Date(), "Author6", 2048, videoEditor));

        // Testing: findAverageSizePerEditor()
        Map<String, Float> averageSizeMap = fileSystem.findAverageSizePerEditor();

        // Assertions
        assertEquals("Average size for TextEditor mismatch", 150.0f, averageSizeMap.get(textEditor.getName()), 0.01f);
        assertEquals("Average size for ImageEditor mismatch", 1024.0f, averageSizeMap.get(imageEditor.getName()),
                0.01f);
        assertEquals("Average size for VideoEditor mismatch", 2048.0f, averageSizeMap.get(videoEditor.getName()),
                0.01f);
    }

    @Test
    public void tc5_largeNumberOfDocumentsForOneEditor() {
        // Set up
        FileSystem fileSystem = new FileSystem();
        TextEditor textEditor = new TextEditor();

        for (int i = 0; i < 100; i++) {
            fileSystem.addDocument(new Document("Doc" + i, new Date(), "Author" + i, 10, textEditor));
        }

        // Testing: findAverageSizePerEditor()
        Map<String, Float> averageSizeMap = fileSystem.findAverageSizePerEditor();

        // Assertions
        assertEquals("Average size for TextEditor with many documents mismatch", 10.0f,
                averageSizeMap.get(textEditor.getName()), 0.01f);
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
 * Time: 0.021
 * 
 * OK (5 tests)
 * 
 * 
 */