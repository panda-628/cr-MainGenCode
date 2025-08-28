import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document containing multiple sheets.
 */
class Document {
    private List<Sheet> sheets = new ArrayList<>();

    /**
     * Adds a new sheet to the document.
     * @return true if the sheet is added successfully, false otherwise.
     */
public Document() {
    }
    public boolean addSheet(Sheet sheet) {
        if (sheet != null) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    /**
     * Removes a sheet from the document.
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

/**
 * Represents a sheet that can contain geo objects and text.
 */
class Sheet {
    private List<GeoObject> geoObjects = new ArrayList<>();
    private String text;

    /**
     * Adds a geo object to the sheet.
     * @param geoObject The geo object to add.
     * @return true if the geo object is added successfully, false otherwise.
     */
public Sheet() {
    }
    public boolean addGeoObject(GeoObject geoObject) {
        if (!geoObjects.contains(geoObject)) {
            geoObjects.add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Removes a geo object from the sheet.
     * @param geoObject The geo object to remove.
     * @return true if the geo object is removed successfully, false otherwise.
     */
    public boolean removeGeoObject(GeoObject geoObject) {
        return geoObjects.remove(geoObject);
    }

    /**
     * Moves a geo object to another sheet.
     * @param geoObject The geo object to move.
     * @param targetSheet The sheet to move the geo object to.
     * @return true if the geo object is moved successfully, false otherwise.
     */
    public boolean moveGeoObject(GeoObject geoObject, Sheet targetSheet) {
        if (geoObjects.contains(geoObject) && targetSheet.addGeoObject(geoObject)) {
            this.removeGeoObject(geoObject);
            return true;
        }
        return false;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public List<GeoObject> getGeoObjects() {
        return geoObjects;
    }
}

/**
 * Abstract class representing a geo object.
 */
abstract class GeoObject {
    protected boolean selected;

public GeoObject() {
    }
    public boolean isSelected() {
        return selected;
    }

    public void select() {
        this.selected = true;
    }

    public void deselect() {
        this.selected = false;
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
 * Represents a clipboard for temporarily holding copied geo objects.
 */
class Clipboard {
    private GeoObject copiedObject;

    /**
     * Copies a selected geo object to the clipboard.
     * @param geoObject The geo object to copy.
     * @return true if the copy operation succeeds, false otherwise.
     */
public Clipboard() {
    }
    public boolean copy(GeoObject geoObject) {
        if (geoObject.isSelected()) {
            this.copiedObject = geoObject;
            return true;
        }
        return false;
    }

    /**
     * Pastes the copied geo object into the target sheet.
     * @param targetSheet The sheet to paste into.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean paste(Sheet targetSheet) {
        if (copiedObject != null) {
            return targetSheet.addGeoObject(copiedObject);
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:52:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
