import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document composed of one or more sheets, each containing geo objects and text.
 */
 class Document {
    private List<Sheet> sheets;
    private GeoObject clipboard;

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        this.sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to remove.
     * @return true if removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (this.sheets.size() == 1 && sheet == this.sheets.get(0)) {
            this.sheets.remove(0);
            return false;
        }
        this.sheets.remove(sheet);
        return true;
    }

    /**
     * Gets all sheets in the document.
     * @return List of sheets.
     */
    public List<Sheet> getSheets() {
        return this.sheets;
    }

    /**
     * Sets the clipboard with a geo object.
     * @param geoObject The geo object to set in clipboard.
     */
    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }
}

/**
 * Represents a sheet containing data items, which can be selected, copied, or moved.
 */
 class Sheet {
    private List<DataItem> data;
    private List<DataItem> selected;
    private List<DataItem> copied;

    /**
     * Adds data to the sheet.
     * @param dataItem The data item to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addData(DataItem dataItem) {
        if (data.contains(dataItem)) {
            return false;
        }
        data.add(dataItem);
        return true;
    }

    /**
     * Removes data from the sheet.
     * @param dataItem The data item to remove.
     * @return true if removed successfully, false otherwise.
     */
    public boolean removeData(DataItem dataItem) {
        if (!data.contains(dataItem)) {
            return false;
        }
        data.remove(dataItem);
        return true;
    }

    /**
     * Gets all data items in the sheet.
     * @return List of data items.
     */
    public List<DataItem> getAllData() {
        return new ArrayList<>(data);
    }

    /**
     * Gets the selected data items.
     * @return List of selected data items.
     */
    public List<DataItem> getSelected() {
        return selected;
    }

    /**
     * Gets the copied data items.
     * @return List of copied data items.
     */
    public List<DataItem> getCopied() {
        return copied;
    }
}

/**
 * Represents a data item, which can be a text or a geo object.
 */
public abstract class DataItem {
    public DataItem() {
        // Abstract constructor
    }

    public abstract String getDataString();
}

/**
 * Represents a geo object, which can be a circle or a rectangle.
 */
public abstract class GeoObject extends DataItem {
    public GeoObject(String type) {
        super();
        this.type = type;
    }

    private String type;

    public String getType() {
        return type;
    }
}

/**
 * Represents a circle geo object.
 */
 class Circle extends GeoObject {
    public Circle(String radius) {
        super("circle");
        this.radius = radius;
    }

    private double radius;

    public double getRadius() {
        return radius;
    }
}

/**
 * Represents a rectangle geo object.
 */
 class Rectangle extends GeoObject {
    public Rectangle(String width, String height) {
        super("rectangle");
        this.width = width;
        this.height = height;
    }

    private String width;
    private String height;

    public String getWidth() {
        return width;
    }

    public String getHeight() {
        return height;
    }
}

/**
 * Implements the move operation for a geo object from one sheet to another.
 */
public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
    if (!sourceSheet.containsGeoObject(geoObject)) {
        return false;
    }
    if (sourceSheet.getSelected().contains(geoObject)) {
        sourceSheet.removeFromSelected(geoObject);
        sourceSheet.removeData(geoObject);
        sourceSheet.removeFromCopied(geoObject);
    }
    targetSheet.addData(geoObject);
    targetSheet.addGeoObjectToSelected(geoObject);
    targetSheet.addGeoObjectToCopied(geoObject);
    return true;
}

/**
 * Implements the copy operation for a geo object from a sheet.
 */
public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
    if (!sourceSheet.getSelected().contains(geoObject)) {
        return false;
    }
    sourceSheet.addGeoObjectToSelected(geoObject);
    sourceSheet.addData(geoObject);
    sourceSheet.addGeoObjectToCopied(geoObject);
    return true;
}

/**
 * Implements the paste operation for a geo object onto a target sheet.
 */
public boolean pasteGeoObject(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
    if (!sourceSheet.getCopied().contains(geoObject)) {
        return false;
    }
    targetSheet.addGeoObjectToSelected(geoObject);
    targetSheet.addData(geoObject);
    sourceSheet.removeGeoObjectFromCopied(geoObject);
    return true;
}

/**
 * Checks if a data item is present in the selected list of a sheet.
 */
private boolean sheetContains(DataItem dataItem, List<DataItem> selected) {
    for (DataItem item : selected) {
        if (item.equals(dataItem)) {
            return true;
        }
    }
    return false;
}

/**
 * Adds a data item to a sheet's selected list.
 */
public void addGeoObjectToSelected(Sheet sheet, DataItem dataItem) {
    if (!sheetContains(dataItem, sheet.getSelected())) {
        sheet.getSelected().add(dataItem);
    }
}

/**
 * Removes a data item from a sheet's selected list.
 */
public void removeGeoObjectFromSelected(Sheet sheet, DataItem dataItem) {
    if (sheet.contains(dataItem)) {
        sheet.getSelected().removeIf(e -> e.equals(dataItem));
    }
}

/**
 * Adds a data item to a sheet's copied list.
 */
public void addGeoObjectToCopied(Sheet sheet, DataItem dataItem) {
    if (!sheetContains(dataItem, sheet.getCopied())) {
        sheet.getCopied().add(dataItem);
    }
}

/**
 * Removes a data item from a sheet's copied list.
 */
public void removeGeoObjectFromCopied(Sheet sheet, DataItem dataItem) {
    if (sheet.contains(dataItem)) {
        sheet.getCopied().removeIf(e -> e.equals(dataItem));
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:09:43
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample2\src\FJC.java:179: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
       ^
  （请使用 --enable-preview 以启用 隐式声明的类）
1 个错误
=== END COMPILE LOG ===*/
