import java.util.*;

/**
 * Represents a document containing multiple sheets.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private static Map<String, GeoObject> clipboard = new HashMap<>(); // Global clipboard

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to be added.
     * @return True if the sheet is added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet == null || sheets.contains(sheet)) {
            return false;
        }
        sheets.add(sheet);
        sheet.setDocument(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Removes a sheet from the document. The document must contain at least one sheet.
     * @param sheetId The ID of the sheet to be removed.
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
     * Moves a geo object from one sheet to another.
     * @param sourceSheetId The ID of the source sheet.
     * @param targetSheetId The ID of the target sheet.
     * @param geoObjectId The ID of the geo object to be moved.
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
        if (sourceSheet.removeDataItem(geoObjectId)) {
            targetSheet.addDataItem(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Lists all geo objects across all sheets.
     * @return A list of all geo objects in the document.
     */
    public List<GeoObject> listAllGeoObjects() {
        List<GeoObject> allGeoObjects = new ArrayList<>();
        for (Sheet sheet : sheets) {
            for (DataItem dataItem : sheet.getData()) {
                if (dataItem instanceof GeoObject) {
                    allGeoObjects.add((GeoObject) dataItem);
                }
            }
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

    /**
     * Gets the list of sheets in the document.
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
     * Gets the global clipboard.
     * @return The clipboard containing copied geo objects.
     */
    public static Map<String, GeoObject> getClipboard() {
        return clipboard;
    }
}

/**
 * Represents a sheet in a document.
 */
 class Sheet {
    private String id;
    private Document document;
    private List<DataItem> data = new ArrayList<>();

    public Sheet(String id) {
        this.id = id;
    }

    /**
     * Adds a data item to the sheet if it does not already exist.
     * @param dataItem The data item to be added.
     * @return True if the data item is added successfully, false otherwise.
     */
    public boolean addDataItem(DataItem dataItem) {
        if (dataItem == null || data.contains(dataItem)) {
            return false;
        }
        data.add(dataItem);
        return true;
    }

    /**
     * Removes a data item from the sheet.
     * @param dataItemId The ID of the data item to be removed.
     * @return True if the data item is removed successfully, false otherwise.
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
     * Pastes a geo object from the clipboard into the sheet.
     * @param geoObjectId The ID of the geo object to paste.
     * @return True if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(String geoObjectId) {
        GeoObject geoObject = Document.getClipboard().get(geoObjectId);
        if (geoObject == null) {
            return false;
        }
        return addDataItem(geoObject);
    }

    /**
     * Selects geo objects of a specific type.
     * @param geoObjectType The type of geo object to select (e.g., "Circle", "Rectangle").
     * @return A list of geo objects of the specified type.
     */
    public List<GeoObject> selectGeoObjectsByType(String geoObjectType) {
        List<GeoObject> selectedObjects = new ArrayList<>();
        for (DataItem dataItem : data) {
            if (dataItem instanceof GeoObject && dataItem.getClass().getSimpleName().equals(geoObjectType)) {
                selectedObjects.add((GeoObject) dataItem);
            }
        }
        return selectedObjects;
    }

    /**
     * Counts the number of each type of data item in the sheet.
     * @return A map where keys are data item types and values are their counts.
     */
    public Map<String, Integer> countDataItemTypes() {
        Map<String, Integer> counts = new HashMap<>();
        for (DataItem dataItem : data) {
            String type = dataItem.getClass().getSimpleName();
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
        for (DataItem dataItem : data) {
            if (dataItem instanceof GeoObject && ((GeoObject) dataItem).getId().equals(geoObjectId)) {
                return (GeoObject) dataItem;
            }
        }
        return null;
    }

    /**
     * Finds a data item by its ID.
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
     * Gets the ID of the sheet.
     * @return The ID of the sheet.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the sheet.
     * @param id The ID to set.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the parent document of the sheet.
     * @return The parent document.
     */
    public Document getDocument() {
        return document;
    }

    /**
     * Sets the parent document of the sheet.
     * @param document The document to set.
     */
    public void setDocument(Document document) {
        this.document = document;
    }

    /**
     * Gets the list of data items in the sheet.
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
     * Gets the ID of the data item.
     * @return The ID of the data item.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the data item.
     * @param id The ID to set.
     */
    public void setId(String id) {
        this.id = id;
    }
}

/**
 * Abstract base class for geo objects.
 */
public abstract class GeoObject extends DataItem {
    private boolean isSelected;

    public GeoObject(String id) {
        super(id);
    }

    /**
     * Selects the geo object.
     */
    public void select() {
        isSelected = true;
    }

    /**
     * Deselects the geo object.
     */
    public void deselect() {
        isSelected = false;
    }

    /**
     * Checks if the geo object is selected.
     * @return True if selected, false otherwise.
     */
    public boolean isSelected() {
        return isSelected;
    }

    /**
     * Copies the geo object to the clipboard if it is selected.
     * @return True if the copy operation succeeds, false otherwise.
     */
    public boolean copy() {
        if (!isSelected) {
            return false;
        }
        Document.getClipboard().put(getId(), this);
        return true;
    }

    /**
     * Cuts the geo object (removes it from the sheet and adds it to the clipboard).
     * @param sheet The sheet containing the geo object.
     * @return True if the cut operation succeeds, false otherwise.
     */
    public boolean cut(Sheet sheet) {
        if (!isSelected) {
            return false;
        }
        if (sheet.removeDataItem(getId())) {
            Document.getClipboard().put(getId(), this);
            return true;
        }
        return false;
    }

    /**
     * Moves the geo object to a new position.
     * @param x The new x-coordinate.
     * @param y The new y-coordinate.
     */
    public abstract void move(int x, int y);
}

/**
 * Represents a circle geo object.
 */
 class Circle extends GeoObject {
    private int x, y, radius;

    public Circle(String id, int x, int y, int radius) {
        super(id);
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    @Override
    public void move(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }
}

/**
 * Represents a rectangle geo object.
 */
 class Rectangle extends GeoObject {
    private int x, y, width, height;

    public Rectangle(String id, int x, int y, int width, int height) {
        super(id);
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public void move(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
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
     * Gets the content of the text.
     * @return The content of the text.
     */
    public String getContent() {
        return content;
    }

    /**
     * Sets the content of the text.
     * @param content The content to set.
     */
    public void setContent(String content) {
        this.content = content;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:34:00
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample12\src\FJC.java:280: 错误: 类 DataItem 是公共的, 应在名为 DataItem.java 的文件中声明
public abstract class DataItem {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample12\src\FJC.java:307: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends DataItem {
                ^
2 个错误
=== END COMPILE LOG ===*/
