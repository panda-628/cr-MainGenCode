import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document that can contain multiple sheets.
 */
class Document {
    private List<Sheet> sheets;

    public Document() {
        this.sheets = new ArrayList<>();
    }

    /**
     * Adds a sheet to the document.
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
     * @return true if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() > 1 && sheets.contains(sheet)) {
            sheets.remove(sheet);
            return true;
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
    private List<GeoObject> geoObjects;
    private static GeoObject clipboard;

    public Sheet() {
        this.geoObjects = new ArrayList<>();
    }

    /**
     * Adds a geo object to the sheet.
     * @param geoObject The geo object to be added.
     * @return true if the item is added successfully, false otherwise.
     */
    public boolean addGeoObject(GeoObject geoObject) {
        if (geoObject != null && !geoObjects.contains(geoObject)) {
            geoObjects.add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Moves a geo object from this sheet to another sheet.
     * @param geoObject The geo object to be moved.
     * @param targetSheet The sheet to which the geo object will be moved.
     * @return true if the item is moved successfully, false otherwise.
     */
    public boolean moveGeoObject(GeoObject geoObject, Sheet targetSheet) {
        if (geoObjects.contains(geoObject)) {
            geoObjects.remove(geoObject);
            return targetSheet.addGeoObject(geoObject);
        }
        return false;
    }

    /**
     * Copies a selected geo object to the clipboard.
     * @param geoObject The geo object to be copied.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean copyGeoObject(GeoObject geoObject) {
        if (geoObjects.contains(geoObject) && geoObject.isSelected()) {
            clipboard = geoObject;
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object from the clipboard into this sheet.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject() {
        if (clipboard != null) {
            return addGeoObject(clipboard);
        }
        return false;
    }

    public List<GeoObject> getGeoObjects() {
        return geoObjects;
    }
}

/**
 * Abstract base class for geo objects.
 */
abstract class GeoObject {
    private boolean selected;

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
 * Represents a circle geo object.
 */
class Circle extends GeoObject {
    // Circle specific attributes can be added here
public Circle() {
    }
}

/**
 * Represents a rectangle geo object.
 */
class Rectangle extends GeoObject {
    // Rectangle specific attributes can be added here
public Rectangle() {
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:51:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
