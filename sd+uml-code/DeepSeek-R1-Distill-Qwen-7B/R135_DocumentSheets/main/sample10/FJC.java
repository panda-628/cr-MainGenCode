package com.example.documentation management;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document composed of sheets containing geo objects and text.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard = null;

    /**
     * Adds a new sheet to the document.
     * @param sheet the new sheet to add
     * @return true if the sheet was successfully added, false otherwise
     */
    public boolean addSheet(Sheet sheet) {
        if (sheets.contains(sheet)) {
            return false;
        }
        sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet the sheet to remove
     * @return true if the sheet was successfully removed, false otherwise
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() == 1 && sheets.contains(sheet)) {
            throw new IllegalStateException("Cannot remove last sheet");
        }
        sheets.remove(sheet);
        return true;
    }

    /**
     * Retrieves all sheets in the document.
     * @return the list of sheets
     */
    public List<Sheet> getSheets() {
        return sheets;
    }

    /**
     * Selects a geo object from a sheet.
     * @param sourceSheet the sheet containing the geo object
     * @param geoObject the geo object to select
     * @return true if the selection was successful, false otherwise
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        List<DataItem> selected = sourceSheet.getSelected();
        if (selected.contains(geoObject)) {
            return false; // Already selected
        }
        selected.add(geoObject);
        return true;
    }

    /**
     * Moves a geo object from one sheet to another.
     * @param sourceSheet the sheet containing the geo object
     * @param targetSheet the sheet to move the geo object to
     * @param geoObject the geo object to move
     * @return true if the move was successful, false otherwise
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        List<DataItem> sourceSelected = sourceSheet.getSelected();
        List<DataItem> targetSelected = targetSheet.getSelected();

        if (!sourceSelected.contains(geoObject) || !targetSelected.contains(geoObject)) {
            return false;
        }

        DataItem item = (DataItem) geoObject;
        sourceSelected.remove(item);
        targetSelected.add(item);

        // Remove from copied list if present
        if (sourceSheet.getCopied().contains(item)) {
            sourceSheet.getCopied().remove(item);
        }
        if (targetSheet.getCopied().contains(item)) {
            targetSheet.getCopied().remove(item);
        }

        return true;
    }

    /**
     * Copies a geo object from a sheet into the clipboard.
     * @param sourceSheet the sheet containing the geo object
     * @param geoObject the geo object to copy
     * @return true if the copy was successful, false otherwise
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        List<DataItem> copied = sourceSheet.getCopied();
        if (copied.contains(geoObject)) {
            return false; // Already copied
        }
        copied.add(geoObject);
        clipboard = geoObject;
        return true;
    }

    /**
     * Pastes a geo object from the clipboard into a target sheet.
     * @param targetSheet the sheet to paste into
     * @param geoObject the geo object to paste
     * @return true if the paste was successful, false otherwise
     */
    public boolean pasteGeoObject(Sheet targetSheet, GeoObject geoObject) {
        if (clipboard == null || !clipboard.contains(geoObject)) {
            return false;
        }

        List<DataItem> copied = targetSheet.getCopied();
        copied.add(geoObject);
        clipboard = null; // Paste operation removes the clipboard item

        return true;
    }

    public void setClipboard(GeoObject geoObject) {
        clipboard = geoObject;
    }

    public List<DataItem> getAllData() {
        return data;
    }

    public List<DataItem> getSelected() {
        return selected;
    }

    public List<DataItem> getCopied() {
        return copied;
    }
}

class Sheet {
    private List<DataItem> data = new ArrayList<>();
    private List<DataItem> selected = new ArrayList<>();
    private List<DataItem> copied = new ArrayList<>();

    public void addData(DataItem dataItem) {
        if (data.contains(dataItem)) {
            return false; // Duplicate data not allowed
        }
        data.add(dataItem);
        return true;
    }

    public boolean removeData(DataItem dataItem) {
        if (!data.contains(dataItem)) {
            return false; // Data not found
        }
        data.remove(dataItem);
        return true;
    }

    public List<DataItem> getAllData() {
        return data;
    }
}

abstract class DataItem {
    public abstract class GeoObject extends DataItem {
        public GeoObject() {}
    }
}

class Circle extends GeoObject {
    public Circle() {}
}

class Rectangle extends GeoObject {
    public Rectangle() {}
}

class Text extends DataItem {
    public Text(String text) {
        super(text);
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:09:34
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample10\src\FJC.java:1: 错误: 需要';'
package com.example.documentation management;
                                 ^
1 个错误
=== END COMPILE LOG ===*/
