import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document that can contain multiple sheets.
 */
class Document {
    private List<Sheet> sheets = new ArrayList<>();

    /**
     * Adds a new sheet to the document.
     * @param sheet The sheet to be added.
     * @return true if the sheet is added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet == null) {
            return false;
        }
        sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to be removed.
     * @return true if the sheet is removed successfully, false otherwise.
     * @throws IllegalStateException if this is the last remaining sheet.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1) {
            throw new IllegalStateException("Cannot remove the last remaining sheet.");
        }
        return sheets.remove(sheet);
    }

    /**
     * Retrieves all sheets in the document.
     * @return A list of sheets.
     */
    public List<Sheet> getSheets() {
        return sheets;
    }

    // Clipboard for copy-paste operations
    private GeoObject clipboard;

    /**
     * Sets the clipboard to a specific geo object.
     * @param geoObject The geo object to be set in the clipboard.
     */
    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }

    /**
     * Selects a geo object in a specified sheet.
     * @param sourceSheet The sheet containing the geo object.
     * @param geoObject The geo object to be selected.
     * @return true if the geo object is selected, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        return sourceSheet.selectDataItem(geoObject);
    }

    /**
     * Moves a geo object from one sheet to another.
     * @param sourceSheet The sheet from which the geo object will be moved.
     * @param targetSheet The sheet to which the geo object will be moved.
     * @param geoObject The geo object to be moved.
     * @return true if the geo object is moved successfully, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet.hasDataItem(geoObject)) {
            sourceSheet.removeData(geoObject);
            targetSheet.addData(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Copies a geo object from a sheet.
     * @param sourceSheet The sheet containing the geo object.
     * @param geoObject The geo object to be copied.
     * @return true if the copy operation is successful, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.isSelected(geoObject)) {
            setClipboard(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object into a target sheet.
     * @param sourceSheet The sheet from which the geo object is copied.
     * @param targetSheet The target sheet where the geo object is pasted.
     * @param geoObject The geo object to be pasted.
     * @return true if the paste operation is successful, false otherwise.
     */
    public boolean pasteGeoObject(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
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
    private List<DataItem> dataItems = new ArrayList<>();
    private List<DataItem> selectedItems = new ArrayList<>();

    /**
     * Adds a data item to the sheet.
     * @param data The data item to be added.
     * @return true if the item is added successfully, false otherwise.
     */
    public boolean addData(DataItem data) {
        if (!dataItems.contains(data)) {
            dataItems.add(data);
            return true;
        }
        return false;
    }

    /**
     * Removes a data item from the sheet.
     * @param data The data item to be removed.
     * @return true if the item is removed successfully, false otherwise.
     */
    public boolean removeData(DataItem data) {
        return dataItems.remove(data);
    }

    /**
     * Retrieves all data items in the sheet.
     * @return A list of all data items.
     */
    public List<DataItem> getAllData() {
        return dataItems;
    }

    /**
     * Selects a data item in the sheet.
     * @param dataItem The data item to be selected.
     * @return true if the item is selected, false otherwise.
     */
    public boolean selectDataItem(DataItem dataItem) {
        if (dataItems.contains(dataItem) && !selectedItems.contains(dataItem)) {
            selectedItems.add(dataItem);
            return true;
        }
        return false;
    }

    /**
     * Checks if a data item exists in the sheet.
     * @param dataItem The data item to check.
     * @return true if the data item exists, false otherwise.
     */
    public boolean hasDataItem(DataItem dataItem) {
        return dataItems.contains(dataItem);
    }

    /**
     * Checks if a data item is selected.
     * @param dataItem The data item to check.
     * @return true if the data item is selected, false otherwise.
     */
    public boolean isSelected(DataItem dataItem) {
        return selectedItems.contains(dataItem);
    }
}

/**
 * Abstract class representing a data item.
 */
abstract class DataItem {
    // Common attributes and methods for data items can be defined here
}

/**
 * Abstract class representing a geo object which is a type of DataItem.
 */
abstract class GeoObject extends DataItem {
    // Common attributes and methods for geo objects can be defined here
}

/**
 * Represents a circle geo object.
 */
class Circle extends GeoObject {
    // Attributes and methods specific to Circle can be implemented here
}

/**
 * Represents a rectangle geo object.
 */
class Rectangle extends GeoObject {
    // Attributes and methods specific to Rectangle can be implemented here
}

/**
 * Represents a text data item.
 */
class Text extends DataItem {
    // Attributes and methods specific to Text can be implemented here
}
/*=== COMPILE LOG ===
2025-06-30 14:32:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
