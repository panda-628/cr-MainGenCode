import java.util.*;

/**
 * Represents a document containing multiple sheets.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private Map<String, GeoObject> clipboard = new HashMap<>();

    /**
     * Get all sheets in the document.
     * @return A list of sheets in the document.
     */
    public List<Sheet> getSheets() {
        return Collections.unmodifiableList(sheets);
    }

    /**
     * Set the sheets of the document.
     * @param sheets The list of sheets to set.
     */
    public void setSheets(List<Sheet> sheets) {
        this.sheets = new ArrayList<>(sheets);
        for (Sheet sheet : this.sheets) {
            sheet.setDocument(this);
        }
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
        sheet.setDocument(this);
        return true;
    }

    /**
     * Remove a sheet from the document.
     * @param sheet The sheet to remove.
     * @return True if the sheet is removed successfully, false otherwise.
     * @throws IllegalArgumentException if attempting to remove the last remaining sheet.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1) {
            throw new IllegalArgumentException("The document must contain at least one sheet.");
        }
        if (sheet == null || !sheets.contains(sheet)) {
            return false;
        }
        sheets.remove(sheet);
        sheet.setDocument(null);
        return true;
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
        if (geoObject == null) {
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
     * @return The sheet with the specified ID, or null if not found.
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
    public void copyGeoObjectToClipboard(GeoObject geoObject) {
        if (geoObject != null && geoObject.isSelected()) {
            clipboard.put(geoObject.getId(), geoObject);
        }
    }

    /**
     * Paste a geo object from the clipboard into a target sheet.
     * @param targetSheetId The ID of the target sheet.
     * @param geoObjectId The ID of the geo object to paste.
     * @return True if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(String targetSheetId, String geoObjectId) {
        Sheet targetSheet = findSheetById(targetSheetId);
        GeoObject geoObject = clipboard.get(geoObjectId);
        if (targetSheet == null || geoObject == null) {
            return false;
        }
        return targetSheet.pasteGeoObject(geoObjectId);
    }
}

/**
 * Represents a sheet containing data items.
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
     * Get the document this sheet belongs to.
     * @return The document.
     */
    public Document getDocument() {
        return document;
    }

    /**
     * Set the document this sheet belongs to.
     * @param document The document to set.
     */
    public void setDocument(Document document) {
        this.document = document;
    }

    /**
     * Get all data items in the sheet.
     * @return A list of data items.
     */
    public List<DataItem> getData() {
        return Collections.unmodifiableList(data);
    }

    /**
     * Set the data items of the sheet.
     * @param data The list of data items to set.
     */
    public void setData(List<DataItem> data) {
        this.data = new ArrayList<>(data);
        for (DataItem item : this.data) {
            item.setSheet(this);
        }
    }

    /**
     * Add a data item to the sheet.
     * @param item The data item to add.
     * @return True if the item is added successfully, false otherwise.
     */
    public boolean addDataItem(DataItem item) {
        if (item == null || data.contains(item)) {
            return false;
        }
        data.add(item);
        item.setSheet(this);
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
        data.remove(itemToRemove);
        itemToRemove.setSheet(null);
        return true;
    }

    /**
     * Find a geo object by its ID.
     * @param geoObjectId The ID of the geo object to find.
     * @return The geo object with the specified ID, or null if not found.
     */
    public GeoObject findGeoObjectById(String geoObjectId) {
        for (DataItem item : data) {
            if (item instanceof GeoObject && item.getId().equals(geoObjectId)) {
                return (GeoObject) item;
            }
        }
        return null;
    }

    /**
     * Paste a geo object into the sheet.
     * @param geoObjectId The ID of the geo object to paste.
     * @return True if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(String geoObjectId) {
        GeoObject geoObject = document != null ? document.clipboard.get(geoObjectId) : null;
        if (geoObject == null) {
            return false;
        }
        GeoObject clonedGeoObject = geoObject.clone();
        return addDataItem(clonedGeoObject);
    }

    /**
     * Find a data item by its ID.
     * @param dataItemId The ID of the data item to find.
     * @return The data item with the specified ID, or null if not found.
     */
    private DataItem findDataItemById(String dataItemId) {
        for (DataItem item : data) {
            if (item.getId().equals(dataItemId)) {
                return item;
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
     * Get the sheet this data item belongs to.
     * @return The sheet.
     */
    public Sheet getSheet() {
        return sheet;
    }

    /**
     * Set the sheet this data item belongs to.
     * @param sheet The sheet to set.
     */
    public void setSheet(Sheet sheet) {
        this.sheet = sheet;
    }
}

/**
 * Abstract base class for geo objects.
 */
public abstract class GeoObject extends DataItem {
    private boolean selected;

    public GeoObject(String id) {
        super(id);
    }

    /**
     * Check if the geo object is selected.
     * @return True if selected, false otherwise.
     */
    public boolean isSelected() {
        return selected;
    }

    /**
     * Select the geo object.
     */
    public void select() {
        this.selected = true;
    }

    /**
     * Deselect the geo object.
     */
    public void deselect() {
        this.selected = false;
    }

    /**
     * Clone the geo object.
     * @return A cloned instance of the geo object.
     */
    public abstract GeoObject clone();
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

    /**
     * Clone the circle.
     * @return A cloned instance of the circle.
     */
    @Override
    public GeoObject clone() {
        return new Circle(this.getId(), this.radius);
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

    /**
     * Clone the rectangle.
     * @return A cloned instance of the rectangle.
     */
    @Override
    public GeoObject clone() {
        return new Rectangle(this.getId(), this.width, this.height);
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
}
/*=== COMPILE LOG ===
2025-07-02 15:34:08
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample6\src\FJC.java:254: 错误: 类 DataItem 是公共的, 应在名为 DataItem.java 的文件中声明
public abstract class DataItem {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample6\src\FJC.java:290: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends DataItem {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample6\src\FJC.java:228: 错误: clipboard 在 Document 中是 private 访问控制
        GeoObject geoObject = document != null ? document.clipboard.get(geoObjectId) : null;
                                                         ^
3 个错误
=== END COMPILE LOG ===*/
