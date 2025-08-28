import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document containing multiple sheets.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
     * @return true if the sheet was added successfully, false if the sheet is null or already exists.
     */
public Document() {
    }
    public boolean addSheet(Sheet sheet) {
        if (sheet == null || sheets.contains(sheet)) {
            return false;
        }
        sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet from the document.
     * The last remaining sheet cannot be removed.
     * @param sheet The sheet to remove.
     * @return true if the sheet was removed successfully, false if the sheet is null, not found, or is the last sheet.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheet == null || sheets.size() <= 1 || !sheets.contains(sheet)) {
            return false;
        }
        sheets.remove(sheet);
        return true;
    }

    /**
     * Moves a geo object from one sheet to another.
     * @param geo The geo object to move.
     * @param source The source sheet containing the geo object.
     * @param target The target sheet to move the geo object to.
     * @return true if the move was successful, false if any parameter is null, the source doesn't contain the object, or the target already contains it.
     */
    public boolean moveGeoObject(GeoObject geo, Sheet source, Sheet target) {
        if (geo == null || source == null || target == null) {
            return false;
        }
        if (!source.hasGeoObject(geo) || target.hasGeoObject(geo)) {
            return false;
        }
        source.removeGeoObject(geo);
        target.addGeoObject(geo);
        return true;
    }

    /**
     * Copies a selected geo object to the clipboard.
     * Only selected geo objects can be copied.
     * @param geo The geo object to copy.
     * @return true if the copy was successful, false if the geo object is null or not selected.
     */
    public boolean copyGeoObject(GeoObject geo) {
        if (geo == null || !geo.isSelected()) {
            return false;
        }
        clipboard = geo.copy();
        return true;
    }

    /**
     * Pastes the geo object from the clipboard to a target sheet.
     * @param target The target sheet to paste into.
     * @return true if the paste was successful, false if the clipboard is empty or the target already contains the object.
     */
    public boolean pasteGeoObject(Sheet target) {
        if (clipboard == null || target == null || target.hasGeoObject(clipboard)) {
            return false;
        }
        GeoObject copy = clipboard.copy();
        return target.addGeoObject(copy);
    }

    // Getters and setters for testing
    public List<Sheet> getSheets() {
        return new ArrayList<>(sheets);
    }

    public void setSheets(List<Sheet> sheets) {
        this.sheets = new ArrayList<>(sheets);
    }

    public GeoObject getClipboard() {
        return clipboard;
    }

    public void setClipboard(GeoObject clipboard) {
        this.clipboard = clipboard;
    }
}

/**
 * Represents a sheet containing geo objects and text.
 */
 class Sheet {
    private List<GeoObject> geoObjects = new ArrayList<>();
    private List<Text> texts = new ArrayList<>();

    /**
     * Adds a geo object to the sheet.
     * @param geo The geo object to add.
     * @return true if added successfully, false if the geo object is null or already exists.
     */
public Sheet() {
    }
    public boolean addGeoObject(GeoObject geo) {
        if (geo == null || geoObjects.contains(geo)) {
            return false;
        }
        geoObjects.add(geo);
        return true;
    }

    /**
     * Adds a text element to the sheet.
     * @param text The text to add.
     * @return true if added successfully, false if the text is null or already exists.
     */
    public boolean addText(Text text) {
        if (text == null || texts.contains(text)) {
            return false;
        }
        texts.add(text);
        return true;
    }

    /**
     * Removes a geo object from the sheet.
     * @param geo The geo object to remove.
     * @return true if removed successfully, false if the geo object is null or not found.
     */
    public boolean removeGeoObject(GeoObject geo) {
        if (geo == null) {
            return false;
        }
        return geoObjects.remove(geo);
    }

    /**
     * Checks if the sheet contains a specific geo object.
     * @param geo The geo object to check.
     * @return true if the sheet contains the geo object, false otherwise.
     */
    public boolean hasGeoObject(GeoObject geo) {
        return geoObjects.contains(geo);
    }

    // Getters and setters for testing
    public List<GeoObject> getGeoObjects() {
        return new ArrayList<>(geoObjects);
    }

    public void setGeoObjects(List<GeoObject> geoObjects) {
        this.geoObjects = new ArrayList<>(geoObjects);
    }

    public List<Text> getTexts() {
        return new ArrayList<>(texts);
    }

    public void setTexts(List<Text> texts) {
        this.texts = new ArrayList<>(texts);
    }
}

/**
 * Abstract base class for geometric objects.
 */
public abstract class GeoObject {
    private boolean selected;

public GeoObject() {
    }
    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    /**
     * Creates a deep copy of the geo object.
     * @return A copy of the geo object.
     */
    public abstract GeoObject copy();
}

/**
 * Represents a circle.
 */
 class Circle extends GeoObject {
    private double radius;

public Circle() {
    }
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public GeoObject copy() {
        Circle copy = new Circle();
        copy.setRadius(this.radius);
        copy.setSelected(false); // Reset selection state
        return copy;
    }
}

/**
 * Represents a rectangle.
 */
 class Rectangle extends GeoObject {
    private double width;
    private double height;

public Rectangle() {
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
    public GeoObject copy() {
        Rectangle copy = new Rectangle();
        copy.setWidth(this.width);
        copy.setHeight(this.height);
        copy.setSelected(false); // Reset selection state
        return copy;
    }
}

/**
 * Represents a text element.
 */
 class Text {
    private String content;

public Text() {
    }
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:39:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R135_DocumentSheets_sample10\src\FJC.java:177: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject {
                ^
1 个错误
=== END COMPILE LOG ===*/
public GeoObject() {
}
