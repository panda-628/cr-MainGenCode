import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
public class DocumentPasteTest {

    @Test
    public void testCase1_PasteSelectedRectangle() {
        // Setup
        Document document = new Document();
        Sheet sheet1 = document.getSheets().get(0);
        Sheet sheet2 = new Sheet();
        document.addSheet(sheet2);

        Rectangle rectangleR1 = new Rectangle();
        document.addDataToSheet(rectangleR1, sheet1);

        // Select and copy
        document.selectGeoObject(sheet1, rectangleR1);
        document.copyGeoObject(sheet1, rectangleR1);

        // Action
        boolean result = document.pasteGeoObject(sheet2);

        // Assertions
        assertTrue("Paste should succeed", result);
        assertEquals("Sheet2 should have 1 item", 1, sheet2.getAllData().size());
        assertEquals("Sheet2 should contain R1", rectangleR1, sheet2.getAllData().get(0));
    }

    @Test
    public void testCase2_AttemptPasteUnselectedAndUncopied() {
        // Setup
        Document document = new Document();
        Sheet sheet1 = document.getSheets().get(0);
        Sheet sheet2 = new Sheet();
        document.addSheet(sheet2);

        Circle circleC1 = new Circle();
        document.addDataToSheet(circleC1, sheet1);

        // Action (no selection or copy performed)
        boolean result = document.pasteGeoObject(sheet2);

        // Assertions
        assertFalse("Paste should fail", result);
        assertTrue("Sheet2 should be empty", sheet2.getAllData().isEmpty());
    }

    @Test
    public void testCase3_PasteFromMultipleSelectedObjects() {
        // Setup
        Document document = new Document();
        Sheet sheet1 = document.getSheets().get(0);
        Sheet sheet2 = new Sheet();
        document.addSheet(sheet2);

        Rectangle rectangleR1 = new Rectangle();
        Circle circleC1 = new Circle();
        document.addDataToSheet(rectangleR1, sheet1);
        document.addDataToSheet(circleC1, sheet1);

        // Select and copy only R1
        document.selectGeoObject(sheet1, rectangleR1);
        document.copyGeoObject(sheet1, rectangleR1);

        // Action
        boolean result = document.pasteGeoObject(sheet2);

        // Assertions
        assertTrue("Paste should succeed", result);
        assertEquals("Sheet2 should have 1 item", 1, sheet2.getAllData().size());
        assertEquals("Sheet2 should contain R1", rectangleR1, sheet2.getAllData().get(0));
        assertFalse("Sheet2 should not contain C1", sheet2.getAllData().contains(circleC1));
    }

    @Test
    public void testCase4_PasteAfterSelectionChange() {
        // Setup
        Document document = new Document();
        Sheet sheet1 = document.getSheets().get(0);
        Sheet sheet2 = new Sheet();
        document.addSheet(sheet2);

        Rectangle rectangleR2 = new Rectangle();
        document.addDataToSheet(rectangleR2, sheet2);

        // Action (attempt to paste without copying first)
        boolean result = document.pasteGeoObject(sheet1);

        // Assertions
        assertFalse("Paste should fail", result);
        assertTrue("Sheet1 should remain empty", sheet1.getAllData().isEmpty());
        assertFalse("Clipboard should be empty", document.hasClipboardContent());
    }

    @Test
    public void testCase5_PasteExistentObject() {
        // Setup
        Document document1 = new Document();
        Sheet sheet1 = document1.getSheets().get(0);
        Sheet sheet2 = new Sheet();
        document1.addSheet(sheet2);

        Document document2 = new Document();
        Sheet sheet3 = document2.getSheets().get(0);

        Rectangle ghost = new Rectangle();
        document1.addDataToSheet(ghost, sheet1);

        // Select and copy
        document1.selectGeoObject(sheet1, ghost);
        document1.copyGeoObject(sheet1, ghost);

        // Action
        boolean result = document1.pasteGeoObject(sheet2);

        // Assertions
        assertTrue("Paste should succeed", result);
        assertEquals("Sheet2 should have 1 item", 1, sheet2.getAllData().size());
        assertEquals("Sheet2 should contain ghost", ghost, sheet2.getAllData().get(0));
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