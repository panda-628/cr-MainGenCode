import java.util.ArrayList;
import java.util.List;

/**
 * Represents a geometric object in the system.
 */
abstract class GeoObject {
    private boolean isSelected;

    /**
     * Checks if the geo object is selected.
     * @return true if the geo object is selected, false otherwise.
     */
public GeoObject() {
    }
    public boolean isSelected() {
        return isSelected;
    }

    /**
     * Sets the selection state of the geo object.
     * @param selected The new selection state.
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
    private static GeoObject clipboard;

    public Sheet() {
        this.data = new ArrayList<>();
    }

    /**
     * Adds a geo object or text to the sheet.
     * @param data The geo object or text to add.
     * @return true if the item is added successfully, false otherwise.
     */
    public boolean addData(Object data) {
        if (!this.data.contains(data)) {
            this.data.add(data);
            return true;
        }
        return false;
    }

    /**
     * Moves a specific geo object from this sheet to another sheet.
     * @param data The geo object to move.
     * @param targetSheet The target sheet to move the geo object to.
     * @return true if the item is moved successfully, false otherwise.
     */
    public boolean moveData(GeoObject data, Sheet targetSheet) {
        if (this.data.contains(data)) {
            this.data.remove(data);
            return targetSheet.addData(data);
        }
        return false;
    }

    /**
     * Selects and copies a geo object to the clipboard.
     * @param data The geo object to copy.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean selectAndCopy(GeoObject data) {
        if (data.isSelected()) {
            clipboard = data;
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object from the clipboard into the sheet.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject() {
        if (clipboard != null) {
            return this.addData(clipboard);
        }
        return false;
    }

    public List<Object> getData() {
        return data;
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
     * @return true if the sheet is added successfully, false otherwise.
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
     * The document must contain at least one sheet; the last remaining sheet cannot be removed.
     * @param sheet The sheet to remove.
     * @return true if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() > 1 && sheets.contains(sheet)) {
            sheets.remove(sheet);
            return true;
        }
        return false;
    }

    public List<Sheet> getSheets() {
        return sheets;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:38:47
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
