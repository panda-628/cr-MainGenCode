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
     * @param sheet The sheet to add.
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
     * @param sheet The sheet to remove.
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
     * Returns the list of sheets in the document.
     * @return The list of sheets.
     */
    public List<Sheet> getSheets() {
        return sheets;
    }

    /**
     * Selects and copies a geo object from a sheet.
     * @param sourceSheet The source sheet.
     * @param geoObject The geo object to copy.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.contains(geoObject)) {
            clipboard = geoObject;
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object into an existing target sheet.
     * @param sourceSheet The source sheet.
     * @param targetSheet The target sheet.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (clipboard != null) {
            targetSheet.addGeoObject(geoObject);
            sourceSheet.removeGeoObject(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Sets the clipboard with a geo object.
     * @param geoObject The geo object to set in the clipboard.
     */
    public void setClipboard(GeoObject geoObject) {
        clipboard = geoObject;
    }

    /**
     * Moves a specific data (geo object) from one sheet to another sheet.
     * @param sourceSheet The source sheet.
     * @param targetSheet The target sheet.
     * @param geoObject The geo object to move.
     * @return true if the item is moved successfully, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet.contains(geoObject)) {
            sourceSheet.removeGeoObject(geoObject);
            targetSheet.addGeoObject(geoObject);
            return true;
        }
        return false;
    }
}

/**
 * Represents a sheet containing data items.
 */
class Sheet {
    private List<DataItem> data = new ArrayList<>();
    private List<DataItem> selected = new ArrayList<>();
    private List<DataItem> copied = new ArrayList<>();

    /**
     * Adds data to the sheet.
     * @param data The data to add.
     */
    public void addData(DataItem data) {
        this.data.add(data);
    }

    /**
     * Removes data from the sheet.
     * @param data The data to remove.
     */
    public void removeData(DataItem data) {
        this.data.remove(data);
        this.selected.remove(data);
        this.copied.remove(data);
    }

    /**
     * Returns all data in the sheet.
     * @return The list of data.
     */
    public List<DataItem> getAllData() {
        return data;
    }

    /**
     * Checks if the sheet contains a specific data item.
     * @param data The data item to check.
     * @return true if the sheet contains the data, false otherwise.
     */
    public boolean contains(DataItem data) {
        return data.getDataType() == data.getDataType();
    }

    /**
     * Selects a data item in the sheet.
     * @param data The data item to select.
     */
    public void selectData(DataItem data) {
        selected.add(data);
    }

    /**
     * Deselects a data item in the sheet.
     * @param data The data item to deselect.
     */
    public void deselectData(DataItem data) {
        selected.remove(data);
    }

    /**
     * Copies a data item in the sheet.
     * @param data The data item to copy.
     */
    public void copyData(DataItem data) {
        copied.add(data);
    }

    /**
     * Pastes a data item into the sheet.
     * @param data The data item to paste.
     */
    public void pasteData(DataItem data) {
        data.getDataType();
    }
}

/**
 * Represents a data item.
 */
abstract class DataItem {
    public abstract int getDataType();
}

/**
 * Represents a geo object.
 */
abstract class GeoObject extends DataItem {
    public abstract void select();
    public abstract void copy();
    public abstract void cut();
    public abstract void paste();
    public abstract void move();
}

/**
 * Represents a circle.
 */
class Circle extends GeoObject {
    @Override
    public int getDataType() {
        return 1;
    }

    @Override
    public void select() {
        // Implementation
    }

    @Override
    public void copy() {
        // Implementation
    }

    @Override
    public void cut() {
        // Implementation
    }

    @Override
    public void paste() {
        // Implementation
    }

    @Override
    public void move() {
        // Implementation
    }
}

/**
 * Represents a rectangle.
 */
class Rectangle extends GeoObject {
    @Override
    public int getDataType() {
        return 2;
    }

    @Override
    public void select() {
        // Implementation
    }

    @Override
    public void copy() {
        // Implementation
    }

    @Override
    public void cut() {
        // Implementation
    }

    @Override
    public void paste() {
        // Implementation
    }

    @Override
    public void move() {
        // Implementation
    }
}

/**
 * Represents a text.
 */
class Text extends DataItem {
    @Override
    public int getDataType() {
        return 3;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:28:40
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample8\src\FJC.java:67: 错误: 找不到符号
            targetSheet.addGeoObject(geoObject);
                       ^
  符号:   方法 addGeoObject(GeoObject)
  位置: 类型为Sheet的变量 targetSheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample8\src\FJC.java:68: 错误: 找不到符号
            sourceSheet.removeGeoObject(geoObject);
                       ^
  符号:   方法 removeGeoObject(GeoObject)
  位置: 类型为Sheet的变量 sourceSheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample8\src\FJC.java:91: 错误: 找不到符号
            sourceSheet.removeGeoObject(geoObject);
                       ^
  符号:   方法 removeGeoObject(GeoObject)
  位置: 类型为Sheet的变量 sourceSheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample8\src\FJC.java:92: 错误: 找不到符号
            targetSheet.addGeoObject(geoObject);
                       ^
  符号:   方法 addGeoObject(GeoObject)
  位置: 类型为Sheet的变量 targetSheet
4 个错误
=== END COMPILE LOG ===*/
