import java.util.*;

class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    public List<Sheet> getSheets() {
        return new ArrayList<>(sheets);
    }

    public void setSheets(List<Sheet> sheets) {
        this.sheets = new ArrayList<>(sheets);
    }

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
     * @return true if the sheet was added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet == null || sheet.getDocument() != null || sheets.contains(sheet)) {
            return false;
        }
        sheets.add(sheet);
        sheet.setDocument(this);
        return true;
    }

    /**
     * Removes a sheet from the document. Ensures at least one sheet remains.
     * @param sheet The sheet to remove.
     * @return true if the sheet was removed, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1 || !sheets.contains(sheet)) {
            return false;
        }
        sheets.remove(sheet);
        sheet.setDocument(null);
        return true;
    }

    /**
     * Moves a geo object between sheets.
     * @param sourceSheetId ID of the source sheet.
     * @param targetSheetId ID of the target sheet.
     * @param geoObjectId ID of the geo object.
     * @return true if move succeeds, false otherwise.
     */
    public boolean moveGeoObject(String sourceSheetId, String targetSheetId, String geoObjectId) {
        Sheet source = findSheetById(sourceSheetId);
        Sheet target = findSheetById(targetSheetId);
        if (source == null || target == null) return false;

        GeoObject geo = source.findGeoObjectById(geoObjectId);
        if (geo == null || !source.removeDataItem(geoObjectId)) return false;
        return target.addDataItem(geo);
    }

    /**
     * Copies text objects from one sheet to another.
     * @param sourceSheetId Source sheet ID.
     * @param targetSheetId Target sheet ID.
     * @return Number of text objects copied.
     */
    public int copyTextObjectsBetweenSheets(String sourceSheetId, String targetSheetId) {
        Sheet source = findSheetById(sourceSheetId);
        Sheet target = findSheetById(targetSheetId);
        if (source == null || target == null) return 0;

        List<Text> texts = source.getData().stream()
                .filter(Text.class::isInstance)
                .map(Text.class::cast)
                .toList();

        texts.forEach(t -> target.addDataItem(new Text(t.getId())));
        return texts.size();
    }

    /**
     * Lists all geo objects across all sheets.
     * @return List of all geo objects.
     */
    public List<GeoObject> listAllGeoObjects() {
        return sheets.stream()
                .flatMap(s -> s.getData().stream())
                .filter(GeoObject.class::isInstance)
                .map(GeoObject.class::cast)
                .toList();
    }

    private Sheet findSheetById(String sheetId) {
        return sheets.stream()
                .filter(s -> s.getId().equals(sheetId))
                .findFirst()
                .orElse(null);
    }

    // Additional methods for clipboard handling
    /**
     * Copies a selected geo object to the clipboard.
     * @param sheetId ID of the source sheet.
     * @param geoObjectId ID of the geo object.
     * @return true if copy succeeds, false otherwise.
     */
    public boolean copyGeoObject(String sheetId, String geoObjectId) {
        Sheet sheet = findSheetById(sheetId);
        if (sheet == null) return false;

        GeoObject geo = sheet.findGeoObjectById(geoObjectId);
        if (geo == null || !geo.isSelected()) return false;

        clipboard = geo.copy();
        return true;
    }

    /**
     * Pastes the clipboard geo object into the target sheet.
     * @param targetSheetId ID of the target sheet.
     * @return true if paste succeeds, false otherwise.
     */
    public boolean pasteGeoObject(String targetSheetId) {
        if (clipboard == null) return false;
        Sheet target = findSheetById(targetSheetId);
        if (target == null) return false;

        GeoObject copy = clipboard.copy();
        return target.addDataItem(copy);
    }
}

class Sheet {
    private String id;
    private Document document;
    private List<DataItem> data = new ArrayList<>();

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Document getDocument() { return document; }
    public void setDocument(Document document) { this.document = document; }
    public List<DataItem> getData() { return new ArrayList<>(data); }
    public void setData(List<DataItem> data) { this.data = new ArrayList<>(data); }

    /**
     * Selects geo objects by type.
     * @param geoObjectType Type of geo object (e.g., "Circle").
     * @return List of matching geo objects.
     */
    public List<GeoObject> selectGeoObjectsByType(String geoObjectType) {
        return data.stream()
                .filter(GeoObject.class::isInstance)
                .map(GeoObject.class::cast)
                .filter(g -> g.getClass().getSimpleName().equalsIgnoreCase(geoObjectType))
                .toList();
    }

    /**
     * Counts data items by type.
     * @return Map with keys as class names and values as counts.
     */
    public Map<String, Integer> countDataItemTypes() {
        Map<String, Integer> counts = new HashMap<>();
        data.forEach(item -> {
            String className = item.getClass().getSimpleName();
            counts.put(className, counts.getOrDefault(className, 0) + 1);
        });
        return counts;
    }

    /**
     * Adds a data item to the sheet.
     * @param item Data item to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addDataItem(DataItem item) {
        if (item == null || data.stream().anyMatch(d -> d.getId().equals(item.getId()))) {
            return false;
        }
        data.add(item);
        return true;
    }

    /**
     * Removes a data item by ID.
     * @param dataItemId ID of the data item.
     * @return true if removed, false otherwise.
     */
    public boolean removeDataItem(String dataItemId) {
        return data.removeIf(d -> d.getId().equals(dataItemId));
    }

    GeoObject findGeoObjectById(String geoObjectId) {
        return data.stream()
                .filter(GeoObject.class::isInstance)
                .map(GeoObject.class::cast)
                .filter(g -> g.getId().equals(geoObjectId))
                .findFirst()
                .orElse(null);
    }
}

abstract class DataItem {
    private String id;
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}

abstract class GeoObject extends DataItem {
    private boolean selected;
    public boolean isSelected() { return selected; }
    public void setSelected(boolean selected) { this.selected = selected; }
    public abstract GeoObject copy();
}

class Circle extends GeoObject {
    public Circle(String id) { setId(id); }
    @Override
    public GeoObject copy() {
        Circle c = new Circle(getId() + "_copy");
        c.setSelected(isSelected());
        return c;
    }
}

class Rectangle extends GeoObject {
    public Rectangle(String id) { setId(id); }
    @Override
    public GeoObject copy() {
        Rectangle r = new Rectangle(getId() + "_copy");
        r.setSelected(isSelected());
        return r;
    }
}

class Text extends DataItem {
    public Text(String id) { setId(id); }
}
/*=== COMPILE LOG ===
2025-06-27 13:01:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
