import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document composed of multiple sheets containing various data elements.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    /**
     * Adds a new sheet to the document.
     * 
     * @param sheet The sheet to be added
     * @return true if the sheet was added successfully, false if the sheet already exists in the document
     */
public Document() {
    }
    public boolean addSheet(Sheet sheet) {
        if (sheets.contains(sheet)) {
            return false;
        }
        sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet from the document.
     * 
     * @param sheet The sheet to be removed
     * @return true if the sheet was removed successfully, false if the sheet is not found or it's the last remaining sheet
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1) {
            return false; // Cannot remove last sheet
        }
        return sheets.remove(sheet);
    }

    /**
     * Adds data (geo object or text) to a specified sheet.
     * 
     * @param sheet The target sheet
     * @param data The data to add
     * @return true if data was added successfully, false if the sheet already contains this data
     */
    public boolean addData(Sheet sheet, Data data) {
        return sheet.addData(data);
    }

    /**
     * Moves a geo object from one sheet to another.
     * 
     * @param data The geo object to move
     * @param fromSheet Source sheet containing the geo object
     * @param toSheet Target sheet to receive the geo object
     * @return true if the move was successful, false if source sheet doesn't contain the object or target sheet already has it
     */
    public boolean move(GeoObject data, Sheet fromSheet, Sheet toSheet) {
        if (!fromSheet.contains(data) || toSheet.contains(data)) {
            return false;
        }
        fromSheet.removeData(data);
        toSheet.addData(data);
        return true;
    }

    /**
     * Copies a selected geo object from a sheet to the clipboard.
     * 
     * @param sheet Sheet containing the geo object
     * @param geo Geo object to copy
     * @return true if copy succeeded (object is selected and exists in sheet), false otherwise
     */
    public boolean copy(Sheet sheet, GeoObject geo) {
        if (sheet.contains(geo) && geo.isSelected()) {
            clipboard = geo.copy(); // Stores deep copy in clipboard
            return true;
        }
        return false;
    }

    /**
     * Pastes the geo object from clipboard to a target sheet.
     * 
     * @param targetSheet Sheet to receive the pasted object
     * @return true if paste succeeded (clipboard not empty), false otherwise
     */
    public boolean paste(Sheet targetSheet) {
        if (clipboard == null) return false;
        GeoObject newCopy = clipboard.copy();
        return targetSheet.addData(newCopy);
    }

    // Getters and setters
    public List<Sheet> getSheets() {
        return sheets;
    }

    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
    }

    public GeoObject getClipboard() {
        return clipboard;
    }

    public void setClipboard(GeoObject clipboard) {
        this.clipboard = clipboard;
    }
}

/**
 * Represents a sheet containing geo objects and text elements.
 */
 class Sheet {
    private List<Data> contents = new ArrayList<>();

    /**
     * Checks if the sheet contains specific data.
     * 
     * @param data Data to check
     * @return true if data exists in sheet, false otherwise
     */
public Sheet() {
    }
    public boolean contains(Data data) {
        return contents.contains(data);
    }

    /**
     * Adds data to the sheet if not already present.
     * 
     * @param data Data to add
     * @return true if added successfully, false if data already exists
     */
    public boolean addData(Data data) {
        if (contents.contains(data)) {
            return false;
        }
        contents.add(data);
        return true;
    }

    /**
     * Removes data from the sheet if exists.
     * 
     * @param data Data to remove
     * @return true if removed successfully, false if data not found
     */
    public boolean removeData(Data data) {
        return contents.remove(data);
    }

    // Getter and setter
    public List<Data> getContents() {
        return contents;
    }

    public void setContents(List<Data> contents) {
        this.contents = contents;
    }
}

/**
 * Abstract base class for all data elements in a sheet.
 */
public abstract class Data {}
public Data() {
}

/**
 * Abstract class for geometric objects with selection capabilities.
 */
public abstract class GeoObject extends Data {
    private boolean selected;

    /**
     * Creates a deep copy of the geo object.
     * 
     * @return Copy of the geo object
     */
    public abstract GeoObject copy();

    // Getters and setters
public GeoObject() {
    }
    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }
}

/**
 * Concrete circle implementation of a geo object.
 */
 class Circle extends GeoObject {
    @Override
public Circle() {
    }
    public Circle copy() {
        Circle copy = new Circle();
        copy.setSelected(this.isSelected());
        return copy;
    }
}

/**
 * Concrete rectangle implementation of a geo object.
 */
 class Rectangle extends GeoObject {
    @Override
public Rectangle() {
    }
    public Rectangle copy() {
        Rectangle copy = new Rectangle();
        copy.setSelected(this.isSelected());
        return copy;
    }
}

/**
 * Text data element for sheets.
 */
 class Text extends Data {}
public Text() {
 }
/*=== COMPILE LOG ===
2025-07-01 16:40:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R135_DocumentSheets_sample5\src\FJC.java:164: 错误: 类 Data 是公共的, 应在名为 Data.java 的文件中声明
public abstract class Data {}
public Data() {
}
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R135_DocumentSheets_sample5\src\FJC.java:169: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends Data {
                ^
2 个错误
=== END COMPILE LOG ===*/
public GeoObject() {
}
