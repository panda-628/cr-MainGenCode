import java.util.ArrayList;
import java.util.List;

/**
 * Represents the document which contains one or more sheets.
 */
 class Document {
    private List<Sheet> sheets;
    private Clipboard clipboard;

    public Document() {
        this.sheets = new ArrayList<>();
        this.clipboard = new Clipboard();
    }

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
     * @return true if the sheet is added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet == null || sheets.contains(sheet)) {
            return false;
        }
        sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to remove.
     * @return true if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheet == null || sheets.size() <= 1 || !sheets.remove(sheet)) {
            return false;
        }
        return true;
    }

    /**
     * Adds a geo object to the sheet.
     * @param sheet The sheet to add the data to.
     * @param data The geo object to add.
     * @return true if the item is added successfully, false otherwise.
     */
    public boolean addData(Sheet sheet, GeoObject data) {
        if (sheet == null || data == null || sheet.containsData(data)) {
            return false;
        }
        sheet.addData(data);
        return true;
    }

    /**
     * Moves a specific geo object from one sheet to another sheet.
     * @param fromSheet The sheet to move the data from.
     * @param toSheet The sheet to move the data to.
     * @param data The geo object to move.
     * @return true if the item is moved successfully, false otherwise.
     */
    public boolean moveData(Sheet fromSheet, Sheet toSheet, GeoObject data) {
        if (fromSheet == null || toSheet == null || data == null || !fromSheet.containsData(data) || fromSheet == toSheet) {
            return false;
        }
        fromSheet.removeData(data);
        toSheet.addData(data);
        return true;
    }

    /**
     * Selects and copies a geo object from a sheet.
     * @param geoObject The geo object to copy.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean selectCopyGeoObject(GeoObject geoObject) {
        if (geoObject == null || !geoObject.isSelected()) {
            return false;
        }
        clipboard.copy(geoObject);
        return true;
    }

    /**
     * Pastes a geo object into an existing target sheet.
     * @param sheet The sheet to paste the data into.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet sheet) {
        if (sheet == null || clipboard.isEmpty()) {
            return false;
        }
        sheet.addData(clipboard.paste());
        return true;
    }
}

/**
 * Represents a sheet in the document which contains geo objects and text.
 */
 class Sheet {
    private List<GeoObject> data;
    private GeoObject selectedGeoObject;

    public Sheet() {
        this.data = new ArrayList<>();
    }

    /**
     * Adds a geo object to the sheet.
     * @param data The geo object to add.
     */
    public void addData(GeoObject data) {
        this.data.add(data);
    }

    /**
     * Removes a geo object from the sheet.
     * @param data The geo object to remove.
     */
    public void removeData(GeoObject data) {
        this.data.remove(data);
        if (selectedGeoObject == data) {
            selectedGeoObject = null;
        }
    }

    /**
     * Moves a geo object from one sheet to another sheet.
     * @param data The geo object to move.
     * @param toSheet The sheet to move the data to.
     */
    public void moveDataToAnotherSheet(GeoObject data, Sheet toSheet) {
        if (toSheet == null || data == null || !this.data.contains(data) || this == toSheet) {
            return;
        }
        this.data.remove(data);
        toSheet.addData(data);
    }

    /**
     * Selects and copies a geo object from the sheet.
     * @param geoObject The geo object to copy.
     */
    public void selectCopyGeoObject(GeoObject geoObject) {
        if (geoObject == null || !this.data.contains(geoObject)) {
            return;
        }
        selectedGeoObject = geoObject;
        selectedGeoObject.select();
    }

    /**
     * Pastes a geo object into the sheet.
     * @return The pasted geo object.
     */
    public GeoObject pasteGeoObject() {
        if (selectedGeoObject == null) {
            return null;
        }
        GeoObject pastedObject = selectedGeoObject.copy();
        this.data.add(pastedObject);
        return pastedObject;
    }

    /**
     * Checks if the sheet contains the specified geo object.
     * @param data The geo object to check.
     * @return true if the sheet contains the data, false otherwise.
     */
    public boolean containsData(GeoObject data) {
        return data != null && data.equals(selectedGeoObject);
    }
}

/**
 * Represents a generic geo object with basic operations.
 */
public abstract class GeoObject {
    private boolean selected;

    /**
     * Selects the geo object.
     */
public GeoObject() {
    }
    public void select() {
        this.selected = true;
    }

    /**
     * Copies the geo object.
     * @return The copied geo object.
     */
    public abstract GeoObject copy();

    /**
     * Cuts the geo object.
     */
    public abstract void cut();

    /**
     * Pastes the geo object.
     */
    public abstract void paste();

    /**
     * Checks if the geo object is selected.
     * @return true if the geo object is selected, false otherwise.
     */
    public boolean isSelected() {
        return selected;
    }
}

/**
 * Represents a circle geo object.
 */
 class Circle extends GeoObject {
    @Override
public Circle() {
    }
    public GeoObject copy() {
        return new Circle();
    }

    @Override
    public void cut() {
        // Implementation for cut
    }

    @Override
    public void paste() {
        // Implementation for paste
    }
}

/**
 * Represents a rectangle geo object.
 */
 class Rectangle extends GeoObject {
    @Override
public Rectangle() {
    }
    public GeoObject copy() {
        return new Rectangle();
    }

    @Override
    public void cut() {
        // Implementation for cut
    }

    @Override
    public void paste() {
        // Implementation for paste
    }
}

/**
 * Represents a clipboard for holding copied geo objects.
 */
 class Clipboard {
    private GeoObject data;

    /**
     * Copies the specified geo object to the clipboard.
     * @param geoObject The geo object to copy.
     */
public Clipboard() {
    }
    public void copy(GeoObject geoObject) {
        if (geoObject != null) {
            this.data = geoObject.copy();
        }
    }

    /**
     * Pastes the geo object from the clipboard.
     * @return The pasted geo object.
     */
    public GeoObject paste() {
        if (data == null) {
            return null;
        }
        GeoObject pastedObject = data.copy();
        data = null;
        return pastedObject;
    }

    /**
     * Checks if the clipboard is empty.
     * @return true if the clipboard is empty, false otherwise.
     */
    public boolean isEmpty() {
        return data == null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:41:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample7\src\FJC.java:179: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject {
                ^
1 个错误
=== END COMPILE LOG ===*/
public GeoObject() {
}
