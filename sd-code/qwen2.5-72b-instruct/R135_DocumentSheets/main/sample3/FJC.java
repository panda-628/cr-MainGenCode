import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document containing multiple sheets.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to be added.
     * @return true if the sheet is added successfully, false otherwise.
     */
public Document() {
    }
    public boolean addSheet(Sheet sheet) {
        if (!sheets.contains(sheet)) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    /**
     * Removes a sheet from the document. The document must contain at least one sheet.
     * @param sheet The sheet to be removed.
     * @return true if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() > 1 && sheets.contains(sheet)) {
            sheets.remove(sheet);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all sheets in the document.
     * @return A list of sheets in the document.
     */
    public List<Sheet> getSheets() {
        return sheets;
    }
}

/**
 * Represents a sheet in the document, which contains geo objects and text.
 */
 class Sheet {
    private List<Object> data = new ArrayList<>();
    private static Clipboard clipboard = Clipboard.getInstance();

    /**
     * Adds a geo object or text to the sheet.
     * @param item The geo object or text to be added.
     * @return true if the item is added successfully, false otherwise.
     */
public Sheet() {
    }
    public boolean addData(Object item) {
        if (!data.contains(item)) {
            data.add(item);
            return true;
        }
        return false;
    }

    /**
     * Moves a specific geo object from this sheet to another sheet.
     * @param item The geo object to be moved.
     * @param targetSheet The target sheet where the geo object will be moved.
     * @return true if the item is moved successfully, false otherwise.
     */
    public boolean moveData(Object item, Sheet targetSheet) {
        if (data.contains(item)) {
            data.remove(item);
            return targetSheet.addData(item);
        }
        return false;
    }

    /**
     * Selects and copies a geo object to the clipboard.
     * @param geoObject The geo object to be copied.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean selectAndCopy(GeoObject geoObject) {
        if (data.contains(geoObject)) {
            geoObject.select();
            clipboard.setCopiedObject(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object from the clipboard into the sheet.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteFromClipboard() {
        GeoObject copiedObject = clipboard.getCopiedObject();
        if (copiedObject != null) {
            return addData(copiedObject);
        }
        return false;
    }

    /**
     * Retrieves all data in the sheet.
     * @return A list of geo objects and text in the sheet.
     */
    public List<Object> getData() {
        return data;
    }
}

/**
 * Abstract base class for all geo objects.
 */
public abstract class GeoObject {
    private boolean isSelected;

    /**
     * Marks the geo object as selected.
     */
public GeoObject() {
    }
    public void select() {
        isSelected = true;
    }

    /**
     * Checks if the geo object is selected.
     * @return true if the geo object is selected, false otherwise.
     */
    public boolean isSelected() {
        return isSelected;
    }
}

/**
 * Represents a circle geo object.
 */
 class Circle extends GeoObject {
    private double radius;

public Circle() {
    }
    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}

/**
 * Represents a rectangle geo object.
 */
 class Rectangle extends GeoObject {
    private double width;
    private double height;

public Rectangle() {
    }
    public Rectangle(double width, double height) {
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
}

/**
 * Singleton class to manage copied geo objects.
 */
 class Clipboard {
    private static Clipboard instance;
    private GeoObject copiedObject;

    private Clipboard() {}

    /**
     * Retrieves the singleton instance of the clipboard.
     * @return The clipboard instance.
     */
    public static Clipboard getInstance() {
        if (instance == null) {
            instance = new Clipboard();
        }
        return instance;
    }

    /**
     * Stores a geo object in the clipboard.
     * @param geoObject The geo object to be stored.
     */
    public void setCopiedObject(GeoObject geoObject) {
        this.copiedObject = geoObject;
    }

    /**
     * Retrieves the geo object from the clipboard.
     * @return The copied geo object, or null if none exists.
     */
    public GeoObject getCopiedObject() {
        return copiedObject;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:19:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R135_DocumentSheets_sample3\src\FJC.java:117: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject {
                ^
1 个错误
=== END COMPILE LOG ===*/
public GeoObject() {
}
