import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    /**
     * Adds a new sheet to the document.
     * @param sheet The sheet to add
     * @return true if the sheet was added successfully, false if already present
     */
    public boolean addSheet(Sheet sheet) {
        if (sheets.contains(sheet)) return false;
        sheets.add(sheet);
        sheet.setDocument(this);
        return true;
    }

    /**
     * Removes a sheet from the document. The document must have at least one sheet.
     * @param sheet The sheet to remove
     * @return true if removed successfully, false if last sheet or not found
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1 || !sheets.remove(sheet)) return false;
        sheet.setDocument(null);
        return true;
    }

    /**
     * Moves a geo object between sheets.
     * @param sourceSheetId Source sheet ID
     * @param targetSheetId Target sheet ID
     * @param geoObjectId Geo object ID to move
     * @return true if move successful, false if sheets or object not found
     */
    public boolean moveGeoObject(String sourceSheetId, String targetSheetId, String geoObjectId) {
        Sheet source = findSheetById(sourceSheetId);
        Sheet target = findSheetById(targetSheetId);
        if (source == null || target == null) return false;

        DataItem item = source.getData().stream()
            .filter(d -> d.getId().equals(geoObjectId) && d instanceof GeoObject)
            .findFirst().orElse(null);
        
        if (item == null || !source.removeDataItem(geoObjectId)) return false;
        return target.addDataItem((GeoObject) item);
    }

    /**
     * Copies a selected geo object to clipboard.
     * @param sheetId Sheet ID containing the object
     * @param geoObjectId Geo object ID to copy
     * @return true if copied to clipboard, false if not selected or not found
     */
    public boolean copyGeoObject(String sheetId, String geoObjectId) {
        Sheet sheet = findSheetById(sheetId);
        DataItem item = sheet.getData().stream()
            .filter(d -> d.getId().equals(geoObjectId) && d instanceof GeoObject)
            .findFirst().orElse(null);
        
        if (item == null || !((GeoObject) item).isSelected()) return false;
        clipboard = ((GeoObject) item).copy();
        return true;
    }

    /**
     * Lists all geo objects across all sheets.
     * @return List of all geo objects
     */
    public List<GeoObject> listAllGeoObjects() {
        List<GeoObject> objects = new ArrayList<>();
        sheets.forEach(s -> s.getData().stream()
            .filter(GeoObject.class::isInstance)
            .map(GeoObject.class::cast)
            .forEach(objects::add));
        return objects;
    }

    /**
     * Copies text objects between sheets.
     * @param sourceSheetId Source sheet ID
     * @param targetSheetId Target sheet ID
     * @return Number of text objects successfully copied
     */
    public int copyTextObjectsBetweenSheets(String sourceSheetId, String targetSheetId) {
        Sheet source = findSheetById(sourceSheetId);
        Sheet target = findSheetById(targetSheetId);
        if (source == null || target == null) return 0;

        return (int) source.getData().stream()
            .filter(Text.class::isInstance)
            .map(Text.class::cast)
            .filter(t -> target.addDataItem(new Text(t.getId())))
            .count();
    }

    private Sheet findSheetById(String sheetId) {
        return sheets.stream()
            .filter(s -> s.getId().equals(sheetId))
            .findFirst().orElse(null);
    }

    // Getters and setters
    public List<Sheet> getSheets() { return sheets; }
    public void setSheets(List<Sheet> sheets) { this.sheets = sheets; }
    public GeoObject getClipboard() { return clipboard; }
}

class Sheet {
    private String id;
    private List<DataItem> data = new ArrayList<>();
    private Document document;

    /**
     * Adds a data item to this sheet.
     * @param item Data item to add
     * @return true if added successfully, false if duplicate or belongs to another sheet
     */
    public boolean addDataItem(DataItem item) {
        if (data.stream().anyMatch(d -> d.getId().equals(item.getId())) || item.getParentSheet() != null)
            return false;
        item.setParentSheet(this);
        return data.add(item);
    }

    /**
     * Removes a data item by ID.
     * @param dataItemId ID of item to remove
     * @return true if removed successfully, false if not found
     */
    public boolean removeDataItem(String dataItemId) {
        DataItem item = data.stream()
            .filter(d -> d.getId().equals(dataItemId))
            .findFirst().orElse(null);
        if (item == null) return false;
        item.setParentSheet(null);
        return data.remove(item);
    }

    /**
     * Selects geo objects by type.
     * @param geoObjectType Type name (Circle/Rectangle)
     * @return List of matching geo objects
     */
    public List<GeoObject> selectGeoObjectsByType(String geoObjectType) {
        return data.stream()
            .filter(d -> d.getClass().getSimpleName().equalsIgnoreCase(geoObjectType))
            .map(GeoObject.class::cast)
            .toList();
    }

    /**
     * Counts data item types in this sheet.
     * @return Map with counts for GeoObject and Text types
     */
    public Map<String, Integer> countDataItemTypes() {
        Map<String, Integer> counts = new HashMap<>();
        counts.put("GeoObject", (int) data.stream().filter(GeoObject.class::isInstance).count());
        counts.put("Text", (int) data.stream().filter(Text.class::isInstance).count());
        return counts;
    }

    /**
     * Pastes a geo object from clipboard.
     * @param geoObjectId Expected clipboard object ID
     * @return true if pasted successfully, false if clipboard mismatch or invalid
     */
    public boolean pasteGeoObject(String geoObjectId) {
        if (document == null || document.getClipboard() == null || 
            !document.getClipboard().getId().equals(geoObjectId))
            return false;
        return addDataItem(document.getClipboard().copy());
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<DataItem> getData() { return data; }
    public void setData(List<DataItem> data) { this.data = data; }
    public Document getDocument() { return document; }
    public void setDocument(Document document) { this.document = document; }
}

abstract class DataItem {
    private String id;
    private Sheet parentSheet;

    public DataItem(String id) { this.id = id; }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Sheet getParentSheet() { return parentSheet; }
    public void setParentSheet(Sheet parentSheet) { this.parentSheet = parentSheet; }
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
2025-06-27 13:00:58
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
