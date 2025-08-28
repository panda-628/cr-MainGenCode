import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

abstract class DataItem {
    private String id;

    public DataItem(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public abstract GeoObject copyWithNewId(String newId);
}

class Circle extends GeoObject {
    public Circle(String id) {
        super(id);
    }

    @Override
    public GeoObject copyWithNewId(String newId) {
        Circle copy = new Circle(newId);
        copy.setSelected(this.isSelected());
        return copy;
    }
}

class Rectangle extends GeoObject {
    public Rectangle(String id) {
        super(id);
    }

    @Override
    public GeoObject copyWithNewId(String newId) {
        Rectangle copy = new Rectangle(newId);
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
    private Document document;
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

    public Document getDocument() {
        return document;
    }

    public void setDocument(Document document) {
        this.document = document;
    }

    public List<DataItem> getData() {
        return data;
    }

    public void setData(List<DataItem> data) {
        this.data = data;
    }

    /**
     * Selects geo objects matching the specified type in this sheet.
     * @param geoObjectType The type name to filter geo objects (case-insensitive)
     * @return List of matching GeoObject instances
     */
    public List<GeoObject> selectGeoObjectsByType(String geoObjectType) {
        List<GeoObject> result = new ArrayList<>();
        for (DataItem item : data) {
            if (item instanceof GeoObject) {
                GeoObject geo = (GeoObject) item;
                if (geo.getClass().getSimpleName().equalsIgnoreCase(geoObjectType)) {
                    result.add(geo);
                }
            }
        }
        return result;
    }

    /**
     * Counts occurrences of each data item type in this sheet.
     * @return Map with type names as keys and counts as values
     */
    public Map<String, Integer> countDataItemTypes() {
        Map<String, Integer> counts = new HashMap<>();
        for (DataItem item : data) {
            String type = item.getClass().getSimpleName();
            counts.put(type, counts.getOrDefault(type, 0) + 1);
        }
        return counts;
    }

    /**
     * Attempts to paste a geo object from clipboard into this sheet.
     * @param geoObjectId ID of the geo object to paste
     * @return true if pasted successfully, false otherwise
     */
    public boolean pasteGeoObject(String geoObjectId) {
        if (document == null) return false;
        
        GeoObject clipboardContent = document.getClipboard();
        if (clipboardContent == null || !clipboardContent.getId().equals(geoObjectId)) 
            return false;

        boolean exists = data.stream().anyMatch(d -> d.getId().equals(geoObjectId));
        if (exists) return false;

        data.add(clipboardContent);
        return true;
    }

    /**
     * Removes a data item by ID from this sheet.
     * @param dataItemId ID of item to remove
     * @return true if removed successfully, false otherwise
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
     * Adds a new data item to this sheet if not already present.
     * @param newItem Item to add
     * @return true if added successfully, false otherwise
     */
    public boolean addDataItem(DataItem newItem) {
        if (newItem == null) return false;
        boolean exists = data.stream().anyMatch(d -> d.getId().equals(newItem.getId()));
        if (exists) return false;
        data.add(newItem);
        return true;
    }

    /**
     * Copies a selected geo object to the document's clipboard.
     * @param geoObjectId ID of geo object to copy
     * @return true if copied successfully, false otherwise
     */
    public boolean copyGeoObject(String geoObjectId) {
        DataItem item = data.stream()
            .filter(d -> d.getId().equals(geoObjectId))
            .findFirst().orElse(null);
            
        if (!(item instanceof GeoObject)) return false;
        GeoObject geo = (GeoObject) item;
        
        if (!geo.isSelected()) return false;
        
        GeoObject copy = geo.copyWithNewId(UUID.randomUUID().toString());
        document.setClipboard(copy);
        return true;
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

    public GeoObject getClipboard() {
        return clipboard;
    }

    public void setClipboard(GeoObject clipboard) {
        this.clipboard = clipboard;
    }

    /**
     * Adds a new sheet to the document.
     * @param sheet Sheet to add
     * @return true if added successfully, false if already exists or has parent document
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet == null || sheets.contains(sheet) || sheet.getDocument() != null)
            return false;
        
        sheet.setDocument(this);
        sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet while maintaining minimum one sheet constraint.
     * @param sheet Sheet to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1 || !sheets.contains(sheet)) 
            return false;
        
        sheets.remove(sheet);
        sheet.setDocument(null);
        return true;
    }

    /**
     * Moves a geo object between sheets while maintaining integrity.
     * @param sourceSheetId Source sheet ID
     * @param targetSheetId Target sheet ID
     * @param geoObjectId Geo object ID to move
     * @return true if moved successfully, false otherwise
     */
    public boolean moveGeoObject(String sourceSheetId, String targetSheetId, String geoObjectId) {
        Sheet source = findSheetById(sourceSheetId);
        Sheet target = findSheetById(targetSheetId);
        if (source == null || target == null) return false;

        DataItem item = source.getData().stream()
            .filter(d -> d.getId().equals(geoObjectId) && d instanceof GeoObject)
            .findFirst().orElse(null);
        if (item == null) return false;

        if (!source.removeDataItem(geoObjectId)) return false;
        if (!target.addDataItem(item)) {
            source.addDataItem(item);
            return false;
        }
        return true;
    }

    /**
     * Copies text objects between sheets and returns copy count.
     * @param sourceSheetId Source sheet ID
     * @param targetSheetId Target sheet ID
     * @return Number of text objects successfully copied
     */
    public int copyTextObjectsBetweenSheets(String sourceSheetId, String targetSheetId) {
        Sheet source = findSheetById(sourceSheetId);
        Sheet target = findSheetById(targetSheetId);
        if (source == null || target == null) return 0;

        int count = 0;
        for (DataItem item : source.getData()) {
            if (item instanceof Text) {
                if (target.addDataItem(item)) count++;
            }
        }
        return count;
    }

    /**
     * Lists all geo objects across all sheets.
     * @return List of all GeoObject instances in document
     */
    public List<GeoObject> listAllGeoObjects() {
        List<GeoObject> result = new ArrayList<>();
        for (Sheet sheet : sheets) {
            for (DataItem item : sheet.getData()) {
                if (item instanceof GeoObject) {
                    result.add((GeoObject) item);
                }
            }
        }
        return result;
    }

    private Sheet findSheetById(String sheetId) {
        return sheets.stream()
            .filter(s -> s.getId().equals(sheetId))
            .findFirst()
            .orElse(null);
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:02:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
