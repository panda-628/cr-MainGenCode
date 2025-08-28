import java.util.*;

/**
 * Represents a document containing multiple sheets.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private static GeoObject clipboard; // Static clipboard for copy-paste operations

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
        if (sheet != null && !sheets.contains(sheet)) {
            sheets.add(sheet);
            sheet.setDocument(this); // Maintain bidirectional relationship
            return true;
        }
        return false;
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
            sheetToRemove.setDocument(null); // Break bidirectional relationship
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
        GeoObject geoObject = sourceSheet.findGeoObjectById(geoObjectId);
        if (geoObject != null) {
            sourceSheet.removeDataItem(geoObjectId);
            targetSheet.addDataItem(geoObject);
            return true;
        }
        return false;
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

    /**
     * Copy a geo object to the clipboard.
     * @param geoObject The geo object to copy.
     */
    public static void copyToClipboard(GeoObject geoObject) {
        clipboard = geoObject;
    }

    /**
     * Get the geo object from the clipboard.
     * @return The geo object in the clipboard, or null if empty.
     */
    public static GeoObject getFromClipboard() {
        return clipboard;
    }
}

/**
 * Represents a single sheet containing data items.
 */
 class Sheet {
    private String id;
    private Document document;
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
     * Set the parent document of the sheet.
     * @param document The parent document.
     */
    public void setDocument(Document document) {
        this.document = document;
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
     * @return True if the data item is added successfully, false otherwise.
     */
    public boolean addDataItem(DataItem dataItem) {
        if (dataItem != null && !data.contains(dataItem)) {
            data.add(dataItem);
            dataItem.setSheet(this); // Maintain bidirectional relationship
            return true;
        }
        return false;
    }

    /**
     * Remove a data item from the sheet.
     * @param dataItemId The ID of the data item to remove.
     * @return True if the data item is removed successfully, false otherwise.
     */
    public boolean removeDataItem(String dataItemId) {
        DataItem dataItem = findDataItemById(dataItemId);
        if (dataItem != null) {
            data.remove(dataItem);
            dataItem.setSheet(null); // Break bidirectional relationship
            return true;
        }
        return false;
    }

    /**
     * Paste a geo object into the sheet.
     * @param geoObjectId The ID of the geo object in the clipboard.
     * @return True if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(String geoObjectId) {
        GeoObject clipboardGeoObject = Document.getFromClipboard();
        if (clipboardGeoObject != null && clipboardGeoObject.getId().equals(geoObjectId)) {
            GeoObject clonedGeoObject = clipboardGeoObject.clone();
            return addDataItem(clonedGeoObject);
        }
        return false;
    }

    /**
     * Find a data item by its ID.
     * @param dataItemId The ID of the data item to find.
     * @return The data item if found, null otherwise.
     */
    private DataItem findDataItemById(String dataItemId) {
        for (DataItem dataItem : data) {
            if (dataItem.getId().equals(dataItemId)) {
                return dataItem;
            }
        }
        return null;
    }

    /**
     * Find a geo object by its ID.
     * @param geoObjectId The ID of the geo object to find.
     * @return The geo object if found, null otherwise.
     */
    public GeoObject findGeoObjectById(String geoObjectId) {
        for (DataItem dataItem : data) {
            if (dataItem instanceof GeoObject && dataItem.getId().equals(geoObjectId)) {
                return (GeoObject) dataItem;
            }
        }
        return null;
    }
}

/**
 * Abstract class representing a generic data item.
 */
public abstract class DataItem {
    private String id;
    private Sheet sheet;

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

    /**
     * Set the parent sheet of the data item.
     * @param sheet The parent sheet.
     */
    public void setSheet(Sheet sheet) {
        this.sheet = sheet;
    }

    /**
     * Clone the data item.
     * @return A cloned instance of the data item.
     */
    public abstract DataItem clone();
}

/**
 * Abstract class representing a geo object.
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

    @Override
    public DataItem clone() {
        return new Circle(this.getId());
    }
}

/**
 * Represents a rectangle geo object.
 */
 class Rectangle extends GeoObject {
    public Rectangle(String id) {
        super(id);
    }

    @Override
    public DataItem clone() {
        return new Rectangle(this.getId());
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

    @Override
    public DataItem clone() {
        return new Text(this.getId(), this.content);
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:34:02
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample13\src\FJC.java:230: 错误: 类 DataItem 是公共的, 应在名为 DataItem.java 的文件中声明
public abstract class DataItem {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample13\src\FJC.java:264: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends DataItem {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample13\src\FJC.java:192: 错误: 不兼容的类型: DataItem无法转换为GeoObject
            GeoObject clonedGeoObject = clipboardGeoObject.clone();
                                                                ^
3 个错误
=== END COMPILE LOG ===*/
