import java.util.ArrayList;
import java.util.List;

/**
 * Represents a geometric object which can be selected, copied, cut, paste, and moved.
 */
abstract class GeoObject {
    private String type;

    public GeoObject(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    /**
     * Selects the geo object.
     */
    public void select() {
        // Implementation to select the geo object
    }

    /**
     * Copies the selected geo object to the clipboard.
     */
    public void copy() {
        // Implementation to copy the selected geo object
    }

    /**
     * Cuts the selected geo object from the sheet.
     */
    public void cut() {
        // Implementation to cut the selected geo object
    }

    /**
     * Pastes the geo object from the clipboard into the sheet.
     */
    public void paste() {
        // Implementation to paste the geo object
    }

    /**
     * Moves the geo object to a new position.
     * @param newPosition The new position for the geo object.
     */
    public void move(String newPosition) {
        // Implementation to move the geo object
    }
}

/**
 * Represents a circle, a type of geo object.
 */
class Circle extends GeoObject {
    public Circle() {
        super("Circle");
    }
}

/**
 * Represents a rectangle, a type of geo object.
 */
class Rectangle extends GeoObject {
    public Rectangle() {
        super("Rectangle");
    }
}

/**
 * Represents a text item, a type of data item.
 */
class Text extends DataItem {
    private String content;

    public Text(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}

/**
 * Represents a data item which can be a geo object or text.
 */
abstract class DataItem {
    private String name;

    public DataItem(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a sheet which contains data items.
 */
class Sheet {
    private List<DataItem> data;
    private List<GeoObject> selected;
    private List<GeoObject> copied;

    public Sheet() {
        data = new ArrayList<>();
        selected = new ArrayList<>();
        copied = new ArrayList<>();
    }

    /**
     * Adds a data item to the sheet.
     * @param dataItem The data item to add.
     * @return true if the data item is added successfully, false otherwise.
     */
    public boolean addData(DataItem dataItem) {
        if (!data.contains(dataItem)) {
            data.add(dataItem);
            return true;
        }
        return false;
    }

    /**
     * Removes a data item from the sheet.
     * @param dataItem The data item to remove.
     * @return true if the data item is removed successfully, false otherwise.
     */
    public boolean removeData(DataItem dataItem) {
        if (data.contains(dataItem)) {
            data.remove(dataItem);
            selected.remove(dataItem);
            copied.remove(dataItem);
            return true;
        }
        return false;
    }

    /**
     * Returns a list of all data items on the sheet.
     * @return A list of data items.
     */
    public List<DataItem> getAllData() {
        return data;
    }

    /**
     * Selects a geo object on the sheet.
     * @param geoObject The geo object to select.
     * @return true if the geo object is selected successfully, false otherwise.
     */
    public boolean selectGeoObject(GeoObject geoObject) {
        if (data.contains(geoObject)) {
            selected.add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Moves a selected geo object to a new position on the sheet.
     * @param newPosition The new position for the geo object.
     */
    public void moveSelectedGeoObject(String newPosition) {
        if (!selected.isEmpty()) {
            selected.get(0).move(newPosition);
        }
    }

    /**
     * Copies the selected geo object to the clipboard.
     */
    public void copySelectedGeoObject() {
        if (!selected.isEmpty()) {
            selected.get(0).copy();
        }
    }

    /**
     * Cuts the selected geo object from the sheet.
     */
    public void cutSelectedGeoObject() {
        if (!selected.isEmpty()) {
            selected.get(0).cut();
        }
    }

    /**
     * Pastes the geo object from the clipboard into the sheet.
     */
    public void pasteGeoObject() {
        // Implementation to paste the geo object
    }
}

/**
 * Represents a document which contains one or more sheets.
 */
class Document {
    private List<Sheet> sheets;

    public Document() {
        sheets = new ArrayList<>();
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
        if (sheets.contains(sheet) && sheets.size() > 1) {
            sheets.remove(sheet);
            return true;
        }
        return false;
    }

    /**
     * Returns a list of all sheets in the document.
     * @return A list of sheets.
     */
    public List<Sheet> getSheets() {
        return sheets;
    }

    /**
     * Selects a geo object on a specific sheet.
     * @param sheet The sheet containing the geo object.
     * @param geoObject The geo object to select.
     * @return true if the geo object is selected successfully, false otherwise.
     */
    public boolean selectGeoObject(Sheet sheet, GeoObject geoObject) {
        return sheet.selectGeoObject(geoObject);
    }

    /**
     * Moves a specific geo object from one sheet to another sheet.
     * @param sourceSheet The sheet containing the geo object.
     * @param targetSheet The sheet to move the geo object to.
     * @param geoObject The geo object to move.
     * @return true if the geo object is moved successfully, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet.removeData(geoObject)) {
            return targetSheet.addData(geoObject);
        }
        return false;
    }

    /**
     * Copies a specific geo object from a sheet to the clipboard.
     * @param sheet The sheet containing the geo object.
     * @param geoObject The geo object to copy.
     * @return true if the geo object is copied successfully, false otherwise.
     */
    public boolean copyGeoObject(Sheet sheet, GeoObject geoObject) {
        if (sheet.selectGeoObject(geoObject)) {
            sheet.copySelectedGeoObject();
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object from the clipboard into a specific sheet.
     * @param sheet The sheet to paste the geo object into.
     * @return true if the geo object is pasted successfully, false otherwise.
     */
    public boolean pasteGeoObject(Sheet sheet) {
        if (!sheet.copied.isEmpty()) {
            return sheet.addData(sheet.copied.get(0));
        }
        return false;
    }

    /**
     * Sets the current geo object in the clipboard.
     * @param geoObject The geo object to set in the clipboard.
     */
    public void setClipboard(GeoObject geoObject) {
        // Implementation to set the clipboard
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:28:43
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample5\src\FJC.java:83: 错误: 无法将类 DataItem中的构造器 DataItem应用到给定类型;
    public Text(String content) {
                                ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample5\src\FJC.java:276: 错误: 不兼容的类型: GeoObject无法转换为DataItem
        if (sourceSheet.removeData(geoObject)) {
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample5\src\FJC.java:277: 错误: 不兼容的类型: GeoObject无法转换为DataItem
            return targetSheet.addData(geoObject);
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample5\src\FJC.java:302: 错误: copied 在 Sheet 中是 private 访问控制
        if (!sheet.copied.isEmpty()) {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample5\src\FJC.java:303: 错误: 不兼容的类型: GeoObject无法转换为DataItem
            return sheet.addData(sheet.copied.get(0));
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample5\src\FJC.java:303: 错误: copied 在 Sheet 中是 private 访问控制
            return sheet.addData(sheet.copied.get(0));
                                      ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
6 个错误
=== END COMPILE LOG ===*/
