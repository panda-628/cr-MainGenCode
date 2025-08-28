import java.util.ArrayList;
import java.util.List;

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

    public List<Sheet> getSheets() {
        return new ArrayList<>(sheets);
    }
}

class Sheet {
    private List<GeoObject> geoObjects;
    private GeoObject selectedObject;

    public Sheet() {
        this.geoObjects = new ArrayList<>();
    }

    /**
     * Adds a geo object or text to the sheet.
     * @param data The geo object or text to be added.
     * @return true if the item is added successfully, false otherwise.
     */
    public boolean addData(GeoObject data) {
        if (data != null && !geoObjects.contains(data)) {
            geoObjects.add(data);
            return true;
        }
        return false;
    }

    /**
     * Removes a geo object or text from the sheet.
     * @param data The geo object or text to be removed.
     * @return true if the item is removed successfully, false otherwise.
     */
    public boolean removeData(GeoObject data) {
        return geoObjects.remove(data);
    }

    /**
     * Moves geo object from this sheet to another sheet.
     * @param data The geo object to be moved.
     * @param targetSheet The target sheet where the object will be moved.
     * @return true if the item is moved successfully, false otherwise.
     */
    public boolean moveData(GeoObject data, Sheet targetSheet) {
        if (data != null && geoObjects.contains(data) && targetSheet.addData(data)) {
            geoObjects.remove(data);
            return true;
        }
        return false;
    }

    /**
     * Selects a geo object from the sheet.
     * @param data The geo object to be selected.
     */
    public void selectGeoObject(GeoObject data) {
        if (geoObjects.contains(data)) {
            selectedObject = data;
        }
    }

    /**
     * Copies the selected geo object to the clipboard.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean copyGeoObject() {
        if (selectedObject != null) {
            Clipboard.copy(selectedObject);
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object from the clipboard into this sheet.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject() {
        GeoObject object = Clipboard.paste();
        return addData(object);
    }
}

abstract class GeoObject {
    // Common properties and methods for geo objects can be added here
public GeoObject() {
    }
}

class Circle extends GeoObject {
    // Implementation for Circle
public Circle() {
    }
}

class Rectangle extends GeoObject {
    // Implementation for Rectangle
public Rectangle() {
    }
}

class Clipboard {
    private static GeoObject clipboardItem;

    /**
     * Copies the given geo object to the clipboard.
     * @param item The geo object to copy.
     */
public Clipboard() {
    }
    public static void copy(GeoObject item) {
        clipboardItem = item;
    }

    /**
     * Pastes the geo object from the clipboard.
     * @return The geo object that was copied, or null if no item is in the clipboard.
     */
    public static GeoObject paste() {
        return clipboardItem;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:50:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
