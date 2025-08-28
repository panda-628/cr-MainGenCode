import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document that contains multiple sheets.
 */
 class Document {
    private List<Sheet> sheets;

    public Document() {
        this.sheets = new ArrayList<>();
    }

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to be added.
     * @return true if the sheet is added successfully, false otherwise.
     */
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
    private List<GeoObject> geoObjects;
    private GeoObject selectedGeoObject;
    private GeoObject clipboard;

    public Sheet() {
        this.geoObjects = new ArrayList<>();
    }

    /**
     * Adds a geo object to the sheet.
     * @param geoObject The geo object to be added.
     * @return true if the item is added successfully, false otherwise.
     */
    public boolean addData(GeoObject geoObject) {
        if (geoObject != null && !geoObjects.contains(geoObject)) {
            geoObjects.add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Moves a geo object from this sheet to another target sheet.
     * @param geoObject The geo object to be moved.
     * @param targetSheet The target sheet to move the geo object to.
     * @return true if the item is moved successfully, false otherwise.
     */
    public boolean moveData(GeoObject geoObject, Sheet targetSheet) {
        if (geoObjects.contains(geoObject) && targetSheet != null) {
            geoObjects.remove(geoObject);
            targetSheet.addData(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Selects a geo object on the sheet.
     * @param geoObject The geo object to be selected.
     */
    public void selectGeoObject(GeoObject geoObject) {
        if (geoObjects.contains(geoObject)) {
            this.selectedGeoObject = geoObject;
        }
    }

    /**
     * Copies the selected geo object to the clipboard.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean copyGeoObject() {
        if (selectedGeoObject != null) {
            clipboard = selectedGeoObject;
            return true;
        }
        return false;
    }

    /**
     * Pastes the geo object from the clipboard to the target sheet.
     * @param targetSheet The target sheet to paste the geo object to.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet targetSheet) {
        if (clipboard != null && targetSheet != null) {
            return targetSheet.addData(clipboard);
        }
        return false;
    }
}

/**
 * Abstract class representing a geometric object.
 */
abstract class GeoObject {
    // Common properties and methods for geo objects can be added here.
public GeoObject() {
    }
}

/**
 * Class representing a circle.
 */
class Circle extends GeoObject {
    // Properties specific to Circle
public Circle() {
    }
}

/**
 * Class representing a rectangle.
 */
class Rectangle extends GeoObject {
    // Properties specific to Rectangle
public Rectangle() {
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:54:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
