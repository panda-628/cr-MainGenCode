import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document containing one or more sheets.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard = null;

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to be added.
     * @return true if the sheet is added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet == null || sheets.contains(sheet)) {
            return false;
        }
        sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to be removed.
     * @return true if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheet == null || sheets.size() == 1 && sheets.contains(sheet)) {
            return false;
        }
        sheets.remove(sheet);
        return true;
    }

    /**
     * Returns the list of sheets in the document.
     * @return List of sheets in the document.
     */
    public List<Sheet> getSheets() {
        return sheets;
    }

    /**
     * Selects a geo object from a sheet.
     * @param sourceSheet The source sheet containing the geo object.
     * @param geoObject The geo object to select.
     * @return true if the geo object is selected successfully, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet == null || geoObject == null || !sourceSheet.getData().contains(geoObject)) {
            return false;
        }
        sourceSheet.setSelected(geoObject);
        return true;
    }

    /**
     * Moves a specific geo object from one sheet to another sheet.
     * @param sourceSheet The source sheet containing the geo object.
     * @param targetSheet The target sheet to move the geo object to.
     * @param geoObject The geo object to move.
     * @return true if the geo object is moved successfully, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet == null || targetSheet == null || geoObject == null || !sourceSheet.getData().contains(geoObject)) {
            return false;
        }
        sourceSheet.removeData(geoObject);
        targetSheet.addData(geoObject);
        return true;
    }

    /**
     * Selects a geo object and copies it to the clipboard.
     * @param sourceSheet The source sheet containing the geo object.
     * @param geoObject The geo object to copy.
     * @return true if the geo object is copied successfully, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet == null || geoObject == null || !sourceSheet.getData().contains(geoObject)) {
            return false;
        }
        clipboard = geoObject;
        return true;
    }

    /**
     * Pastes a geo object from the clipboard into a target sheet.
     * @param targetSheet The target sheet to paste the geo object to.
     * @return true if the geo object is pasted successfully, false otherwise.
     */
    public boolean pasteGeoObject(Sheet targetSheet) {
        if (targetSheet == null || clipboard == null) {
            return false;
        }
        targetSheet.addData(clipboard);
        return true;
    }

    /**
     * Sets the clipboard with a geo object.
     * @param geoObject The geo object to set in the clipboard.
     */
    public void setClipboard(GeoObject geoObject) {
        clipboard = geoObject;
    }
}

/**
 * Represents a sheet in a document.
 */
class Sheet {
    private List<DataItem> data = new ArrayList<>();
    private List<DataItem> selected = new ArrayList<>();
    private List<DataItem> copied = new ArrayList<>();

    /**
     * Adds data to the sheet.
     * @param dataItem The data item to add.
     */
    public void addData(DataItem dataItem) {
        if (dataItem != null && !data.contains(dataItem)) {
            data.add(dataItem);
        }
    }

    /**
     * Removes data from the sheet.
     * @param dataItem The data item to remove.
     */
    public void removeData(DataItem dataItem) {
        if (dataItem != null && data.contains(dataItem)) {
            data.remove(dataItem);
        }
    }

    /**
     * Returns the list of all data items in the sheet.
     * @return List of all data items in the sheet.
     */
    public List<DataItem> getAllData() {
        return data;
    }

    /**
     * Selects a data item in the sheet.
     * @param dataItem The data item to select.
     */
    public void setSelected(DataItem dataItem) {
        if (dataItem != null && data.contains(dataItem)) {
            selected.add(dataItem);
        }
    }

    /**
     * Returns the list of selected data items in the sheet.
     * @return List of selected data items in the sheet.
     */
    public List<DataItem> getSelected() {
        return selected;
    }

    /**
     * Copies a data item from the sheet to a clipboard.
     * @param dataItem The data item to copy.
     */
    public void copyData(DataItem dataItem) {
        if (dataItem != null && data.contains(dataItem)) {
            copied.add(dataItem);
        }
    }

    /**
     * Pastes a data item from a clipboard into the sheet.
     * @param dataItem The data item to paste.
     */
    public void pasteData(DataItem dataItem) {
        if (dataItem != null && copied.contains(dataItem)) {
            data.add(dataItem);
        }
    }
}

/**
 * Represents a data item in a sheet.
 */
abstract class DataItem {
}

/**
 * Represents a geo object, which can be a circle, rectangle, or text.
 */
abstract class GeoObject extends DataItem {
}

/**
 * Represents a circle geo object.
 */
class Circle extends GeoObject {
}

/**
 * Represents a rectangle geo object.
 */
class Rectangle extends GeoObject {
}

/**
 * Represents text data item.
 */
class Text extends DataItem {
}
/*=== COMPILE LOG ===
2025-06-28 21:28:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample3\src\FJC.java:52: 错误: 找不到符号
        if (sourceSheet == null || geoObject == null || !sourceSheet.getData().contains(geoObject)) {
                                                                    ^
  符号:   方法 getData()
  位置: 类型为Sheet的变量 sourceSheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample3\src\FJC.java:67: 错误: 找不到符号
        if (sourceSheet == null || targetSheet == null || geoObject == null || !sourceSheet.getData().contains(geoObject)) {
                                                                                           ^
  符号:   方法 getData()
  位置: 类型为Sheet的变量 sourceSheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample3\src\FJC.java:82: 错误: 找不到符号
        if (sourceSheet == null || geoObject == null || !sourceSheet.getData().contains(geoObject)) {
                                                                    ^
  符号:   方法 getData()
  位置: 类型为Sheet的变量 sourceSheet
3 个错误
=== END COMPILE LOG ===*/
