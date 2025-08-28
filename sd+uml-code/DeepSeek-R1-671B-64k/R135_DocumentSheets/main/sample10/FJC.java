import java.util.*;

/**
 * Represents a document composed of multiple sheets.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
     * @return true if the sheet is added successfully, false if the sheet is null or already exists.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet == null || sheets.contains(sheet)) return false;
        sheets.add(sheet);
        sheet.setDocument(this);
        return true;
    }

    /**
     * Removes a sheet from the document.
     * @param sheetId The ID of the sheet to remove.
     * @return true if the sheet is removed successfully, false if the document has only one sheet or the sheet doesn't exist.
     */
    public boolean removeSheet(String sheetId) {
        if (sheets.size() <= 1) return false;
        Iterator<Sheet> iterator = sheets.iterator();
        while (iterator.hasNext()) {
            Sheet sheet = iterator.next();
            if (sheet.getId().equals(sheetId)) {
                iterator.remove();
                sheet.setDocument(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Moves a GeoObject between sheets.
     * @param sourceSheetId The source sheet ID.
     * @param targetSheetId The target sheet ID.
     * @param geoObjectId The GeoObject ID to move.
     * @return true if the move is successful, false if sheets or object don't exist.
     */
    public boolean moveGeoObject(String sourceSheetId, String targetSheetId, String geoObjectId) {
        Sheet source = findSheetById(sourceSheetId);
        Sheet target = findSheetById(targetSheetId);
        if (source == null || target == null) return false;

        DataItem item = source.findDataItemById(geoObjectId);
        if (!(item instanceof GeoObject) || target.findDataItemById(geoObjectId) != null) return false;

        return source.removeDataItem(geoObjectId) && target.addDataItem(item);
    }

    /**
     * Copies a GeoObject to the clipboard if selected.
     * @param sheetId The sheet ID containing the GeoObject.
     * @param geoObjectId The GeoObject ID to copy.
     * @return true if copied successfully, false otherwise.
     */
    public boolean copyGeoObject(String sheetId, String geoObjectId) {
        Sheet sheet = findSheetById(sheetId);
        if (sheet == null) return false;

        DataItem item = sheet.findDataItemById(geoObjectId);
        if (item instanceof GeoObject && ((GeoObject) item).isSelected()) {
            clipboard = ((GeoObject) item).copy();
            return true;
        }
        return false;
    }

    private Sheet findSheetById(String sheetId) {
        for (Sheet sheet : sheets) {
            if (sheet.getId().equals(sheetId)) return sheet;
        }
        return null;
    }

    // Additional getters and setters
    public List<Sheet> getSheets() { return sheets; }
    public void setSheets(List<Sheet> sheets) { this.sheets = sheets; }
    public GeoObject getClipboard() { return clipboard; }
}

/**
 * Represents a sheet containing data items.
 */
class Sheet {
    private String id;
    private Document document;
    private List<DataItem> data = new ArrayList<>();

    public Sheet(String id) { this.id = id; }

    /**
     * Adds a data item to the sheet.
     * @param item The item to add.
     * @return true if added successfully, false if the item already exists.
     */
    public boolean addDataItem(DataItem item) {
        if (item == null || findDataItemById(item.getId()) != null) return false;
        return data.add(item);
    }

    /**
     * Removes a data item from the sheet.
     * @param dataItemId The ID of the item to remove.
     * @return true if removed successfully, false otherwise.
     */
    public boolean removeDataItem(String dataItemId) {
        Iterator<DataItem> iterator = data.iterator();
        while (iterator.hasNext()) {
            DataItem item = iterator.next();
            if (item.getId().equals(dataItemId)) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    /**
     * Pastes a GeoObject from the clipboard into the sheet.
     * @param geoObjectId The ID of the GeoObject in the clipboard.
     * @return true if pasted successfully, false otherwise.
     */
    public boolean pasteGeoObject(String geoObjectId) {
        if (document == null || document.getClipboard() == null) return false;
        GeoObject clipboardItem = document.getClipboard();
        if (!clipboardItem.getId().equals(geoObjectId) || findDataItemById(geoObjectId) != null) return false;
        return addDataItem(clipboardItem.copy());
    }

    // Helper methods
    public DataItem findDataItemById(String id) {
        for (DataItem item : data) {
            if (item.getId().equals(id)) return item;
        }
        return null;
    }

    // Getters and setters
    public String getId() { return id; }
    public List<DataItem> getData() { return data; }
    public void setDocument(Document document) { this.document = document; }
}

abstract class DataItem {
    private String id;
    public DataItem(String id) { this.id = id; }
    public String getId() { return id; }
}

abstract class GeoObject extends DataItem {
    private boolean selected;
    public GeoObject(String id) { super(id); }
    public boolean isSelected() { return selected; }
    public void setSelected(boolean selected) { this.selected = selected; }
    public abstract GeoObject copy();
}

class Circle extends GeoObject {
    public Circle(String id) { super(id); }
    @Override
    public GeoObject copy() {
        Circle copy = new Circle(getId());
        copy.setSelected(isSelected());
        return copy;
    }
}

class Rectangle extends GeoObject {
    public Rectangle(String id) { super(id); }
    @Override
    public GeoObject copy() {
        Rectangle copy = new Rectangle(getId());
        copy.setSelected(isSelected());
        return copy;
    }
}

class Text extends DataItem {
    public Text(String id) { super(id); }
}
/*=== COMPILE LOG ===
2025-06-27 13:01:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
