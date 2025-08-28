import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document containing multiple sheets.
 */
class Document {
    private List<Sheet> sheets;

    public Document() {
        sheets = new ArrayList<>();
    }

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
     * @return true if the sheet is added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet != null) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to remove.
     * @return true if the sheet is removed successfully, false otherwise.
     * @throws IllegalStateException if attempting to remove the last remaining sheet.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1) {
            throw new IllegalStateException("Cannot remove the last remaining sheet.");
        }
        return sheets.remove(sheet);
    }

    public List<Sheet> getSheets() {
        return sheets;
    }
}

/**
 * Represents a single sheet that contains geo objects and text.
 */
class Sheet {
    private List<GeoObject> geoObjects;
    private List<String> texts;

    public Sheet() {
        geoObjects = new ArrayList<>();
        texts = new ArrayList<>();
    }

    /**
     * Adds a geo object to the sheet.
     * @param geoObject The geo object to add.
     * @return true if the item is added successfully, false otherwise.
     */
    public boolean addGeoObject(GeoObject geoObject) {
        if (!geoObjects.contains(geoObject)) {
            geoObjects.add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Adds text to the sheet.
     * @param text The text to add.
     * @return true if the item is added successfully, false otherwise.
     */
    public boolean addText(String text) {
        if (!texts.contains(text)) {
            texts.add(text);
            return true;
        }
        return false;
    }

    /**
     * Moves a geo object from this sheet to another sheet.
     * @param geoObject The geo object to move.
     * @param targetSheet The sheet to move the geo object to.
     * @return true if the item is moved successfully, false otherwise.
     */
    public boolean moveGeoObject(GeoObject geoObject, Sheet targetSheet) {
        if (geoObjects.contains(geoObject)) {
            geoObjects.remove(geoObject);
            targetSheet.addGeoObject(geoObject);
            return true;
        }
        return false;
    }

    public List<GeoObject> getGeoObjects() {
        return geoObjects;
    }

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
 * Clipboard class to handle copied geo objects.
 */
class Clipboard {
    private GeoObject copiedGeoObject;

    /**
     * Copies a geo object into the clipboard.
     * @param geoObject The geo object to copy.
     * @return true if the copy operation succeeds, false otherwise.
     */
public Clipboard() {
    }
    public boolean copy(GeoObject geoObject) {
        if (geoObject.isSelected()) {
            copiedGeoObject = geoObject;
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
2025-06-30 09:52:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
