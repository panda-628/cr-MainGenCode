import java.util.ArrayList;
import java.util.List;

// Abstract class for data items
abstract class DataItem {
    private static List<DataItem> clipboard;

    public static void setClipboard(DataItem geoObject) {
        clipboard = new ArrayList<>();
        clipboard.add(geoObject);
    }

    public static DataItem getClipboard() {
        return clipboard != null && !clipboard.isEmpty() ? clipboard.get(0) : null;
    }
}

// Abstract class for geo objects
abstract class GeoObject extends DataItem {
    // Implement specific geo object operations like select, copy, cut, paste, move
}

// Circle class inheriting from GeoObject
class Circle extends GeoObject {
    // Implement circle-specific operations
}

// Rectangle class inheriting from GeoObject
class Rectangle extends GeoObject {
    // Implement rectangle-specific operations
}

// Text class inheriting from DataItem
class Text extends DataItem {
    // Implement text-specific operations
}

// Sheet class representing a sheet in the document
class Sheet {
    private List<DataItem> data = new ArrayList<>();
    private List<DataItem> selected = new ArrayList<>();
    private List<DataItem> copied = new ArrayList<>();

    /**
     * Adds data to the sheet.
     * @param data The data item to add.
     * @return true if the data is added successfully, false otherwise.
     */
    public boolean addData(DataItem data) {
        if (!data(data)) {
            this.data.add(data);
            return true;
        }
        return false;
    }

    /**
     * Removes data from the sheet.
     * @param data The data item to remove.
     * @return true if the data is removed successfully, false otherwise.
     */
    public boolean removeData(DataItem data) {
        if (data(data)) {
            this.data.remove(data);
            return true;
        }
        return false;
    }

    /**
     * Checks if the sheet contains the given data.
     * @param data The data item to check.
     * @return true if the data is present, false otherwise.
     */
    private boolean data(DataItem data) {
        return this.data.contains(data);
    }

    /**
     * Returns all data items in the sheet.
     * @return A list of data items.
     */
    public List<DataItem> getAllData() {
        return new ArrayList<>(this.data);
    }
}

// Document class representing the document
class Document {
    private List<Sheet> sheets = new ArrayList<>();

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
        if (sheets.contains(sheet) && sheets.size() > 1) {
            sheets.remove(sheet);
            return true;
        }
        return false;
    }

    /**
     * Selects a geo object from a sheet.
     * @param sourceSheet The sheet containing the geo object.
     * @param geoObject The geo object to select.
     * @return true if the selection is successful, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.data.contains(geoObject)) {
            sourceSheet.selected.clear();
            sourceSheet.selected.add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Moves a specific data (geo object) from one sheet to another sheet.
     * @param sourceSheet The source sheet.
     * @param targetSheet The target sheet.
     * @param geoObject The geo object to move.
     * @return true if the item is moved successfully, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet.data.contains(geoObject)) {
            sourceSheet.data.remove(geoObject);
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
        if (sourceSheet.selected.contains(geoObject)) {
            DataItem.setClipboard(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object into an existing target sheet.
     * @param sourceSheet The source sheet.
     * @param targetSheet The target sheet.
     * @param geoObject The geo object to paste.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (DataItem.getClipboard() != null) {
            targetSheet.addData(DataItem.getClipboard());
            return true;
        }
        return false;
    }

    /**
     * Returns all sheets in the document.
     * @return A list of sheets.
     */
    public List<Sheet> getSheets() {
        return new ArrayList<>(sheets);
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:28:42
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample10\src\FJC.java:125: 错误: data 在 Sheet 中是 private 访问控制
        if (sourceSheet.data.contains(geoObject)) {
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample10\src\FJC.java:126: 错误: selected 在 Sheet 中是 private 访问控制
            sourceSheet.selected.clear();
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample10\src\FJC.java:127: 错误: selected 在 Sheet 中是 private 访问控制
            sourceSheet.selected.add(geoObject);
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample10\src\FJC.java:141: 错误: data 在 Sheet 中是 private 访问控制
        if (sourceSheet.data.contains(geoObject)) {
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample10\src\FJC.java:142: 错误: data 在 Sheet 中是 private 访问控制
            sourceSheet.data.remove(geoObject);
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample10\src\FJC.java:156: 错误: selected 在 Sheet 中是 private 访问控制
        if (sourceSheet.selected.contains(geoObject)) {
                       ^
6 个错误
=== END COMPILE LOG ===*/
