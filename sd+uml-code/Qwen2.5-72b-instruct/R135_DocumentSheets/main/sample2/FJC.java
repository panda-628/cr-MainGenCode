import java.util.*;

/**
 * Represents a document containing multiple sheets.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard; // Stores copied geo objects

    /**
     * Returns the list of sheets in the document.
     * @return List of sheets.
     */
    public List<Sheet> getSheets() {
        return sheets;
    }

    /**
     * Sets the list of sheets in the document.
     * @param sheets List of sheets to set.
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
        if (sheets.contains(sheet)) {
            return false; // Sheet already exists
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
            return false; // Cannot remove the last sheet
        }
        return sheets.removeIf(sheet -> sheet.getId().equals(sheetId));
    }

    /**
     * Moves a geo object from one sheet to another.
     * @param sourceSheetId ID of the source sheet.
     * @param targetSheetId ID of the target sheet.
     * @param geoObjectId ID of the geo object to move.
     * @return True if the move operation succeeds, false otherwise.
     */
    public boolean moveGeoObject(String sourceSheetId, String targetSheetId, String geoObjectId) {
        Sheet sourceSheet = findSheetById(sourceSheetId);
        Sheet targetSheet = findSheetById(targetSheetId);

        if (sourceSheet == null || targetSheet == null) {
            return false; // Invalid sheet IDs
        }

        GeoObject geoObject = sourceSheet.findGeoObjectById(geoObjectId);
        if (geoObject == null) {
            return false; // Geo object not found in source sheet
        }

        if (!sourceSheet.removeDataItem(geoObjectId)) {
            return false; // Failed to remove from source sheet
        }

        return targetSheet.addDataItem(geoObject); // Add to target sheet
    }

    /**
     * Lists all geo objects across all sheets.
     * @return A list of all geo objects.
     */
    public List<GeoObject> listAllGeoObjects() {
        List<GeoObject> allGeoObjects = new ArrayList<>();
        for (Sheet sheet : sheets) {
            allGeoObjects.addAll(sheet.selectGeoObjectsByType(null)); // Select all types
        }
        return allGeoObjects;
    }

    /**
     * Finds a sheet by its ID.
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
 * Represents a single sheet containing data items.
 */
 class Sheet {
    private String id;
    private List<DataItem> data = new ArrayList<>();

    public Sheet(String id) {
        this.id = id;
    }

    /**
     * Returns the ID of the sheet.
     * @return The sheet ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the list of data items in the sheet.
     * @return List of data items.
     */
    public List<DataItem> getData() {
        return data;
    }

    /**
     * Sets the list of data items in the sheet.
     * @param data List of data items to set.
     */
    public void setData(List<DataItem> data) {
        this.data = data;
    }

    /**
     * Adds a data item to the sheet.
     * @param dataItem The data item to add.
     * @return True if the item is added successfully, false otherwise.
     */
    public boolean addDataItem(DataItem dataItem) {
        if (data.contains(dataItem)) {
            return false; // Item already exists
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
        // Assuming clipboard is managed externally (e.g., in Document)
        return false; // Placeholder logic
    }

    /**
     * Selects and returns geo objects of a specific type.
     * @param geoObjectType The type of geo object to select (null for all types).
     * @return A list of matching geo objects.
     */
    public List<GeoObject> selectGeoObjectsByType(String geoObjectType) {
        List<GeoObject> result = new ArrayList<>();
        for (DataItem item : data) {
            if (item instanceof GeoObject) {
                GeoObject geoObject = (GeoObject) item;
                if (geoObjectType == null || geoObject.getType().equals(geoObjectType)) {
                    result.add(geoObject);
                }
            }
        }
        return result;
    }

    /**
     * Counts the number of each type of data item in the sheet.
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
     * Finds a geo object by its ID.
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

    /**
     * Returns the ID of the data item.
     * @return The data item ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the type of the data item.
     * @return The type of the data item.
     */
    public abstract String getType();
}

/**
 * Abstract base class for all geo objects.
 */
public abstract class GeoObject extends DataItem {
    private boolean isSelected;

    public GeoObject(String id) {
        super(id);
    }

    /**
     * Returns whether the geo object is selected.
     * @return True if selected, false otherwise.
     */
    public boolean isSelected() {
        return isSelected;
    }

    /**
     * Sets the selection state of the geo object.
     * @param selected True to select, false to deselect.
     */
    public void setSelected(boolean selected) {
        isSelected = selected;
    }
}

/**
 * Represents a circle geo object.
 */
 class Circle extends GeoObject {
    private double radius;

    public Circle(String id, double radius) {
        super(id);
        this.radius = radius;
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
    private double width;
    private double height;

    public Rectangle(String id, double width, double height) {
        super(id);
        this.width = width;
        this.height = height;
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
    private String content;

    public Text(String id, String content) {
        super(id);
        this.content = content;
    }

    @Override
    public String getType() {
        return "Text";
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:34:08
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample7\src\FJC.java:219: 错误: 类 DataItem 是公共的, 应在名为 DataItem.java 的文件中声明
public abstract class DataItem {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample7\src\FJC.java:244: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends DataItem {
                ^
2 个错误
=== END COMPILE LOG ===*/
