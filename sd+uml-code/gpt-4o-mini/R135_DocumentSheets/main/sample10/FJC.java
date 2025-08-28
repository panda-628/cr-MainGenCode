import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document made up of multiple sheets.
 */
class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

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
     * @throws IllegalStateException if trying to remove the last remaining sheet.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1) {
            throw new IllegalStateException("Cannot remove the last remaining sheet.");
        }
        return sheets.remove(sheet);
    }

    /**
     * Gets all sheets in the document.
     * @return A list of sheets in the document.
     */
    public List<Sheet> getSheets() {
        return new ArrayList<>(sheets);
    }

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
     * Copies a geo object from a specified sheet to the clipboard.
     * @param sourceSheet The sheet from which to copy the geo object.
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
     * Pastes a geo object from the clipboard into a target sheet.
     * @param sourceSheet The sheet from which to paste (not used).
     * @param targetSheet The target sheet to paste into.
     * @param geoObject The geo object to be pasted.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (clipboard != null) {
            targetSheet.addData(clipboard);
            return true;
        }
        return false;
    }

    /**
     * Sets the clipboard with a geo object.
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
    private List<DataItem> selected = new ArrayList<>();
    private List<DataItem> copied = new ArrayList<>();

    /**
     * Adds a data item to the sheet.
     * @param dataItem The data item to be added.
     * @return true if the item is added successfully, false otherwise.
     */
    public boolean addData(DataItem dataItem) {
        if (!data.contains(dataItem)) {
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
     * @return true if the data item is selected, false otherwise.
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
}

/**
 * Abstract class representing a data item.
 */
abstract class DataItem {
}

/**
 * Abstract class representing a geo object, extends DataItem.
 */
abstract class GeoObject extends DataItem {
}

/**
 * Class representing a circle, extends GeoObject.
 */
class Circle extends GeoObject {
}

/**
 * Class representing a rectangle, extends GeoObject.
 */
class Rectangle extends GeoObject {
}

/**
 * Class representing text, extends DataItem.
 */
class Text extends DataItem {
}
/*=== COMPILE LOG ===
2025-06-30 14:31:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
