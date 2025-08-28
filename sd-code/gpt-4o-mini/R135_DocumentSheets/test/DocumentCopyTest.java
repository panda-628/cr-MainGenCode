import static org.junit.Assert.*;
import org.junit.Test;
public class DocumentCopyTest {

    @Test
    public void testCopySelectedRectangle() {
        // Test Case 1: Copy Selected Rectangle
        // SetUp: Create Document with Sheet1, Sheet2 and add Rectangle R1 to Sheet1
        Document doc = new Document();
        Sheet sheet1 = new Sheet();
        Sheet sheet2 = new Sheet();
        doc.addSheet(sheet1);
        doc.addSheet(sheet2);

        Rectangle rectangleR1 = new Rectangle();
        doc.addDataToSheet(rectangleR1, sheet1);

        // Action: Select R1
        assertTrue("Failed to select Rectangle R1", doc.selectGeoObject(sheet1, rectangleR1));
        // Action: Copy R1
        boolean copyResult = doc.copyGeoObject(sheet1, rectangleR1);

        // Assertions
        assertTrue("Copy operation on selected object R1 failed", copyResult);
        assertEquals("Clipboard does not contain the copied object R1", rectangleR1, doc.getClipboard());
    }

    @Test
    public void testAttemptCopyUnselected() {
        // Test Case 2: Attempt Copy Unselected
        // SetUp: Create Document with Sheet1 having Circle C1
        Document doc = new Document();
        Sheet sheet1 = doc.getSheets().get(0); // default sheet
        Circle circleC1 = new Circle();
        doc.addDataToSheet(circleC1, sheet1);

        // Action: Attempt to copy C1 without selecting it
        boolean copyResult = doc.copyGeoObject(sheet1, circleC1);

        // Assertions
        assertFalse("Copy operation should fail for unselected Circle C1", copyResult);
        assertNull("Clipboard should remain empty after copy attempt of unselected object", doc.getClipboard());
    }

    @Test
    public void testCopyFromMultipleSelectedObjects() {
        // Test Case 3: Copy from Multiple Selected Objects
        // SetUp: Create Document with Sheet1 containing Rectangle R1 and Circle C1
        Document doc = new Document();
        Sheet sheet1 = new Sheet();
        Sheet sheet2 = new Sheet();
        doc.addSheet(sheet1);
        doc.addSheet(sheet2);

        Rectangle rectangleR1 = new Rectangle();
        Circle circleC1 = new Circle();
        doc.addDataToSheet(rectangleR1, sheet1);
        doc.addDataToSheet(circleC1, sheet1);

        // Action: Select R1
        assertTrue("Failed to select Rectangle R1", doc.selectGeoObject(sheet1, rectangleR1));
        // Action: Copy R1
        boolean copyResult = doc.copyGeoObject(sheet1, rectangleR1);

        // Assertions
        assertTrue("Copy operation on selected object R1 failed", copyResult);
        assertEquals("Clipboard does not contain the copied object R1", rectangleR1, doc.getClipboard());
    }

    @Test
    public void testCopyAfterSelectionChange() {
        // Test Case 4: Copy After Selection Change
        // SetUp: Create Document with Sheet2 containing Rectangle R2
        Document doc = new Document();
        Sheet sheet2 = new Sheet();
        doc.addSheet(sheet2);

        Rectangle rectangleR2 = new Rectangle();
        doc.addDataToSheet(rectangleR2, sheet2);

        // Action: Attempt to copy R2 without selecting it
        boolean copyResult = doc.copyGeoObject(sheet2, rectangleR2);

        // Assertions
        assertFalse("Copy operation on unselected object R2 should fail", copyResult);
        assertNull("Clipboard should remain empty after copy attempt of unselected object", doc.getClipboard());
    }

    @Test
    public void testCopyNonExistentObject() {
        // Test Case 5: Copy Non-existent Object
        // SetUp: Create two Documents D1 with sheet1 and D2 with sheet2
        Document doc1 = new Document();
        Document doc2 = new Document();
        Sheet sheet1 = doc1.getSheets().get(0); // default sheet in D1
        Sheet sheet2 = doc2.getSheets().get(0); // default sheet in D2

        Rectangle ghost = new Rectangle();
        doc1.addDataToSheet(ghost, sheet1);

        // Action: Attempt to copy "ghost" object from doc2 (non-existent case)
        boolean copyResult = doc2.copyGeoObject(sheet2, ghost);

        // Assertions
        assertFalse("Copy operation of non-existent object 'Ghost' should fail", copyResult);
        assertNull("Clipboard should remain empty after copy attempt of non-existent object", doc2.getClipboard());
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