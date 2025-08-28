import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document that contains multiple sheets.
 */
class Document {
    private List<Sheet> sheets = new ArrayList<>();

    /**
     * Adds a sheet to the document.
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
     * @throws IllegalStateException if attempting to remove the last remaining sheet.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() > 1 && sheets.contains(sheet)) {
            sheets.remove(sheet);
            return true;
        } else if (sheets.size() == 1) {
            throw new IllegalStateException("Cannot remove the last remaining sheet.");
        }
        return false;
    }
}

/**
 * Represents a sheet containing geo objects and text.
 */
class Sheet {
    private List<GeoObject> geoObjects = new ArrayList<>();
    private String text;

    /**
     * Adds a geo object or text to the sheet.
     * @param geoObject The geo object to add.
     * @return true if the item is added successfully, false otherwise.
     */
public Sheet() {
    }
    public boolean addData(GeoObject geoObject) {
        if (!geoObjects.contains(geoObject)) {
            geoObjects.add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Moves a geo object from this sheet to another sheet.
     * @param geoObject The geo object to move.
     * @param targetSheet The target sheet to move the geo object to.
     * @return true if the item is moved successfully, false otherwise.
     */
    public boolean moveData(GeoObject geoObject, Sheet targetSheet) {
        if (geoObjects.remove(geoObject)) {
            targetSheet.addData(geoObject);
            return true;
        }
        return false;
    }

    // Additional methods for text handling can be added here if needed.
}

/**
 * Represents a generic geo object.
 */
abstract class GeoObject {
    private boolean selected;

public GeoObject() {
    }
    public boolean isSelected() {
        return selected;
    }

    public void select() {
        selected = true;
    }

    public void deselect() {
        selected = false;
    }
}

/**
 * Represents a circle as a type of geo object.
 */
class Circle extends GeoObject {
    // Circle-specific properties can be added here.
public Circle() {
    }
}

/**
 * Represents a rectangle as a type of geo object.
 */
class Rectangle extends GeoObject {
    // Rectangle-specific properties can be added here.
public Rectangle() {
    }
}

/**
 * Represents a clipboard for copying geo objects.
 */
class Clipboard {
    private GeoObject copiedObject;

    /**
     * Copies a geo object to the clipboard.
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
     * Pastes the copied geo object into the specified sheet.
     * @param targetSheet The sheet to paste the geo object into.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean paste(Sheet targetSheet) {
        if (copiedObject != null) {
            return targetSheet.addData(copiedObject);
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:57:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
