import java.util.ArrayList;
import java.util.List;

// GeoObject interface
interface GeoObject {
    void select();
    void copy();
    void cut();
    void paste();
    void move(double x, double y);
}

// Circle class implementing GeoObject
class Circle implements GeoObject {
    private double radius;

public Circle() {
    }
    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void select() {
        // Implementation for selecting a circle
    }

    @Override
    public void copy() {
        // Implementation for copying a circle
    }

    @Override
    public void cut() {
        // Implementation for cutting a circle
    }

    @Override
    public void paste() {
        // Implementation for pasting a circle
    }

    @Override
    public void move(double x, double y) {
        // Implementation for moving a circle
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}

// Rectangle class implementing GeoObject
class Rectangle implements GeoObject {
    private double width;
    private double height;

public Rectangle() {
    }
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void select() {
        // Implementation for selecting a rectangle
    }

    @Override
    public void copy() {
        // Implementation for copying a rectangle
    }

    @Override
    public void cut() {
        // Implementation for cutting a rectangle
    }

    @Override
    public void paste() {
        // Implementation for pasting a rectangle
    }

    @Override
    public void move(double x, double y) {
        // Implementation for moving a rectangle
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }
}

// Data class
class Data {
    private Object content;

public Data() {
    }
    public Data(Object content) {
        this.content = content;
    }

    public Object getContent() {
        return content;
    }

    public void setContent(Object content) {
        this.content = content;
    }
}

// Clipboard class
class Clipboard {
    private GeoObject geoObject;

public Clipboard() {
    }
    public void setGeoObject(GeoObject geoObject) {
        this.geoObject = geoObject;
    }

    public GeoObject getGeoObject() {
        return geoObject;
    }
}

// Document class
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
        if (sheets.size() <= 1) {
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
     * @param sourceSheet The source sheet.
     * @param targetSheet The target sheet.
     * @param data The data to move.
     * @return true if the data is moved successfully, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, Data data) {
        if (sourceSheet == null || targetSheet == null || data == null) {
            return false;
        }
        if (sourceSheet.removeData(data)) {
            return targetSheet.addData(data);
        }
        return false;
    }

    /**
     * Selects a geo object in a sheet.
     * @param sheet The sheet containing the geo object.
     * @param geoObject The geo object to select.
     * @return true if the geo object is selected successfully, false otherwise.
     */
    public boolean selectGeoObject(Sheet sheet, GeoObject geoObject) {
        if (sheet == null || geoObject == null) {
            return false;
        }
        return sheet.selectGeoObject(geoObject);
    }

    /**
     * Copies the selected geo object to the clipboard.
     * @param sheet The sheet containing the selected geo object.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean copyGeoObject(Sheet sheet) {
        if (sheet == null) {
            return false;
        }
        GeoObject geoObject = sheet.copyGeoObject();
        if (geoObject != null) {
            clipboard.setGeoObject(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Pastes the geo object from the clipboard to a sheet.
     * @param sheet The sheet to paste the geo object to.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet sheet) {
        if (sheet == null || clipboard.getGeoObject() == null) {
            return false;
        }
        GeoObject geoObject = clipboard.getGeoObject();
        geoObject.select();
        geoObject.copy();
        sheet.pasteGeoObject();
        return true;
    }
}

// Sheet class
class Sheet {
    private List<Data> dataItems;
    private List<GeoObject> geoObjects;
    private GeoObject selectedGeoObject;

    public Sheet() {
        this.dataItems = new ArrayList<>();
        this.geoObjects = new ArrayList<>();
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
        return dataItems.add(data);
    }

    /**
     * Moves data from this sheet to another.
     * @param data The data to move.
     * @param targetSheet The target sheet.
     * @return true if the data is moved successfully, false otherwise.
     */
    public boolean moveData(Data data, Sheet targetSheet) {
        if (data == null || targetSheet == null) {
            return false;
        }
        if (dataItems.remove(data)) {
            return targetSheet.addData(data);
        }
        return false;
    }

    /**
     * Selects a geo object in the sheet.
     * @param geoObject The geo object to select.
     * @return true if the geo object is selected successfully, false otherwise.
     */
    public boolean selectGeoObject(GeoObject geoObject) {
        if (geoObject == null) {
            return false;
        }
        selectedGeoObject = geoObject;
        return true;
    }

    /**
     * Copies the selected geo object to the clipboard.
     * @return the selected geo object, or null if none is selected.
     */
    public GeoObject copyGeoObject() {
        if (selectedGeoObject != null) {
            selectedGeoObject.select();
            selectedGeoObject.copy();
            return selectedGeoObject;
        }
        return null;
    }

    /**
     * Pastes the geo object from the clipboard to this sheet.
     */
    public void pasteGeoObject() {
        if (selectedGeoObject != null) {
            selectedGeoObject.select();
            selectedGeoObject.paste();
            selectedGeoObject.move(0, 0); // Move to a new position
        }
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
        return dataItems.remove(data);
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:58:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
