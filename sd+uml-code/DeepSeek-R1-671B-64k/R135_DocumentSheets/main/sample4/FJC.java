import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * Represents a document composed of multiple sheets.
 */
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
     * Adds a new sheet to the document if it does not already exist.
     * @param sheet The sheet to add
     * @return true if added successfully, false otherwise
     */
    public boolean addSheet(Sheet sheet) {
        for (Sheet s : sheets) {
            if (s.getId().equals(sheet.getId())) {
                return false;
            }
        }
        sheets.add(sheet);
        sheet.setDocument(this);
        return true;
    }

    /**
     * Removes a sheet from the document if there is more than one sheet.
     * @param sheetId ID of the sheet to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeSheet(String sheetId) {
        if (sheets.size() <= 1) {
            return false;
        }
        Iterator<Sheet> it = sheets.iterator();
        while (it.hasNext()) {
            Sheet sheet = it.next();
            if (sheet.getId().equals(sheetId)) {
                it.remove();
                sheet.setDocument(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Moves a GeoObject from one sheet to another.
     * @param sourceSheetId ID of the source sheet
     * @param targetSheetId ID of the target sheet
     * @param geoObjectId ID of the GeoObject to move
     * @return true if moved successfully, false otherwise
     */
    public boolean moveGeoObject(String sourceSheetId, String targetSheetId, String geoObjectId) {
        Sheet source = findSheetById(sourceSheetId);
        Sheet target = findSheetById(targetSheetId);
        if (source == null || target == null) return false;

        DataItem item = source.findGeoObjectById(geoObjectId);
        if (item == null || !(item instanceof GeoObject)) return false;

        if (!source.removeDataItem(geoObjectId)) return false;
        return target.addDataItem(item);
    }

    /**
     * Copies all text objects from one sheet to another.
     * @param sourceSheetId ID of the source sheet
     * @param targetSheetId ID of the target sheet
     * @return Number of text objects copied
     */
    public int copyTextObjectsBetweenSheets(String sourceSheetId, String targetSheetId) {
        Sheet source = findSheetById(sourceSheetId);
        Sheet target = findSheetById(targetSheetId);
        if (source == null || target == null) return 0;

        List<Text> texts = source.getAllTextItems();
        int count = 0;
        for (Text text : texts) {
            if (target.addDataItem(text)) count++;
        }
        return count;
    }

    /**
     * Lists all GeoObjects across all sheets.
     * @return List of all GeoObjects
     */
    public List<GeoObject> listAllGeoObjects() {
        List<GeoObject> geoObjects = new ArrayList<>();
        for (Sheet sheet : sheets) {
            geoObjects.addAll(sheet.getGeoObjects());
        }
        return geoObjects;
    }

    private Sheet findSheetById(String sheetId) {
        for (Sheet sheet : sheets) {
            if (sheet.getId().equals(sheetId)) {
                return sheet;
            }
        }
        return null;
    }

    protected GeoObject getClipboard() {
        return clipboard;
    }

    protected void setClipboard(GeoObject clipboard) {
        this.clipboard = clipboard;
    }
}

/**
 * Represents a single sheet within a document containing data items.
 */
class Sheet {
    private String id;
    private Document document;
    private List<DataItem> data = new ArrayList<>();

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
     * Adds a data item to the sheet if it does not already exist.
     * @param item Data item to add
     * @return true if added successfully, false otherwise
     */
    public boolean addDataItem(DataItem item) {
        for (DataItem existing : data) {
            if (existing.getId().equals(item.getId())) {
                return false;
            }
        }
        data.add(item);
        return true;
    }

    /**
     * Removes a data item from the sheet by ID.
     * @param dataItemId ID of the data item to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeDataItem(String dataItemId) {
        Iterator<DataItem> it = data.iterator();
        while (it.hasNext()) {
            DataItem item = it.next();
            if (item.getId().equals(dataItemId)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    /**
     * Selects GeoObjects of a specific type.
     * @param geoObjectType Type of GeoObject ("Circle" or "Rectangle")
     * @return List of matching GeoObjects
     */
    public List<GeoObject> selectGeoObjectsByType(String geoObjectType) {
        List<GeoObject> result = new ArrayList<>();
        for (DataItem item : data) {
            if (geoObjectType.equals("Circle") && item instanceof Circle) {
                result.add((GeoObject) item);
            } else if (geoObjectType.equals("Rectangle") && item instanceof Rectangle) {
                result.add((GeoObject) item);
            }
        }
        return result;
    }

    /**
     * Counts the occurrences of each data item type in the sheet.
     * @return Map with counts for "Circle", "Rectangle", and "Text"
     */
    public Map<String, Integer> countDataItemTypes() {
        Map<String, Integer> counts = new HashMap<>();
        counts.put("Circle", 0);
        counts.put("Rectangle", 0);
        counts.put("Text", 0);
        for (DataItem item : data) {
            if (item instanceof Circle) {
                counts.put("Circle", counts.get("Circle") + 1);
            } else if (item instanceof Rectangle) {
                counts.put("Rectangle", counts.get("Rectangle") + 1);
            } else if (item instanceof Text) {
                counts.put("Text", counts.get("Text") + 1);
            }
        }
        return counts;
    }

    /**
     * Pastes a GeoObject from the clipboard into the sheet.
     * @return true if pasted successfully, false otherwise
     */
    public boolean pasteGeoObject() {
        if (document == null || document.getClipboard() == null) return false;
        GeoObject clipboardObj = document.getClipboard();
        return addDataItem(clipboardObj);
    }

    protected List<GeoObject> getGeoObjects() {
        List<GeoObject> geoObjects = new ArrayList<>();
        for (DataItem item : data) {
            if (item instanceof GeoObject) {
                geoObjects.add((GeoObject) item);
            }
        }
        return geoObjects;
    }

    protected List<Text> getAllTextItems() {
        List<Text> texts = new ArrayList<>();
        for (DataItem item : data) {
            if (item instanceof Text) {
                texts.add((Text) item);
            }
        }
        return texts;
    }

    protected DataItem findGeoObjectById(String geoObjectId) {
        for (DataItem item : data) {
            if (item instanceof GeoObject && item.getId().equals(geoObjectId)) {
                return item;
            }
        }
        return null;
    }
}

abstract class DataItem {
    protected String id;

    public String getId() {
        return id;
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
}

class Circle extends GeoObject {
    private double radius;

    public Circle(String id) {
        this.id = id;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}

class Rectangle extends GeoObject {
    private double width;
    private double height;

    public Rectangle(String id) {
        this.id = id;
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
}

class Text extends DataItem {
    private String content;

    public Text(String id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:00:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
