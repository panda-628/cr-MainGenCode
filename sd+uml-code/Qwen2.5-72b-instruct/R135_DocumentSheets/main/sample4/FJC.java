import java.util.*;

/**
 * Represents a document containing multiple sheets.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();

    /**
     * Returns the list of sheets in the document.
     * @return The list of sheets.
     */
    public List<Sheet> getSheets() {
        return sheets;
    }

    /**
     * Sets the list of sheets in the document.
     * @param sheets The list of sheets to set.
     */
    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
    }

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
     * @return True if the sheet is added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet == null) {
            return false;
        }
        return sheets.add(sheet);
    }

    /**
     * Removes a sheet from the document. Ensures at least one sheet remains.
     * @param sheetId The ID of the sheet to remove.
     * @return True if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(String sheetId) {
        if (sheets.size() <= 1) {
            return false; // Ensure at least one sheet remains
        }
        return sheets.removeIf(sheet -> sheet.getId().equals(sheetId));
    }

    /**
     * Moves a geo object from one sheet to another.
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
        if (geoObject == null) {
            return false;
        }

        if (!sourceSheet.removeDataItem(geoObjectId)) {
            return false;
        }

        return targetSheet.addDataItem(geoObject);
    }

    private Sheet findSheetById(String sheetId) {
        return sheets.stream()
                .filter(sheet -> sheet.getId().equals(sheetId))
                .findFirst()
                .orElse(null);
    }
}

/**
 * Represents a sheet containing data items (geo objects and text).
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
     * Returns the list of data items in the sheet.
     * @return The list of data items.
     */
    public List<DataItem> getData() {
        return data;
    }

    /**
     * Sets the list of data items in the sheet.
     * @param data The list of data items to set.
     */
    public void setData(List<DataItem> data) {
        this.data = data;
    }

    /**
     * Adds a data item to the sheet if it doesn't already exist.
     * @param dataItem The data item to add.
     * @return True if the item is added successfully, false otherwise.
     */
    public boolean addDataItem(DataItem dataItem) {
        if (dataItem == null || data.contains(dataItem)) {
            return false;
        }
        return data.add(dataItem);
    }

    /**
     * Removes a data item from the sheet.
     * @param dataItemId The ID of the data item to remove.
     * @return True if the item is removed successfully, false otherwise.
     */
    public boolean removeDataItem(String dataItemId) {
        return data.removeIf(item -> item.getId().equals(dataItemId));
    }

    /**
     * Pastes a geo object from the clipboard into the sheet.
     * @param geoObjectId The ID of the geo object to paste.
     * @return True if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(String geoObjectId) {
        GeoObject geoObject = GeoObject.getClipboard();
        if (geoObject == null || !geoObject.getId().equals(geoObjectId)) {
            return false;
        }
        return addDataItem(geoObject);
    }

    /**
     * Selects geo objects of a specific type.
     * @param geoObjectType The type of geo object to select.
     * @return A list of geo objects of the specified type.
     */
    public List<GeoObject> selectGeoObjectsByType(String geoObjectType) {
        return data.stream()
                .filter(item -> item instanceof GeoObject && ((GeoObject) item).getType().equals(geoObjectType))
                .map(item -> (GeoObject) item)
                .toList();
    }

    /**
     * Counts the types of data items in the sheet.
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

    public GeoObject findGeoObjectById(String geoObjectId) {
        return data.stream()
                .filter(item -> item instanceof GeoObject && item.getId().equals(geoObjectId))
                .map(item -> (GeoObject) item)
                .findFirst()
                .orElse(null);
    }
}

/**
 * Abstract class representing a data item in a sheet.
 */
public abstract class DataItem {
    private String id;

    public DataItem(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

/**
 * Abstract class representing a geometric object.
 */
public abstract class GeoObject extends DataItem {
    private static GeoObject clipboard;

    public GeoObject(String id) {
        super(id);
    }

    /**
     * Copies the geo object to the clipboard.
     * @return True if the copy operation succeeds, false otherwise.
     */
    public boolean copy() {
        clipboard = this;
        return true;
    }

    /**
     * Retrieves the geo object from the clipboard.
     * @return The geo object in the clipboard, or null if empty.
     */
    public static GeoObject getClipboard() {
        return clipboard;
    }

    /**
     * Gets the type of the geo object.
     * @return The type of the geo object.
     */
    public abstract String getType();
}

/**
 * Represents a circle.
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
 * Represents a rectangle.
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
 * Represents a text item.
 */
 class Text extends DataItem {
    private String content;

    public Text(String id, String content) {
        super(id);
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:34:11
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample9\src\FJC.java:186: 错误: 类 DataItem 是公共的, 应在名为 DataItem.java 的文件中声明
public abstract class DataItem {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample9\src\FJC.java:201: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends DataItem {
                ^
2 个错误
=== END COMPILE LOG ===*/
