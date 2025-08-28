import java.util.ArrayList;
import java.util.List;

// Data interface to be implemented by GeoObject and Text
interface Data {
}

class Clipboard {
    private static Clipboard instance;
    private GeoObject copiedObject;

    private Clipboard() {
    }

    public static Clipboard getInstance() {
        if (instance == null) {
            instance = new Clipboard();
        }
        return instance;
    }

    public void setCopiedObject(GeoObject object) {
        this.copiedObject = object;
    }

    public GeoObject getCopiedObject() {
        return copiedObject;
    }

    public void clear() {
        copiedObject = null;
    }
}

abstract class GeoObject implements Data {
    private String id;
    private boolean selected;

public GeoObject() {
        this.selected = false;
    }
    public GeoObject(String id) {
        this.id = id;
        this.selected = false;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }
}

class Circle extends GeoObject {
public Circle() {
    }
    public Circle(String id) {
        super(id);
    }
}

class Rectangle extends GeoObject {
public Rectangle() {
    }
    public Rectangle(String id) {
        super(id);
    }
}

class Text implements Data {
    private String content;

public Text() {
    }
    public Text(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}

class Sheet {
    private List<Data> data;
    private GeoObject selectedGeoObject;

    public Sheet() {
        this.data = new ArrayList<>();
        this.selectedGeoObject = null;
    }

    public List<Data> getData() {
        return data;
    }

    /**
     * Adds a new data item to the sheet if it doesn't already exist.
     * @param dataItem The data item to be added.
     * @return True if the item was added successfully, false otherwise.
     */
    public boolean addData(Data dataItem) {
        if (!data.contains(dataItem)) {
            data.add(dataItem);
            return true;
        }
        return false;
    }

    /**
     * Removes a data item from the sheet if it exists.
     * @param dataItem The data item to be removed.
     * @return True if the item was removed successfully, false otherwise.
     */
    public boolean removeData(Data dataItem) {
        return data.remove(dataItem);
    }

    /**
     * Moves a geo object from this sheet to another sheet.
     * @param data The geo object to move.
     * @param targetSheet The target sheet to move to.
     * @return True if the move was successful, false otherwise.
     */
    public boolean moveData(GeoObject data, Sheet targetSheet) {
        if (data == null || targetSheet == null) {
            return false;
        }
        if (this.data.contains(data)) {
            this.removeData(data);
            return targetSheet.addData(data);
        }
        return false;
    }

    /**
     * Selects a geo object in the sheet.
     * @param geoObject The geo object to select.
     * @return True if the selection was successful, false otherwise.
     */
    public boolean selectGeoObject(GeoObject geoObject) {
        if (geoObject != null && this.data.contains(geoObject)) {
            if (this.selectedGeoObject != null) {
                this.selectedGeoObject.setSelected(false);
            }
            this.selectedGeoObject = geoObject;
            geoObject.setSelected(true);
            return true;
        }
        return false;
    }

    /**
     * Copies the selected geo object to the clipboard.
     * @return True if the copy operation succeeded, false otherwise.
     */
    public boolean copyGeoObject() {
        if (this.selectedGeoObject != null) {
            Clipboard.getInstance().setCopiedObject(this.selectedGeoObject);
            return true;
        }
        return false;
    }

    /**
     * Pastes the geo object from the clipboard into this sheet.
     * @return True if the paste operation succeeded, false otherwise.
     */
    public boolean pasteGeoObject() {
        GeoObject copied = Clipboard.getInstance().getCopiedObject();
        if (copied != null) {
            return this.addData(copied);
        }
        return false;
    }
}

class Document {
    private List<Sheet> sheets;

    public Document() {
        this.sheets = new ArrayList<>();
        // Add a default sheet if required
        this.addSheet(new Sheet());
    }

    public List<Sheet> getSheets() {
        return sheets;
    }

    /**
     * Adds a new sheet to the document.
     * @param sheet The sheet to add.
     * @return True if the sheet was added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet != null && !sheets.contains(sheet)) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to remove.
     * @return True if the sheet was removed successfully, false otherwise.
     * @throws IllegalStateException If the document would have no sheets left.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() == 1) {
            throw new IllegalStateException("Cannot remove the last sheet.");
        }
        return sheets.remove(sheet);
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:25:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
