import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document containing multiple sheets.
 */
class Document {
    private List<Sheet> sheets;
    private GeoObject clipboard;

    /**
     * Constructs a new document with an empty list of sheets.
     */
    public Document() {
        this.sheets = new ArrayList<>();
        this.clipboard = null;
    }

    /**
     * Adds a sheet to the document if it is not null and not already present.
     * @param sheet The sheet to be added.
     * @return True if the sheet was added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet == null || sheets.contains(sheet)) {
            return false;
        }
        sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet from the document if it exists and the document has more than one sheet.
     * @param sheet The sheet to be removed.
     * @return True if the sheet was removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1 || !sheets.contains(sheet)) {
            return false;
        }
        sheets.remove(sheet);
        return true;
    }

    /**
     * Gets the list of sheets in the document.
     * @return A list of sheets.
     */
    public List<Sheet> getSheets() {
        return new ArrayList<>(sheets);
    }

    /**
     * Selects a geo object on the specified sheet.
     * @param sourceSheet The sheet containing the geo object.
     * @param geoObject The geo object to be selected.
     * @return True if the geo object was selected successfully, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (!sheets.contains(sourceSheet)) {
            return false;
        }
        if (!sourceSheet.getAllData().contains(geoObject)) {
            return false;
        }
        sourceSheet.getSelected().add(geoObject);
        return true;
    }

    /**
     * Moves a geo object from one sheet to another.
     * @param sourceSheet The source sheet containing the geo object.
     * @param targetSheet The target sheet where the geo object will be moved.
     * @param geoObject The geo object to be moved.
     * @return True if the geo object was moved successfully, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (!sheets.contains(sourceSheet) || !sheets.contains(targetSheet)) {
            return false;
        }
        if (sourceSheet == targetSheet) {
            return false;
        }
        if (!sourceSheet.getAllData().contains(geoObject)) {
            return false;
        }
        sourceSheet.removeData(geoObject);
        targetSheet.addData(geoObject);
        return true;
    }

    /**
     * Copies a selected geo object to the clipboard.
     * @param sourceSheet The sheet containing the selected geo object.
     * @param geoObject The geo object to be copied.
     * @return True if the geo object was copied successfully, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (!sheets.contains(sourceSheet)) {
            return false;
        }
        if (!sourceSheet.getSelected().contains(geoObject)) {
            return false;
        }
        this.clipboard = geoObject;
        return true;
    }

    /**
     * Pastes the geo object from the clipboard to the target sheet.
     * @param targetSheet The sheet where the geo object will be pasted.
     * @return True if the paste operation was successful, false otherwise.
     */
    public boolean pasteGeoObject(Sheet targetSheet) {
        if (!sheets.contains(targetSheet)) {
            return false;
        }
        if (this.clipboard == null) {
            return false;
        }
        targetSheet.addData(this.clipboard);
        return true;
    }

    /**
     * Sets the clipboard content.
     * @param geoObject The geo object to be stored in the clipboard.
     */
    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }

    /**
     * Gets the clipboard content.
     * @return The geo object stored in the clipboard.
     */
    public GeoObject getClipboard() {
        return this.clipboard;
    }

    /**
     * Gets the sheets in the document.
     * @return The list of sheets.
     */
    public List<Sheet> getSheetsList() {
        return this.sheets;
    }

    /**
     * Sets the sheets in the document.
     * @param sheets The new list of sheets.
     */
    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
    }
}

/**
 * Represents a sheet within a document, containing various data items.
 */
class Sheet {
    private List<DataItem> data;
    private List<DataItem> selected;
    private List<DataItem> copied;

    /**
     * Constructs a new sheet with empty lists for data, selected, and copied items.
     */
    public Sheet() {
        this.data = new ArrayList<>();
        this.selected = new ArrayList<>();
        this.copied = new ArrayList<>();
    }

    /**
     * Adds a data item to the sheet if it is not already present.
     * @param dataItem The data item to be added.
     */
    public void addData(DataItem dataItem) {
        if (!data.contains(dataItem)) {
            data.add(dataItem);
        }
    }

    /**
     * Removes a data item from the sheet.
     * @param dataItem The data item to be removed.
     */
    public void removeData(DataItem dataItem) {
        data.remove(dataItem);
        selected.remove(dataItem);
        copied.remove(dataItem);
    }

    /**
     * Gets all data items in the sheet.
     * @return A list of data items.
     */
    public List<DataItem> getAllData() {
        return new ArrayList<>(data);
    }

    /**
     * Gets the selected data items in the sheet.
     * @return A list of selected data items.
     */
    public List<DataItem> getSelected() {
        return new ArrayList<>(selected);
    }

    /**
     * Sets the selected data items in the sheet.
     * @param selected The list of selected data items.
     */
    public void setSelected(List<DataItem> selected) {
        this.selected = selected;
    }

    /**
     * Gets the copied data items in the sheet.
     * @return A list of copied data items.
     */
    public List<DataItem> getCopied() {
        return new ArrayList<>(copied);
    }

    /**
     * Sets the copied data items in the sheet.
     * @param copied The list of copied data items.
     */
    public void setCopied(List<DataItem> copied) {
        this.copied = copied;
    }

    /**
     * Gets the data items in the sheet.
     * @return The list of data items.
     */
    public List<DataItem> getData() {
        return this.data;
    }

    /**
     * Sets the data items in the sheet.
     * @param data The new list of data items.
     */
    public void setData(List<DataItem> data) {
        this.data = data;
    }
}

/**
 * Abstract class representing a data item that can be placed on a sheet.
 */
abstract class DataItem {
}

/**
 * Abstract class representing a geometric object that can be selected, copied, and moved.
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
2025-06-28 16:35:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
