/**
 * Represents a document which can contain one or more sheets.
 */
 class Document {
    private List<Sheet> sheets;
    private DataItem clipboard;

    /**
     * Constructor to initialize the document.
     */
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
        if (sheet != null && !sheets.contains(sheet)) {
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
        if (sheet != null && sheets.size() > 1 && sheets.contains(sheet)) {
            sheets.remove(sheet);
            return true;
        }
        return false;
    }

    /**
     * Gets all sheets in the document.
     * @return A list of sheets.
     */
    public List<Sheet> getSheets() {
        return new ArrayList<>(sheets);
    }

    /**
     * Sets the clipboard with a geo object.
     * @param geoObject The geo object to set in the clipboard.
     */
    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }

    /**
     * Selects a geo object from a sheet.
     * @param sourceSheet The source sheet containing the geo object.
     * @param geoObject The geo object to select.
     * @return true if the selection is successful, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet != null && geoObject != null && sourceSheet.getAllData().contains(geoObject)) {
            sourceSheet.getSelected().clear();
            sourceSheet.getSelected().add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Moves a specific geo object from one sheet to another sheet.
     * @param sourceSheet The source sheet containing the geo object.
     * @param targetSheet The target sheet to move the geo object to.
     * @param geoObject The geo object to move.
     * @return true if the move operation is successful, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet != null && targetSheet != null && geoObject != null && sourceSheet.getAllData().contains(geoObject)) {
            sourceSheet.removeData(geoObject);
            targetSheet.addData(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Copies a selected geo object from a sheet to the clipboard.
     * @param sourceSheet The source sheet containing the selected geo object.
     * @param geoObject The geo object to copy.
     * @return true if the copy operation is successful, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet != null && geoObject != null && sourceSheet.getSelected().contains(geoObject)) {
            this.clipboard = geoObject;
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object from the clipboard into an existing target sheet.
     * @param targetSheet The target sheet to paste the geo object into.
     * @param geoObject The geo object to paste.
     * @return true if the paste operation is successful, false otherwise.
     */
    public boolean pasteGeoObject(Sheet targetSheet, GeoObject geoObject) {
        if (targetSheet != null && geoObject != null && geoObject.equals(this.clipboard)) {
            targetSheet.addData(geoObject);
            return true;
        }
        return false;
    }
}

/**
 * Represents a sheet which can contain multiple data items.
 */
 class Sheet {
    private List<DataItem> data;
    private List<DataItem> selected;
    private List<DataItem> copied;

    /**
     * Constructor to initialize the sheet.
     */
    public Sheet() {
        this.data = new ArrayList<>();
        this.selected = new ArrayList<>();
        this.copied = new ArrayList<>();
    }

    /**
     * Adds a data item to the sheet.
     * @param data The data item to add.
     */
    public void addData(DataItem data) {
        if (data != null && !data.contains(data)) {
            this.data.add(data);
        }
    }

    /**
     * Removes a data item from the sheet.
     * @param data The data item to remove.
     */
    public void removeData(DataItem data) {
        if (data != null && data.contains(data)) {
            this.data.remove(data);
        }
    }

    /**
     * Gets all data items in the sheet.
     * @return A list of data items.
     */
    public List<DataItem> getAllData() {
        return new ArrayList<>(data);
    }

    /**
     * Gets all selected data items in the sheet.
     * @return A list of selected data items.
     */
    public List<DataItem> getSelected() {
        return new ArrayList<>(selected);
    }

    /**
     * Gets all copied data items in the sheet.
     * @return A list of copied data items.
     */
    public List<DataItem> getCopied() {
        return new ArrayList<>(copied);
    }
}

/**
 * Represents a data item which can be a geo object or text.
 */
public abstract class DataItem {
}

/**
 * Represents a geo object which can be a circle or rectangle.
 */
public abstract class GeoObject extends DataItem {
}

/**
 * Represents a circle which is a geo object.
 */
 class Circle extends GeoObject {
}

/**
 * Represents a rectangle which is a geo object.
 */
 class Rectangle extends GeoObject {
}

/**
 * Represents text which is a data item.
 */
 class Text extends DataItem {
}
/*=== COMPILE LOG ===
2025-06-28 21:28:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:183: 错误: 类 DataItem 是公共的, 应在名为 DataItem.java 的文件中声明
public abstract class DataItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:189: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends DataItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:5: 错误: 找不到符号
    private List<Sheet> sheets;
            ^
  符号:   类 List
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:46: 错误: 找不到符号
    public List<Sheet> getSheets() {
           ^
  符号:   类 List
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:122: 错误: 找不到符号
    private List<DataItem> data;
            ^
  符号:   类 List
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:123: 错误: 找不到符号
    private List<DataItem> selected;
            ^
  符号:   类 List
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:124: 错误: 找不到符号
    private List<DataItem> copied;
            ^
  符号:   类 List
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:159: 错误: 找不到符号
    public List<DataItem> getAllData() {
           ^
  符号:   类 List
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:167: 错误: 找不到符号
    public List<DataItem> getSelected() {
           ^
  符号:   类 List
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:175: 错误: 找不到符号
    public List<DataItem> getCopied() {
           ^
  符号:   类 List
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:12: 错误: 找不到符号
        this.sheets = new ArrayList<>();
                          ^
  符号:   类 ArrayList
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:47: 错误: 找不到符号
        return new ArrayList<>(sheets);
                   ^
  符号:   类 ArrayList
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:130: 错误: 找不到符号
        this.data = new ArrayList<>();
                        ^
  符号:   类 ArrayList
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:131: 错误: 找不到符号
        this.selected = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:132: 错误: 找不到符号
        this.copied = new ArrayList<>();
                          ^
  符号:   类 ArrayList
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:140: 错误: 找不到符号
        if (data != null && !data.contains(data)) {
                                 ^
  符号:   方法 contains(DataItem)
  位置: 类型为DataItem的变量 data
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:150: 错误: 找不到符号
        if (data != null && data.contains(data)) {
                                ^
  符号:   方法 contains(DataItem)
  位置: 类型为DataItem的变量 data
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:160: 错误: 找不到符号
        return new ArrayList<>(data);
                   ^
  符号:   类 ArrayList
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:168: 错误: 找不到符号
        return new ArrayList<>(selected);
                   ^
  符号:   类 ArrayList
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:176: 错误: 找不到符号
        return new ArrayList<>(copied);
                   ^
  符号:   类 ArrayList
  位置: 类 Sheet
20 个错误
=== END COMPILE LOG ===*/
