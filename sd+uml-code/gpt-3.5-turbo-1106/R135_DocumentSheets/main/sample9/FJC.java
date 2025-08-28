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
}

/**
 * Represents a sheet in the document containing data items.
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
        if (this.data == null) {
            this.data = new ArrayList<>();
        }
        this.data.add(data);
    }

    /**
     * Remove a data item from the sheet.
     * @param data The data item to be removed
     */
    public void removeData(DataItem data) {
        this.data.remove(data);
    }

    /**
     * Get all the data items in the sheet.
     * @return List of data items in the sheet
     */
    public List<DataItem> getAllData() {
        return data;
    }
}

/**
 * Represents an abstract data item.
 */
abstract class DataItem {
}

/**
 * Represents a geometric object.
 */
abstract class GeoObject extends DataItem {
}

/**
 * Represents a circle as a geometric object.
 */
class Circle extends GeoObject {
}

/**
 * Represents a rectangle as a geometric object.
 */
class Rectangle extends GeoObject {
}

/**
 * Represents a text as a data item.
 */
class Text extends DataItem {
}
/*=== COMPILE LOG ===
2025-06-29 04:34:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
