import java.util.*;

/**
 * Represents a document made up of one or more sheets.
 */
 class Document {
    private List<Sheet> sheets;
    private GeoObject clipboard;

    /**
     * Initializes a new instance of the Document class.
     */
    public Document() {
        this.sheets = new ArrayList<>();
        this.clipboard = null;
    }

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to be added.
     * @return true if the sheet is added successfully, false otherwise.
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
     * @param sheet The sheet to be removed.
     * @return true if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() > 1) {
            sheets.remove(sheet);
            return true;
        }
        return false;
    }

    /**
     * Selects and copies a geo object from a sheet.
     * @param sourceSheet The sheet containing the geo object to be copied.
     * @param geoObject The geo object to be copied.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.getSelected().contains(geoObject)) {
            clipboard = geoObject;
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object into an existing target sheet.
     * @param sourceSheet The sheet from which the geo object is pasted.
     * @param targetSheet The sheet into which the geo object is pasted.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (clipboard != null) {
            targetSheet.addData(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Moves a specific data (geo object) from one sheet to another sheet.
     * @param sourceSheet The sheet containing the geo object to be moved.
     * @param targetSheet The sheet into which the geo object is moved.
     * @param geoObject The geo object to be moved.
     * @return true if the item is moved successfully, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet.getData().contains(geoObject)) {
            sourceSheet.removeData(geoObject);
            targetSheet.addData(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Selects a geo object for operation.
     * @param sourceSheet The sheet containing the geo object to be selected.
     * @param geoObject The geo object to be selected.
     * @return true if the selection is successful, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.getData().contains(geoObject)) {
            sourceSheet.getSelected().add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Gets all sheets in the document.
     * @return A list of all sheets in the document.
     */
    public List<Sheet> getSheets() {
        return sheets;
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
 * Represents a sheet containing data items.
 */
class Sheet {
    private List<DataItem> data;
    private List<DataItem> selected;
    private List<DataItem> copied;

    /**
     * Initializes a new instance of the Sheet class.
     */
    public Sheet() {
        this.data = new ArrayList<>();
        this.selected = new ArrayList<>();
        this.copied = new ArrayList<>();
    }

    /**
     * Adds data to the sheet.
     * @param data The data item to be added.
     */
    public void addData(DataItem data) {
        data.setSheet(this);
        data.setSelected(false);
        data.setCopied(false);
        this.data.add(data);
    }

    /**
     * Removes data from the sheet.
     * @param data The data item to be removed.
     */
    public void removeData(DataItem data) {
        data.setSheet(null);
        data.setSelected(false);
        data.setCopied(false);
        this.data.remove(data);
    }

    /**
     * Gets all data items in the sheet.
     * @return A list of all data items in the sheet.
     */
    public List<DataItem> getAllData() {
        return data;
    }

    /**
     * Gets the selected data items in the sheet.
     * @return A list of selected data items in the sheet.
     */
    public List<DataItem> getSelected() {
        return selected;
    }

    /**
     * Gets the copied data items in the sheet.
     * @return A list of copied data items in the sheet.
     */
    public List<DataItem> getCopied() {
        return copied;
    }
}

/**
 * Represents a data item, which can be a geo object or text.
 */
abstract class DataItem {
    private Sheet sheet;
    private boolean selected;
    private boolean copied;

    /**
     * Initializes a new instance of the DataItem class.
     */
    public DataItem() {
        this.sheet = null;
        this.selected = false;
        this.copied = false;
    }

    /**
     * Gets the sheet containing the data item.
     * @return The sheet containing the data item.
     */
    public Sheet getSheet() {
        return sheet;
    }

    /**
     * Sets the sheet containing the data item.
     * @param sheet The sheet containing the data item.
     */
    public void setSheet(Sheet sheet) {
        this.sheet = sheet;
    }

    /**
     * Gets whether the data item is selected.
     * @return true if the data item is selected, false otherwise.
     */
    public boolean isSelected() {
        return selected;
    }

    /**
     * Sets whether the data item is selected.
     * @param selected true if the data item is selected, false otherwise.
     */
    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    /**
     * Gets whether the data item is copied.
     * @return true if the data item is copied, false otherwise.
     */
    public boolean isCopied() {
        return copied;
    }

    /**
     * Sets whether the data item is copied.
     * @param copied true if the data item is copied, false otherwise.
     */
    public void setCopied(boolean copied) {
        this.copied = copied;
    }
}

/**
 * Represents a geo object, which can be a circle or rectangle.
 */
abstract class GeoObject extends DataItem {
    // GeoObject specific properties and methods
}

/**
 * Represents a circle.
 */
class Circle extends GeoObject {
    // Circle specific properties and methods
}

/**
 * Represents a rectangle.
 */
class Rectangle extends GeoObject {
    // Rectangle specific properties and methods
}

/**
 * Represents text.
 */
class Text extends DataItem {
    // Text specific properties and methods
}
/*=== COMPILE LOG ===
2025-06-28 21:28:44
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample9\src\FJC.java:80: 错误: 找不到符号
        if (sourceSheet.getData().contains(geoObject)) {
                       ^
  符号:   方法 getData()
  位置: 类型为Sheet的变量 sourceSheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample9\src\FJC.java:95: 错误: 找不到符号
        if (sourceSheet.getData().contains(geoObject)) {
                       ^
  符号:   方法 getData()
  位置: 类型为Sheet的变量 sourceSheet
2 个错误
=== END COMPILE LOG ===*/
