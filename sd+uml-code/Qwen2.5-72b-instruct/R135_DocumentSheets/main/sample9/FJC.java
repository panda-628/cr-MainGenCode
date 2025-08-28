import java.util.*;

/**
 * Represents a document containing multiple sheets.
 */
class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard; // Temporary storage for copied geo objects

    /**
     * Get all sheets in the document.
     * 
     * @return A list of sheets.
     */
    public List<Sheet> getSheets() {
        return sheets;
    }

    public GeoObject getClipboard() {
        return clipboard;
    }

    /**
     * Set the list of sheets in the document.
     * 
     * @param sheets The list of sheets to set.
     */
    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
    }

    /**
     * Add a sheet to the document.
     * 
     * @param sheet The sheet to add.
     * @return True if the sheet is added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (!sheets.contains(sheet)) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    /**
     * Remove a sheet from the document. The document must contain at least one
     * sheet.
     * 
     * @param sheet The sheet to remove.
     * @return True if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() > 1 && sheets.contains(sheet)) {
            sheets.remove(sheet);
            return true;
        }
        return false;
    }

    /**
     * Move a geo object from one sheet to another.
     * 
     * @param sourceSheetId The ID of the source sheet.
     * @param targetSheetId The ID of the target sheet.
     * @param geoObjectId   The ID of the geo object to move.
     * @return True if the geo object is moved successfully, false otherwise.
     */
    public boolean moveGeoObject(String sourceSheetId, String targetSheetId, String geoObjectId) {
        Sheet sourceSheet = findSheetById(sourceSheetId);
        Sheet targetSheet = findSheetById(targetSheetId);

        if (sourceSheet != null && targetSheet != null) {
            GeoObject geoObject = sourceSheet.findGeoObjectById(geoObjectId);
            if (geoObject != null) {
                sourceSheet.removeDataItem(geoObjectId);
                geoObject.setParentSheet(targetSheet); // Update parent reference
                targetSheet.addDataItem(geoObject);
                return true;
            }
        }
        return false;
    }

    /**
     * Copy a geo object from a sheet to the clipboard.
     * 
     * @param sheetId     The ID of the sheet containing the geo object.
     * @param geoObjectId The ID of the geo object to copy.
     * @return True if the copy operation succeeds, false otherwise.
     */
    public boolean copyGeoObject(String sheetId, String geoObjectId) {
        Sheet sheet = findSheetById(sheetId);
        if (sheet != null) {
            GeoObject geoObject = sheet.findGeoObjectById(geoObjectId);
            if (geoObject != null && geoObject.isSelected()) {
                clipboard = geoObject; // Store in clipboard
                return true;
            }
        }
        return false;
    }

    /**
     * Paste a geo object from the clipboard into a target sheet.
     * 
     * @param targetSheetId The ID of the target sheet.
     * @return True if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(String targetSheetId) {
        Sheet targetSheet = findSheetById(targetSheetId);
        if (clipboard != null && targetSheet != null) {
            GeoObject copiedObject = clipboard.clone(); // Clone the object
            copiedObject.setParentSheet(targetSheet); // Update parent reference
            targetSheet.addDataItem(copiedObject);
            return true;
        }
        return false;
    }

    /**
     * Find a sheet by its ID.
     * 
     * @param sheetId The ID of the sheet to find.
     * @return The sheet if found, null otherwise.
     */
    private Sheet findSheetById(String sheetId) {
        for (Sheet sheet : sheets) {
            if (sheet.getId().equals(sheetId)) {
                return sheet;
            }
        }
        return null;
    }
}

/**
 * Represents a sheet containing data items.
 */
class Sheet {
    private String id;
    private List<DataItem> data = new ArrayList<>();

    public Sheet(String id) {
        this.id = id;
    }

    /**
     * Get the ID of the sheet.
     * 
     * @return The ID of the sheet.
     */
    public String getId() {
        return id;
    }

    /**
     * Get all data items in the sheet.
     * 
     * @return A list of data items.
     */
    public List<DataItem> getData() {
        return data;
    }

    /**
     * Set the list of data items in the sheet.
     * 
     * @param data The list of data items to set.
     */
    public void setData(List<DataItem> data) {
        this.data = data;
    }

