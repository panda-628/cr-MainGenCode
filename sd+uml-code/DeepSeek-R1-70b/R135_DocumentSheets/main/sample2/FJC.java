// DataItem.java
abstract class DataItem {
    private String id;

    public DataItem(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}

// GeoObject.java
abstract class GeoObject extends DataItem {
    public GeoObject(String id) {
        super(id);
    }
}

// Circle.java
class Circle extends GeoObject {
    public Circle(String id) {
        super(id);
    }
}

// Rectangle.java
class Rectangle extends GeoObject {
    public Rectangle(String id) {
        super(id);
    }
}

// Text.java
class Text extends DataItem {
    public Text(String id) {
        super(id);
    }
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
        if (data != null && !this.data.contains(data)) {
            this.data.add(data);
            return true;
        }
        return false;
    }

    public boolean removeData(DataItem data) {
        if (data != null && this.data.contains(data)) {
            this.data.remove(data);
            return true;
        }
        return false;
    }

    public List<DataItem> getAllData() {
        return new ArrayList<>(this.data);
    }

    public List<DataItem> getSelected() {
        return new ArrayList<>(this.selected);
    }

    public void addToSelected(DataItem data) {
        if (data != null && !this.selected.contains(data)) {
            this.selected.add(data);
        }
    }

    public void removeFromSelected(DataItem data) {
        if (data != null && this.selected.contains(data)) {
            this.selected.remove(data);
        }
    }

    public List<DataItem> getCopied() {
        return new ArrayList<>(this.copied);
    }

    public void addToCopied(DataItem data) {
        if (data != null && !this.copied.contains(data)) {
            this.copied.add(data);
        }
    }

    public void removeFromCopied(DataItem data) {
        if (data != null && this.copied.contains(data)) {
            this.copied.remove(data);
        }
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

    public boolean addSheet(Sheet sheet) {
        if (sheet != null && !this.sheets.contains(sheet)) {
            this.sheets.add(sheet);
            return true;
        }
        return false;
    }

    public boolean removeSheet(Sheet sheet) {
        if (this.sheets.size() > 1 && this.sheets.contains(sheet)) {
            this.sheets.remove(sheet);
            return true;
        }
        return false;
    }

    public List<Sheet> getSheets() {
        return new ArrayList<>(this.sheets);
    }

    /**
     * Selects a GeoObject in the specified sheet.
     * @param sourceSheet the sheet containing the GeoObject
     * @param geoObject the GeoObject to select
     * @return true if the GeoObject was selected successfully, false otherwise
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.getAllData().contains(geoObject)) {
            sourceSheet.addToSelected(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Moves a GeoObject from the source sheet to the target sheet.
     * @param sourceSheet the source sheet containing the GeoObject
     * @param targetSheet the target sheet to move the GeoObject to
     * @param geoObject the GeoObject to move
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
     * Copies a selected GeoObject to the clipboard.
     * @param sourceSheet the sheet containing the selected GeoObject
     * @param geoObject the GeoObject to copy
     * @return true if the copy was successful, false otherwise
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.getSelected().contains(geoObject)) {
            this.clipboard = geoObject;
            return true;
        }
        return false;
    }

    /**
     * Pastes the GeoObject from the clipboard to the target sheet.
     * @param targetSheet the target sheet to paste the GeoObject into
     * @return true if the paste was successful, false otherwise
     */
    public boolean pasteGeoObject(Sheet targetSheet) {
        if (this.clipboard != null) {
            return targetSheet.addData(this.clipboard);
        }
        return false;
    }

    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }

    public GeoObject getClipboard() {
        return this.clipboard;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:15:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample2\src\FJC.java:47: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample2\src\FJC.java:48: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample2\src\FJC.java:115: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample2\src\FJC.java:116: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
4 个错误
=== END COMPILE LOG ===*/
