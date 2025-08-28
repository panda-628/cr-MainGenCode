import java.util.*;
import java.util.stream.Collectors;

abstract class DataItem {
    private String id;
    private Sheet sheet;

    public DataItem(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Sheet getSheet() {
        return sheet;
    }

    public void setSheet(Sheet sheet) {
        this.sheet = sheet;
    }
}

abstract class GeoObject extends DataItem {
    private boolean selected;

    public GeoObject(String id) {
        super(id);
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    public abstract GeoObject copy();
}

class Circle extends GeoObject {
    public Circle(String id) {
        super(id);
    }

    @Override
    public Circle copy() {
        Circle copy = new Circle(this.getId() + "_copy");
        copy.setSelected(this.isSelected());
        return copy;
    }
}

class Rectangle extends GeoObject {
    public Rectangle(String id) {
        super(id);
    }

    @Override
    public Rectangle copy() {
        Rectangle copy = new Rectangle(this.getId() + "_copy");
        copy.setSelected(this.isSelected());
        return copy;
    }
}

class Text extends DataItem {
    public Text(String id) {
        super(id);
    }
}

class Sheet {
    private String id;
    private List<DataItem> data = new ArrayList<>();

    public Sheet(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<DataItem> getData() {
        return data;
    }

    public void setData(List<DataItem> data) {
        this.data = data;
    }

    /**
     * Adds a data item to the sheet after verifying it doesn't already exist.
     * @param item The data item to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addDataItem(DataItem item) {
        if (data.stream().anyMatch(d -> d.getId().equals(item.getId()))) {
            return false;
        }
        if (item.getSheet() != null) {
            item.getSheet().removeDataItem(item.getId());
        }
        item.setSheet(this);
        data.add(item);
        return true;
    }

    /**
     * Removes a data item by ID and maintains back-reference integrity.
     * @param dataItemId The ID of the item to remove.
     * @return true if removed successfully, false otherwise.
     */
    public boolean removeDataItem(String dataItemId) {
        Iterator<DataItem> iterator = data.iterator();
        while (iterator.hasNext()) {
            DataItem item = iterator.next();
            if (item.getId().equals(dataItemId)) {
                iterator.remove();
                item.setSheet(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Selects geo objects by type.
     * @param geoObjectType The type of geo object (e.g., "Circle").
     * @return List of matching geo objects.
     */
    public List<GeoObject> selectGeoObjectsByType(String geoObjectType) {
        return data.stream()
            .filter(d -> d instanceof GeoObject)
            .map(d -> (GeoObject) d)
            .filter(g -> g.getClass().getSimpleName().equalsIgnoreCase(geoObjectType))
            .collect(Collectors.toList());
    }

    /**
     * Counts data items by type (GeoObject/Text).
     * @return Map with counts for each type.
     */
    public Map<String, Integer> countDataItemTypes() {
        Map<String, Integer> counts = new HashMap<>();
        counts.put("GeoObject", (int) data.stream().filter(d -> d instanceof GeoObject).count());
        counts.put("Text", (int) data.stream().filter(d -> d instanceof Text).count());
        return counts;
    }

    public DataItem getDataItemById(String id) {
        return data.stream()
            .filter(d -> d.getId().equals(id))
            .findFirst()
            .orElse(null);
    }

    public GeoObject getGeoObjectById(String id) {
        DataItem item = getDataItemById(id);
        return (item instanceof GeoObject) ? (GeoObject) item : null;
    }
}

class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    public List<Sheet> getSheets() {
        return sheets;
    }

    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
    }

    /**
     * Adds a new sheet to the document.
     * @param sheet The sheet to add.
     * @return true if added successfully, false if duplicate ID exists.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheets.stream().anyMatch(s -> s.getId().equals(sheet.getId()))) {
            return false;
        }
        sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet by ID while ensuring at least one sheet remains.
     * @param sheetId The ID of the sheet to remove.
     * @return true if removed successfully, false if last sheet or not found.
     */
    public boolean removeSheet(String sheetId) {
        if (sheets.size() <= 1) return false;
        return sheets.removeIf(s -> s.getId().equals(sheetId));
    }

    /**
     * Moves a geo object between sheets.
     * @param sourceSheetId Source sheet ID.
     * @param targetSheetId Target sheet ID.
     * @param geoObjectId Geo object ID to move.
     * @return true if move successful, false on any error.
     */
    public boolean moveGeoObject(String sourceSheetId, String targetSheetId, String geoObjectId) {
        Sheet source = getSheetById(sourceSheetId);
        Sheet target = getSheetById(targetSheetId);
        if (source == null || target == null) return false;

        DataItem item = source.getDataItemById(geoObjectId);
        if (!(item instanceof GeoObject)) return false;

        if (!source.removeDataItem(geoObjectId)) return false;
        return target.addDataItem(item);
    }

    /**
     * Copies a selected geo object to the clipboard.
     * @param sourceSheetId Source sheet ID.
     * @param geoObjectId Geo object ID to copy.
     * @return true if copied successfully, false if not selected or invalid.
     */
    public boolean copyGeoObject(String sourceSheetId, String geoObjectId) {
        Sheet sheet = getSheetById(sourceSheetId);
        if (sheet == null) return false;

        GeoObject geo = sheet.getGeoObjectById(geoObjectId);
        if (geo == null || !geo.isSelected()) return false;

        clipboard = geo.copy();
        return true;
    }

    /**
     * Pastes the copied geo object into a target sheet.
     * @param targetSheetId Target sheet ID.
     * @return true if paste successful, false if clipboard empty or invalid sheet.
     */
    public boolean pasteGeoObject(String targetSheetId) {
        if (clipboard == null) return false;
        Sheet target = getSheetById(targetSheetId);
        if (target == null) return false;

        return target.addDataItem(clipboard.copy());
    }

    private Sheet getSheetById(String id) {
        return sheets.stream()
            .filter(s -> s.getId().equals(id))
            .findFirst()
            .orElse(null);
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:01:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
