import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document consisting of multiple sheets.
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
            return false; // Cannot remove the last remaining sheet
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
     * @return true if the item is added successfully, false otherwise
     */
    public boolean addData(DataItem data) {
        if (!this.data.contains(data)) {
            return this.data.add(data);
        }
        return false;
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
public abstract class DataItem {
    // Common properties and methods for data items
}

/**
 * Represents an abstract geometric object.
 */
public abstract class GeoObject extends DataItem {
    // Common properties and methods for geometric objects
}

/**
 * Represents a circle geometric object.
 */
 class Circle extends GeoObject {
    // Circle-specific properties and methods
}

/**
 * Represents a rectangle geometric object.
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
2025-06-29 04:16:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R135_DocumentSheets_sample7\src\FJC.java:84: 错误: 类 DataItem 是公共的, 应在名为 DataItem.java 的文件中声明
public abstract class DataItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R135_DocumentSheets_sample7\src\FJC.java:91: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends DataItem {
                ^
2 个错误
=== END COMPILE LOG ===*/
