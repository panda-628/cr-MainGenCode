import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document made up of one or more sheets.
 */
 class Document {
    private List<Sheet> sheets;
    private GeoObject clipboard;

    /**
     * Constructor to initialize the document with no sheets.
     */
    public Document() {
        this.sheets = new ArrayList<>();
    }

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
     * @return True if the sheet is added successfully, false otherwise.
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
     * @param sheet The sheet to remove.
     * @return True if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheet == null || sheets.size() == 1 && sheets.get(0) == sheet) {
            return false;
        }
        return sheets.remove(sheet);
    }

    /**
     * Selects a geo object from a sheet.
     * @param sourceSheet The sheet from which to select the geo object.
     * @param geoObject The geo object to select.
     * @return True if the selection is successful, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet == null || geoObject == null) {
            return false;
        }
        sourceSheet.selected.clear();
        sourceSheet.selected.add(geoObject);
        return true;
    }

    /**
     * Moves a specific data (geo object) from one sheet to another sheet.
     * @param sourceSheet The source sheet.
     * @param targetSheet The target sheet.
     * @param geoObject The geo object to move.
     * @return True if the move is successful, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet == null || targetSheet == null || geoObject == null) {
            return false;
        }
        if (!sourceSheet.data.contains(geoObject)) {
            return false;
        }
        sourceSheet.data.remove(geoObject);
        targetSheet.data.add(geoObject);
        return true;
    }

    /**
     * Copies a selected geo object to the clipboard.
     * @param sourceSheet The source sheet.
     * @param geoObject The geo object to copy.
     * @return True if the copy is successful, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet == null || geoObject == null) {
            return false;
        }
        if (!sourceSheet.selected.contains(geoObject)) {
            return false;
        }
        clipboard = geoObject;
        return true;
    }

    /**
     * Pastes a geo object from the clipboard to a target sheet.
     * @param targetSheet The target sheet.
     * @param geoObject The geo object to paste.
     * @return True if the paste is successful, false otherwise.
     */
    public boolean pasteGeoObject(Sheet targetSheet, GeoObject geoObject) {
        if (targetSheet == null || geoObject == null) {
            return false;
        }
        if (clipboard == null) {
            return false;
        }
        targetSheet.data.add(geoObject);
        return true;
    }

    /**
     * Sets the clipboard.
     * @param geoObject The geo object to set as the clipboard.
     */
    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }
}

/**
 * Represents a sheet in a document.
 */
class Sheet {
    private List<DataItem> data;
    private List<DataItem> selected;
    private List<DataItem> copied;

    /**
     * Constructor to initialize the sheet with no data.
     */
    public Sheet() {
        this.data = new ArrayList<>();
        this.selected = new ArrayList<>();
        this.copied = new ArrayList<>();
    }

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
    }

    /**
     * Returns a list of all data items in the sheet.
     * @return List of data items.
     */
    public List<DataItem> getAllData() {
        return new ArrayList<>(data);
    }
}

/**
 * Represents data items.
 */
abstract class DataItem {
}

/**
 * Represents geo objects.
 */
abstract class GeoObject extends DataItem {
}

/**
 * Represents a circle shape.
 */
class Circle extends GeoObject {
}

/**
 * Represents a rectangle shape.
 */
class Rectangle extends GeoObject {
}

/**
 * Represents text.
 */
class Text extends DataItem {
}
/*=== COMPILE LOG ===
2025-06-28 21:28:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample7\src\FJC.java:53: 错误: selected 在 Sheet 中是 private 访问控制
        sourceSheet.selected.clear();
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample7\src\FJC.java:54: 错误: selected 在 Sheet 中是 private 访问控制
        sourceSheet.selected.add(geoObject);
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample7\src\FJC.java:69: 错误: data 在 Sheet 中是 private 访问控制
        if (!sourceSheet.data.contains(geoObject)) {
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample7\src\FJC.java:72: 错误: data 在 Sheet 中是 private 访问控制
        sourceSheet.data.remove(geoObject);
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample7\src\FJC.java:73: 错误: data 在 Sheet 中是 private 访问控制
        targetSheet.data.add(geoObject);
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample7\src\FJC.java:87: 错误: selected 在 Sheet 中是 private 访问控制
        if (!sourceSheet.selected.contains(geoObject)) {
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample7\src\FJC.java:107: 错误: data 在 Sheet 中是 private 访问控制
        targetSheet.data.add(geoObject);
                   ^
7 个错误
=== END COMPILE LOG ===*/
