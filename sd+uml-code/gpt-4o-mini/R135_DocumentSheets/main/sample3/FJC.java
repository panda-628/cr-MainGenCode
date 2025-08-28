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
     * @throws IllegalStateException if attempting to remove the last remaining sheet.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() > 1 && sheets.contains(sheet)) {
            sheets.remove(sheet);
            return true;
        } else if (sheets.size() == 1) {
            throw new IllegalStateException("Cannot remove the last remaining sheet.");
        }
        return false;
    }

    /**
     * Selects a geo object in the specified sheet.
     * @param sourceSheet The sheet containing the geo object.
     * @param geoObject The geo object to select.
     * @return true if the geo object is selected, false if not found.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        return sourceSheet.selectGeoObject(geoObject);
    }

    /**
     * Moves a geo object from one sheet to another.
     * @param sourceSheet The sheet from which to move the geo object.
     * @param targetSheet The sheet to which to move the geo object.
     * @param geoObject The geo object to move.
     * @return true if the geo object is moved successfully, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet.getAllData().contains(geoObject)) {
            sourceSheet.removeData(geoObject);
            targetSheet.addData(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Copies a selected geo object.
     * @param sourceSheet The sheet containing the selected geo object.
     * @param geoObject The geo object to copy.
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
     * Pastes a geo object into a target sheet.
     * @param sourceSheet The sheet where the geo object is being pasted from.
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
     * Sets the clipboard with a geo object.
     * @param geoObject The geo object to set in the clipboard.
     */
    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }

    /**
     * Gets the list of sheets in the document.
     * @return List of sheets in the document.
     */
    public List<Sheet> getSheets() {
        return sheets;
    }
}

/**
 * Represents a sheet that contains data items.
 */
class Sheet {
    private List<DataItem> data = new ArrayList<>();
    private List<DataItem> selected = new ArrayList<>();

    /**
     * Adds a data item to the sheet.
     * @param dataItem The data item to add.
     * @return true if the item is added successfully, false if it already exists.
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
     * @return true if the item is removed successfully, false if it does not exist.
     */
    public boolean removeData(DataItem dataItem) {
        return data.remove(dataItem);
    }

    /**
     * Gets all data items in the sheet.
     * @return List of all data items in the sheet.
     */
    public List<DataItem> getAllData() {
        return new ArrayList<>(data);
    }

    /**
     * Selects a geo object in the sheet.
     * @param geoObject The geo object to select.
     * @return true if selected successfully, false otherwise.
     */
    public boolean selectGeoObject(GeoObject geoObject) {
        if (data.contains(geoObject) && !selected.contains(geoObject)) {
            selected.add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Checks if the geo object is selected.
     * @param geoObject The geo object to check.
     * @return true if the geo object is selected, false otherwise.
     */
    public boolean isSelected(GeoObject geoObject) {
        return selected.contains(geoObject);
    }
}

/**
 * Abstract base class for data items.
 */
abstract class DataItem {
    // Common properties for all data items can be added here
}

/**
 * Abstract base class for geo objects.
 */
abstract class GeoObject extends DataItem {
    // Properties specific to geo objects can be added here
}

/**
 * Represents a circle geo object.
 */
class Circle extends GeoObject {
    // Circle specific properties and methods can be added here
}

/**
 * Represents a rectangle geo object.
 */
class Rectangle extends GeoObject {
    // Rectangle specific properties and methods can be added here
}

/**
 * Represents a text data item.
 */
class Text extends DataItem {
    // Text specific properties and methods can be added here
}
/*=== COMPILE LOG ===
2025-06-30 14:31:21
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
