import java.util.*;

/**
 * Represents a document containing multiple sheets.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add
     * @return true if sheet was added, false if sheet already exists
     */
public Document() {
    }
    public boolean addSheet(Sheet sheet) {
        if (sheets.contains(sheet)) return false;
        sheet.setDocument(this);
        sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to remove
     * @return true if removed, false if sheet not found or last sheet
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1 || !sheets.contains(sheet)) return false;
        sheets.remove(sheet);
        sheet.setDocument(null);
        return true;
    }

    /**
     * Moves a geo object between sheets.
     * @param geoObject The geo object to move
     * @param fromSheet Source sheet
     * @param toSheet Target sheet
     * @return true if moved, false if invalid sheets or object not found
     */
    public boolean moveGeoObject(GeoObject geoObject, Sheet fromSheet, Sheet toSheet) {
        if (!sheets.contains(fromSheet) || !sheets.contains(toSheet)) return false;
        if (!fromSheet.removeGeoObject(geoObject)) return false;
        return toSheet.addGeoObject(geoObject);
    }

    /**
     * Copies a selected geo object to clipboard.
     * @param sheet Sheet containing the object
     * @param geoObject Geo object to copy
     * @return true if copied, false if not selected or not in sheet
     */
    public boolean copyGeoObject(Sheet sheet, GeoObject geoObject) {
        if (!sheet.containsGeoObject(geoObject) || !geoObject.isSelected()) return false;
        clipboard = geoObject.copy();
        return true;
    }

    /**
     * Pastes geo object from clipboard to target sheet.
     * @param toSheet Target sheet
     * @return true if pasted, false if clipboard empty
     */
    public boolean pasteGeoObject(Sheet toSheet) {
        if (clipboard == null) return false;
        return toSheet.addGeoObject(clipboard.copy());
    }

    // Getters and Setters
    public List<Sheet> getSheets() { return sheets; }
    public void setSheets(List<Sheet> sheets) { this.sheets = sheets; }
    public GeoObject getClipboard() { return clipboard; }
    public void setClipboard(GeoObject clipboard) { this.clipboard = clipboard; }
}

/**
 * Represents a sheet containing geo objects and text.
 */
 class Sheet {
    private Document document;
    private Set<GeoObject> geoObjects = new HashSet<>();
    private Set<Text> texts = new HashSet<>();

    /**
     * Adds a geo object to the sheet.
     * @param geoObject The geo object to add
     * @return true if added, false if duplicate
     */
public Sheet() {
    }
    public boolean addGeoObject(GeoObject geoObject) {
        if (geoObjects.contains(geoObject)) return false;
        return geoObjects.add(geoObject);
    }

    /**
     * Adds text content to the sheet.
     * @param text The text to add
     * @return true if added, false if duplicate
     */
    public boolean addText(Text text) {
        if (texts.contains(text)) return false;
        return texts.add(text);
    }

    /**
     * Removes a geo object from the sheet.
     * @param geoObject The geo object to remove
     * @return true if removed, false if not found
     */
    public boolean removeGeoObject(GeoObject geoObject) {
        return geoObjects.remove(geoObject);
    }

    // Helper method
    public boolean containsGeoObject(GeoObject geoObject) {
        return geoObjects.contains(geoObject);
    }

    // Getters and Setters
    public Document getDocument() { return document; }
    public void setDocument(Document document) { this.document = document; }
    public Set<GeoObject> getGeoObjects() { return geoObjects; }
    public void setGeoObjects(Set<GeoObject> geoObjects) { this.geoObjects = geoObjects; }
    public Set<Text> getTexts() { return texts; }
    public void setTexts(Set<Text> texts) { this.texts = texts; }
}

/**
 * Abstract base class for geometric objects.
 */
public abstract class GeoObject {
    private boolean selected;

    /**
     * Creates a copy of this geo object.
     * @return New instance with same properties
     */
    public abstract GeoObject copy();

    // Getters and Setters
public GeoObject() {
    }
    public boolean isSelected() { return selected; }
    public void setSelected(boolean selected) { this.selected = selected; }
}

/**
 * Represents a circle geometric object.
 */
 class Circle extends GeoObject {
    @Override
public Circle() {
    }
    public GeoObject copy() {
        Circle copy = new Circle();
        copy.setSelected(false); // Reset selection state
        return copy;
    }
}

/**
 * Represents a rectangle geometric object.
 */
 class Rectangle extends GeoObject {
    @Override
public Rectangle() {
    }
    public GeoObject copy() {
        Rectangle copy = new Rectangle();
        copy.setSelected(false); // Reset selection state
        return copy;
    }
}

/**
 * Represents text content in a sheet.
 */
 class Text {
    // Content can be added as needed
public Text() {
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:40:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R135_DocumentSheets_sample7\src\FJC.java:130: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject {
                ^
1 个错误
=== END COMPILE LOG ===*/
public GeoObject() {
}
