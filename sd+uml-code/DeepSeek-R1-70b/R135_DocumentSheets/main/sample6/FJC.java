import java.util.ArrayList;
import java.util.List;

 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    /**
     * Adds a sheet to the document.
     * @param sheet the sheet to add
     * @return true if the sheet was added successfully, false otherwise
     */
    public boolean addSheet(Sheet sheet) {
        if (!sheets.contains(sheet)) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet the sheet to remove
     * @return true if the sheet was removed successfully, false otherwise
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() == 1) {
            return false;
        }
        return sheets.remove(sheet);
    }

    /**
     * Gets all sheets in the document.
     * @return a list of sheets
     */
    public List<Sheet> getSheets() {
        return sheets;
    }

    /**
     * Selects a geo object in the specified sheet.
     * @param sourceSheet the sheet containing the geo object
     * @param geoObject the geo object to select
     * @return true if the selection was successful, false otherwise
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.getAllData().contains(geoObject)) {
            sourceSheet.getSelected().add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Moves a geo object from the source sheet to the target sheet.
     * @param sourceSheet the sheet where the geo object is located
     * @param targetSheet the sheet to move the geo object to
     * @param geoObject the geo object to move
     * @return true if the move was successful, false otherwise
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
     * Copies a selected geo object to the clipboard.
     * @param sourceSheet the sheet containing the selected geo object
     * @param geoObject the geo object to copy
     * @return true if the copy was successful, false otherwise
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.getSelected().contains(geoObject)) {
            sourceSheet.getCopied().add(geoObject);
            setClipboard(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Pastes the geo object from the clipboard to the target sheet.
     * @param targetSheet the sheet where the geo object will be pasted
     * @return true if the paste was successful, false otherwise
     */
    public boolean pasteGeoObject(Sheet targetSheet) {
        if (clipboard != null) {
            targetSheet.addData(clipboard);
            return true;
        }
        return false;
    }

    /**
     * Sets the clipboard with the specified geo object.
     * @param geoObject the geo object to store in the clipboard
     */
    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }

    /**
     * Gets the geo object currently in the clipboard.
     * @return the geo object in the clipboard, or null if empty
     */
    public GeoObject getClipboard() {
        return clipboard;
    }
}

class Sheet {
    private List<DataItem> data = new ArrayList<>();
    private List<DataItem> selected = new ArrayList<>();
    private List<DataItem> copied = new ArrayList<>();

    /**
     * Adds a data item to the sheet.
     * @param dataItem the data item to add
     */
    public void addData(DataItem dataItem) {
        if (dataItem != null && !data.contains(dataItem)) {
            data.add(dataItem);
        }
    }

    /**
     * Removes a data item from the sheet.
     * @param dataItem the data item to remove
     */
    public void removeData(DataItem dataItem) {
        data.remove(dataItem);
    }

    /**
     * Gets all data items in the sheet.
     * @return a list of data items
     */
    public List<DataItem> getAllData() {
        return data;
    }

    /**
     * Gets the selected data items in the sheet.
     * @return a list of selected data items
     */
    public List<DataItem> getSelected() {
        return selected;
    }

    /**
     * Sets the selected data items in the sheet.
     * @param selected the list of selected data items
     */
    public void setSelected(List<DataItem> selected) {
        this.selected = selected;
    }

    /**
     * Gets the copied data items in the sheet.
     * @return a list of copied data items
     */
    public List<DataItem> getCopied() {
        return copied;
    }

    /**
     * Sets the copied data items in the sheet.
     * @param copied the list of copied data items
     */
    public void setCopied(List<DataItem> copied) {
        this.copied = copied;
    }
}

abstract class DataItem {
    // Abstract class representing a data item
}

abstract class GeoObject extends DataItem {
    // Abstract class representing a geometric object
}

class Circle extends GeoObject {
    // Concrete class representing a circle
}

class Rectangle extends GeoObject {
    // Concrete class representing a rectangle
}

class Text extends DataItem {
    // Concrete class representing text data
}
/*=== COMPILE LOG ===
2025-06-28 16:33:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
