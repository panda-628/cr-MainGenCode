import java.util.*;

/**
 * Represents a geo object with basic operations.
 */
abstract class GeoObject {
    private boolean isSelected;

public GeoObject() {
    }
    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }

    /**
     * Moves the geo object to a new position.
     * @param x The new x-coordinate.
     * @param y The new y-coordinate.
     */
    public abstract void move(int x, int y);

    /**
     * Copies the geo object.
     * @return A deep copy of the geo object.
     */
    public abstract GeoObject copy();
}

/**
 * Represents a circle as a geo object.
 */
class Circle extends GeoObject {
    private int radius;

public Circle() {
    }
    public Circle(int radius) {
        this.radius = radius;
    }

    @Override
    public void move(int x, int y) {
        // Logic to move the circle
    }

    @Override
    public GeoObject copy() {
        return new Circle(this.radius);
    }
}

/**
 * Represents a rectangle as a geo object.
 */
class Rectangle extends GeoObject {
    private int width, height;

public Rectangle() {
    }
    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void move(int x, int y) {
        // Logic to move the rectangle
    }

    @Override
    public GeoObject copy() {
        return new Rectangle(this.width, this.height);
    }
}

/**
 * Represents textual content on a sheet.
 */
class Text {
    private String content;

public Text() {
    }
    public Text(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}

/**
 * Represents a sheet containing geo objects and text.
 */
class Sheet {
    private Set<Object> data = new HashSet<>();
    private Document document;

public Sheet() {
    }
    public Sheet(Document document) {
        this.document = document;
    }

    /**
     * Adds data (geo object or text) to the sheet.
     * @param data The data to add.
     * @return True if the data is added successfully, false otherwise.
     */
    public boolean addData(Object data) {
        if (!this.data.contains(data)) {
            this.data.add(data);
            return true;
        }
        return false;
    }

    /**
     * Removes data from the sheet.
     * @param data The data to remove.
     * @return True if the data is removed successfully, false otherwise.
     */
    public boolean removeData(Object data) {
        return this.data.remove(data);
    }

    public Set<Object> getData() {
        return Collections.unmodifiableSet(data);
    }
}

/**
 * Represents a document containing multiple sheets.
 */
class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
     * @return True if the sheet is added successfully, false otherwise.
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
     * Removes a sheet from the document.
     * @param sheet The sheet to remove.
     * @return True if the sheet is removed successfully, false otherwise.
     * @throws IllegalStateException If the last remaining sheet is removed.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1) {
            throw new IllegalStateException("The document must contain at least one sheet.");
        }
        return sheets.remove(sheet);
    }

    /**
     * Moves a geo object from one sheet to another.
     * @param data The geo object to move.
     * @param targetSheet The target sheet.
     * @return True if the move operation succeeds, false otherwise.
     */
    public boolean moveData(GeoObject data, Sheet targetSheet) {
        for (Sheet sheet : sheets) {
            if (sheet.getData().contains(data)) {
                if (sheet.removeData(data) && targetSheet.addData(data)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Selects and copies a geo object to the clipboard.
     * @param geoObject The geo object to copy.
     * @return True if the copy operation succeeds, false otherwise.
     */
    public boolean selectAndCopy(GeoObject geoObject) {
        if (geoObject.isSelected()) {
            this.clipboard = geoObject.copy();
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object from the clipboard into a target sheet.
     * @param targetSheet The target sheet.
     * @return True if the paste operation succeeds, false otherwise.
     */
    public boolean pasteFromClipboard(Sheet targetSheet) {
        if (clipboard != null) {
            return targetSheet.addData(clipboard.copy());
        }
        return false;
    }

    public List<Sheet> getSheets() {
        return Collections.unmodifiableList(sheets);
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:42:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
