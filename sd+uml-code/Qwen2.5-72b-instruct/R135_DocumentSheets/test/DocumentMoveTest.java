import static org.junit.Assert.*;
import org.junit.Test;
import java.util.List;
public class DocumentMoveTest {

    @Test
    public void testMoveExistingCircle() {
        // SetUp
        Document document = new Document();
        Sheet sourceSheet = document.getSheets().get(0); // default sheet
        Sheet targetSheet = new Sheet();
        document.addSheet(targetSheet);

        Circle circle = new Circle();
        document.addDataToSheet(circle, sourceSheet);

        // Action
        boolean result = document.moveData(sourceSheet, targetSheet, circle);

        // Assertions
        assertTrue("Move should succeed", result);
        assertEquals("Source sheet should be empty", 0, sourceSheet.getAllData().size());
        assertEquals("Target sheet should have 1 item", 1, targetSheet.getAllData().size());
        assertSame("Target sheet should contain the circle", circle, targetSheet.getAllData().get(0));
    }

    @Test
    public void testMoveNonExistentObject() {
        // SetUp
        Document document = new Document();
        Sheet sheet = document.getSheets().get(0); // default sheet
        Sheet targetSheet = new Sheet();
        document.addSheet(targetSheet);

        Circle ghostCircle = new Circle(); // Not added to any sheet

        // Action
        boolean result = document.moveData(sheet, targetSheet, ghostCircle);

        // Assertions
        assertFalse("Move should fail for non-existent object", result);
        assertEquals("Source sheet should remain empty", 0, sheet.getAllData().size());
        assertEquals("Target sheet should remain empty", 0, targetSheet.getAllData().size());
    }

    @Test
    public void testMoveItemFromFullSheet() {
        // SetUp
        Document document = new Document();
        Sheet fullSheet = document.getSheets().get(0); // default sheet
        Sheet destSheet = new Sheet();
        document.addSheet(destSheet);

        Rectangle rect1 = new Rectangle();
        Circle circle1 = new Circle();
        Text text1 = new Text();

        document.addDataToSheet(rect1, fullSheet);
        document.addDataToSheet(circle1, fullSheet);
        document.addDataToSheet(text1, fullSheet);

        // Action
        boolean result = document.moveData(fullSheet, destSheet, circle1);

        // Assertions
        assertTrue("Move should succeed", result);
        assertEquals("Full sheet should have 2 items", 2, fullSheet.getAllData().size());
        assertTrue("Full sheet should contain rect1", fullSheet.getAllData().contains(rect1));
        assertTrue("Full sheet should contain text1", fullSheet.getAllData().contains(text1));
        assertEquals("Dest sheet should have 1 item", 1, destSheet.getAllData().size());
        assertSame("Dest sheet should contain circle1", circle1, destSheet.getAllData().get(0));
    }

    @Test
    public void testMoveToNonExistentTargetSheet() {
        // SetUp
        Document document = new Document();
        Sheet validSheet = document.getSheets().get(0); // default sheet

        Rectangle rect1 = new Rectangle();
        Text text1 = new Text();

        document.addDataToSheet(rect1, validSheet);
        document.addDataToSheet(text1, validSheet);

        Sheet invalidSheet = new Sheet(); // Not added to document

        // Action
        boolean result = document.moveData(validSheet, invalidSheet, rect1);

        // Assertions
        assertFalse("Move should fail for non-existent target sheet", result);
        assertEquals("Valid sheet should have 2 items", 2, validSheet.getAllData().size());
        assertTrue("Valid sheet should contain rect1", validSheet.getAllData().contains(rect1));
        assertTrue("Valid sheet should contain text1", validSheet.getAllData().contains(text1));
        assertEquals("Invalid sheet should be empty", 0, invalidSheet.getAllData().size());
    }

    @Test
    public void testMoveLastRemainingItem() {
        // SetUp
        Document document = new Document();
        Sheet lastSheet = document.getSheets().get(0); // default sheet
        Sheet receiverSheet = new Sheet();
        document.addSheet(receiverSheet);

        Rectangle rect2 = new Rectangle();
        Rectangle rect1 = new Rectangle();
        Rectangle rect3 = new Rectangle();

        document.addDataToSheet(rect2, lastSheet);
        document.addDataToSheet(rect1, receiverSheet);
        document.addDataToSheet(rect3, receiverSheet);

        // Action
        boolean result = document.moveData(receiverSheet, lastSheet, rect1);

        // Assertions
        assertTrue("Move should succeed", result);
        assertEquals("Last sheet should have 2 items", 2, lastSheet.getAllData().size());
        assertTrue("Last sheet should contain rect1", lastSheet.getAllData().contains(rect1));
        assertTrue("Last sheet should contain rect2", lastSheet.getAllData().contains(rect2));
        assertEquals("Receiver sheet should have 1 item", 1, receiverSheet.getAllData().size());
        assertSame("Receiver sheet should contain rect3", rect3, receiverSheet.getAllData().get(0));
    }
}