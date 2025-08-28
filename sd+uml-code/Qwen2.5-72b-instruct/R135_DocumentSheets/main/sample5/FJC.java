import java.util.*;

/**
 * Represents a document containing multiple sheets.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private static GeoObject clipboard; // Static clipboard for copied geo objects

    /**
     * Get all sheets in the document.
     * @return A list of sheets in the document.
     */
    public List<Sheet> getSheets() {
        return sheets;
    }

    /**
     * Set the list of sheets in the document.
     * @param sheets The list of sheets to set.
     */
    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
    }

    /**
     * Add a sheet to the document.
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
     * Remove a sheet from the document.
     * @param sheetId The ID of the sheet to remove.
     * @return True if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(String sheetId) {
        if (sheets.size() <= 1) {
            return false; // Cannot remove the last sheet
        }
        Sheet sheetToRemove = findSheetById(sheetId);
        if (sheetToRemove != null) {
            sheets.remove(sheetToRemove);
            return true;
        }
        return false;
    }

    /**
     * Move a geo object from one sheet to another.
     * @param sourceSheetId The ID of the source sheet.
     * @param targetSheetId The ID of the target sheet.
     * @param geoObjectId The ID of the geo object to move.
     * @return True if the geo object is moved successfully, false otherwise.
     */
    public boolean moveGeoObject(String sourceSheetId, String targetSheetId, String geoObjectId) {
        Sheet sourceSheet = findSheetById(sourceSheetId);
        Sheet targetSheet = findSheetById(targetSheetId);
        if (sourceSheet == null || targetSheet == null) {
            return false;
        }
        DataItem geoObject = sourceSheet.findDataItemById(geoObjectId);
        if (!(geoObject instanceof GeoObject)) {
            return false;
        }
        if (!sourceSheet.removeDataItem(geoObjectId)) {
            return false;
        }
        return targetSheet.addDataItem(geoObject);
    }

    /**
     * Find a sheet by its ID.
     * @param sheetId The ID of the sheet to find.
     * @return The sheet if found, null otherwise.
     */
    private Sheet findSheetById(String sheetId) {
        for (Sheet sheet : sheets) {
            if (sheet.getId().equals(sheetId)) {
                return sheet;
            }
        }
        return null;
    }
}

/**
 * Represents a sheet containing data items.
 */
 class Sheet {
    private String id;
    private List<DataItem> data = new ArrayList<>();

    public Sheet(String id) {
        this.id = id;
    }

    /**
     * Get the ID of the sheet.
     * @return The ID of the sheet.
     */
    public String getId() {
        return id;
    }

    /**
     * Get all data items in the sheet.
     * @return A list of data items in the sheet.
     */
    public List<DataItem> getData() {
        return data;
    }

    /**
     * Set the list of data items in the sheet.
     * @param data The list of data items to set.
     */
    public void setData(List<DataItem> data) {
        this.data = data;
    }

    /**
     * Add a data item to the sheet.
     * @param dataItem The data item to add.
     * @return True if the item is added successfully, false otherwise.
     */
    public boolean addDataItem(DataItem dataItem) {
        if (dataItem == null || data.contains(dataItem)) {
            return false;
        }
        data.add(dataItem);
        return true;
    }

    /**
     * Remove a data item from the sheet.
     * @param dataItemId The ID of the data item to remove.
     * @return True if the item is removed successfully, false otherwise.
     */
    public boolean removeDataItem(String dataItemId) {
        DataItem itemToRemove = findDataItemById(dataItemId);
        if (itemToRemove == null) {
            return false;
        }
        return data.remove(itemToRemove);
    }

    /**
     * Paste a geo object from the clipboard into the sheet.
     * @param geoObjectId The ID of the geo object to paste.
     * @return True if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(String geoObjectId) {
        if (Document.clipboard == null || !Document.clipboard.getId().equals(geoObjectId)) {
            return false;
        }
        return addDataItem(Document.clipboard);
    }

    /**
     * Find a data item by its ID.
     * @param dataItemId The ID of the data item to find.
     * @return The data item if found, null otherwise.
     */
    public DataItem findDataItemById(String dataItemId) {
        for (DataItem item : data) {
            if (item.getId().equals(dataItemId)) {
                return item;
            }
        }
        return null;
    }
}

/**
 * Abstract base class for all data items.
 */
public abstract class DataItem {
    private String id;

    public DataItem(String id) {
        this.id = id;
    }

    /**
     * Get the ID of the data item.
     * @return The ID of the data item.
     */
    public String getId() {
        return id;
    }
}

/**
 * Abstract base class for geo objects.
 */
public abstract class GeoObject extends DataItem {
    public GeoObject(String id) {
        super(id);
    }
}

/**
 * Represents a circle geo object.
 */
 class Circle extends GeoObject {
    public Circle(String id) {
        super(id);
    }
}

/**
 * Represents a rectangle geo object.
 */
 class Rectangle extends GeoObject {
    public Rectangle(String id) {
        super(id);
    }
}

/**
 * Represents a text data item.
 */
 class Text extends DataItem {
    private String content;

    public Text(String id, String content) {
        super(id);
        this.content = content;
    }

    /**
     * Get the content of the text.
     * @return The content of the text.
     */
    public String getContent() {
        return content;
    }

    /**
     * Set the content of the text.
     * @param content The content to set.
     */
    public void setContent(String content) {
        this.content = content;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:33:55
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample10\src\FJC.java:185: 错误: 类 DataItem 是公共的, 应在名为 DataItem.java 的文件中声明
public abstract class DataItem {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample10\src\FJC.java:204: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends DataItem {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample10\src\FJC.java:161: 错误: clipboard 在 Document 中是 private 访问控制
        if (Document.clipboard == null || !Document.clipboard.getId().equals(geoObjectId)) {
                    ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample10\src\FJC.java:161: 错误: clipboard 在 Document 中是 private 访问控制
        if (Document.clipboard == null || !Document.clipboard.getId().equals(geoObjectId)) {
                                                   ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample10\src\FJC.java:164: 错误: clipboard 在 Document 中是 private 访问控制
        return addDataItem(Document.clipboard);
                                   ^
5 个错误
=== END COMPILE LOG ===*/
