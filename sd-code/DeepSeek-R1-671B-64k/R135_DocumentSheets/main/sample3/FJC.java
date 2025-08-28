import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document composed of multiple sheets.
 * Maintains a clipboard for copy-paste operations and enforces document constraints.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    public Document() {
        sheets.add(new Sheet()); // Document must have at least one sheet
    }

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to be added
     * @return true if sheet was added successfully, false if sheet is null or already exists
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet == null || sheets.contains(sheet)) {
            return false;
        }
        sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to be removed
     * @return true if sheet was removed successfully, false if sheet doesn't exist or removal would leave no sheets
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1 || !sheets.contains(sheet)) {
            return false;
        }
        return sheets.remove(sheet);
    }

    /**
     * Moves a geo object between sheets.
     * @param obj Geo object to move
     * @param sourceSheet Source sheet containing the object
     * @param targetSheet Target sheet to receive the object
     * @return true if move succeeds, false if parameters are invalid or object doesn't exist in source
     */
    public boolean moveGeoObject(GeoObject obj, Sheet sourceSheet, Sheet targetSheet) {
        if (obj == null || sourceSheet == null || targetSheet == null) {
            return false;
        }
        if (!sourceSheet.removeContent(obj)) {
            return false;
        }
        return targetSheet.addContent(obj);
    }

    /**
     * Copies a selected geo object to clipboard.
     * @param sheet Sheet containing the object
     * @param obj Geo object to copy
     * @return true if copy succeeds, false if parameters are invalid, object isn't selected, or doesn't exist
     */
    public boolean copyGeoObject(Sheet sheet, GeoObject obj) {
        if (sheet == null || obj == null || !obj.isSelected()) {
            return false;
        }
        if (!sheet.getContents().contains(obj)) {
            return false;
        }
        clipboard = obj.copy();
        return true;
    }

    /**
     * Pastes geo object from clipboard to target sheet.
     * @param targetSheet Sheet to receive the pasted object
     * @return true if paste succeeds, false if clipboard is empty or target sheet invalid
     */
    public boolean pasteGeoObject(Sheet targetSheet) {
        if (clipboard == null || targetSheet == null) {
            return false;
        }
        return targetSheet.addContent(clipboard.copy());
    }

    // Getters and Setters
    public List<Sheet> getSheets() {
        return sheets;
    }

    public void setSheets(List<Sheet> sheets) {
        if (sheets != null && !sheets.isEmpty()) {
            this.sheets = new ArrayList<>(sheets);
        }
    }

    public GeoObject getClipboard() {
        return clipboard;
    }

    public void setClipboard(GeoObject clipboard) {
        this.clipboard = clipboard;
    }
}

/**
 * Represents a sheet containing geo objects and text elements.
 */
class Sheet {
    private List<SheetContent> contents = new ArrayList<>();

    /**
     * Adds content to the sheet if not already present.
     * @param content Content to add
     * @return true if added successfully, false if content is null or duplicate
     */
public Sheet() {
    }
    public boolean addContent(SheetContent content) {
        if (content == null || contents.contains(content)) {
            return false;
        }
        contents.add(content);
        return true;
    }

    /**
     * Removes content from the sheet.
     * @param content Content to remove
     * @return true if removed successfully, false if content doesn't exist
     */
    public boolean removeContent(SheetContent content) {
        if (content == null) {
            return false;
        }
        return contents.remove(content);
    }

    // Getters and Setters
    public List<SheetContent> getContents() {
        return contents;
    }

    public void setContents(List<SheetContent> contents) {
        if (contents != null) {
            this.contents = new ArrayList<>(contents);
        }
    }
}

/**
 * Marker interface for sheet content (geo objects and text).
 */
interface SheetContent {}

/**
 * Abstract class representing geometric objects with selection state.
 */
abstract class GeoObject implements SheetContent {
    private boolean selected;

    /**
     * Creates a deep copy of the geo object.
     * @return New copy of the object
     */
    public abstract GeoObject copy();

    // Getters and Setters
public GeoObject() {
    }
    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }
}

/**
 * Concrete circle implementation with copy capability.
 */
class Circle extends GeoObject {
    @Override
public Circle() {
    }
    public GeoObject copy() {
        Circle copy = new Circle();
        copy.setSelected(this.isSelected());
        return copy;
    }
}

/**
 * Concrete rectangle implementation with copy capability.
 */
class Rectangle extends GeoObject {
    @Override
public Rectangle() {
    }
    public GeoObject copy() {
        Rectangle copy = new Rectangle();
        copy.setSelected(this.isSelected());
        return copy;
    }
}

/**
 * Text content implementation (no selection capability).
 */
class Text implements SheetContent {}
public Text() {
}
/*=== COMPILE LOG ===
2025-07-01 17:06:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
