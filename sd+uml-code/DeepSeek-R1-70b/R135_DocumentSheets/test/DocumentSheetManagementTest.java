import java.util.List;
import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
public class DocumentSheetManagementTest {
    // Test Case 1: Add Sheet to Document (can't be truly empty)
    @Test
    public void tc1_addSheetToDocument() {
        // SetUp
        Document document = new Document(); // Starts with 1 sheet
        int initialCount = document.getSheets().size();
        Sheet newSheet = new Sheet();

        // Action
        boolean result = document.addSheet(newSheet);

        // Assertions
        assertTrue("Sheet should be added successfully.", result);
        assertEquals("Document should contain one more sheet.",
                initialCount + 1, document.getSheets().size());
    }

    // Test Case 2: Add Multiple Sheets (no maximum limit)
    @Test
    public void tc2_addMultipleSheets() {
        // SetUp
        Document document = new Document();
        int sheetsToAdd = 10;
        int initialCount = document.getSheets().size();

        // Action
        boolean allAdded = true;
        for (int i = 0; i < sheetsToAdd; i++) {
            if (!document.addSheet(new Sheet())) {
                allAdded = false;
                break;
            }
        }

        // Assertions
        assertTrue("All sheets should be added successfully.", allAdded);
        assertEquals("Document should contain all added sheets.",
                initialCount + sheetsToAdd, document.getSheets().size());
    }

    // Test Case 3: Remove Middle Sheet
    @Test
    public void tc3_removeMiddleSheet() {
        // SetUp
        Document document = new Document();
        Sheet sheet1 = document.getSheets().get(0); // default sheet
        Sheet sheet2 = new Sheet();
        Sheet sheet3 = new Sheet();
        document.addSheet(sheet2);
        document.addSheet(sheet3);
        int initialCount = document.getSheets().size();

        // Action
        boolean result = document.removeSheet(sheet2);

        // Assertions
        assertTrue("Middle sheet should be removed successfully.", result);
        assertEquals("Document should have one less sheet.",
                initialCount - 1, document.getSheets().size());
        assertFalse("Removed sheet should no longer be in document.",
                document.getSheets().contains(sheet2));
    }

    // Test Case 4: Remove Last Sheet (Boundary)
    @Test
    public void tc4_removeLastSheet() {
        // SetUp
        Document document = new Document();
        Sheet lastSheet = document.getSheets().get(0); // only sheet
        int initialCount = document.getSheets().size();

        // Action
        boolean result = document.removeSheet(lastSheet);

        // Assertions
        assertFalse("Should not be able to remove last sheet.", result);
        assertEquals("Document should still have one sheet.",
                initialCount, document.getSheets().size());
        assertTrue("Last sheet should remain.",
                document.getSheets().contains(lastSheet));
    }

    // Test Case 5: Remove Non-existent Sheet
    @Test
    public void tc5_removeNonExistentSheet() {
        // SetUp
        Document document = new Document();
        Sheet sheetA = document.getSheets().get(0); // default sheet
        Sheet sheetB = new Sheet();
        document.addSheet(sheetB);
        Sheet nonExistentSheet = new Sheet();
        int initialCount = document.getSheets().size();

        // Action
        boolean result = document.removeSheet(nonExistentSheet);

        // Assertions
        assertFalse("Should not be able to remove non-existent sheet.", result);
        assertEquals("Document should maintain same sheet count.",
                initialCount, document.getSheets().size());
        assertTrue("Original sheets should remain.",
                document.getSheets().containsAll(Arrays.asList(sheetA, sheetB)));
    }
}