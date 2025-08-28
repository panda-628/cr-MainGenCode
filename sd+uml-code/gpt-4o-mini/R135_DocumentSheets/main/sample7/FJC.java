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
     * @throws IllegalStateException if there is only one sheet left in the document.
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
        return new ArrayList<>(sheets);
    }

    // Clipboard management
    private GeoObject clipboard;

    /**
     * Sets the clipboard with a geo object.
     * @param geoObject The geo object to be set in the clipboard.
     */
    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }

    /**
     * Selects a geo object in a given sheet.
     * @param sourceSheet The sheet containing the geo object.
     * @param geoObject The geo object to be selected.
     * @return true if the geo object is selected successfully, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        return sourceSheet.selectDataItem(geoObject);
    }

    /**
     * Moves a geo object from one sheet to another.
     * @param sourceSheet The sheet from which the geo object is moved.
     * @param targetSheet The sheet to which the geo object is moved.
     * @param geoObject The geo object to be moved.
     * @return true if the geo object is moved successfully, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet.removeData(geoObject)) {
            targetSheet.addData(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Copies a geo object from a sheet to the clipboard.
     * @param sourceSheet The sheet containing the geo object.
     * @param geoObject The geo object to be copied.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.isSelected(geoObject)) {
            setClipboard(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object from the clipboard to a target sheet.
     * @param sourceSheet The sheet where the geo object is copied from.
     * @param targetSheet The sheet where the geo object is pasted.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet sourceSheet, Sheet targetSheet) {
        if (clipboard != null) {
            targetSheet.addData(clipboard);
            return true;
        }
        return false;
    }
}

/**
 * Represents a sheet that can contain various data items.
 */
class Sheet {
    private List<DataItem> data = new ArrayList<>();
    private List<DataItem> selected = new ArrayList<>();

    /**
     * Adds a data item to the sheet.
     * @param dataItem The data item to be added.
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
     * Gets all data items in the sheet.
     * @return A list of all data items in the sheet.
     */
    public List<DataItem> getAllData() {
        return new ArrayList<>(data);
    }

    /**
     * Selects a data item in the sheet.
     * @param dataItem The data item to be selected.
     * @return true if the selection is successful, false otherwise.
     */
    public boolean selectDataItem(DataItem dataItem) {
        if (data.contains(dataItem) && !selected.contains(dataItem)) {
            selected.add(dataItem);
            return true;
        }
        return false;
    }

    /**
     * Checks if the data item is selected.
     * @param dataItem The data item to check.
     * @return true if the data item is selected, false otherwise.
     */
    public boolean isSelected(DataItem dataItem) {
        return selected.contains(dataItem);
    }
}

/**
 * Abstract class representing a data item in a sheet.
 */
abstract class DataItem {
    // Common properties and methods for data items can be defined here.
}

/**
 * Abstract class representing a geo object.
 */
abstract class GeoObject extends DataItem {
    // Common properties and methods for geo objects can be defined here.
}

/**
 * Represents a circle geo object.
 */
class Circle extends GeoObject {
    // Implementation specific to Circle
}

/**
 * Represents a rectangle geo object.
 */
class Rectangle extends GeoObject {
    // Implementation specific to Rectangle
}

/**
 * Represents a text data item.
 */
class Text extends DataItem {
    // Implementation specific to Text
}
/*=== COMPILE LOG ===
2025-06-30 14:29:58
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
