import java.util.ArrayList;
import java.util.List;

/**
 * Represents the document which contains multiple sheets.
 */
 class Document {
    private List<Sheet> sheets;

    public Document() {
        this.sheets = new ArrayList<>();
    }

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
     * @return true if the sheet is added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet == null) {
            return false;
        }
        return sheets.add(sheet);
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to remove.
     * @return true if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheet == null || sheets.size() == 1) {
            return false;
        }
        return sheets.remove(sheet);
    }

    /**
     * Adds data to a sheet.
     * @param sheet The sheet to add data to.
     * @param data The data to add.
     * @return true if the data is added successfully, false otherwise.
     */
    public boolean addData(Sheet sheet, Data data) {
        if (sheet == null || data == null) {
            return false;
        }
        return sheet.addData(data);
    }

    /**
     * Moves data from one sheet to another.
     * @param fromSheet The sheet to move data from.
     * @param toSheet The sheet to move data to.
     * @param data The data to move.
     * @return true if the data is moved successfully, false otherwise.
     */
    public boolean moveData(Sheet fromSheet, Sheet toSheet, Data data) {
        if (fromSheet == null || toSheet == null || data == null) {
            return false;
        }
        if (!fromSheet.removeData(data)) {
            return false;
        }
        return toSheet.addData(data);
    }

    /**
     * Selects and copies a geo object.
     * @param geoObject The geo object to copy.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean selectAndCopy(GeoObject geoObject) {
        if (geoObject == null) {
            return false;
        }
        geoObject.select();
        return Clipboard.getInstance().copy(geoObject);
    }

    /**
     * Pastes a geo object into a sheet.
     * @param geoObject The geo object to paste.
     * @param sheet The sheet to paste into.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean paste(GeoObject geoObject, Sheet sheet) {
        if (geoObject == null || sheet == null) {
            return false;
        }
        if (!Clipboard.getInstance().hasData()) {
            return false;
        }
        geoObject = Clipboard.getInstance().paste();
        return sheet.addData(geoObject);
    }

    // Getters and setters
    public List<Sheet> getSheets() {
        return sheets;
    }

    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
    }
}

/**
 * Represents a sheet which contains data (geo objects and text).
 */
 class Sheet {
    private List<Data> data;
    private Clipboard clipboard;

    public Sheet() {
        this.data = new ArrayList<>();
        this.clipboard = Clipboard.getInstance();
    }

    /**
     * Adds data to the sheet.
     * @param data The data to add.
     * @return true if the data is added successfully, false otherwise.
     */
    public boolean addData(Data data) {
        if (data == null) {
            return false;
        }
        return data instanceof GeoObject && data.isAdded() ? false : data.addData(data);
    }

    /**
     * Removes data from the sheet.
     * @param data The data to remove.
     * @return true if the data is removed successfully, false otherwise.
     */
    public boolean removeData(Data data) {
        if (data == null) {
            return false;
        }
        return data instanceof GeoObject && data.isAdded() ? data.removeData(data) : false;
    }

    /**
     * Moves data to another sheet.
     * @param data The data to move.
     * @param toSheet The sheet to move to.
     * @return true if the data is moved successfully, false otherwise.
     */
    public boolean moveData(Data data, Sheet toSheet) {
        if (data == null || toSheet == null) {
            return false;
        }
        if (!removeData(data)) {
            return false;
        }
        return toSheet.addData(data);
    }

    // Getters and setters
    public List<Data> getData() {
        return data;
    }

    public void setData(List<Data> data) {
        this.data = data;
    }

    public Clipboard getClipboard() {
        return clipboard;
    }

    public void setClipboard(Clipboard clipboard) {
        this.clipboard = clipboard;
    }
}

/**
 * Represents a data item which can be either text or a geo object.
 */
public abstract class Data {
    private boolean added;

    public Data() {
        this.added = false;
    }

    /**
     * Adds data.
     * @param data The data to add.
     * @return true if the data is added successfully, false otherwise.
     */
    public boolean addData(Data data) {
        if (data == null) {
            return false;
        }
        added = true;
        return true;
    }

    /**
     * Removes data.
     * @param data The data to remove.
     * @return true if the data is removed successfully, false otherwise.
     */
    public boolean removeData(Data data) {
        if (data == null) {
            return false;
        }
        added = false;
        return true;
    }

    /**
     * Checks if the data is added.
     * @return true if the data is added, false otherwise.
     */
    public boolean isAdded() {
        return added;
    }

    // Getters and setters
    public void setAdded(boolean added) {
        this.added = added;
    }
}

/**
 * Represents a geo object which can be a circle or rectangle.
 */
public abstract class GeoObject extends Data {
    private boolean selected;

    public GeoObject() {
        this.selected = false;
    }

    /**
     * Selects the geo object.
     */
    public void select() {
        selected = true;
    }

    /**
     * Copies the selected geo object.
     * @return The copied geo object.
     */
    public abstract GeoObject copy();

    /**
     * Cuts the selected geo object.
     * @return The cut geo object.
     */
    public abstract GeoObject cut();

    /**
     * Pastes the copied geo object.
     * @return The pasted geo object.
     */
    public abstract GeoObject paste();

    /**
     * Moves the geo object.
     * @param x The new x-coordinate.
     * @param y The new y-coordinate.
     */
    public abstract void move(int x, int y);

    // Getters and setters
    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }
}

/**
 * Represents a circle.
 */
 class Circle extends GeoObject {
    // Circle specific properties and methods
    @Override
public Circle() {
    }
    public GeoObject copy() {
        // Implement copy logic
        return null;
    }

    @Override
    public GeoObject cut() {
        // Implement cut logic
        return null;
    }

    @Override
    public GeoObject paste() {
        // Implement paste logic
        return null;
    }

    @Override
    public void move(int x, int y) {
        // Implement move logic
    }
}

/**
 * Represents a rectangle.
 */
 class Rectangle extends GeoObject {
    // Rectangle specific properties and methods
    @Override
public Rectangle() {
    }
    public GeoObject copy() {
        // Implement copy logic
        return null;
    }

    @Override
    public GeoObject cut() {
        // Implement cut logic
        return null;
    }

    @Override
    public GeoObject paste() {
        // Implement paste logic
        return null;
    }

    @Override
    public void move(int x, int y) {
        // Implement move logic
    }
}

/**
 * Represents the clipboard which stores the selected geo object for copy and paste operations.
 */
 class Clipboard {
    private static Clipboard instance;
    private GeoObject data;

    private Clipboard() {}

    public static Clipboard getInstance() {
        if (instance == null) {
            instance = new Clipboard();
        }
        return instance;
    }

    /**
     * Copies the selected geo object.
     * @param geoObject The geo object to copy.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean copy(GeoObject geoObject) {
        if (geoObject == null) {
            return false;
        }
        data = geoObject.copy();
        return true;
    }

    /**
     * Checks if the clipboard has data.
     * @return true if the clipboard has data, false otherwise.
     */
    public boolean hasData() {
        return data != null;
    }

    /**
     * Pastes the copied geo object.
     * @return The pasted geo object.
     */
    public GeoObject paste() {
        if (data == null) {
            return null;
        }
        GeoObject pasted = data.copy();
        return pasted;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:41:29
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample8\src\FJC.java:181: 错误: 类 Data 是公共的, 应在名为 Data.java 的文件中声明
public abstract class Data {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample8\src\FJC.java:231: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends Data {
                ^
2 个错误
=== END COMPILE LOG ===*/
public Data() {
}
public GeoObject() {
}
