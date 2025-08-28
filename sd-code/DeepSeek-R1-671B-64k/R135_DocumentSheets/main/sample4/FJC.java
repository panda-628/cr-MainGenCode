import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a document composed of multiple sheets.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    /**
     * Constructs a Document with one initial sheet.
     */
    public Document() {
        sheets.add(new Sheet());
    }

    /**
     * Adds a new sheet to the document.
     * @return true if the sheet was added successfully (always true)
     */
    public boolean addSheet() {
        sheets.add(new Sheet());
        return true;
    }

    /**
     * Removes a sheet from the document. The last remaining sheet cannot be removed.
     * @param sheet The sheet to remove
     * @return true if removed successfully, false if sheet not found or last sheet
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1 || !sheets.contains(sheet)) {
            return false;
        }
        return sheets.remove(sheet);
    }

    /**
     * Copies a selected geo object to the clipboard.
     * @param obj The geo object to copy
     * @param sheet The sheet containing the object
     * @return true if copied successfully, false if object not selected or not in sheet
     */
    public boolean copyGeoObject(GeoObject obj, Sheet sheet) {
        if (sheet.containsItem(obj) && obj.isSelected()) {
            clipboard = obj.copy();
            return true;
        }
        return false;
    }

    /**
     * Pastes the geo object from clipboard to target sheet.
     * @param targetSheet The sheet to paste into
     * @return true if pasted successfully, false if clipboard empty or duplicate
     */
    public boolean pasteGeoObject(Sheet targetSheet) {
        if (clipboard == null) return false;
        GeoObject copy = clipboard.copy();
        return targetSheet.addItem(copy);
    }

    /**
     * Moves a geo object between sheets.
     * @param obj The geo object to move
     * @param fromSheet Source sheet containing the object
     * @param toSheet Destination sheet
     * @return true if moved successfully, false if object not in source or already in destination
     */
    public boolean moveGeoObject(GeoObject obj, Sheet fromSheet, Sheet toSheet) {
        if (fromSheet.containsItem(obj) && !toSheet.containsItem(obj)) {
            fromSheet.removeItem(obj);
            return toSheet.addItem(obj);
        }
        return false;
    }

    // Getters and Setters
    public List<Sheet> getSheets() {
        return new ArrayList<>(sheets);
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
 * Represents a sheet containing geo objects and text items.
 */
class Sheet {
    private List<SheetItem> items = new ArrayList<>();

    /**
     * Adds an item to the sheet if not already present.
     * @param item The item to add
     * @return true if added, false if duplicate
     */
public Sheet() {
    }
    public boolean addItem(SheetItem item) {
        if (items.contains(item)) {
            return false;
        }
        items.add(item);
        return true;
    }

    /**
     * Checks if item exists in the sheet.
     * @param item The item to check
     * @return true if exists, false otherwise
     */
    public boolean containsItem(SheetItem item) {
        return items.contains(item);
    }

    /**
     * Removes an item from the sheet.
     * @param item The item to remove
     * @return true if removed, false if not found
     */
    public boolean removeItem(SheetItem item) {
        return items.remove(item);
    }

    // Getters and Setters
    public List<SheetItem> getItems() {
        return new ArrayList<>(items);
    }

    public void setItems(List<SheetItem> items) {
        this.items = items;
    }
}

/**
 * Marker interface for sheet content (geo objects/text).
 */
interface SheetItem {}

/**
 * Abstract base class for geometric objects.
 */
abstract class GeoObject implements SheetItem {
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
     * @return A new instance with identical properties
     */
    public abstract GeoObject copy();
}

/**
 * Represents a circle geometric object.
 */
class Circle extends GeoObject {
    private double radius;

public Circle() {
    }
    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public GeoObject copy() {
        Circle c = new Circle(this.radius);
        c.setSelected(this.isSelected());
        return c;
    }

    // Getters and Setters
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Circle circle = (Circle) o;
        return Double.compare(circle.radius, radius) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(radius);
    }
}

/**
 * Represents a rectangle geometric object.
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

    @Override
    public GeoObject copy() {
        Rectangle r = new Rectangle(this.width, this.height);
        r.setSelected(this.isSelected());
        return r;
    }

    // Getters and Setters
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
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Rectangle rectangle = (Rectangle) o;
        return Double.compare(rectangle.width, width) == 0 &&
                Double.compare(rectangle.height, height) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(width, height);
    }
}

/**
 * Represents a text item in a sheet.
 */
class Text implements SheetItem {
    private String content;

public Text() {
    }
    public Text(String content) {
        this.content = content;
    }

    // Getters and Setters
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Text text = (Text) o;
        return Objects.equals(content, text.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content);
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:04:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
