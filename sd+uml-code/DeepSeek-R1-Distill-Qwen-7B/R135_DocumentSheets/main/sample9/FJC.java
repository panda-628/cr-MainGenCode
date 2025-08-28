package com.example.documentation manage;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document composed of one or more sheets. Each sheet can contain data items which are either text or geometric objects.
 */
 class Document {
    private List<Sheet> sheets;

    public Document() {
        this.sheets = new ArrayList<>();
    }

    /**
     * Adds a new sheet to the document.
     * @param sheet The new sheet to add.
     * @return true if the sheet was successfully added, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        this.sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to remove.
     * @return true if the sheet was successfully removed, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (this.sheets.size() == 1) {
            return false;
        }
        this.sheets.remove(sheet);
        return true;
    }

    /**
     * Retrieves all sheets in the document.
     * @return A list containing all sheets in the document.
     */
    public List<Sheet> getSheets() {
        return this.sheets;
    }

    /**
     * Copies a selected geometric object to the clipboard.
     * @param sourceSheet The sheet containing the data to copy.
     * @param geoObject The geometric object to copy.
     * @return true if the copy was successful, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.contains(geoObject)) {
            this.setClipboard(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Pastes a geometric object from the clipboard onto a target sheet.
     * @param sourceSheet The sheet where the data was copied from.
     * @param targetSheet The sheet where the data will be pasted.
     * @param geoObject The geometric object to paste.
     * @return true if the paste was successful, false otherwise.
     */
    public boolean pasteGeoObject(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (this.getClipboard() == null || this.getClipboard().isEmpty()) {
            return false;
        }
        if (!targetSheet.contains(geoObject)) {
            for (DataItem dataItem : targetSheet.getData()) {
                if (dataItem.equals(geoObject)) {
                    targetSheet.addData(geoObject);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Sets the clipboard content to a geometric object.
     * @param geoObject The geometric object to store in the clipboard.
     * @return true if the clipboard was successfully set, false otherwise.
     */
    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }

    /**
     * Retrieves the clipboard content.
     * @return The geometric object in the clipboard, or null if none.
     */
    public GeoObject getClipboard() {
        return this.clipboard;
    }
}

/**
 * Represents a sheet within a document. A sheet contains data items that can be text or geometric objects.
 */
 class Sheet implements Serializable {
    private List<DataItem> data;
    private List<DataItem> selected;
    private List<DataItem> copied;

    public Sheet() {
        this.data = new ArrayList<>();
        this.selected = new ArrayList<>();
        this.copied = new ArrayList<>();
    }

    /**
     * Adds a data item to the sheet.
     * @param dataItem The data item to add.
     * @return true if the data item was successfully added, false otherwise.
     */
    public boolean addData(DataItem dataItem) {
        if (data.contains(dataItem) || selected.contains(dataItem) || copied.contains(dataItem)) {
            return false;
        }
        data.add(dataItem);
        return true;
    }

    /**
     * Removes a data item from the sheet.
     * @param dataItem The data item to remove.
     * @return true if the data item was successfully removed, false otherwise.
     */
    public boolean removeData(DataItem dataItem) {
        if (!data.contains(dataItem)) {
            return false;
        }
        data.remove(dataItem);
        return true;
    }

    /**
     * Retrieves all data items from the sheet.
     * @return A list containing all data items in the sheet.
     */
    public List<DataItem> getAllData() {
        return new ArrayList<>(data);
    }

    /**
     * Checks if a data item exists in the sheet.
     * @param dataItem The data item to check.
     * @return true if the data item exists in the sheet, false otherwise.
     */
    public boolean contains(DataItem dataItem) {
        return data.contains(dataItem) || selected.contains(dataItem) || copied.contains(dataItem);
    }

    /**
     * Moves a data item from one sheet to another.
     * @param sourceSheet The source sheet containing the data item.
     * @param targetSheet The target sheet where the data item will be moved.
     * @param dataItem The data item to move.
     * @return true if the move was successful, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, DataItem dataItem) {
        if (!sourceSheet.contains(dataItem)) {
            return false;
        }
        // Remove from source
        sourceSheet.removeData(dataItem);
        // Add to target
        targetSheet.addData(dataItem);
        return true;
    }

    /**
     * Selects a data item in the sheet.
     * @param geoObject The geometric object to select.
     * @return true if the selection was successful, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        for (DataItem dataItem : sourceSheet.getData()) {
            if (dataItem instanceof GeoObject && ((GeoObject) dataItem).equals(geoObject)) {
                dataItem setSelected(true);
                return true;
            }
        }
        return false;
    }

    /**
     * Copies a selected geometric object from the source sheet to the clipboard.
     * @param sourceSheet The sheet from which to copy the object.
     * @param geoObject The geometric object to copy.
     * @return true if the copy was successful, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        for (DataItem dataItem : sourceSheet.getData()) {
            if (dataItem instanceof GeoObject && ((GeoObject) dataItem).equals(geoObject)) {
                this.setClipboard((GeoObject) dataItem);
                return true;
            }
        }
        return false;
    }

    /**
     * Pastes a geometric object from the clipboard onto the target sheet.
     * @param targetSheet The sheet where the data will be pasted.
     * @param geoObject The geometric object to paste.
     * @return true if the paste was successful, false otherwise.
     */
    public boolean pasteGeoObject(Sheet targetSheet, GeoObject geoObject) {
        if (getClipboard() == null || getClipboard().isEmpty()) {
            return false;
        }
        for (DataItem dataItem : targetSheet.getData()) {
            if (dataItem instanceof GeoObject && ((GeoObject) dataItem).equals(geoObject)) {
                targetSheet.removeData((DataItem) dataItem);
                targetSheet.addData(geoObject);
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a geometric object, which can be a circle or rectangle.
 */
public abstract class GeoObject extends DataItem {
    public GeoObject() {
        super();
    }
}

/**
 * Represents a circle geometric object.
 */
 class Circle extends GeoObject {
    public Circle(double radius) {
        super();
        this.radius = radius;
    }

    private double radius;

    @Override
    public String toString() {
        return "Circle(" + radius + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return radius == ((Circle) obj).radius;
    }

    @Override
    public int hashCode() {
        return radius.hashCode();
    }
}

/**
 * Represents a rectangle geometric object.
 */
 class Rectangle extends GeoObject {
    public Rectangle(double width, double height) {
        super();
        this.width = width;
        this.height = height;
    }

    private double width;
    private double height;

    @Override
    public String toString() {
        return "Rectangle(" + width + "," + height + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return width == ((Rectangle) obj).width && height == ((Rectangle) obj).height;
    }

    @Override
    public int hashCode() {
        return width.hashCode() ^ height.hashCode();
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:10:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample9\src\FJC.java:1: 错误: 需要';'
package com.example.documentation manage;
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample9\src\FJC.java:184: 错误: 需要';'
                dataItem setSelected(true);
                                    ^
2 个错误
=== END COMPILE LOG ===*/
