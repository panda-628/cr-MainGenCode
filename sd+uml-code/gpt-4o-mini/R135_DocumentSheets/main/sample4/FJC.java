import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document containing multiple sheets.
 */
class Document {
    private List<Sheet> sheets;
    private GeoObject clipboard;

    public Document() {
        sheets = new ArrayList<>();
    }

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to be added.
     * @return true if the sheet is added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        return sheets.add(sheet);
    }

    /**
     * Removes a sheet from the document.
     * The document must contain at least one sheet; the last remaining sheet cannot be removed.
     * @param sheet The sheet to be removed.
     * @return true if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() > 1) {
            return sheets.remove(sheet);
        }
        return false; // Cannot remove the last remaining sheet
    }

    /**
     * Retrieves all sheets in the document.
     * @return A list of sheets.
     */
    public List<Sheet> getSheets() {
        return sheets;
    }

    /**
     * Selects a geo object from a specified sheet.
     * @param sourceSheet The sheet containing the geo object.
     * @param geoObject The geo object to be selected.
     * @return true if the geo object is selected successfully, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        return sourceSheet.selectDataItem(geoObject);
    }

    /**
     * Moves a geo object from one sheet to another.
     * @param sourceSheet The sheet to move from.
     * @param targetSheet The sheet to move to.
     * @param geoObject The geo object to be moved.
     * @return true if the geo object is moved successfully, false otherwise.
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
     * Copies a geo object from a specified sheet to the clipboard.
     * @param sourceSheet The sheet containing the geo object.
     * @param geoObject The geo object to be copied.
     * @return true if the copy operation is successful, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.isSelected(geoObject)) {
            clipboard = geoObject;
            return true;
        }
        return false;
    }

    /**
     * Pastes the geo object from the clipboard into the target sheet.
     * @param targetSheet The sheet to paste into.
     * @return true if the paste operation is successful, false otherwise.
     */
    public boolean pasteGeoObject(Sheet targetSheet) {
        if (clipboard != null) {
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
 * Represents a sheet containing various data items.
 */
class Sheet {
    private List<DataItem> data;
    private List<DataItem> selected;

    public Sheet() {
        data = new ArrayList<>();
        selected = new ArrayList<>();
    }

    /**
     * Adds data to the sheet.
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
     * Removes data from the sheet.
     * @param dataItem The data item to be removed.
     */
    public void removeData(DataItem dataItem) {
        data.remove(dataItem);
        selected.remove(dataItem); // Ensure it's also removed from selected items
    }

    /**
     * Retrieves all data items in the sheet.
     * @return A list of all data items.
     */
    public List<DataItem> getAllData() {
        return data;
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
 * Represents a generic data item.
 */
abstract class DataItem {
    // Common properties for data items can be defined here
}

/**
 * Represents a geometric object.
 */
abstract class GeoObject extends DataItem {
    // Properties specific to geo objects can be defined here
}

/**
 * Represents a circle.
 */
class Circle extends GeoObject {
    // Circle specific properties and methods can be added here
}

/**
 * Represents a rectangle.
 */
class Rectangle extends GeoObject {
    // Rectangle specific properties and methods can be added here
}

/**
 * Represents a text item.
 */
class Text extends DataItem {
    // Text specific properties and methods can be added here
}
/*=== COMPILE LOG ===
2025-06-30 14:24:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
