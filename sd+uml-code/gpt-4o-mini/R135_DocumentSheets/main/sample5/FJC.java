import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document that contains multiple sheets.
 */
class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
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

    /**
     * Gets all sheets in the document.
     * @return A list of sheets.
     */
    public List<Sheet> getSheets() {
        return new ArrayList<>(sheets);
    }

    /**
     * Selects a geo object in a given sheet.
     * @param sourceSheet The sheet containing the geo object.
     * @param geoObject The geo object to select.
     * @return true if the geo object is selected successfully, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        return sourceSheet.selectGeoObject(geoObject);
    }

    /**
     * Moves a geo object from one sheet to another.
     * @param sourceSheet The sheet from which to move the geo object.
     * @param targetSheet The sheet to which the geo object should be moved.
     * @param geoObject The geo object to move.
     * @return true if the geo object is moved successfully, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        return sourceSheet.moveData(targetSheet, geoObject);
    }

    /**
     * Copies a geo object from a sheet to the clipboard.
     * @param sourceSheet The sheet containing the geo object.
     * @param geoObject The geo object to copy.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.isSelected(geoObject)) {
            clipboard = geoObject;
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object from the clipboard to another sheet.
     * @param sourceSheet The source sheet (not used here).
     * @param targetSheet The target sheet where the geo object will be pasted.
     * @param geoObject The geo object to paste.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (clipboard != null && clipboard.equals(geoObject)) {
            targetSheet.addData(clipboard);
            return true;
        }
        return false;
    }

    /**
     * Sets the clipboard to the specified geo object.
     * @param geoObject The geo object to set in the clipboard.
     */
    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }
}

/**
 * Represents a sheet that contains data items.
 */
class Sheet {
    private List<DataItem> data = new ArrayList<>();
    private List<GeoObject> selected = new ArrayList<>();

    /**
     * Adds a data item to the sheet.
     * @param dataItem The data item to add.
     */
    public void addData(DataItem dataItem) {
        if (!data.contains(dataItem)) {
            data.add(dataItem);
        }
    }

    /**
     * Removes a data item from the sheet.
     * @param dataItem The data item to remove.
     */
    public void removeData(DataItem dataItem) {
        data.remove(dataItem);
        selected.remove(dataItem); // Also remove from selected if present
    }

    /**
     * Gets all data items in the sheet.
     * @return A list of all data items.
     */
    public List<DataItem> getAllData() {
        return new ArrayList<>(data);
    }
    
    /**
     * Selects a geo object from the sheet.
     * @param geoObject The geo object to select.
     * @return true if the geo object is selected, false otherwise.
     */
    public boolean selectGeoObject(GeoObject geoObject) {
        if (data.contains(geoObject) && !selected.contains(geoObject)) {
            selected.add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Moves a geo object to another sheet.
     * @param targetSheet The target sheet to move the geo object to.
     * @param geoObject The geo object to move.
     * @return true if the geo object is moved successfully, false otherwise.
     */
    public boolean moveData(Sheet targetSheet, GeoObject geoObject) {
        if (data.contains(geoObject)) {
            this.removeData(geoObject);
            targetSheet.addData(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Checks if a geo object is selected.
     * @param geoObject The geo object to check.
     * @return true if the geo object is selected, false otherwise.
     */
    public boolean isSelected(GeoObject geoObject) {
        return selected.contains(geoObject);
    }
}

/**
 * Abstract class representing a data item.
 */
abstract class DataItem {
}

/**
 * Abstract class representing a geometric object.
 */
abstract class GeoObject extends DataItem {
}

/**
 * Class representing a circle.
 */
class Circle extends GeoObject {
}

/**
 * Class representing a rectangle.
 */
class Rectangle extends GeoObject {
}

/**
 * Class representing a text item.
 */
class Text extends DataItem {
}
/*=== COMPILE LOG ===
2025-06-30 14:27:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
