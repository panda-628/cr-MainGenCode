import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document containing multiple sheets.
 */
 class Document {
    private List<Sheet> sheets;

    /**
     * Add a new sheet to the document.
     * @param sheet The sheet to be added.
     * @return true if the sheet is added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        // Add sheet logic
    }

    /**
     * Remove a sheet from the document.
     * @param sheet The sheet to be removed.
     * @return true if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        // Remove sheet logic
    }

    /**
     * Get all the sheets in the document.
     * @return A list of all sheets in the document.
     */
    public List<Sheet> getSheets() {
        // Get sheets logic
    }

    // Other methods for selecting, moving, copying, pasting geo objects
}

/**
 * Represents a single sheet in the document.
 */
 class Sheet {
    private List<DataItem> data;
    private List<DataItem> selected;
    private List<DataItem> copied;

    /**
     * Add a new data item to the sheet.
     * @param data The data item to be added.
     * @return true if the item is added successfully, false otherwise.
     */
    public void addData(DataItem data) {
        // Add data logic
    }

    /**
     * Remove a data item from the sheet.
     * @param data The data item to be removed.
     */
    public void removeData(DataItem data) {
        // Remove data logic
    }

    /**
     * Get all the data items in the sheet.
     * @return A list of all data items in the sheet.
     */
    public List<DataItem> getAllData() {
        // Get all data logic
    }

    // Other methods for selecting, copying, pasting data items
}

/**
 * Represents a generic data item.
 */
public abstract class DataItem {
    // Common properties and methods for all data items
}

/**
 * Represents a geometric object.
 */
public abstract class GeoObject extends DataItem {
    // Common properties and methods for all geometric objects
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
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R135_DocumentSheets_sample4\src\FJC.java:78: 错误: 类 DataItem 是公共的, 应在名为 DataItem.java 的文件中声明
public abstract class DataItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R135_DocumentSheets_sample4\src\FJC.java:85: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends DataItem {
                ^
2 个错误
=== END COMPILE LOG ===*/
