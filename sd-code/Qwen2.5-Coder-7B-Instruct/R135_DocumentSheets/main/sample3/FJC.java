import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document consisting of multiple sheets.
 */
 class Document {
    private List<Sheet> sheets;

    /**
     * Constructs a new Document with no sheets.
     */
    public Document() {
        this.sheets = new ArrayList<>();
    }

    /**
     * Adds a new sheet to the document.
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
     * Removes a sheet from the document.
     * @param sheet The sheet to remove.
     * @return true if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheet == null || sheets.size() <= 1 || !sheets.contains(sheet)) {
            return false;
        }
        sheets.remove(sheet);
        return true;
    }

    /**
     * Adds a data (geo object/text) to a sheet.
     * @param sheet The sheet to add the data to.
     * @param data The data to add.
     * @return true if the data is added successfully, false otherwise.
     */
    public boolean addData(Sheet sheet, Data data) {
        if (sheet == null || data == null || sheet.contains(data)) {
            return false;
        }
        sheet.addData(data);
        return true;
    }

    /**
     * Moves a specific data (geo object) from one sheet to another sheet.
     * @param sourceSheet The sheet containing the data to move.
     * @param targetSheet The sheet to move the data to.
     * @param data The data to move.
     * @return true if the data is moved successfully, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, Data data) {
        if (sourceSheet == null || targetSheet == null || data == null ||
            !sourceSheet.contains(data) || !targetSheet.contains(data)) {
            return false;
        }
        sourceSheet.removeData(data);
        targetSheet.addData(data);
        return true;
    }

    /**
     * Selects and copies a geo object from a sheet.
     * @param sheet The sheet containing the geo object to copy.
     * @param geoObject The geo object to copy.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean copyGeoObject(Sheet sheet, GeoObject geoObject) {
        if (sheet == null || geoObject == null || !sheet.contains(geoObject)) {
            return false;
        }
        Clipboard.setClipboard(geoObject);
        return true;
    }

    /**
     * Pastes a geo object into an existing target sheet.
     * @param targetSheet The sheet to paste the geo object into.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet targetSheet) {
        if (targetSheet == null || Clipboard.getClipboard() == null) {
            return false;
        }
        targetSheet.addData(Clipboard.getClipboard());
        return true;
    }
}

/**
 * Represents a sheet containing data (geo objects/text).
 */
 class Sheet {
    private List<Data> data;

    /**
     * Constructs a new Sheet with no data.
     */
    public Sheet() {
        this.data = new ArrayList<>();
    }

    /**
     * Adds data to the sheet.
     * @param data The data to add.
     */
    public void addData(Data data) {
        this.data.add(data);
    }

    /**
     * Removes data from the sheet.
     * @param data The data to remove.
     */
    public void removeData(Data data) {
        this.data.remove(data);
    }

    /**
     * Checks if the sheet contains the specified data.
     * @param data The data to check for.
     * @return true if the sheet contains the data, false otherwise.
     */
    public boolean contains(Data data) {
        return data != null && data.getData() instanceof GeoObject && data.getData() == data.getData();
    }
}

/**
 * Represents data (geo objects/text) in a sheet.
 */
 class Data {
    private Object data;

    /**
     * Constructs a new Data object with the specified data.
     * @param data The data to store.
     */
    public Data(Object data) {
        this.data = data;
    }

    /**
     * Retrieves the data.
     * @return The data.
     */
    public Object getData() {
        return data;
    }
}

/**
 * Represents a clipboard for storing a single geo object.
 */
 class Clipboard {
    private static GeoObject clipboard;

    /**
     * Sets the clipboard data.
     * @param geoObject The geo object to set as clipboard data.
     */
    public static void setClipboard(GeoObject geoObject) {
        clipboard = geoObject;
    }

    /**
     * Retrieves the clipboard data.
     * @return The clipboard data.
     */
    public static GeoObject getClipboard() {
        return clipboard;
    }
}

/**
 * Represents a generic geo object.
 */
public abstract class GeoObject {
    private boolean selected;

    /**
     * Constructs a new GeoObject.
     */
    public GeoObject() {
        this.selected = false;
    }

    /**
     * Selects the geo object.
     */
    public void select() {
        this.selected = true;
    }

    /**
     * Deselects the geo object.
     */
    public void deselect() {
        this.selected = false;
    }

    /**
     * Checks if the geo object is selected.
     * @return true if the geo object is selected, false otherwise.
     */
    public boolean isSelected() {
        return selected;
    }

    /**
     * Copies the geo object.
     * @return The copied geo object.
     */
    public abstract GeoObject copy();

    /**
     * Cuts the geo object.
     */
    public abstract void cut();

    /**
     * Pastes the geo object.
     */
    public abstract void paste();

    /**
     * Moves the geo object.
     */
    public abstract void move();
}

/**
 * Represents a circle geo object.
 */
 class Circle extends GeoObject {
    private int radius;

    /**
     * Constructs a new Circle with the specified radius.
     * @param radius The radius of the circle.
     */
public Circle() {
    }
    public Circle(int radius) {
        super();
        this.radius = radius;
    }

    /**
     * Returns the radius of the circle.
     * @return The radius of the circle.
     */
    public int getRadius() {
        return radius;
    }

    /**
     * Sets the radius of the circle.
     * @param radius The radius of the circle.
     */
    public void setRadius(int radius) {
        this.radius = radius;
    }

    /**
     * Copies the circle.
     * @return The copied circle.
     */
    @Override
    public Circle copy() {
        Circle copy = new Circle(this.radius);
        copy.select();
        return copy;
    }

    /**
     * Cuts the circle.
     */
    @Override
    public void cut() {
        deselect();
    }

    /**
     * Pastes the circle.
     */
    @Override
    public void paste() {
        if (isSelected()) {
            select();
        }
    }

    /**
     * Moves the circle.
     */
    @Override
    public void move() {
        if (isSelected()) {
            select();
        }
    }
}

/**
 * Represents a rectangle geo object.
 */
 class Rectangle extends GeoObject {
    private int width;
    private int height;

    /**
     * Constructs a new Rectangle with the specified width and height.
     * @param width The width of the rectangle.
     * @param height The height of the rectangle.
     */
public Rectangle() {
    }
    public Rectangle(int width, int height) {
        super();
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the width of the rectangle.
     * @return The width of the rectangle.
     */
    public int getWidth() {
        return width;
    }

    /**
     * Sets the width of the rectangle.
     * @param width The width of the rectangle.
     */
    public void setWidth(int width) {
        this.width = width;
    }

    /**
     * Returns the height of the rectangle.
     * @return The height of the rectangle.
     */
    public int getHeight() {
        return height;
    }

    /**
     * Sets the height of the rectangle.
     * @param height The height of the rectangle.
     */
    public void setHeight(int height) {
        this.height = height;
    }

    /**
     * Copies the rectangle.
     * @return The copied rectangle.
     */
    @Override
    public Rectangle copy() {
        Rectangle copy = new Rectangle(this.width, this.height);
        copy.select();
        return copy;
    }

    /**
     * Cuts the rectangle.
     */
    @Override
    public void cut() {
        deselect();
    }

    /**
     * Pastes the rectangle.
     */
    @Override
    public void paste() {
        if (isSelected()) {
            select();
        }
    }

    /**
     * Moves the rectangle.
     */
    @Override
    public void move() {
        if (isSelected()) {
            select();
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:41:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample3\src\FJC.java:190: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample3\src\FJC.java:81: 错误: 不兼容的类型: GeoObject无法转换为Data
public GeoObject() {
        }
        if (sheet == null || geoObject == null || !sheet.contains(geoObject)) {
                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample3\src\FJC.java:97: 错误: 不兼容的类型: GeoObject无法转换为Data
        targetSheet.addData(Clipboard.getClipboard());
                                                  ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
3 个错误
=== END COMPILE LOG ===*/
