import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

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
     * @return true if the sheet was added successfully, false if it already exists.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheets.contains(sheet)) {
            return false;
        }
        sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet from the document. The document must have at least one sheet.
     * @param sheet The sheet to remove.
     * @return true if the sheet was removed, false if it's the last sheet or not found.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1 || !sheets.contains(sheet)) {
            return false;
        }
        return sheets.remove(sheet);
    }

    /**
     * Moves a geo object from one sheet to another.
     * @param sourceSheetId The ID of the source sheet.
     * @param targetSheetId The ID of the target sheet.
     * @param geoObjectId The ID of the geo object to move.
     * @return true if the move was successful, false otherwise.
     */
    public boolean moveGeoObject(String sourceSheetId, String targetSheetId, String geoObjectId) {
        Sheet sourceSheet = findSheetById(sourceSheetId);
        Sheet targetSheet = findSheetById(targetSheetId);
        if (sourceSheet == null || targetSheet == null) {
            return false;
        }

        DataItem item = sourceSheet.getData().stream()
                .filter(d -> d.getId().equals(geoObjectId))
                .findFirst()
                .orElse(null);

        if (!(item instanceof GeoObject)) {
            return false;
        }

        boolean removed = sourceSheet.removeDataItem(geoObjectId);
        if (!removed) {
            return false;
        }

        boolean added = targetSheet.addDataItem(item);
        return added;
    }

    /**
     * Copies text objects from one sheet to another.
     * @param sourceSheetId The ID of the source sheet.
     * @param targetSheetId The ID of the target sheet.
     * @return The number of text objects successfully copied.
     */
    public int copyTextObjectsBetweenSheets(String sourceSheetId, String targetSheetId) {
        Sheet sourceSheet = findSheetById(sourceSheetId);
        Sheet targetSheet = findSheetById(targetSheetId);
        if (sourceSheet == null || targetSheet == null) {
            return 0;
        }

        List<DataItem> texts = sourceSheet.getData().stream()
                .filter(d -> d instanceof Text)
                .collect(Collectors.toList());

        int count = 0;
        for (DataItem text : texts) {
            Text textCopy = new Text(UUID.randomUUID().toString(), ((Text) text).getContent());
            boolean added = targetSheet.addDataItem(textCopy);
            if (added) {
                count++;
            }
        }
        return count;
    }

    /**
     * Lists all geo objects across all sheets in the document.
     * @return A list of all geo objects.
     */
    public List<GeoObject> listAllGeoObjects() {
        return sheets.stream()
                .flatMap(sheet -> sheet.getData().stream())
                .filter(item -> item instanceof GeoObject)
                .map(item -> (GeoObject) item)
                .collect(Collectors.toList());
    }

    /**
     * Copies a selected geo object to the clipboard.
     * @param sheetId The ID of the sheet containing the geo object.
     * @param geoObjectId The ID of the geo object to copy.
     * @return true if the copy was successful, false otherwise.
     */
    public boolean copyGeoObjectToClipboard(String sheetId, String geoObjectId) {
        Sheet sheet = findSheetById(sheetId);
        if (sheet == null) {
            return false;
        }

        DataItem item = sheet.getData().stream()
                .filter(d -> d.getId().equals(geoObjectId) && d instanceof GeoObject)
                .findFirst()
                .orElse(null);

        if (item == null) {
            return false;
        }

        GeoObject geo = (GeoObject) item;
        if (!geo.isSelected()) {
            return false;
        }

        GeoObject copy = geo.copy();
        clipboard = copy;
        return true;
    }

    /**
     * Pastes the geo object from the clipboard into the target sheet.
     * @param targetSheetId The ID of the target sheet.
     * @return true if the paste was successful, false otherwise.
     */
    public boolean pasteGeoObjectFromClipboard(String targetSheetId) {
        if (clipboard == null) {
            return false;
        }

        Sheet targetSheet = findSheetById(targetSheetId);
        if (targetSheet == null) {
            return false;
        }

        GeoObject copy = clipboard.copy();
        return targetSheet.addDataItem(copy);
    }

    private Sheet findSheetById(String sheetId) {
        return sheets.stream()
                .filter(s -> s.getId().equals(sheetId))
                .findFirst()
                .orElse(null);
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

    public List<DataItem> getData() {
        return data;
    }

    public void setData(List<DataItem> data) {
        this.data = new ArrayList<>(data);
        for (DataItem item : this.data) {
            item.setSheet(this);
        }
    }

    /**
     * Adds a data item (geo object or text) to the sheet if it does not already exist.
     * @param item The data item to add.
     * @return true if the item was added successfully, false otherwise.
     */
    public boolean addDataItem(DataItem item) {
        if (item == null || data.stream().anyMatch(d -> d.getId().equals(item.getId()))) {
            return false;
        }
        data.add(item);
        item.setSheet(this);
        return true;
    }

    /**
     * Removes a data item from the sheet.
     * @param dataItemId The ID of the data item to remove.
     * @return true if the item was removed, false otherwise.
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
     * Selects geo objects of a specific type from the sheet.
     * @param geoObjectType The type of geo object to select (e.g., "Circle" or "Rectangle").
     * @return A list of geo objects of the specified type.
     */
    public List<GeoObject> selectGeoObjectsByType(String geoObjectType) {
        return data.stream()
                .filter(item -> item instanceof GeoObject)
                .map(item -> (GeoObject) item)
                .filter(geo -> geo.getType().equals(geoObjectType))
                .collect(Collectors.toList());
    }

    /**
     * Counts the number of data items by type (GeoObject or Text).
     * @return A map with keys "GeoObject" and "Text" and their respective counts.
     */
    public Map<String, Integer> countDataItemTypes() {
        int geoCount = 0;
        int textCount = 0;
        for (DataItem item : data) {
            if (item instanceof GeoObject) {
                geoCount++;
            } else if (item instanceof Text) {
                textCount++;
            }
        }
        Map<String, Integer> counts = new HashMap<>();
        counts.put("GeoObject", geoCount);
        counts.put("Text", textCount);
        return counts;
    }

    /**
     * Pastes a geo object into the sheet. This method is intended to be called after verifying the clipboard.
     * @param geoObjectId The ID of the geo object to paste.
     * @return true if the paste operation succeeded, false otherwise.
     */
    public boolean pasteGeoObject(String geoObjectId) {
        return false;
    }
}

abstract class DataItem {
    private String id;
    private Sheet sheet;

    public DataItem(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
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

    public abstract String getType();
}

class Circle extends GeoObject {
    private double radius;

    public Circle(String id, double radius) {
        super(id);
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public GeoObject copy() {
        return new Circle(UUID.randomUUID().toString(), radius);
    }

    @Override
    public String getType() {
        return "Circle";
    }
}

class Rectangle extends GeoObject {
    private double width;
    private double height;

    public Rectangle(String id, double width, double height) {
        super(id);
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public GeoObject copy() {
        return new Rectangle(UUID.randomUUID().toString(), width, height);
    }

    @Override
    public String getType() {
        return "Rectangle";
    }
}

class Text extends DataItem {
    private String content;

    public Text(String id, String content) {
        super(id);
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:03:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
