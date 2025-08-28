// DataItem.java
abstract class DataItem {
    // No fields or methods; abstract class
}

// GeoObject.java
abstract class GeoObject extends DataItem {
    // No additional fields or methods; abstract class
}

// Circle.java
class Circle extends GeoObject {
    // No additional fields or methods
}

// Rectangle.java
class Rectangle extends GeoObject {
    // No additional fields or methods
}

// Text.java
class Text extends DataItem {
    // No additional fields or methods
}

// Sheet.java
import java.util.ArrayList;
import java.util.List;

class Sheet {
    private List<DataItem> data;
    private List<DataItem> selected;
    private List<DataItem> copied;

    public Sheet() {
        this.data = new ArrayList<>();
        this.selected = new ArrayList<>();
        this.copied = new ArrayList<>();
    }

    public boolean addData(DataItem data) {
        if (data == null || this.data.contains(data)) {
            return false;
        }
        this.data.add(data);
        return true;
    }

    public boolean removeData(DataItem data) {
        return this.data.remove(data);
    }

    public List<DataItem> getAllData() {
        return new ArrayList<>(this.data);
    }

    public boolean addToSelected(DataItem item) {
        if (!this.selected.contains(item)) {
            this.selected.add(item);
            return true;
        }
        return false;
    }

    public boolean removeFromSelected(DataItem item) {
        return this.selected.remove(item);
    }

    public List<DataItem> getSelected() {
        return new ArrayList<>(this.selected);
    }

    public List<DataItem> getCopied() {
        return new ArrayList<>(this.copied);
    }

    public void setCopied(List<DataItem> copied) {
        this.copied = copied;
    }

    public void setData(List<DataItem> data) {
        this.data = data;
    }

    public void setSelected(List<DataItem> selected) {
        this.selected = selected;
    }
}

// Document.java
import java.util.ArrayList;
import java.util.List;

class Document {
    private List<Sheet> sheets;
    private GeoObject clipboard;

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
        if (sheets.size() <= 1 || !sheets.remove(sheet)) {
            return false;
        }
        return true;
    }

    /**
     * Gets all sheets in the document.
     * @return A list of sheets in the document.
     */
    public List<Sheet> getSheets() {
        return new ArrayList<>(sheets);
    }

    /**
     * Selects a geo object on the specified sheet.
     * @param sourceSheet The sheet containing the geo object.
     * @param geoObject The geo object to be selected.
     * @return true if the geo object was selected successfully, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (!sourceSheet.getAllData().contains(geoObject)) {
            return false;
        }
        return sourceSheet.addToSelected(geoObject);
    }

    /**
     * Moves a geo object from the source sheet to the target sheet.
     * @param sourceSheet The source sheet containing the geo object.
     * @param targetSheet The target sheet to move the geo object to.
     * @param geoObject The geo object to be moved.
     * @return true if the geo object was moved successfully, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (!sourceSheet.getAllData().contains(geoObject)) {
            return false;
        }
        sourceSheet.removeData(geoObject);
        return targetSheet.addData(geoObject);
    }

    /**
     * Copies a selected geo object to the clipboard.
     * @param sourceSheet The sheet containing the selected geo object.
     * @param geoObject The geo object to be copied.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.getSelected().contains(geoObject)) {
            setClipboard(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Pastes the geo object from the clipboard to the target sheet.
     * @param targetSheet The sheet to paste the geo object into.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet targetSheet) {
        if (clipboard == null) {
            return false;
        }
        return targetSheet.addData(clipboard);
    }

    /**
     * Sets the clipboard with the specified geo object.
     * @param geoObject The geo object to be stored in the clipboard.
     */
    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }

    /**
     * Gets the current geo object in the clipboard.
     * @return The geo object in the clipboard, or null if empty.
     */
    public GeoObject getClipboard() {
        return clipboard;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:16:09
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample7\src\FJC.java:27: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample7\src\FJC.java:28: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample7\src\FJC.java:91: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample7\src\FJC.java:92: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
4 个错误
=== END COMPILE LOG ===*/
