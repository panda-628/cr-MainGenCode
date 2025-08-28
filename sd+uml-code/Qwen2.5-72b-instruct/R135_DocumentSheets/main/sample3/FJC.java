import java.util.*;

/**
 * Represents a document containing multiple sheets.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();

    /**
     * Get the list of sheets in the document.
     * @return The list of sheets.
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
            sheet.setDocument(this); // Maintain back-reference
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
            sheet.setDocument(null); // Clear back-reference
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
     * Copy text objects from one sheet to another.
     * @param sourceSheetId The ID of the source sheet.
     * @param targetSheetId The ID of the target sheet.
     * @return The number of text objects copied.
     */
    public int copyTextObjectsBetweenSheets(String sourceSheetId, String targetSheetId) {
        Sheet sourceSheet = findSheetById(sourceSheetId);
        Sheet targetSheet = findSheetById(targetSheetId);

        if (sourceSheet != null && targetSheet != null) {
            int count = 0;
            for (DataItem item : sourceSheet.getData()) {
                if (item instanceof Text) {
                    targetSheet.addDataItem(item);
                    count++;
                }
            }
            return count;
        }
        return 0;
    }

    /**
     * List all geo objects across all sheets.
     * @return A list of all geo objects.
     */
    public List<GeoObject> listAllGeoObjects() {
        List<GeoObject> allGeoObjects = new ArrayList<>();
        for (Sheet sheet : sheets) {
            allGeoObjects.addAll(sheet.selectGeoObjectsByType(null));
        }
        return allGeoObjects;
    }

    /**
     * Find a sheet by its ID.
     * @param sheetId The ID of the sheet.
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
 * Represents a sheet containing data items (geo objects and text).
 */
 class Sheet {
    private String id;
    private Document document;
    private List<DataItem> data = new ArrayList<>();

    private static GeoObject clipboard; // Static clipboard for geo objects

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
     * Set the document this sheet belongs to.
     * @param document The document.
     */
    public void setDocument(Document document) {
        this.document = document;
    }

    /**
     * Get the list of data items in the sheet.
     * @return The list of data items.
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
     * @param geoObjectType The type of geo object (e.g., "Circle", "Rectangle").
     * @return A list of geo objects matching the type.
     */
    public List<GeoObject> selectGeoObjectsByType(String geoObjectType) {
        List<GeoObject> selected = new ArrayList<>();
        for (DataItem item : data) {
            if (item instanceof GeoObject) {
                GeoObject geoObject = (GeoObject) item;
                if (geoObjectType == null || geoObject.getType().equals(geoObjectType)) {
                    selected.add(geoObject);
                }
            }
        }
        return selected;
    }

    /**
     * Count the types of data items in the sheet.
     * @return A map of data item types and their counts.
     */
    public Map<String, Integer> countDataItemTypes() {
        Map<String, Integer> counts = new HashMap<>();
        for (DataItem item : data) {
            String type = item instanceof GeoObject ? ((GeoObject) item).getType() : "Text";
            counts.put(type, counts.getOrDefault(type, 0) + 1);
        }
        return counts;
    }

    /**
     * Paste a geo object into the sheet.
     * @param geoObjectId The ID of the geo object to paste.
     * @return True if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(String geoObjectId) {
        if (clipboard != null && clipboard.getId().equals(geoObjectId)) {
            data.add(clipboard);
            return true;
        }
        return false;
    }

    /**
     * Copy a geo object to the clipboard.
     * @param geoObjectId The ID of the geo object to copy.
     * @return True if the copy operation succeeds, false otherwise.
     */
    public boolean copyGeoObject(String geoObjectId) {
        GeoObject geoObject = findGeoObjectById(geoObjectId);
        if (geoObject != null) {
            clipboard = geoObject;
            return true;
        }
        return false;
    }

    /**
     * Find a data item by its ID.
     * @param dataItemId The ID of the data item.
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
     * Find a geo object by its ID.
     * @param geoObjectId The ID of the geo object.
     * @return The geo object if found, null otherwise.
     */
    private GeoObject findGeoObjectById(String geoObjectId) {
        for (DataItem item : data) {
            if (item instanceof GeoObject && item.getId().equals(geoObjectId)) {
                return (GeoObject) item;
            }
        }
        return null;
    }
}

/**
 * Abstract base class for data items.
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

    /**
     * Get the type of the geo object.
     * @return The type of the geo object.
     */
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
}
/*=== COMPILE LOG ===
2025-07-02 15:34:10
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample8\src\FJC.java:288: 错误: 类 DataItem 是公共的, 应在名为 DataItem.java 的文件中声明
public abstract class DataItem {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample8\src\FJC.java:307: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends DataItem {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample8\src\FJC.java:65: 错误: findGeoObjectById(String) 在 Sheet 中是 private 访问控制
            GeoObject geoObject = sourceSheet.findGeoObjectById(geoObjectId);
                                             ^
3 个错误
=== END COMPILE LOG ===*/
