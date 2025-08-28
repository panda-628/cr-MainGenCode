import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document that contains multiple sheets.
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
        if (sheet != null) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to be removed.
     * @return true if the sheet is removed successfully, false otherwise.
     * @throws IllegalStateException if trying to remove the last remaining sheet.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() > 1 && sheets.contains(sheet)) {
            sheets.remove(sheet);
            return true;
        } else if (sheets.size() == 1) {
            throw new IllegalStateException("Cannot remove the last remaining sheet.");
        }
        return false;
    }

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
     * @param geoObject The geo object to be added.
     * @return true if the geo object is added successfully, false otherwise.
     */
public Sheet() {
    }
    public boolean addGeoObject(GeoObject geoObject) {
        if (!geoObjects.contains(geoObject)) {
            geoObjects.add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Adds text to the sheet.
     * @param text The text to be added.
     * @return true if the text is added successfully, false otherwise.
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
     * @param geoObject The geo object to be moved.
     * @param targetSheet The sheet to move the geo object to.
     * @return true if the geo object is moved successfully, false otherwise.
     */
    public boolean moveGeoObject(GeoObject geoObject, Sheet targetSheet) {
        if (geoObjects.contains(geoObject)) {
            if (targetSheet.addGeoObject(geoObject)) {
                geoObjects.remove(geoObject);
                return true;
            }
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
 * Abstract class representing a geometric object.
 */
abstract class GeoObject {
    private boolean selected = false;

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

    public boolean isSelected() {
        return selected;
    }
}

/**
 * Represents a circle as a geo object.
 */
class Circle extends GeoObject {
    // Circle specific properties and methods
public Circle() {
    }
}

/**
 * Represents a rectangle as a geo object.
 */
class Rectangle extends GeoObject {
    // Rectangle specific properties and methods
public Rectangle() {
    }
}

/**
 * Manages clipboard operations for copied geo objects.
 */
class Clipboard {
    private GeoObject copiedGeoObject;

    /**
     * Copies a selected geo object.
     * @param geoObject The geo object to be copied.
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
     * @param targetSheet The sheet where the geo object will be pasted.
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
2025-06-30 09:55:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
