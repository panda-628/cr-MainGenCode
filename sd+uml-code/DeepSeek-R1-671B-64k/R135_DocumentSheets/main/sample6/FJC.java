import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    public List<Sheet> getSheets() {
        return sheets;
    }

    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
        sheets.forEach(sheet -> sheet.setDocument(this));
    }

    /**
     * Adds a new sheet to the document.
     * @param sheet The sheet to add
     * @return true if the sheet was added successfully, false if a sheet with the same ID already exists
     */
    public boolean addSheet(Sheet sheet) {
        if (sheets.stream().anyMatch(s -> s.getId().equals(sheet.getId()))) {
            return false;
        }
        sheets.add(sheet);
        sheet.setDocument(this);
        return true;
    }

    /**
     * Removes a sheet from the document.
     * @param sheetId The ID of the sheet to remove
     * @return true if the sheet was removed successfully, false if it's the last sheet or not found
     */
    public boolean removeSheet(String sheetId) {
        if (sheets.size() <= 1) return false;
        Optional<Sheet> sheet = sheets.stream()
            .filter(s -> s.getId().equals(sheetId))
            .findFirst();
        if (sheet.isPresent()) {
            sheets.remove(sheet.get());
            return true;
        }
        return false;
    }

    /**
     * Moves a geo object between sheets.
     * @param sourceSheetId Source sheet ID
     * @param targetSheetId Target sheet ID
     * @param geoObjectId Geo object ID to move
     * @return true if moved successfully, false if any sheet or object is invalid
     */
    public boolean moveGeoObject(String sourceSheetId, String targetSheetId, String geoObjectId) {
        Sheet source = findSheet(sourceSheetId);
        Sheet target = findSheet(targetSheetId);
        if (source == null || target == null) return false;

        DataItem item = source.getData().stream()
            .filter(d -> d.getId().equals(geoObjectId))
            .findFirst().orElse(null);
        
        if (item == null || !(item instanceof GeoObject)) return false;
        if (!source.removeDataItem(geoObjectId)) return false;
        return target.addDataItem((GeoObject) item);
    }

    /**
     * Copies all text objects between sheets.
     * @param sourceSheetId Source sheet ID
     * @param targetSheetId Target sheet ID
     * @return Number of text objects successfully copied
     */
    public int copyTextObjectsBetweenSheets(String sourceSheetId, String targetSheetId) {
        Sheet source = findSheet(sourceSheetId);
        Sheet target = findSheet(targetSheetId);
        if (source == null || target == null) return 0;

        return (int) source.getData().stream()
            .filter(Text.class::isInstance)
            .filter(text -> target.addDataItem(new Text(text.getId())))
            .count();
    }

    /**
     * Lists all geo objects across all sheets.
     * @return List of all geo objects
     */
    public List<GeoObject> listAllGeoObjects() {
        return sheets.stream()
            .flatMap(s -> s.getData().stream())
            .filter(GeoObject.class::isInstance)
            .map(GeoObject.class::cast)
            .collect(Collectors.toList());
    }

    /**
     * Copies a selected geo object to the clipboard.
     * @param sheetId Source sheet ID
     * @param geoObjectId Geo object ID
     * @return true if copied successfully, false if object not found or not selected
     */
    public boolean copyGeoObject(String sheetId, String geoObjectId) {
        Sheet sheet = findSheet(sheetId);
        if (sheet == null) return false;

        GeoObject geo = sheet.getData().stream()
            .filter(GeoObject.class::isInstance)
            .map(GeoObject.class::cast)
            .filter(g -> g.getId().equals(geoObjectId))
            .findFirst().orElse(null);
        
        if (geo == null || !geo.isSelected()) return false;
        clipboard = geo.copy();
        return true;
    }

    private Sheet findSheet(String sheetId) {
        return sheets.stream()
            .filter(s -> s.getId().equals(sheetId))
            .findFirst().orElse(null);
    }

    public GeoObject getClipboard() {
        return clipboard;
    }
}

class Sheet {
    private String id;
    private List<DataItem> data = new ArrayList<>();
    private Document document;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<DataItem> getData() { return data; }
    public void setData(List<DataItem> data) { 
        this.data = data;
        data.forEach(item -> item.setSheet(this));
    }
    public void setDocument(Document doc) { this.document = doc; }

    /**
     * Adds a data item to the sheet.
     * @param item Data item to add
     * @return true if added successfully, false if duplicate ID exists
     */
    public boolean addDataItem(DataItem item) {
        if (data.stream().anyMatch(d -> d.getId().equals(item.getId()))) return false;
        item.setSheet(this);
        data.add(item);
        return true;
    }

    /**
     * Removes a data item from the sheet.
     * @param dataItemId ID of the item to remove
     * @return true if removed successfully, false if not found
     */
    public boolean removeDataItem(String dataItemId) {
        Optional<DataItem> item = data.stream()
            .filter(d -> d.getId().equals(dataItemId))
            .findFirst();
        if (item.isPresent()) {
            item.get().setSheet(null);
            data.remove(item.get());
            return true;
        }
        return false;
    }

    /**
     * Selects geo objects by type.
     * @param geoObjectType Type name (e.g., "Circle")
     * @return List of matching geo objects
     */
    public List<GeoObject> selectGeoObjectsByType(String geoObjectType) {
        return data.stream()
            .filter(GeoObject.class::isInstance)
            .map(GeoObject.class::cast)
            .filter(g -> g.getClass().getSimpleName().equalsIgnoreCase(geoObjectType))
            .collect(Collectors.toList());
    }

    /**
     * Counts data items by type.
     * @return Map with counts for "GeoObject" and "Text"
     */
    public Map<String, Integer> countDataItemTypes() {
        Map<String, Integer> counts = new HashMap<>();
        counts.put("GeoObject", (int) data.stream().filter(GeoObject.class::isInstance).count());
        counts.put("Text", (int) data.stream().filter(Text.class::isInstance).count());
        return counts;
    }

    /**
     * Pastes a geo object from the clipboard.
     * @param geoObjectId Expected clipboard object ID
     * @return true if pasted successfully, false if clipboard invalid or ID mismatch
     */
    public boolean pasteGeoObject(String geoObjectId) {
        if (document == null || document.getClipboard() == null) return false;
        if (!document.getClipboard().getId().equals(geoObjectId)) return false;
        return addDataItem(document.getClipboard().copy());
    }
}

abstract class DataItem {
    private String id;
    private Sheet sheet;

    public DataItem(String id) { this.id = id; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Sheet getSheet() { return sheet; }
    public void setSheet(Sheet sheet) { this.sheet = sheet; }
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
    public Circle copy() { 
        Circle c = new Circle(getId());
        c.setSelected(isSelected());
        return c;
    }
}

class Rectangle extends GeoObject {
    public Rectangle(String id) { super(id); }
    @Override
    public Rectangle copy() { 
        Rectangle r = new Rectangle(getId());
        r.setSelected(isSelected());
        return r;
    }
}

class Text extends DataItem {
    public Text(String id) { super(id); }
}
/*=== COMPILE LOG ===
2025-06-27 13:02:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
