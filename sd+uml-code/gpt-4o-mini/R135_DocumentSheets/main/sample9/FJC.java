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

    /**
     * Gets all sheets in the document.
     * @return A list of sheets in the document.
     */
    public List<Sheet> getSheets() {
        return sheets;
    }

    private GeoObject clipboard;

    /**
     * Selects a geo object from a specified sheet.
     * @param sourceSheet The sheet from which to select the geo object.
     * @param geoObject The geo object to be selected.
     * @return true if the geo object is selected successfully, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        return sourceSheet.selectDataItem(geoObject);
    }

    /**
     * Moves a geo object from one sheet to another.
     * @param sourceSheet The sheet from which to move the geo object.
     * @param targetSheet The sheet to which the geo object will be moved.
     * @param geoObject The geo object to be moved.
     * @return true if the move operation succeeds, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet.containsDataItem(geoObject)) {
            sourceSheet.removeData(geoObject);
            targetSheet.addData(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Copies a geo object from a sheet to the clipboard.
     * @param sourceSheet The sheet from which to copy the geo object.
     * @param geoObject The geo object to be copied.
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
     * Pastes a geo object from the clipboard to a target sheet.
     * @param sourceSheet The sheet from which to paste the geo object (not used).
     * @param targetSheet The sheet to which the geo object will be pasted.
     * @param geoObject The geo object to be pasted.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (clipboard != null && clipboard.equals(geoObject)) {
            targetSheet.addData(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Sets the clipboard with a geo object.
     * @param geoObject The geo object to be set in the clipboard.
     */
    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }
}

/**
 * Represents a sheet that can hold multiple data items.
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
        return data;
    }

    /**
     * Selects a data item in the sheet.
     * @param dataItem The data item to be selected.
     * @return true if the selection succeeds, false otherwise.
     */
    public boolean selectDataItem(DataItem dataItem) {
        if (data.contains(dataItem) && !selected.contains(dataItem)) {
            selected.add(dataItem);
            return true;
        }
        return false;
    }

    /**
     * Checks if a data item is selected.
     * @param dataItem The data item to check.
     * @return true if the data item is selected, false otherwise.
     */
    public boolean isSelected(DataItem dataItem) {
        return selected.contains(dataItem);
    }

    /**
     * Checks if a data item exists in the sheet.
     * @param dataItem The data item to check.
     * @return true if the data item exists, false otherwise.
     */
    public boolean containsDataItem(DataItem dataItem) {
        return data.contains(dataItem);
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
 * Represents a circle geometric object.
 */
class Circle extends GeoObject {
}

/**
 * Represents a rectangle geometric object.
 */
class Rectangle extends GeoObject {
}

/**
 * Represents a text data item.
 */
class Text extends DataItem {
}
/*=== COMPILE LOG ===
2025-06-30 14:29:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
