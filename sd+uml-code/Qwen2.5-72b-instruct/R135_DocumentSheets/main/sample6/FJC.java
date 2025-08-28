import java.util.*;

/**
 * Represents a document containing multiple sheets.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard; // Clipboard to store copied geo objects

    /**
     * Get all sheets in the document.
     * @return A list of sheets.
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
        if (!sheets.contains(sheet)) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    /**
     * Remove a sheet from the document.
     * @param sheet The sheet to remove.
     * @return True if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() > 1 && sheets.contains(sheet)) {
            sheets.remove(sheet);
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

        if (sourceSheet != null && targetSheet != null) {
            GeoObject geoObject = sourceSheet.findGeoObjectById(geoObjectId);
            if (geoObject != null) {
                sourceSheet.removeDataItem(geoObjectId);
                targetSheet.addDataItem(geoObject);
                return true;
            }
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

    public String getId() {
        return id;
    }

    /**
     * Get all data items in the sheet.
     * @return A list of data items.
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
     * @param item The data item to add.
     * @return True if the item is added successfully, false otherwise.
     */
    public boolean addDataItem(DataItem item) {
        if (!data.contains(item)) {
            data.add(item);
            return true;
        }
        return false;
    }

    /**
     * Remove a data item from the sheet.
     * @param dataItemId The ID of the data item to remove.
     * @return True if the item is removed successfully, false otherwise.
     */
    public boolean removeDataItem(String dataItemId) {
        DataItem itemToRemove = findDataItemById(dataItemId);
        if (itemToRemove != null) {
            data.remove(itemToRemove);
            return true;
        }
        return false;
    }

    /**
     * Select geo objects by type.
     * @param geoObjectType The type of geo object to select.
     * @return A list of geo objects matching the type.
     */
    public List<GeoObject> selectGeoObjectsByType(String geoObjectType) {
        List<GeoObject> result = new ArrayList<>();
        for (DataItem item : data) {
            if (item instanceof GeoObject && item.getType().equals(geoObjectType)) {
                result.add((GeoObject) item);
            }
        }
        return result;
    }

    /**
     * Count the number of each type of data item in the sheet.
     * @return A map of data item types to their counts.
     */
    public Map<String, Integer> countDataItemTypes() {
        Map<String, Integer> counts = new HashMap<>();
        for (DataItem item : data) {
            String type = item.getType();
            counts.put(type, counts.getOrDefault(type, 0) + 1);
        }
        return counts;
    }

    /**
     * Paste a geo object from the clipboard into the sheet.
     * @param geoObjectId The ID of the geo object to paste.
     * @return True if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(String geoObjectId) {
        Document document = findParentDocument();
        if (document != null) {
            GeoObject clipboardObject = document.clipboard;
            if (clipboardObject != null && clipboardObject.getId().equals(geoObjectId)) {
                data.add(clipboardObject);
                return true;
            }
        }
        return false;
    }

    /**
     * Find a data item by its ID.
     * @param dataItemId The ID of the data item to find.
     * @return The data item if found, null otherwise.
     */
    private DataItem findDataItemById(String dataItemId) {
        for (DataItem item : data) {
            if (item.getId().equals(dataItemId)) {
                return item;
            }
        }
        return null;
    }

    /**
     * Find the parent document of the sheet.
     * @return The parent document if found, null otherwise.
     */
    private Document findParentDocument() {
        // This method assumes the document is accessible via some mechanism (e.g., dependency injection).
        // For simplicity, it returns null here.
        return null;
    }

    /**
     * Find a geo object by its ID.
     * @param geoObjectId The ID of the geo object to find.
     * @return The geo object if found, null otherwise.
     */
    public GeoObject findGeoObjectById(String geoObjectId) {
        for (DataItem item : data) {
            if (item instanceof GeoObject && item.getId().equals(geoObjectId)) {
                return (GeoObject) item;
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

    public String getId() {
        return id;
    }

    public abstract String getType();
}

/**
 * Abstract base class for geo objects.
 */
public abstract class GeoObject extends DataItem {
    private boolean isSelected;

    public GeoObject(String id) {
        super(id);
        this.isSelected = false;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }

    public abstract String getType();
}

/**
 * Represents a circle geo object.
 */
 class Circle extends GeoObject {
    public Circle(String id) {
        super(id);
    }

    @Override
    public String getType() {
        return "Circle";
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
    public String getType() {
        return "Rectangle";
    }
}

/**
 * Represents a text data item.
 */
 class Text extends DataItem {
    public Text(String id) {
        super(id);
    }

    @Override
    public String getType() {
        return "Text";
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:33:57
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample11\src\FJC.java:234: 错误: 类 DataItem 是公共的, 应在名为 DataItem.java 的文件中声明
public abstract class DataItem {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample11\src\FJC.java:251: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends DataItem {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample11\src\FJC.java:183: 错误: clipboard 在 Document 中是 private 访问控制
            GeoObject clipboardObject = document.clipboard;
                                                ^
3 个错误
=== END COMPILE LOG ===*/
