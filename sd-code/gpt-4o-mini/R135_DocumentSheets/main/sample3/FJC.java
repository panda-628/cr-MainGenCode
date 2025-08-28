import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document that contains multiple sheets.
 */
class Document {
    private List<Sheet> sheets = new ArrayList<>();

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
     * @return true if the sheet is added successfully, false otherwise.
     */
public Document() {
    }
    public boolean addSheet(Sheet sheet) {
        if (sheet != null) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    /**
     * Removes a sheet from the document.
     * The document must contain at least one sheet.
     * @param sheet The sheet to remove.
     * @return true if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() > 1 && sheets.contains(sheet)) {
            sheets.remove(sheet);
            return true;
        }
        return false;
    }

    // Getter for sheets
    public List<Sheet> getSheets() {
        return sheets;
    }
}

/**
 * Represents a sheet that can hold geo objects and text.
 */
class Sheet {
    private List<GeoObject> geoObjects = new ArrayList<>();
    private List<String> texts = new ArrayList<>();

    /**
     * Adds a geo object to the sheet.
     * @param geoObject The geo object to add.
     * @return true if the geo object is added successfully, false otherwise.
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
     * Adds text to the sheet.
     * @param text The text to add.
     * @return true if the text is added successfully, false otherwise.
     */
    public boolean addText(String text) {
        if (text != null && !texts.contains(text)) {
            texts.add(text);
            return true;
        }
        return false;
    }

    /**
     * Moves a geo object from this sheet to another sheet.
     * @param geoObject The geo object to move.
     * @param targetSheet The target sheet to move the geo object to.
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

    // Getter for geoObjects
    public List<GeoObject> getGeoObjects() {
        return geoObjects;
    }

    // Getter for texts
    public List<String> getTexts() {
        return texts;
    }
}

/**
 * Abstract class representing a geo object.
 */
abstract class GeoObject {
    private boolean selected;

    /**
     * Selects the geo object.
     */
public GeoObject() {
    }
    public void select() {
        selected = true;
    }

    /**
     * Deselects the geo object.
     */
    public void deselect() {
        selected = false;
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
    // Circle specific properties can be added here
public Circle() {
    }
}

/**
 * Represents a rectangle geo object.
 */
class Rectangle extends GeoObject {
    // Rectangle specific properties can be added here
public Rectangle() {
    }
}

/**
 * Represents a clipboard to manage copy-paste operations.
 */
class Clipboard {
    private GeoObject copiedObject;

    /**
     * Copies the selected geo object to the clipboard.
     * @param geoObject The geo object to copy.
     * @return true if the copy operation succeeds, false otherwise.
     */
public Clipboard() {
    }
    public boolean copy(GeoObject geoObject) {
        if (geoObject.isSelected()) {
            copiedObject = geoObject;
            return true;
        }
        return false;
    }

    /**
     * Pastes the copied geo object into the target sheet.
     * @param targetSheet The target sheet where the object will be pasted.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean paste(Sheet targetSheet) {
        if (copiedObject != null) {
            return targetSheet.addGeoObject(copiedObject);
        }
        return false;
    }

    /**
     * Clears the clipboard.
     */
    public void clear() {
        copiedObject = null;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:48:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
