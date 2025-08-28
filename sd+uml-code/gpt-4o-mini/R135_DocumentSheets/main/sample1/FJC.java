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
     * @throws IllegalStateException if attempting to remove the last remaining sheet.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1) {
            throw new IllegalStateException("Cannot remove the last remaining sheet.");
        }
        return sheets.remove(sheet);
    }

    /**
     * Returns the list of sheets in the document.
     * @return List of sheets.
     */
    public List<Sheet> getSheets() {
        return sheets;
    }

    // Clipboard to hold the copied geo object
    private GeoObject clipboard;

    /**
     * Sets the clipboard with the specified geo object.
     * @param geoObject The geo object to be copied to the clipboard.
     */
    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }

    /**
     * Copies a selected geo object from a specified sheet.
     * @param sourceSheet The sheet from which the geo object is copied.
     * @param geoObject The geo object to copy.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet != null && geoObject != null && sourceSheet.getSelected().contains(geoObject)) {
            setClipboard(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object into a target sheet.
     * @param sourceSheet The sheet from which the geo object is pasted.
     * @param targetSheet The target sheet where the geo object is pasted.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet sourceSheet, Sheet targetSheet) {
        if (clipboard != null) {
            targetSheet.addData(clipboard);
            return true;
        }
        return false;
    }

    /**
     * Moves a geo object from one sheet to another.
     * @param sourceSheet The sheet from which the geo object is moved.
     * @param targetSheet The target sheet to which the geo object is moved.
     * @param geoObject The geo object to move.
     * @return true if the item is moved successfully, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet != null && targetSheet != null && sourceSheet.getAllData().contains(geoObject)) {
            sourceSheet.removeData(geoObject);
            targetSheet.addData(geoObject);
            return true;
        }
        return false;
    }
}

/**
 * Represents a sheet that can contain multiple data items.
 */
class Sheet {
    private List<DataItem> data = new ArrayList<>();
    private List<DataItem> selected = new ArrayList<>();

    /**
     * Adds a data item to the sheet.
     * @param dataItem The data item to add.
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
     * @param dataItem The data item to remove.
     * @return true if the item is removed successfully, false otherwise.
     */
    public boolean removeData(DataItem dataItem) {
        return data.remove(dataItem);
    }

    /**
     * Returns all data items in the sheet.
     * @return List of data items.
     */
    public List<DataItem> getAllData() {
        return data;
    }

    /**
     * Selects a geo object in the sheet.
     * @param geoObject The geo object to select.
     * @return true if the geo object is selected successfully, false otherwise.
     */
    public boolean selectGeoObject(GeoObject geoObject) {
        if (data.contains(geoObject) && !selected.contains(geoObject)) {
            selected.add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Returns the list of selected data items.
     * @return List of selected items.
     */
    public List<DataItem> getSelected() {
        return selected;
    }
}

/**
 * Represents a generic data item.
 */
abstract class DataItem {
    // Common properties for DataItem can be defined here
}

/**
 * Represents a geometric object that extends DataItem.
 */
abstract class GeoObject extends DataItem {
    // Common properties for GeoObject can be defined here
}

/**
 * Represents a circle shape.
 */
class Circle extends GeoObject {
    // Implementation for Circle
}

/**
 * Represents a rectangle shape.
 */
class Rectangle extends GeoObject {
    // Implementation for Rectangle
}

/**
 * Represents text as a data item.
 */
class Text extends DataItem {
    private String content;

    /**
     * Creates a Text item with specified content.
     * @param content The content of the text.
     */
    public Text(String content) {
        this.content = content;
    }

    /**
     * Returns the content of the text.
     * @return The text content.
     */
    public String getContent() {
        return content;
    }

    /**
     * Sets the content of the text.
     * @param content The new content of the text.
     */
    public void setContent(String content) {
        this.content = content;
    }
}
/*=== COMPILE LOG ===
2025-06-30 14:32:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
