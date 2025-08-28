import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document made up of one or more sheets.
 */
 class Document {
    private List<Sheet> sheets;
    private List<GeoObject> clipboard;

    /**
     * Constructor to initialize the document.
     */
    public Document() {
        this.sheets = new ArrayList<>();
        this.clipboard = new ArrayList<>();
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
        if (sheets.size() > 1 && sheets.contains(sheet)) {
            sheets.remove(sheet);
            return true;
        }
        return false;
    }

    /**
     * Returns the list of sheets in the document.
     * @return List of sheets.
     */
    public List<Sheet> getSheets() {
        return new ArrayList<>(sheets);
    }

    /**
     * Selects a geo object from a sheet.
     * @param sourceSheet The source sheet.
     * @param geoObject The geo object to be selected.
     * @return true if the geo object is selected successfully, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.contains(geoObject)) {
            sourceSheet.getSelected().add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Moves a specific data (geo object) from one sheet to another sheet.
     * @param sourceSheet The source sheet.
     * @param targetSheet The target sheet.
     * @param geoObject The geo object to be moved.
     * @return true if the geo object is moved successfully, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet.contains(geoObject)) {
            sourceSheet.removeData(geoObject);
            targetSheet.addData(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Copies a selected geo object to the clipboard.
     * @param sourceSheet The source sheet.
     * @param geoObject The geo object to be copied.
     * @return true if the geo object is copied successfully, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.getSelected().contains(geoObject)) {
            clipboard.clear();
            clipboard.add(geoObject.copy());
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object from the clipboard to another sheet.
     * @param sourceSheet The source sheet.
     * @param targetSheet The target sheet.
     * @param geoObject The geo object to be pasted.
     * @return true if the geo object is pasted successfully, false otherwise.
     */
    public boolean pasteGeoObject(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (!clipboard.isEmpty() && geoObject.equals(clipboard.get(0))) {
            targetSheet.addData(geoObject.copy());
            return true;
        }
        return false;
    }

    /**
     * Sets the clipboard with a geo object.
     * @param geoObject The geo object to be set in the clipboard.
     */
    public void setClipboard(GeoObject geoObject) {
        clipboard.clear();
        clipboard.add(geoObject);
    }
}

/**
 * Represents a sheet in the document.
 */
 class Sheet {
    private List<DataItem> data;
    private List<GeoObject> selected;
    private List<GeoObject> copied;

    /**
     * Constructor to initialize a sheet.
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
        this.data.add(data);
    }

    /**
     * Removes data from the sheet.
     * @param data The data item to be removed.
     */
    public void removeData(DataItem data) {
        this.data.remove(data);
    }

    /**
     * Returns all data items in the sheet.
     * @return List of data items.
     */
    public List<DataItem> getAllData() {
        return new ArrayList<>(data);
    }

    /**
     * Returns the selected geo objects in the sheet.
     * @return List of selected geo objects.
     */
    public List<GeoObject> getSelected() {
        return new ArrayList<>(selected);
    }

    /**
     * Checks if the sheet contains a specific data item.
     * @param data The data item to check.
     * @return true if the data item is in the sheet, false otherwise.
     */
    public boolean contains(DataItem data) {
        return data != null && data.equals(data);
    }
}

/**
 * Represents a data item.
 */
public abstract class DataItem {
    /**
     * Copies the data item.
     * @return The copied data item.
     */
    public abstract DataItem copy();
}

/**
 * Represents a geo object, which is a type of data item.
 */
public abstract class GeoObject extends DataItem {
    /**
     * Copies the geo object.
     * @return The copied geo object.
     */
    @Override
    public abstract DataItem copy();

    /**
     * Moves the geo object.
     * @return true if the move operation is successful, false otherwise.
     */
    public abstract boolean move();

    /**
     * Pastes the geo object.
     * @return true if the paste operation is successful, false otherwise.
     */
    public abstract boolean paste();
}

/**
 * Represents a circle, which is a type of geo object.
 */
 class Circle extends GeoObject {
    /**
     * Copies the circle.
     * @return The copied circle.
     */
    @Override
    public DataItem copy() {
        return new Circle();
    }

    /**
     * Moves the circle.
     * @return true if the move operation is successful, false otherwise.
     */
    @Override
    public boolean move() {
        // Implement move logic for Circle
        return true;
    }

    /**
     * Pastes the circle.
     * @return true if the paste operation is successful, false otherwise.
     */
    @Override
    public boolean paste() {
        // Implement paste logic for Circle
        return true;
    }
}

/**
 * Represents a rectangle, which is a type of geo object.
 */
 class Rectangle extends GeoObject {
    /**
     * Copies the rectangle.
     * @return The copied rectangle.
     */
    @Override
    public DataItem copy() {
        return new Rectangle();
    }

    /**
     * Moves the rectangle.
     * @return true if the move operation is successful, false otherwise.
     */
    @Override
    public boolean move() {
        // Implement move logic for Rectangle
        return true;
    }

    /**
     * Pastes the rectangle.
     * @return true if the paste operation is successful, false otherwise.
     */
    @Override
    public boolean paste() {
        // Implement paste logic for Rectangle
        return true;
    }
}

/**
 * Represents text, which is a type of data item.
 */
 class Text extends DataItem {
    /**
     * Copies the text.
     * @return The copied text.
     */
    @Override
    public DataItem copy() {
        return new Text();
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:28:48
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample2\src\FJC.java:185: 错误: 类 DataItem 是公共的, 应在名为 DataItem.java 的文件中声明
public abstract class DataItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample2\src\FJC.java:196: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends DataItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample2\src\FJC.java:92: 错误: 不兼容的类型: DataItem无法转换为GeoObject
            clipboard.add(geoObject.copy());
                                        ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
3 个错误
=== END COMPILE LOG ===*/
