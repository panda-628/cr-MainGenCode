import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document containing multiple sheets.
 */
 class Document {
    private List<Sheet> sheets;

    /**
     * Add a sheet to the document.
     * @param sheet The sheet to be added
     * @return true if the sheet is added successfully, false otherwise
     */
    public boolean addSheet(Sheet sheet) {
        if (sheets == null) {
            sheets = new ArrayList<>();
        }
        return sheets.add(sheet);
    }

    /**
     * Remove a sheet from the document.
     * @param sheet The sheet to be removed
     * @return true if the sheet is removed successfully, false otherwise
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() > 1) {
            return sheets.remove(sheet);
        } else {
            return false;
        }
    }

    /**
     * Get all the sheets in the document.
     * @return List of sheets in the document
     */
    public List<Sheet> getSheets() {
        return sheets;
    }

    /**
     * Set the clipboard with the specified geo object.
     * @param geoObject The geo object to be set in the clipboard
     */
    public void setClipboard(GeoObject geoObject) {
        // Implementation
    }
}

/**
 * Represents a sheet in the document.
 */
class Sheet {
    private List<DataItem> data;
    private List<DataItem> selected;
    private List<DataItem> copied;

    /**
     * Add a data item to the sheet.
     * @param data The data item to be added
     */
    public void addData(DataItem data) {
        // Implementation
    }

    /**
     * Remove a data item from the sheet.
     * @param data The data item to be removed
     */
    public void removeData(DataItem data) {
        // Implementation
    }

    /**
     * Get all the data items in the sheet.
     * @return List of all data items in the sheet
     */
    public List<DataItem> getAllData() {
        // Implementation
        return data;
    }
}

/**
 * Represents a generic data item.
 */
abstract class DataItem {
    // Implementation
}

/**
 * Represents a geometric object.
 */
abstract class GeoObject extends DataItem {
    // Implementation
}

/**
 * Represents a circle object.
 */
class Circle extends GeoObject {
    // Implementation
}

/**
 * Represents a rectangle object.
 */
class Rectangle extends GeoObject {
    // Implementation
}

/**
 * Represents a text data item.
 */
class Text extends DataItem {
    // Implementation
}
/*=== COMPILE LOG ===
2025-06-29 04:40:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
