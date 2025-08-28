import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document containing multiple sheets.
 */
class Document {
    private List<Sheet> sheets;
    private GeoObject clipboard;

    public Document() {
        this.sheets = new ArrayList<>();
    }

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
     * Selects a geo object in the specified sheet.
     * @param sourceSheet The sheet containing the geo object.
     * @param geoObject The geo object to be selected.
     * @return true if the geo object is selected successfully, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.getAllData().contains(geoObject)) {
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
     * Copies a geo object from the specified sheet to the clipboard.
     * @param sourceSheet The sheet containing the geo object to copy.
     * @param geoObject The geo object to copy.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.getSelected().contains(geoObject)) {
            this.clipboard = geoObject;
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object from the clipboard to the target sheet.
     * @param sourceSheet The sheet from which to paste.
     * @param targetSheet The sheet to paste to.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet sourceSheet, Sheet targetSheet) {
        if (clipboard != null) {
            targetSheet.addData(clipboard);
            return true;
        }
        return false;
    }

    public List<Sheet> getSheets() {
        return sheets;
    }

    public GeoObject getClipboard() {
        return clipboard;
    }

    public void setClipboard(GeoObject clipboard) {
        this.clipboard = clipboard;
    }
}

/**
 * Represents a sheet that contains data items (geo objects and text).
 */
class Sheet {
    private List<DataItem> data;
    private List<DataItem> selected;

    public Sheet() {
        this.data = new ArrayList<>();
        this.selected = new ArrayList<>();
    }

    /**
     * Adds a data item to the sheet.
     * @param data The data item to add.
     * @return true if the item is added successfully, false otherwise.
     */
    public boolean addData(DataItem data) {
        if (!this.data.contains(data)) {
            this.data.add(data);
            return true;
        }
        return false;
    }

    /**
     * Removes a data item from the sheet.
     * @param data The data item to remove.
     * @return true if the item is removed successfully, false otherwise.
     */
    public boolean removeData(DataItem data) {
        return this.data.remove(data);
    }

    /**
     * Selects a geo object in the sheet.
     * @param geoObject The geo object to select.
     */
    public void selectGeoObject(GeoObject geoObject) {
        if (data.contains(geoObject) && !selected.contains(geoObject)) {
            selected.add(geoObject);
        }
    }

    /**
     * Returns all data items in the sheet.
     * @return A list of all data items.
     */
    public List<DataItem> getAllData() {
        return data;
    }

    /**
     * Returns selected data items in the sheet.
     * @return A list of selected data items.
     */
    public List<DataItem> getSelected() {
        return selected;
    }
}

/**
 * Abstract class representing a data item.
 */
abstract class DataItem {
    // Common properties for data items can be defined here.
}

/**
 * Abstract class representing a geo object.
 */
abstract class GeoObject extends DataItem {
    // Common properties for geo objects can be defined here.
}

/**
 * Represents a circle geo object.
 */
class Circle extends GeoObject {
    // Circle specific properties and methods can be defined here.
}

/**
 * Represents a rectangle geo object.
 */
class Rectangle extends GeoObject {
    // Rectangle specific properties and methods can be defined here.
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