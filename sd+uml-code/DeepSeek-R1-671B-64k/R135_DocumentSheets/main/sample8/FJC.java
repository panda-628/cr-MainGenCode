import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

abstract class DataItem {
    private String id;
    private Sheet sheet;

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

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    public abstract GeoObject copy();
}

class Circle extends GeoObject {
    @Override
    public GeoObject copy() {
        Circle copy = new Circle();
        copy.setId(UUID.randomUUID().toString());
        copy.setSelected(false);
        return copy;
    }
}

class Rectangle extends GeoObject {
    @Override
    public GeoObject copy() {
        Rectangle copy = new Rectangle();
        copy.setId(UUID.randomUUID().toString());
        copy.setSelected(false);
        return copy;
    }
}

class Text extends DataItem {
}

class Sheet {
    private String id;
    private List<DataItem> data = new ArrayList<>();
    private Document document;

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

    public Document getDocument() {
        return document;
    }

    public void setDocument(Document document) {
        this.document = document;
    }

    /**
     * Selects GeoObjects by their type.
     * @param geoObjectType The type of GeoObject (e.g., "Circle", "Rectangle")
     * @return List of GeoObjects of the specified type
     */
    public List<GeoObject> selectGeoObjectsByType(String geoObjectType) {
        List<GeoObject> result = new ArrayList<>();
        for (DataItem item : data) {
            if (item instanceof GeoObject && item.getClass().getSimpleName().equalsIgnoreCase(geoObjectType)) {
                result.add((GeoObject) item);
            }
        }
        return result;
    }

    /**
     * Counts occurrences of each DataItem type in the sheet.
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
     * Pastes a GeoObject from the clipboard into this sheet.
     * @param geoObjectId The ID of the GeoObject to paste
     * @return true if clipboard contains matching GeoObject and paste succeeds
     */
    public boolean pasteGeoObject(String geoObjectId) {
        if (document == null || document.getClipboard() == null || !document.getClipboard().getId().equals(geoObjectId)) {
            return false;
        }
        GeoObject copy = document.getClipboard().copy();
        return addDataItem(copy);
    }

    /**
     * Removes a DataItem by ID.
     * @param dataItemId ID of the item to remove
     * @return true if removal succeeds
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

    public boolean addDataItem(DataItem item) {
        if (item == null || data.stream().anyMatch(d -> d.getId().equals(item.getId()))) {
            return false;
        }
        data.add(item);
        item.setSheet(this);
        return true;
    }

    public DataItem findDataItemById(String dataItemId) {
        for (DataItem item : data) {
            if (item.getId().equals(dataItemId)) {
                return item;
            }
        }
        return null;
    }

    /**
     * Copies a selected GeoObject to the clipboard.
     * @param geoObjectId ID of the GeoObject to copy
     * @return true if GeoObject is selected and copy succeeds
     */
    public boolean copySelectedGeoObject(String geoObjectId) {
        DataItem item = findDataItemById(dataItemId);
        if (item instanceof GeoObject) {
            GeoObject geo = (GeoObject) item;
            if (geo.isSelected()) {
                document.setClipboard(geo.copy());
                return true;
            }
        }
        return false;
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
     * Moves a GeoObject between sheets.
     * @param sourceSheetId Source sheet ID
     * @param targetSheetId Target sheet ID
     * @param geoObjectId GeoObject ID to move
     * @return true if move succeeds
     */
    public boolean moveGeoObject(String sourceSheetId, String targetSheetId, String geoObjectId) {
        Sheet source = findSheetById(sourceSheetId);
        Sheet target = findSheetById(targetSheetId);
        if (source == null || target == null) return false;

        DataItem item = source.findDataItemById(geoObjectId);
        if (!(item instanceof GeoObject)) return false;

        if (source.removeDataItem(geoObjectId) && target.addDataItem(item)) {
            return true;
        }
        return false;
    }

    /**
     * Adds a new sheet to the document.
     * @param sheet Sheet to add
     * @return true if sheet ID is unique
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet == null || sheets.stream().anyMatch(s -> s.getId().equals(sheet.getId()))) {
            return false;
        }
        sheets.add(sheet);
        sheet.setDocument(this);
        return true;
    }

    /**
     * Removes a sheet by ID.
     * @param sheetId ID of the sheet to remove
     * @return true if removal succeeds and at least one sheet remains
     */
    public boolean removeSheet(String sheetId) {
        if (sheets.size() <= 1) return false;
        Sheet sheet = findSheetById(sheetId);
        if (sheet != null) {
            sheets.remove(sheet);
            return true;
        }
        return false;
    }

    private Sheet findSheetById(String sheetId) {
        return sheets.stream().filter(s -> s.getId().equals(sheetId)).findFirst().orElse(null);
    }

    /**
     * Copies text items between sheets.
     * @param sourceSheetId Source sheet ID
     * @param targetSheetId Target sheet ID
     * @return Number of texts copied
     */
    public int copyTextObjectsBetweenSheets(String sourceSheetId, String targetSheetId) {
        Sheet source = findSheetById(sourceSheetId);
        Sheet target = findSheetById(targetSheetId);
        if (source == null || target == null) return 0;

        int count = 0;
        for (DataItem item : source.getData()) {
            if (item instanceof Text && target.addDataItem(item)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Lists all GeoObjects in the document.
     * @return List of all GeoObjects
     */
    public List<GeoObject> listAllGeoObjects() {
        List<GeoObject> geos = new ArrayList<>();
        for (Sheet sheet : sheets) {
            for (DataItem item : sheet.getData()) {
                if (item instanceof GeoObject) {
                    geos.add((GeoObject) item);
                }
            }
        }
        return geos;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:00:31
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R135_DocumentSheets_sample8\src\FJC.java:178: 错误: 找不到符号
        DataItem item = findDataItemById(dataItemId);
                                         ^
  符号:   变量 dataItemId
  位置: 类 Sheet
1 个错误
=== END COMPILE LOG ===*/
