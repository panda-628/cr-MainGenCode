import java.util.*;

/**
 * Represents a document containing multiple sheets.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private static GeoObject clipboard; // Static clipboard for copy-paste operations

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
     * @return true if the sheet is added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet == null || sheets.contains(sheet)) {
            return false;
        }
        sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet from the document. Ensures at least one sheet remains.
     * @param sheetId The ID of the sheet to remove.
     * @return true if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(String sheetId) {
        if (sheets.size() <= 1) {
            return false; // At least one sheet must remain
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
     * @param geoObjectId The ID of the geo object to move.
     * @return true if the geo object is moved successfully, false otherwise.
     */
    public boolean moveGeoObject(String sourceSheetId, String targetSheetId, String geoObjectId) {
        Sheet sourceSheet = findSheetById(sourceSheetId);
        Sheet targetSheet = findSheetById(targetSheetId);
        if (sourceSheet == null || targetSheet == null) {
            return false;
        }
        GeoObject geoObject = sourceSheet.findGeoObjectById(geoObjectId);
        if (geoObject == null || !sourceSheet.removeDataItem(geoObjectId)) {
            return false;
        }
        geoObject.setSheet(targetSheet); // Update back-reference
        targetSheet.addDataItem(geoObject);
        return true;
    }

    /**
     * Lists all geo objects across all sheets.
     * @return A list of all geo objects.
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

    public List<Sheet> getSheets() {
        return sheets;
    }

    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
    }

    public static GeoObject getClipboard() {
        return clipboard;
    }

    public static void setClipboard(GeoObject clipboard) {
        Document.clipboard = clipboard;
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

    /**
     * Adds a data item to the sheet if it doesn't already exist.
     * @param dataItem The data item to add.
     * @return true if the item is added successfully, false otherwise.
     */
    public boolean addDataItem(DataItem dataItem) {
        if (dataItem == null || data.contains(dataItem)) {
            return false;
        }
        data.add(dataItem);
        dataItem.setSheet(this); // Update back-reference
        return true;
    }

    /**
     * Removes a data item from the sheet.
     * @param dataItemId The ID of the data item to remove.
     * @return true if the item is removed successfully, false otherwise.
     */
    public boolean removeDataItem(String dataItemId) {
        DataItem dataItem = findDataItemById(dataItemId);
        if (dataItem != null) {
            data.remove(dataItem);
            dataItem.setSheet(null); // Clear back-reference
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object from the clipboard into the sheet.
     * @param geoObjectId The ID of the geo object to paste.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(String geoObjectId) {
        GeoObject clipboardObject = Document.getClipboard();
        if (clipboardObject == null || !clipboardObject.getId().equals(geoObjectId)) {
            return false;
        }
        GeoObject copiedObject = clipboardObject.copy(); // Create a copy
        copiedObject.setSheet(this); // Update back-reference
        data.add(copiedObject);
        return true;
    }

    /**
     * Selects geo objects of a specific type.
     * @param geoObjectType The type of geo object to select.
     * @return A list of selected geo objects.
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
     * Counts the types of data items in the sheet.
     * @return A map of data item types and their counts.
     */
    public Map<String, Integer> countDataItemTypes() {
        Map<String, Integer> typeCounts = new HashMap<>();
        for (DataItem dataItem : data) {
            String type = dataItem.getClass().getSimpleName();
            typeCounts.put(type, typeCounts.getOrDefault(type, 0) + 1);
        }
        return typeCounts;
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
     * Finds a geo object by its ID.
     * @param geoObjectId The ID of the geo object to find.
     * @return The geo object if found, null otherwise.
     */
    private GeoObject findGeoObjectById(String geoObjectId) {
        for (DataItem dataItem : data) {
            if (dataItem instanceof GeoObject && dataItem.getId().equals(geoObjectId)) {
                return (GeoObject) dataItem;
            }
        }
        return null;
    }

    public List<DataItem> getData() {
        return data;
    }

    public void setData(List<DataItem> data) {
        this.data = data;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Sheet getSheet() {
        return sheet;
    }

    public void setSheet(Sheet sheet) {
        this.sheet = sheet;
    }

    /**
     * Creates a copy of the data item.
     * @return A copy of the data item.
     */
    public abstract DataItem copy();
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

    /**
     * Copies the geo object.
     * @return A copy of the geo object.
     */
    @Override
    public abstract GeoObject copy();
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

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public Circle copy() {
        Circle copy = new Circle(getId(), radius);
        copy.setSelected(isSelected());
        return copy;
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

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public Rectangle copy() {
        Rectangle copy = new Rectangle(getId(), width, height);
        copy.setSelected(isSelected());
        return copy;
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

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public Text copy() {
        return new Text(getId(), content);
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:34:06
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample15\src\FJC.java:241: 错误: 类 DataItem 是公共的, 应在名为 DataItem.java 的文件中声明
public abstract class DataItem {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample15\src\FJC.java:275: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends DataItem {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R135_DocumentSheets_sample15\src\FJC.java:53: 错误: findGeoObjectById(String) 在 Sheet 中是 private 访问控制
        GeoObject geoObject = sourceSheet.findGeoObjectById(geoObjectId);
                                         ^
3 个错误
=== END COMPILE LOG ===*/
