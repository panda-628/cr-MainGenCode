import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document that contains multiple sheets.
 */
class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    /**
     * Adds a new sheet to the document.
     * @param sheet The sheet to be added.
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

    /**
     * Returns the list of sheets in the document.
     * @return A list of sheets.
     */
    public List<Sheet> getSheets() {
        return sheets;
    }

    /**
     * Selects a geo object in a specified sheet.
     * @param sourceSheet The sheet containing the geo object.
     * @param geoObject The geo object to be selected.
     * @return true if the selection succeeds, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet != null && geoObject != null && sourceSheet.getAllData().contains(geoObject)) {
            sourceSheet.selectGeoObject(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Moves a geo object from one sheet to another.
     * @param sourceSheet The sheet to move from.
     * @param targetSheet The sheet to move to.
     * @param geoObject The geo object to move.
     * @return true if the move succeeds, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet != null && targetSheet != null && sourceSheet.getAllData().contains(geoObject)) {
            sourceSheet.removeData(geoObject);
            targetSheet.addData(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Copies a geo object from a specified sheet to the clipboard.
     * @param sourceSheet The sheet containing the geo object.
     * @param geoObject The geo object to copy.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet != null && geoObject != null && sourceSheet.getSelectedGeoObjects().contains(geoObject)) {
            clipboard = geoObject;
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object from the clipboard into a target sheet.
     * @param sourceSheet The sheet from which the geo object is copied.
     * @param targetSheet The sheet to paste into.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet sourceSheet, Sheet targetSheet) {
        if (clipboard != null && targetSheet != null) {
            targetSheet.addData(clipboard);
            return true;
        }
        return false;
    }

    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }
}

/**
 * Represents a single sheet in the document.
 */
class Sheet {
    private List<DataItem> data = new ArrayList<>();
    private List<DataItem> selected = new ArrayList<>();

    /**
     * Adds a data item to the sheet.
     * @param data The data item to be added.
     * @return true if the item is added successfully, false otherwise.
     */
    public boolean addData(DataItem dataItem) {
        if (dataItem != null && !data.contains(dataItem)) {
            data.add(dataItem);
            return true;
        }
        return false;
    }

    /**
     * Removes a data item from the sheet.
     * @param dataItem The data item to be removed.
     * @return true if the item is removed successfully, false otherwise.
     */
    public boolean removeData(DataItem dataItem) {
        return data.remove(dataItem);
    }

    /**
     * Returns all data items in the sheet.
     * @return A list of all data items.
     */
    public List<DataItem> getAllData() {
        return data;
    }

    /**
     * Selects a geo object in the sheet.
     * @param geoObject The geo object to select.
     */
    public void selectGeoObject(GeoObject geoObject) {
        if (geoObject != null && data.contains(geoObject) && !selected.contains(geoObject)) {
            selected.add(geoObject);
        }
    }

    /**
     * Returns selected geo objects in the sheet.
     * @return A list of selected geo objects.
     */
    public List<GeoObject> getSelectedGeoObjects() {
        List<GeoObject> selectedGeoObjects = new ArrayList<>();
        for (DataItem item : selected) {
            if (item instanceof GeoObject) {
                selectedGeoObjects.add((GeoObject) item);
            }
        }
        return selectedGeoObjects;
    }
}

/**
 * Represents a generic data item.
 */
abstract class DataItem {
    // Common properties for data items can be added here
}

/**
 * Represents a geometric object.
 */
abstract class GeoObject extends DataItem {
    // Common properties for geo objects can be added here
}

/**
 * Represents a circle geometric object.
 */
class Circle extends GeoObject {
    // Circle-specific properties and methods can be added here
}

/**
 * Represents a rectangle geometric object.
 */
class Rectangle extends GeoObject {
    // Rectangle-specific properties and methods can be added here
}

/**
 * Represents a text data item.
 */
class Text extends DataItem {
    private String content;

    public Text(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
/*=== COMPILE LOG ===
2025-06-30 14:32:46
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
