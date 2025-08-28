import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document that can contain multiple sheets.
 */
class Document {
    private List<Sheet> sheets = new ArrayList<>();

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to be added.
     * @return true if the sheet is added successfully, false otherwise.
     */
public Document() {
    }
    public boolean addSheet(Sheet sheet) {
        if (sheet != null && !sheets.contains(sheet)) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to be removed.
     * @return true if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() > 1 && sheets.contains(sheet)) {
            sheets.remove(sheet);
            return true;
        }
        return false;
    }
}

/**
 * Represents a sheet that can contain geo objects and text.
 */
class Sheet {
    private List<GeoObject> geoObjects = new ArrayList<>();
    private String text;

    /**
     * Adds a geo object or text to the sheet.
     * @param geoObject The geo object to be added.
     * @return true if the item is added successfully, false otherwise.
     */
public Sheet() {
    }
    public boolean addGeoObject(GeoObject geoObject) {
        if (geoObject != null && !geoObjects.contains(geoObject)) {
            geoObjects.add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Moves a specific geo object to another sheet.
     * @param geoObject The geo object to be moved.
     * @param targetSheet The sheet to which the geo object will be moved.
     * @return true if the item is moved successfully, false otherwise.
     */
    public boolean moveGeoObject(GeoObject geoObject, Sheet targetSheet) {
        if (geoObjects.contains(geoObject) && targetSheet != null) {
            geoObjects.remove(geoObject);
            targetSheet.addGeoObject(geoObject);
            return true;
        }
        return false;
    }

    // Getters and Setters
    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}

/**
 * Abstract class representing a geo object.
 */
abstract class GeoObject {
    private boolean selected = false;

    /**
     * Selects the geo object.
     */
public GeoObject() {
    }
    public void select() {
        this.selected = true;
    }

    /**
     * Deselects the geo object.
     */
    public void deselect() {
        this.selected = false;
    }

    /**
     * Checks if the geo object is selected.
     * @return true if selected, false otherwise.
     */
    public boolean isSelected() {
        return selected;
    }
}

/**
 * Represents a circle geo object.
 */
class Circle extends GeoObject {
    // Circle specific properties and methods
public Circle() {
    }
}

/**
 * Represents a rectangle geo object.
 */
class Rectangle extends GeoObject {
    // Rectangle specific properties and methods
public Rectangle() {
    }
}

/**
 * Manages clipboard operations for geo objects.
 */
class Clipboard {
    private GeoObject copiedGeoObject;

    /**
     * Copies a selected geo object to the clipboard.
     * @param geoObject The geo object to be copied.
     * @return true if the copy operation succeeds, false otherwise.
     */
public Clipboard() {
    }
    public boolean copy(GeoObject geoObject) {
        if (geoObject != null && geoObject.isSelected()) {
            this.copiedGeoObject = geoObject;
            return true;
        }
        return false;
    }

    /**
     * Pastes the copied geo object into the target sheet.
     * @param targetSheet The sheet to paste into.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean paste(Sheet targetSheet) {
        if (copiedGeoObject != null) {
            return targetSheet.addGeoObject(copiedGeoObject);
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:49:00
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
