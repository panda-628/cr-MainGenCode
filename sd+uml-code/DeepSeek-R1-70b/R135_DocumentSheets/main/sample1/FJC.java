import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document containing one or more sheets.
 */
class Document {
    private List<Sheet> sheets;
    private GeoObject clipboard;

    public Document() {
        this.sheets = new ArrayList<>();
    }

    /**
     * Adds a new sheet to the document.
     * @param sheet the sheet to be added.
     * @return true if the sheet was added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet != null && !sheets.contains(sheet)) {
            return sheets.add(sheet);
        }
        return false;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet the sheet to be removed.
     * @return true if the sheet was removed successfully, false otherwise.
     * @throws IllegalArgumentException if the document would have no sheets left.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheet != null) {
            if (sheets.size() == 1) {
                return false;
            }
            return sheets.remove(sheet);
        }
        return false;
    }

    /**
     * Retrieves all sheets in the document.
     * @return a list of sheets in the document.
     */
    public List<Sheet> getSheets() {
        return new ArrayList<>(sheets);
    }

    /**
     * Selects a GeoObject in the specified sheet.
     * @param sourceSheet the sheet containing the GeoObject.
     * @param geoObject the GeoObject to select.
     * @return true if the GeoObject was selected successfully, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet != null && geoObject != null && sourceSheet.getData().contains(geoObject)) {
            return sourceSheet.getSelected().add(geoObject);
        }
        return false;
    }

    /**
     * Moves a GeoObject from the source sheet to the target sheet.
     * @param sourceSheet the sheet from which to move the GeoObject.
     * @param targetSheet the sheet to which to move the GeoObject.
     * @param geoObject the GeoObject to move.
     * @return true if the move was successful, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet != null && targetSheet != null && geoObject != null) {
            if (sourceSheet.getData().contains(geoObject)) {
                sourceSheet.removeData(geoObject);
                targetSheet.addData(geoObject);
                return true;
            }
        }
        return false;
    }

    /**
     * Copies a selected GeoObject to the clipboard.
     * @param sourceSheet the sheet containing the GeoObject.
     * @param geoObject the GeoObject to copy.
     * @return true if the GeoObject was copied successfully, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet != null && geoObject != null && sourceSheet.getSelected().contains(geoObject)) {
            this.clipboard = geoObject;
            return true;
        }
        return false;
    }

    /**
     * Pastes the GeoObject from the clipboard to the target sheet.
     * @param targetSheet the sheet to which to paste the GeoObject.
     * @return true if the paste was successful, false otherwise.
     */
    public boolean pasteGeoObject(Sheet targetSheet) {
        if (targetSheet != null && this.clipboard != null) {
            targetSheet.addData(this.clipboard);
            return true;
        }
        return false;
    }

    /**
     * Sets the clipboard content.
     * @param geoObject the GeoObject to store in the clipboard.
     */
    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }
}

/**
 * Represents a sheet within a document, containing various data items.
 */
class Sheet {
    private List<DataItem> data;
    private List<DataItem> selected;
    private List<DataItem> copied;

    public Sheet() {
        this.data = new ArrayList<>();
        this.selected = new ArrayList<>();
        this.copied = new ArrayList<>();
    }

    /**
     * Adds a DataItem to the sheet if it doesn't already exist.
     * @param dataItem the DataItem to add.
     * @return true if the DataItem was added successfully, false otherwise.
     */
    public boolean addData(DataItem dataItem) {
        if (dataItem != null && !data.contains(dataItem)) {
            return data.add(dataItem);
        }
        return false;
    }

    /**
     * Removes a DataItem from the sheet if it exists.
     * @param dataItem the DataItem to remove.
     * @return true if the DataItem was removed successfully, false otherwise.
     */
    public boolean removeData(DataItem dataItem) {
        if (dataItem != null) {
            return data.remove(dataItem);
        }
        return false;
    }

    /**
     * Retrieves all DataItems in the sheet.
     * @return a list of DataItems in the sheet.
     */
    public List<DataItem> getAllData() {
        return new ArrayList<>(data);
    }

    /**
     * Retrieves the selected DataItems in the sheet.
     * @return a list of selected DataItems.
     */
    public List<DataItem> getSelected() {
        return new ArrayList<>(selected);
    }

    /**
     * Retrieves the copied DataItems in the sheet.
     * @return a list of copied DataItems.
     */
    public List<DataItem> getCopied() {
        return new ArrayList<>(copied);
    }
}

/**
 * Abstract base class for all data items that can be placed on a sheet.
 */
abstract class DataItem {
}

/**
 * Abstract class representing a geometric object that can be manipulated.
 */
abstract class GeoObject extends DataItem {
}

/**
 * Represents a circle, a type of GeoObject.
 */
class Circle extends GeoObject {
}

/**
 * Represents a rectangle, a type of GeoObject.
 */
class Rectangle extends GeoObject {
}

/**
 * Represents a text element, a type of DataItem.
 */
class Text extends DataItem {
}
/*=== COMPILE LOG ===
2025-06-28 16:12:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample1\src\FJC.java:58: 错误: 找不到符号
        if (sourceSheet != null && geoObject != null && sourceSheet.getData().contains(geoObject)) {
                                                                   ^
  符号:   方法 getData()
  位置: 类型为Sheet的变量 sourceSheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample1\src\FJC.java:73: 错误: 找不到符号
            if (sourceSheet.getData().contains(geoObject)) {
                           ^
  符号:   方法 getData()
  位置: 类型为Sheet的变量 sourceSheet
2 个错误
=== END COMPILE LOG ===*/