    /**
     * Add a data item to the sheet.
     * 
     * @param dataItem The data item to add.
     * @return True if the item is added successfully, false otherwise.
     */
    public boolean addDataItem(DataItem dataItem) {
        if (!data.contains(dataItem)) {
            data.add(dataItem);
            dataItem.setParentSheet(this); // Update parent reference
            return true;
        }
        return false;
    }

    /**
     * Remove a data item from the sheet.
     * 
     * @param dataItemId The ID of the data item to remove.
     * @return True if the item is removed successfully, false otherwise.
     */
    public boolean removeDataItem(String dataItemId) {
        DataItem dataItem = findDataItemById(dataItemId);
        if (dataItem != null) {
            data.remove(dataItem);
            dataItem.setParentSheet(null); // Clear parent reference
            return true;
        }
        return false;
    }

    /**
     * Find a geo object by its ID.
     * 
     * @param geoObjectId The ID of the geo object to find.
     * @return The geo object if found, null otherwise.
     */
    public GeoObject findGeoObjectById(String geoObjectId) {
        for (DataItem item : data) {
            if (item instanceof GeoObject && item.getId().equals(geoObjectId)) {
                return (GeoObject) item;
            }
        }
        return null;
    }

    /**
     * Find a data item by its ID.
     * 
     * @param dataItemId The ID of the data item to find.
     * @return The data item if found, null otherwise.
     */
    private DataItem findDataItemById(String dataItemId) {
        for (DataItem item : data) {
            if (item.getId().equals(dataItemId)) {
                return item;
            }
        }
        return null;
    }

    /**
     * Paste a geo object into the sheet.
     * 
     * @param geoObjectId The ID of the geo object to paste.
     * @return True if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(String geoObjectId) {
        GeoObject geoObject = findGeoObjectById(geoObjectId);
        if (geoObject != null) {
            GeoObject clonedObject = geoObject.clone();
            clonedObject.setParentSheet(this); // Update parent reference
            data.add(clonedObject);
            return true;
        }
        return false;
    }
}

/**
 * Abstract base class for all data items.
 */
abstract class DataItem {
    private String id;
    private Sheet parentSheet;

    public DataItem(String id) {
        this.id = id;
    }

    /**
     * Get the ID of the data item.
     * 
     * @return The ID of the data item.
     */
    public String getId() {
        return id;
    }

    /**
     * Get the parent sheet of the data item.
     * 
     * @return The parent sheet.
     */
    public Sheet getParentSheet() {
        return parentSheet;
    }

    /**
     * Set the parent sheet of the data item.
     * 
     * @param parentSheet The parent sheet to set.
     */
    public void setParentSheet(Sheet parentSheet) {
        this.parentSheet = parentSheet;
    }

    /**
     * Clone the data item.
     * 
     * @return A cloned instance of the data item.
     */
    public abstract DataItem clone();
}

/**
 * Abstract base class for geo objects.
 */
abstract class GeoObject extends DataItem {
    private boolean isSelected;

    public GeoObject(String id) {
        super(id);
    }

    /**
     * Check if the geo object is selected.
     * 
     * @return True if selected, false otherwise.
     */
    public boolean isSelected() {
        return isSelected;
    }

    /**
     * Select the geo object.
     */
    public void select() {
        isSelected = true;
    }

    /**
     * Deselect the geo object.
     */
    public void deselect() {
        isSelected = false;
    }

    @Override
    public abstract GeoObject clone();
}

/**
 * Represents a circle geo object.
 */
class Circle extends GeoObject {
    public Circle(String id) {
        super(id);
    }

    @Override
    public Circle clone() {
        return new Circle(getId());
    }
}

/**
 * Represents a rectangle geo object.
 */
class Rectangle extends GeoObject {
    public Rectangle(String id) {
        super(id);
    }

    @Override
    public Rectangle clone() {
        return new Rectangle(getId());
    }
}

/**
 * Represents a text data item.
 */
class Text extends DataItem {
    private String content;

    public Text(String id, String content) {
        super(id);
        this.content = content;
    }

    /**
     * Get the content of the text.
     * 
     * @return The content of the text.
     */
    public String getContent() {
        return content;
    }

    /**
     * Set the content of the text.
     * 
     * @param content The content to set.
     */
    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public Text clone() {
        return new Text(getId(), content);
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 02:33:04
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
/*=== COMPILE LOG ===
2025-07-02 15:34:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
