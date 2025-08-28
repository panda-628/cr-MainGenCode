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
        // Add sheet logic
        return false;
    }

    /**
     * Remove a sheet from the document.
     * @param sheet The sheet to be removed
     * @return true if the sheet is removed successfully, false otherwise
     */
    public boolean removeSheet(Sheet sheet) {
        // Remove sheet logic
        return false;
    }

    /**
     * Get all the sheets in the document.
     * @return A list of all the sheets in the document
     */
    public List<Sheet> getSheets() {
        // Get sheets logic
        return new ArrayList<>();
    }

    /**
     * Set the geo object in the clipboard for copy operation.
     * @param geoObject The geo object to be set in the clipboard
     */
    public void setClipboard(GeoObject geoObject) {
        // Set clipboard logic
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
     * Add data to the sheet.
     * @param data The data to be added
     */
    public void addData(DataItem data) {
        // Add data logic
    }

    /**
     * Remove data from the sheet.
     * @param data The data to be removed
     */
    public void removeData(DataItem data) {
        // Remove data logic
    }

    /**
     * Get all the data items in the sheet.
     * @return A list of all the data items in the sheet
     */
    public List<DataItem> getAllData() {
        // Get all data logic
        return new ArrayList<>();
    }
}

/**
 * Represents a generic data item.
 */
abstract class DataItem {
    // Common properties and methods for data items
}

/**
 * Represents a geometric object.
 */
abstract class GeoObject extends DataItem {
    // Common properties and methods for geo objects
}

/**
 * Represents a circle geo object.
 */
class Circle extends GeoObject {
    // Circle-specific properties and methods
}

/**
 * Represents a rectangle geo object.
 */
class Rectangle extends GeoObject {
    // Rectangle-specific properties and methods
}

/**
 * Represents a text data item.
 */
class Text extends DataItem {
    // Text-specific properties and methods
}
/*=== COMPILE LOG ===
2025-06-29 04:41:09
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
