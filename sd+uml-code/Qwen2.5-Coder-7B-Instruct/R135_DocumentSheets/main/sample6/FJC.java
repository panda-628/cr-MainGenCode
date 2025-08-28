/**
 * Represents a document containing one or more sheets.
 */
 class Document {
    private List<Sheet> sheets;
    private GeoObject clipboard;

    /**
     * Constructs a new Document.
     */
    public Document() {
        this.sheets = new ArrayList<>();
        this.clipboard = null;
    }

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
     * @return true if the sheet is added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet == null) {
            return false;
        }
        return sheets.add(sheet);
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to remove.
     * @return true if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheet == null || sheets.size() <= 1) {
            return false;
        }
        return sheets.remove(sheet);
    }

    /**
     * Gets the list of sheets in the document.
     * @return The list of sheets.
     */
    public List<Sheet> getSheets() {
        return Collections.unmodifiableList(sheets);
    }

    /**
     * Selects a geo object on a sheet.
     * @param sourceSheet The sheet containing the geo object.
     * @param geoObject The geo object to select.
     * @return true if the geo object is selected successfully, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet == null || geoObject == null) {
            return false;
        }
        sourceSheet.select(geoObject);
        return true;
    }

    /**
     * Moves a geo object from one sheet to another sheet.
     * @param sourceSheet The source sheet containing the geo object.
     * @param targetSheet The target sheet to move the geo object to.
     * @param geoObject The geo object to move.
     * @return true if the geo object is moved successfully, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet == null || targetSheet == null || geoObject == null) {
            return false;
        }
        if (!sourceSheet.contains(geoObject)) {
            return false;
        }
        sourceSheet.removeData(geoObject);
        targetSheet.addData(geoObject);
        return true;
    }

    /**
     * Copies a selected geo object from a sheet to the clipboard.
     * @param sourceSheet The source sheet containing the selected geo object.
     * @param geoObject The geo object to copy.
     * @return true if the geo object is copied successfully, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet == null || geoObject == null) {
            return false;
        }
        if (!sourceSheet.contains(geoObject) || !sourceSheet.isSelected(geoObject)) {
            return false;
        }
        clipboard = geoObject;
        return true;
    }

    /**
     * Pastes a geo object from the clipboard into an existing target sheet.
     * @param targetSheet The target sheet to paste the geo object into.
     * @param geoObject The geo object to paste.
     * @return true if the geo object is pasted successfully, false otherwise.
     */
    public boolean pasteGeoObject(Sheet targetSheet, GeoObject geoObject) {
        if (targetSheet == null || geoObject == null || clipboard == null) {
            return false;
        }
        if (!targetSheet.contains(geoObject)) {
            return false;
        }
        targetSheet.addData(geoObject);
        return true;
    }

    /**
     * Sets the current clipboard content.
     * @param geoObject The geo object to set as clipboard content.
     */
    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }
}

/**
 * Represents a sheet containing data items.
 */
 class Sheet {
    private List<DataItem> data;
    private List<DataItem> selected;
    private List<DataItem> copied;

    /**
     * Constructs a new Sheet.
     */
    public Sheet() {
        this.data = new ArrayList<>();
        this.selected = new ArrayList<>();
        this.copied = new ArrayList<>();
    }

    /**
     * Adds a data item to the sheet.
     * @param dataItem The data item to add.
     */
    public void addData(DataItem dataItem) {
        data.add(dataItem);
    }

    /**
     * Removes a data item from the sheet.
     * @param dataItem The data item to remove.
     */
    public void removeData(DataItem dataItem) {
        data.remove(dataItem);
        selected.remove(dataItem);
        copied.remove(dataItem);
    }

    /**
     * Gets all data items on the sheet.
     * @return The list of data items.
     */
    public List<DataItem> getAllData() {
        return Collections.unmodifiableList(data);
    }

    /**
     * Selects a data item on the sheet.
     * @param dataItem The data item to select.
     */
    public void select(DataItem dataItem) {
        if (!data.contains(dataItem)) {
            return;
        }
        selected.add(dataItem);
    }

    /**
     * Checks if the sheet contains a specific data item.
     * @param dataItem The data item to check.
     * @return true if the sheet contains the data item, false otherwise.
     */
    public boolean contains(DataItem dataItem) {
        return data.contains(dataItem);
    }

    /**
     * Checks if the sheet contains a selected data item.
     * @param dataItem The data item to check.
     * @return true if the sheet contains the selected data item, false otherwise.
     */
    public boolean isSelected(DataItem dataItem) {
        return selected.contains(dataItem);
    }
}

/**
 * Represents a data item, which can be either a geo object or text.
 */
public abstract class DataItem {
}

/**
 * Represents a geo object with type operations.
 */
public abstract class GeoObject extends DataItem {
    public abstract void select();
    public abstract void copy();
    public abstract void cut();
    public abstract void paste();
    public abstract void move();
}

/**
 * Represents a circle geo object.
 */
 class Circle extends GeoObject {
    @Override
    public void select() {
        // Implementation for selecting a circle
    }

    @Override
    public void copy() {
        // Implementation for copying a circle
    }

    @Override
    public void cut() {
        // Implementation for cutting a circle
    }

    @Override
    public void paste() {
        // Implementation for pasting a circle
    }

    @Override
    public void move() {
        // Implementation for moving a circle
    }
}

/**
 * Represents a rectangle geo object.
 */
 class Rectangle extends GeoObject {
    @Override
    public void select() {
        // Implementation for selecting a rectangle
    }

    @Override
    public void copy() {
        // Implementation for copying a rectangle
    }

    @Override
    public void cut() {
        // Implementation for cutting a rectangle
    }

    @Override
    public void paste() {
        // Implementation for pasting a rectangle
    }

    @Override
    public void move() {
        // Implementation for moving a rectangle
    }
}

/**
 * Represents a text data item.
 */
 class Text extends DataItem {
}
/*=== COMPILE LOG ===
2025-06-28 21:28:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:200: 错误: 类 DataItem 是公共的, 应在名为 DataItem.java 的文件中声明
public abstract class DataItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:206: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends DataItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:5: 错误: 找不到符号
    private List<Sheet> sheets;
            ^
  符号:   类 List
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:44: 错误: 找不到符号
    public List<Sheet> getSheets() {
           ^
  符号:   类 List
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:128: 错误: 找不到符号
    private List<DataItem> data;
            ^
  符号:   类 List
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:129: 错误: 找不到符号
    private List<DataItem> selected;
            ^
  符号:   类 List
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:130: 错误: 找不到符号
    private List<DataItem> copied;
            ^
  符号:   类 List
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:163: 错误: 找不到符号
    public List<DataItem> getAllData() {
           ^
  符号:   类 List
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:12: 错误: 找不到符号
        this.sheets = new ArrayList<>();
                          ^
  符号:   类 ArrayList
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:45: 错误: 找不到符号
        return Collections.unmodifiableList(sheets);
               ^
  符号:   变量 Collections
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:136: 错误: 找不到符号
        this.data = new ArrayList<>();
                        ^
  符号:   类 ArrayList
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:137: 错误: 找不到符号
        this.selected = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:138: 错误: 找不到符号
        this.copied = new ArrayList<>();
                          ^
  符号:   类 ArrayList
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:164: 错误: 找不到符号
        return Collections.unmodifiableList(data);
               ^
  符号:   变量 Collections
  位置: 类 Sheet
14 个错误
=== END COMPILE LOG ===*/
