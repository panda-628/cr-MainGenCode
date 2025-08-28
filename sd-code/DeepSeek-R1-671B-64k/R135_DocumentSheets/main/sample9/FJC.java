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
     * @param sheet The sheet to be added
     * @return true if the sheet was added successfully, false if the sheet already exists in the document
     */
public Document() {
    }
    public boolean addSheet(Sheet sheet) {
        if (sheets.contains(sheet)) {
            return false;
        }
        sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to be removed
     * @return true if the sheet was removed successfully, 
     *         false if the sheet doesn't exist or if it's the last remaining sheet
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1 || !sheets.contains(sheet)) {
            return false;
        }
        sheets.remove(sheet);
        return true;
    }

    /**
     * Moves a geo object from one sheet to another.
     * @param geo The geo object to move
     * @param fromSheet Source sheet containing the geo object
     * @param toSheet Target sheet to receive the geo object
     * @return true if the move was successful, false if the geo object doesn't exist in the source sheet, 
     *         or if it already exists in the target sheet
     */
    public boolean moveGeoObject(GeoObject geo, Sheet fromSheet, Sheet toSheet) {
        if (!sheets.contains(fromSheet) || !sheets.contains(toSheet)) {
            return false;
        }
        if (!fromSheet.containsGeoObject(geo) || toSheet.containsGeoObject(geo)) {
            return false;
        }
        fromSheet.removeGeoObject(geo);
        toSheet.addGeoObject(geo);
        return true;
    }

    /**
     * Copies a selected geo object to the clipboard.
     * @param sheet The sheet containing the geo object
     * @param geo The geo object to copy
     * @return true if the copy was successful, false if the geo object isn't selected or doesn't exist
     */
    public boolean copyGeoObject(Sheet sheet, GeoObject geo) {
        if (!sheets.contains(sheet) || !sheet.containsGeoObject(geo) || !geo.isSelected()) {
            return false;
        }
        clipboard = geo.copy();
        return true;
    }

    /**
     * Pastes the geo object from clipboard to a target sheet.
     * @param targetSheet The sheet to receive the pasted geo object
     * @return true if the paste was successful, false if clipboard is empty or 
     *         the object already exists in the target sheet
     */
    public boolean pasteGeoObject(Sheet targetSheet) {
        if (clipboard == null || !sheets.contains(targetSheet) || 
            targetSheet.containsGeoObject(clipboard)) {
            return false;
        }
        targetSheet.addGeoObject(clipboard.copy());
        return true;
    }

    // Getters and setters
    public List<Sheet> getSheets() {
        return sheets;
    }

    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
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
     * @param geo The geo object to add
     * @return true if added successfully, false if the object already exists
     */
public Sheet() {
    }
    public boolean addGeoObject(GeoObject geo) {
        if (geoObjects.contains(geo)) {
            return false;
        }
        geoObjects.add(geo);
        return true;
    }

    /**
     * Adds text content to the sheet.
     * @param text The text to add
     * @return true if added successfully, false if the text already exists
     */
    public boolean addText(Text text) {
        if (texts.contains(text)) {
            return false;
        }
        texts.add(text);
        return true;
    }

    /**
     * Removes a geo object from the sheet.
     * @param geo The geo object to remove
     * @return true if removed successfully, false if the object doesn't exist
     */
    public boolean removeGeoObject(GeoObject geo) {
        return geoObjects.remove(geo);
    }

    /**
     * Checks if the sheet contains a specific geo object.
     * @param geo The geo object to check
     * @return true if the sheet contains the object, false otherwise
     */
    public boolean containsGeoObject(GeoObject geo) {
        return geoObjects.contains(geo);
    }

    // Getters and setters
    public List<GeoObject> getGeoObjects() {
        return geoObjects;
    }

    public void setGeoObjects(List<GeoObject> geoObjects) {
        this.geoObjects = geoObjects;
    }

    public List<Text> getTexts() {
        return texts;
    }

    public void setTexts(List<Text> texts) {
        this.texts = texts;
    }
}

/**
 * Abstract base class for geometric objects.
 */
public abstract class GeoObject {
    private boolean selected;

    /**
     * Creates a deep copy of the geo object.
     * @return A new instance of the geo object
     */
    public abstract GeoObject copy();

    // Selection management
public GeoObject() {
    }
    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }
}

/**
 * Represents a circle geometric object.
 */
 class Circle extends GeoObject {
    private double centerX;
    private double centerY;
    private double radius;

    @Override
public Circle() {
    }
    public Circle copy() {
        Circle copy = new Circle();
        copy.setCenterX(this.centerX);
        copy.setCenterY(this.centerY);
        copy.setRadius(this.radius);
        copy.setSelected(this.isSelected());
        return copy;
    }

    // Getters and setters
    public double getCenterX() {
        return centerX;
    }

    public void setCenterX(double centerX) {
        this.centerX = centerX;
    }

    public double getCenterY() {
        return centerY;
    }

    public void setCenterY(double centerY) {
        this.centerY = centerY;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}

/**
 * Represents a rectangle geometric object.
 */
 class Rectangle extends GeoObject {
    private double x;
    private double y;
    private double width;
    private double height;

    @Override
public Rectangle() {
    }
    public Rectangle copy() {
        Rectangle copy = new Rectangle();
        copy.setX(this.x);
        copy.setY(this.y);
        copy.setWidth(this.width);
        copy.setHeight(this.height);
        copy.setSelected(this.isSelected());
        return copy;
    }

    // Getters and setters
    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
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
 * Represents a text element in a sheet.
 */
 class Text {
    private String content;

    // Getters and setters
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
2025-07-01 16:39:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R135_DocumentSheets_sample9\src\FJC.java:177: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject {
                ^
1 个错误
=== END COMPILE LOG ===*/
public GeoObject() {
}
