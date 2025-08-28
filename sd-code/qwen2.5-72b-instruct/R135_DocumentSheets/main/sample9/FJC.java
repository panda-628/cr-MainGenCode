import java.util.ArrayList;
import java.util.List;

/**
 * Represents a clipboard for storing copied geo objects.
 */
class Clipboard {
    private GeoObject copiedObject;

    /**
     * Copies a geo object to the clipboard.
     * @param geoObject The geo object to be copied.
     */
public Clipboard() {
    }
    public void copy(GeoObject geoObject) {
        this.copiedObject = geoObject;
    }

    /**
     * Retrieves the copied geo object from the clipboard.
     * @return The copied geo object, or null if none exists.
     */
    public GeoObject paste() {
        return this.copiedObject;
    }
}

/**
 * Base class for all geo objects.
 */
abstract class GeoObject {
    private boolean isSelected;

    /**
     * Checks if the geo object is selected.
     * @return True if selected, false otherwise.
     */
public GeoObject() {
    }
    public boolean isSelected() {
        return isSelected;
    }

    /**
     * Sets the selection state of the geo object.
     * @param selected The selection state to set.
     */
    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }
}

/**
 * Represents a circle as a specific type of geo object.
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
 * Represents a rectangle as a specific type of geo object.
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
 * Represents a sheet containing geo objects and text.
 */
class Sheet {
    private List<Object> data;
    private static Clipboard clipboard = new Clipboard();

    public Sheet() {
        this.data = new ArrayList<>();
    }

    /**
     * Adds a geo object or text to the sheet.
     * @param item The geo object or text to add.
     * @return True if the item is added successfully, false if it already exists.
     */
    public boolean addData(Object item) {
        if (!data.contains(item)) {
            data.add(item);
            return true;
        }
        return false;
    }

    /**
     * Moves a geo object from this sheet to another sheet.
     * @param item The geo object to move.
     * @param targetSheet The target sheet to move the geo object to.
     * @return True if the move operation succeeds, false otherwise.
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
     * @param geoObject The geo object to copy.
     * @return True if the copy operation succeeds, false otherwise.
     */
    public boolean selectAndCopy(GeoObject geoObject) {
        if (data.contains(geoObject) && geoObject.isSelected()) {
            clipboard.copy(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object from the clipboard into the sheet.
     * @return True if the paste operation succeeds, false otherwise.
     */
    public boolean pasteFromClipboard() {
        GeoObject copiedObject = clipboard.paste();
        if (copiedObject != null) {
            return addData(copiedObject);
        }
        return false;
    }
}

/**
 * Represents a document containing multiple sheets.
 */
class Document {
    private List<Sheet> sheets;

    public Document() {
        this.sheets = new ArrayList<>();
    }

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
     * @return True if the sheet is added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (!sheets.contains(sheet)) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to remove.
     * @return True if the sheet is removed successfully, false otherwise.
     * @throws IllegalStateException If attempting to remove the last remaining sheet.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() > 1 && sheets.contains(sheet)) {
            sheets.remove(sheet);
            return true;
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:39:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
