import java.util.ArrayList;
import java.util.List;

 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
     * @return true if sheet is added (non-null and not already in document), false otherwise.
     */
public Document() {
    }
    public boolean addSheet(Sheet sheet) {
        if (sheet != null && !sheets.contains(sheet)) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to remove.
     * @return true if sheet is removed (exists and document has >1 sheets), false otherwise.
     * @throws IllegalStateException if document has only one sheet.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1) {
            return false; // Cannot remove last sheet
        }
        if (sheets.contains(sheet)) {
            sheets.remove(sheet);
            return true;
        }
        return false;
    }

    /**
     * Moves a geo object between sheets.
     * @param obj The geo object to move.
     * @param from Source sheet (must contain object).
     * @param to Target sheet (must not contain object).
     * @return true if move succeeds, false otherwise.
     */
    public boolean moveGeoObject(GeoObject obj, Sheet from, Sheet to) {
        if (obj == null || from == null || to == null) return false;
        
        if (from.containsGeoObject(obj)) {
            if (from.removeGeoObject(obj)) {
                if (to.addGeoObject(obj)) {
                    return true;
                } else {
                    from.addGeoObject(obj); // Revert removal if add fails
                }
            }
        }
        return false;
    }

    /**
     * Copies a selected geo object to clipboard.
     * @param obj The geo object to copy.
     * @return true if object is selected and copied, false otherwise.
     */
    public boolean copyGeoObject(GeoObject obj) {
        if (obj != null && obj.isSelected()) {
            clipboard = obj.clone();
            return true;
        }
        return false;
    }

    /**
     * Pastes geo object from clipboard to target sheet.
     * @param target Target sheet to paste into.
     * @return true if clipboard has object and paste succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet target) {
        if (clipboard != null && target != null) {
            GeoObject cloned = clipboard.clone();
            return target.addGeoObject(cloned);
        }
        return false;
    }

    // Getters and setters for tests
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

 class Sheet {
    private List<GeoObject> geoObjects = new ArrayList<>();
    private List<Text> texts = new ArrayList<>();

    /**
     * Adds a geo object to the sheet.
     * @param obj Geo object to add.
     * @return true if added (non-null and not duplicate), false otherwise.
     */
public Sheet() {
    }
    public boolean addGeoObject(GeoObject obj) {
        if (obj != null && !geoObjects.contains(obj)) {
            geoObjects.add(obj);
            return true;
        }
        return false;
    }

    /**
     * Adds text to the sheet.
     * @param text Text object to add.
     * @return true if added (non-null and not duplicate), false otherwise.
     */
    public boolean addText(Text text) {
        if (text != null && !texts.contains(text)) {
            texts.add(text);
            return true;
        }
        return false;
    }

    /**
     * Removes a geo object from the sheet.
     * @param obj Geo object to remove.
     * @return true if removed (existed in sheet), false otherwise.
     */
    public boolean removeGeoObject(GeoObject obj) {
        return obj != null && geoObjects.remove(obj);
    }

    /**
     * Checks if geo object exists in sheet.
     * @param obj Geo object to check.
     * @return true if object exists, false otherwise.
     */
    public boolean containsGeoObject(GeoObject obj) {
        return obj != null && geoObjects.contains(obj);
    }

    // Getters and setters for tests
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

    public abstract GeoObject clone();
}

 class Circle extends GeoObject {
    private double radius;

public Circle() {
    }
    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public Circle clone() {
        Circle circle = new Circle(this.radius);
        circle.setSelected(this.isSelected());
        return circle;
    }

    // Getters and setters for tests
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}

 class Rectangle extends GeoObject {
    private double width;
    private double height;

public Rectangle() {
    }
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public Rectangle clone() {
        Rectangle rect = new Rectangle(this.width, this.height);
        rect.setSelected(this.isSelected());
        return rect;
    }

    // Getters and setters for tests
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

 class Text {
    private String content;

public Text() {
    }
    public Text(String content) {
        this.content = content;
    }

    // Getters and setters for tests
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:41:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R135_DocumentSheets_sample6\src\FJC.java:170: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject {
                ^
1 个错误
=== END COMPILE LOG ===*/
public GeoObject() {
}
