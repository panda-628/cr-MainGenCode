import java.util.*;

/**
 * Represents a piece of data in a sheet (geo object or text).
 */
abstract class Data {
    private final UUID id;

    public Data() {
        this.id = UUID.randomUUID();
    }

    public UUID getId() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Data data = (Data) o;
        return id.equals(data.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}

/**
 * Base class for geometric objects (supports selection).
 */
abstract class GeoObject extends Data {
    private boolean selected;

public GeoObject() {
    }
    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    public boolean isSelected() {
        return selected;
    }

    /**
     * Creates a deep copy of the geo object (with a new ID and unselected).
     * @return A new copy of the geo object.
     */
    public abstract GeoObject copy();
}

/**
 * Represents a circle geo object.
 */
class Circle extends GeoObject {
    @Override
public Circle() {
    }
    public Circle copy() {
        Circle copy = new Circle();
        copy.setSelected(false); // New copy is unselected
        return copy;
    }
}

/**
 * Represents a rectangle geo object.
 */
class Rectangle extends GeoObject {
    @Override
public Rectangle() {
    }
    public Rectangle copy() {
        Rectangle copy = new Rectangle();
        copy.setSelected(false); // New copy is unselected
        return copy;
    }
}

/**
 * Represents a text element in a sheet.
 */
class Text extends Data {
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
 * Represents a sheet containing data (geo objects and text).
 */
class Sheet {
    private final UUID id;
    private Set<Data> dataItems;

    public Sheet() {
        this.id = UUID.randomUUID();
        this.dataItems = new HashSet<>();
    }

    public UUID getId() {
        return id;
    }

    public Set<Data> getDataItems() {
        return Collections.unmodifiableSet(dataItems);
    }

    /**
     * Adds data to the sheet if not already present.
     * @param data Data item to add.
     * @return true if added, false if duplicate.
     */
    public boolean addData(Data data) {
        if (dataItems.contains(data)) {
            return false;
        }
        dataItems.add(data);
        return true;
    }

    /**
     * Removes data from the sheet.
     * @param data Data item to remove.
     * @return true if removed, false if not found.
     */
    public boolean removeData(Data data) {
        return dataItems.remove(data);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Sheet sheet = (Sheet) o;
        return id.equals(sheet.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}

/**
 * Manages a document with multiple sheets and clipboard operations.
 */
 class Document {
    private Set<Sheet> sheets;
    private GeoObject clipboard;

    public Document() {
        this.sheets = new HashSet<>();
        this.sheets.add(new Sheet()); // Start with one sheet
    }

    public Set<Sheet> getSheets() {
        return Collections.unmodifiableSet(sheets);
    }

    public GeoObject getClipboard() {
        return clipboard;
    }

    /**
     * Adds a sheet to the document.
     * @param sheet Sheet to add.
     * @return true if added, false if already exists.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheets.contains(sheet)) {
            return false;
        }
        sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet from the document (cannot remove the last sheet).
     * @param sheet Sheet to remove.
     * @return true if removed, false if not found or last sheet.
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
     * Adds data to a sheet in the document.
     * @param sheet Target sheet.
     * @param data Data to add.
     * @return true if added, false if sheet missing or duplicate data.
     */
    public boolean addDataToSheet(Sheet sheet, Data data) {
        if (!sheets.contains(sheet)) {
            return false;
        }
        return sheet.addData(data);
    }

    /**
     * Moves a geo object between sheets.
     * @param geo Geo object to move.
     * @param from Source sheet.
     * @param to Target sheet.
     * @return true if moved, false if sheets missing, geo not in source, or duplicate in target.
     */
    public boolean moveGeoObject(GeoObject geo, Sheet from, Sheet to) {
        if (!sheets.contains(from) || !sheets.contains(to)) {
            return false;
        }
        if (!from.removeData(geo)) {
            return false; // Geo not in source sheet
        }
        if (!to.addData(geo)) {
            from.addData(geo); // Rollback if add fails
            return false;
        }
        return true;
    }

    /**
     * Copies a selected geo object to the clipboard.
     * @param geo Geo object to copy.
     * @param sheet Sheet containing the geo object.
     * @return true if copied, false if not selected, not in sheet, or sheet missing.
     */
    public boolean copyGeoObject(GeoObject geo, Sheet sheet) {
        if (!sheets.contains(sheet) || !sheet.getDataItems().contains(geo) || !geo.isSelected()) {
            return false;
        }
        clipboard = geo;
        return true;
    }

    /**
     * Pastes a copied geo object to a target sheet (creates a new instance).
     * @param targetSheet Target sheet.
     * @return true if pasted, false if clipboard empty or sheet missing.
     */
    public boolean pasteGeoObject(Sheet targetSheet) {
        if (clipboard == null || !sheets.contains(targetSheet)) {
            return false;
        }
        GeoObject copy = clipboard.copy(); // Create new instance
        return targetSheet.addData(copy);
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:05:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
