import java.util.ArrayList;
import java.util.List;

/**
 * Represents the clipboard where the selected geo object is stored temporarily.
 */
class Clipboard {
    private GeoObject storedGeoObject;

    /**
     * Stores the selected geo object in the clipboard.
     * @param geoObject The geo object to store.
     */
public Clipboard() {
    }
    public void store(GeoObject geoObject) {
        this.storedGeoObject = geoObject;
    }

    /**
     * Retrieves the stored geo object from the clipboard.
     * @return The stored geo object.
     */
    public GeoObject getStoredGeoObject() {
        return storedGeoObject;
    }
}

/**
 * Represents a generic geo object with operations like select, copy, cut, paste, and move.
 */
abstract class GeoObject {
    private boolean isSelected;

    /**
     * Selects the geo object.
     */
public GeoObject() {
    }
    public void select() {
        isSelected = true;
    }

    /**
     * Copies the geo object.
     * @return The copied geo object.
     */
    public abstract GeoObject copy();

    /**
     * Cuts the geo object.
     * @return The cut geo object.
     */
    public GeoObject cut() {
        GeoObject copied = copy();
        isSelected = false;
        return copied;
    }

    /**
     * Pastes the geo object.
     * @return The pasted geo object.
     */
    public abstract GeoObject paste();

    /**
     * Moves the geo object.
     * @return The moved geo object.
     */
    public GeoObject move() {
        return cut();
    }

    /**
     * Checks if the geo object is selected.
     * @return true if the geo object is selected, false otherwise.
     */
    public boolean isSelected() {
        return isSelected;
    }

    /**
     * Sets the selection status of the geo object.
     * @param selected The selection status to set.
     */
    public void setSelected(boolean selected) {
        isSelected = selected;
    }
}

/**
 * Represents a specific geo object of type circle.
 */
class Circle extends GeoObject {
    @Override
public Circle() {
    }
    public GeoObject copy() {
        return new Circle();
    }

    @Override
    public GeoObject paste() {
        return new Circle();
    }
}

/**
 * Represents a specific geo object of type rectangle.
 */
class Rectangle extends GeoObject {
    @Override
public Rectangle() {
    }
    public GeoObject copy() {
        return new Rectangle();
    }

    @Override
    public GeoObject paste() {
        return new Rectangle();
    }
}

/**
 * Represents a sheet which contains data (geo objects and text).
 */
class Sheet {
    private List<Object> data;
    private List<GeoObject> geos;

    public Sheet() {
        this.data = new ArrayList<>();
        this.geos = new ArrayList<>();
    }

    /**
     * Adds data to the sheet.
     * @param data The data to add.
     * @return true if the data is added successfully, false otherwise.
     */
    public boolean addData(Object data) {
        if (!this.data.contains(data)) {
            this.data.add(data);
            return true;
        }
        return false;
    }

    /**
     * Removes data from the sheet.
     * @param data The data to remove.
     * @return true if the data is removed successfully, false otherwise.
     */
    public boolean removeData(Object data) {
        if (this.data.contains(data)) {
            this.data.remove(data);
            return true;
        }
        return false;
    }

    /**
     * Moves data to another sheet.
     * @param targetSheet The target sheet to move the data to.
     * @param data The data to move.
     * @return true if the data is moved successfully, false otherwise.
     */
    public boolean moveDataToAnotherSheet(Sheet targetSheet, Object data) {
        if (this.data.contains(data)) {
            this.data.remove(data);
            return targetSheet.addData(data);
        }
        return false;
    }

    /**
     * Returns a list of geo objects in the sheet.
     * @return A list of geo objects.
     */
    public List<GeoObject> getGeos() {
        return geos;
    }

    /**
     * Returns a list of data in the sheet.
     * @return A list of data.
     */
    public List<Object> getData() {
        return data;
    }
}

/**
 * Represents the document which contains one or more sheets.
 */
class Document {
    private List<Sheet> sheets;
    private Clipboard clipboard;

    public Document() {
        this.sheets = new ArrayList<>();
        this.clipboard = new Clipboard();
    }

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
        if (sheets.contains(sheet)) {
            if (sheets.size() == 1) {
                return false;
            }
            sheets.remove(sheet);
            return true;
        }
        return false;
    }

    /**
     * Adds data to a specific sheet.
     * @param sheet The sheet to add data to.
     * @param data The data to add.
     * @return true if the data is added successfully, false otherwise.
     */
    public boolean addDataToSheet(Sheet sheet, Object data) {
        return sheet.addData(data);
    }

    /**
     * Moves data from one sheet to another.
     * @param sourceSheet The source sheet to move data from.
     * @param targetSheet The target sheet to move data to.
     * @param data The data to move.
     * @return true if the data is moved successfully, false otherwise.
     */
    public boolean moveDataToSheet(Sheet sourceSheet, Sheet targetSheet, Object data) {
        return sourceSheet.moveDataToAnotherSheet(targetSheet, data);
    }

    /**
     * Selects and copies a geo object from a sheet.
     * @param sheet The sheet to select and copy the geo object from.
     * @param geoObject The geo object to select and copy.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean selectAndCopyGeoObject(Sheet sheet, GeoObject geoObject) {
        if (sheet.getGeos().contains(geoObject)) {
            clipboard.store(geoObject.copy());
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object into an existing target sheet.
     * @param sheet The target sheet to paste the geo object into.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet sheet) {
        GeoObject storedGeoObject = clipboard.getStoredGeoObject();
        if (storedGeoObject != null) {
            sheet.addGeos(storedGeoObject);
            return true;
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:41:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample2\src\FJC.java:270: 错误: 找不到符号
            sheet.addGeos(storedGeoObject);
                 ^
  符号:   方法 addGeos(GeoObject)
  位置: 类型为Sheet的变量 sheet
1 个错误
=== END COMPILE LOG ===*/
