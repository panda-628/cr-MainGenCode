import java.util.*;
import java.util.stream.Collectors;

class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    /**
     * Retrieves the list of sheets in the document.
     * @return List of sheets
     */
    public List<Sheet> getSheets() {
        return sheets;
    }

    /**
     * Sets the list of sheets in the document.
     * @param sheets New list of sheets
     */
    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
    }

    /**
     * Adds a new sheet to the document.
     * @param sheet Sheet to add
     * @return true if added successfully, false if already exists
     */
    public boolean addSheet(Sheet sheet) {
        if (sheets.contains(sheet)) return false;
        sheets.add(sheet);
        sheet.setDocument(this);
        return true;
    }

    /**
     * Removes a sheet from the document. Ensures at least one sheet remains.
     * @param sheet Sheet to remove
     * @return true if removed, false otherwise
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1) return false;
        boolean removed = sheets.remove(sheet);
        if (removed) sheet.setDocument(null);
        return removed;
    }

    /**
     * Moves a GeoObject between sheets.
     * @param sourceSheetId Source sheet ID
     * @param targetSheetId Target sheet ID
     * @param geoObjectId GeoObject ID
     * @return true if move succeeded, false otherwise
     */
    public boolean moveGeoObject(String sourceSheetId, String targetSheetId, String geoObjectId) {
        Sheet source = findSheetById(sourceSheetId);
        Sheet target = findSheetById(targetSheetId);
        if (source == null || target == null) return false;

        GeoObject obj = source.getGeoObjectById(geoObjectId);
        if (obj == null) return false;

        if (!source.removeDataItem(geoObjectId)) return false;
        return target.addDataItem(obj);
    }

    /**
     * Copies text objects between sheets.
     * @param sourceSheetId Source sheet ID
     * @param targetSheetId Target sheet ID
     * @return Number of copied items
     */
    public int copyTextObjectsBetweenSheets(String sourceSheetId, String targetSheetId) {
        Sheet source = findSheetById(sourceSheetId);
        Sheet target = findSheetById(targetSheetId);
        if (source == null || target == null) return 0;

        return (int) source.getData().stream()
            .filter(Text.class::isInstance)
            .map(t -> ((Text) t).copy())
            .filter(target::addDataItem)
            .count();
    }

    /**
     * Lists all GeoObjects in the document.
     * @return List of GeoObjects
     */
    public List<GeoObject> listAllGeoObjects() {
        return sheets.stream()
            .flatMap(s -> s.getData().stream())
            .filter(GeoObject.class::isInstance)
            .map(GeoObject.class::cast)
            .collect(Collectors.toList());
    }

    public GeoObject getClipboard() {
        return clipboard;
    }

    public void setClipboard(GeoObject clipboard) {
        this.clipboard = clipboard;
    }

    private Sheet findSheetById(String sheetId) {
        return sheets.stream()
            .filter(s -> s.getId().equals(sheetId))
            .findFirst().orElse(null);
    }
}

class Sheet {
    private String id = UUID.randomUUID().toString();
    private Document document;
    private List<DataItem> data = new ArrayList<>();

    public String getId() { return id; }
    public List<DataItem> getData() { return data; }
    public void setData(List<DataItem> data) { this.data = data; }
    public void setDocument(Document doc) { this.document = doc; }

    /**
     * Selects GeoObjects by type.
     * @param geoObjectType Type name (e.g., "Circle")
     * @return List of matching GeoObjects
     */
    public List<GeoObject> selectGeoObjectsByType(String geoObjectType) {
        return data.stream()
            .filter(GeoObject.class::isInstance)
            .map(GeoObject.class::cast)
            .filter(g -> g.getClass().getSimpleName().equalsIgnoreCase(geoObjectType))
            .collect(Collectors.toList());
    }

    /**
     * Counts occurrences of each DataItem type.
     * @return Map with type counts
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
     * Pastes a GeoObject from clipboard.
     * @param geoObjectId ID of the GeoObject to paste
     * @return true if pasted successfully
     */
    public boolean pasteGeoObject(String geoObjectId) {
        if (document == null || document.getClipboard() == null) return false;
        GeoObject clipboardObj = document.getClipboard();
        if (!clipboardObj.getId().equals(geoObjectId)) return false;
        return addDataItem(clipboardObj.copy());
    }

    public boolean addDataItem(DataItem item) {
        if (data.stream().anyMatch(d -> d.getId().equals(item.getId()))) return false;
        if (item.getSheet() != null) item.getSheet().removeDataItem(item.getId());
        data.add(item);
        item.setSheet(this);
        return true;
    }

    public boolean removeDataItem(String dataItemId) {
        Iterator<DataItem> iter = data.iterator();
        while (iter.hasNext()) {
            DataItem item = iter.next();
            if (item.getId().equals(dataItemId)) {
                iter.remove();
                item.setSheet(null);
                return true;
            }
        }
        return false;
    }

    public GeoObject getGeoObjectById(String id) {
        return data.stream()
            .filter(GeoObject.class::isInstance)
            .map(GeoObject.class::cast)
            .filter(g -> g.getId().equals(id))
            .findFirst().orElse(null);
    }

    /**
     * Copies the selected GeoObject to clipboard.
     * @return true if copied successfully
     */
    public boolean copySelectedGeoObject() {
        if (document == null) return false;
        GeoObject selected = data.stream()
            .filter(GeoObject.class::isInstance)
            .map(GeoObject.class::cast)
            .filter(GeoObject::isSelected)
            .findFirst().orElse(null);
        if (selected == null) return false;
        document.setClipboard(selected.copy());
        return true;
    }
}

abstract class DataItem {
    private String id = UUID.randomUUID().toString();
    private Sheet sheet;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Sheet getSheet() { return sheet; }
    public void setSheet(Sheet sheet) { this.sheet = sheet; }
}

abstract class GeoObject extends DataItem {
    private boolean selected;

    public boolean isSelected() { return selected; }
    public void setSelected(boolean selected) { this.selected = selected; }
    public abstract GeoObject copy();
}

class Circle extends GeoObject {
    private double radius;

    public double getRadius() { return radius; }
    public void setRadius(double radius) { this.radius = radius; }

    @Override
    public Circle copy() {
        Circle c = new Circle();
        c.setId(UUID.randomUUID().toString());
        c.setRadius(radius);
        return c;
    }
}

class Rectangle extends GeoObject {
    private double width;
    private double height;

    public double getWidth() { return width; }
    public void setWidth(double width) { this.width = width; }
    public double getHeight() { return height; }
    public void setHeight(double height) { this.height = height; }

    @Override
    public Rectangle copy() {
        Rectangle r = new Rectangle();
        r.setId(UUID.randomUUID().toString());
        r.setWidth(width);
        r.setHeight(height);
        return r;
    }
}

class Text extends DataItem {
    private String content;

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Text copy() {
        Text t = new Text();
        t.setId(UUID.randomUUID().toString());
        t.setContent(content);
        return t;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:02:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
