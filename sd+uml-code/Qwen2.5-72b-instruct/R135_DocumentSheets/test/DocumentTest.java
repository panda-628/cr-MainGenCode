import static org.junit.Assert.*;
import org.junit.Test;
import java.util.List;
public class DocumentTest {

    // Test case 1: Valid Circle Addition
    @Test
    public void testValidCircleAddition() {
        // SetUp
        Document document = new Document();
        Sheet geometrySheet = new Sheet();
        document.addSheet(geometrySheet);
        Circle circle = new Circle();

        // Action
        boolean result = document.addDataToSheet(circle, geometrySheet);

        // Assertions
        assertTrue("Circle should be added to the sheet", result);
        assertEquals("Sheet should contain one object", 1, geometrySheet.getAllData().size());
        assertSame("First object in sheet should be the circle", circle, geometrySheet.getAllData().get(0));
    }

    // Test case 2: Valid Rectangle Addition
    @Test
    public void testValidRectangleAddition() {
        // SetUp
        Document document = new Document();
        Sheet shapesSheet = new Sheet();
        document.addSheet(shapesSheet);
        Rectangle rectangle = new Rectangle();

        // Action
        boolean result = document.addDataToSheet(rectangle, shapesSheet);

        // Assertions
        assertTrue("Rectangle should be added to the sheet", result);
        assertEquals("Sheet should contain one object", 1, shapesSheet.getAllData().size());
        assertSame("First object in sheet should be the rectangle", rectangle, shapesSheet.getAllData().get(0));
    }

    // Test case 3: Duplicate Text Addition
    @Test
    public void testDuplicateTextAddition() {
        // SetUp
        Document document = new Document();
        Sheet textSheet = new Sheet();
        document.addSheet(textSheet);
        Text text1 = new Text();
        document.addDataToSheet(text1, textSheet);

        // Action
        boolean result = document.addDataToSheet(text1, textSheet);

        // Assertions
        assertFalse("Adding duplicate text should return false", result);
        assertEquals("Sheet should only contain one text", 1, textSheet.getAllData().size());
        assertSame("Sheet should contain original text", text1, textSheet.getAllData().get(0));
    }

    // Test case 4: Multiple Object Addition via Move
    @Test
    public void testMultipleObjectAdditionViaMove() {
        // SetUp
        Document document = new Document();
        Sheet sheet1 = document.getSheets().get(0); // default sheet
        Sheet sheet2 = new Sheet();
        Sheet sheet3 = new Sheet();
        document.addSheet(sheet2);
        document.addSheet(sheet3);

        Text text1 = new Text();
        Rectangle rect1 = new Rectangle();
        Circle circle1 = new Circle();

        document.addDataToSheet(text1, sheet1);
        document.addDataToSheet(rect1, sheet2);
        document.addDataToSheet(circle1, sheet3);

        // Action
        boolean result = document.moveData(sheet3, sheet2, circle1);

        // Assertions
        assertTrue("Move operation should succeed", result);
        assertEquals("Source sheet should be empty", 0, sheet3.getAllData().size());
        assertEquals("Target sheet should have 2 objects", 2, sheet2.getAllData().size());
        assertTrue("Target sheet should contain rectangle", sheet2.getAllData().contains(rect1));
        assertTrue("Target sheet should contain circle", sheet2.getAllData().contains(circle1));
    }

    // Test case 5: Add to Non-existent Sheet
    @Test
    public void testAddToNonExistentSheet() {
        // SetUp
        Document document = new Document();
        Sheet existingSheet = document.getSheets().get(0); // default sheet
        Text text1 = new Text();
        document.addDataToSheet(text1, existingSheet);

        Sheet nonExistentSheet = new Sheet(); // not added to document
        Rectangle rect1 = new Rectangle();

        // Action
        boolean result = document.addDataToSheet(rect1, nonExistentSheet);

        // Assertions
        assertFalse("Adding to non-existent sheet should fail", result);
        assertEquals("Existing sheet should still have 1 item", 1, existingSheet.getAllData().size());
        assertTrue("Non-existent sheet should remain empty", nonExistentSheet.getAllData().isEmpty());
    }
}