package com.example.document management;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document composed of one or more sheets, each containing data items which can be GeoObjects or text.
 */
 class Document {
    private List<Sheet> sheets;
    private GeoObject clipboard;

    public Document() {
        this.sheets = new ArrayList<>();
        this.clipboard = null;
    }

    /**
     * Adds a new sheet to the document.
     * @param sheet the sheet to add
     * @return true if added successfully, false otherwise
     */
    public boolean addSheet(Sheet sheet) {
        sheets.add(sheet);
        return true;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet the sheet to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() == 1) {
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
     * Selects a GeoObject from a sheet.
     * @param sourceSheet the sheet containing the GeoObject
     * @param geoObject the GeoObject to select
     * @return true if selected successfully, false otherwise
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        for (DataItem item : sourceSheet.getData()) {
            if (item instanceof GeoObject && ((GeoObject) item).equals(geoObject)) {
                ((DataItem) item).setData();
                sourceSheet.setData((DataItem) item);
                clipboard = (GeoObject) item;
                return true;
            }
        }
        return false;
    }

    /**
     * Copies a GeoObject from a sheet.
     * @param sourceSheet the sheet containing the GeoObject
     * @param geoObject the GeoObject to copy
     * @return true if copied successfully, false otherwise
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        for (DataItem item : sourceSheet.getData()) {
            if (item instanceof GeoObject && ((GeoObject) item).equals(geoObject)) {
                clipboard = (GeoObject) item;
                return true;
            }
        }
        return false;
    }

    /**
     * Moves a GeoObject from one sheet to another.
     * @param sourceSheet the sheet from which to move the GeoObject
     * @param targetSheet the sheet to which to move the GeoObject
     * @param geoObject the GeoObject to move
     * @return true if moved successfully, false otherwise
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        // Remove from source
        DataItem geoItem = null;
        for (DataItem item : sourceSheet.getData()) {
            if (item instanceof GeoObject && ((GeoObject) item).equals(geoObject)) {
                geoItem = (DataItem) item;
                sourceSheet.setData(sourceSheet.getData().stream()
                        .filter(d -> d != geoItem)
                        .collect(Collectors.toList()));
                break;
            }
        }
        if (geoItem == null) {
            return false;
        }

        // Add to target
        DataItem targetGeoItem = null;
        for (DataItem item : targetSheet.getData()) {
            if (item instanceof GeoObject && ((GeoObject) item).equals(geoObject)) {
                targetGeoItem = (DataItem) item;
                targetSheet.setData(targetSheet.getData().stream()
                        .filter(d -> d != targetGeoItem)
                        .collect(Collectors.toList()));
                break;
            }
        }
        if (targetGeoItem != null) {
            targetSheet.addData(geoItem);
            sourceSheet.remove(geoItem);
            return true;
        }

        // If target already has the GeoObject, remove it
        DataItem existingGeoItem = null;
        for (DataItem item : targetSheet.getData()) {
            if (item instanceof GeoObject && ((GeoObject) item).equals(geoObject)) {
                existingGeoItem = (DataItem) item;
                targetSheet.setData(targetSheet.getData().stream()
                        .filter(d -> d != existingGeoItem)
                        .collect(Collectors.toList()));
                break;
            }
        }
        if (existingGeoItem != null) {
            targetSheet.remove(existingGeoItem);
        }

        return true;
    }

    /**
     * Pastes a GeoObject into a target sheet.
     * @param targetSheet the sheet where the GeoObject will be pasted
     * @param geoObject the GeoObject to paste
     * @return true if pasted successfully, false otherwise
     */
    public boolean pasteGeoObject(Sheet targetSheet, GeoObject geoObject) {
        if (clipboard == null || !clipboard.equals(geoObject)) {
            return false;
        }

        DataItem clipboardItem = (DataItem) clipboard;
        targetSheet.addData(clipboardItem);
        clipboard = null;
        return true;
    }

    /**
     * Sets the clipboard to a GeoObject.
     * @param geoObject the GeoObject to store in clipboard
     * @return true if set successfully, false otherwise
     */
    public boolean setClipboard(GeoObject geoObject) {
        clipboard = geoObject;
        return true;
    }
}

/**
 * Represents a sheet containing data items.
 */
class Sheet {
    private List<DataItem> data;
    private List<DataItem> selected;
    private List<DataItem> copied;

    public Sheet() {
        this.data = new ArrayList<>();
        this.selected = new ArrayList<>();
        this.copied = new ArrayList<>();
    }

    /**
     * Adds a DataItem to the sheet.
     * @param dataItem the item to add
     * @return true if added successfully, false otherwise
     */
    public boolean addData(DataItem dataItem) {
        data.add(dataItem);
        return true;
    }

    /**
     * Removes a DataItem from the sheet.
     * @param dataItem the item to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeData(DataItem dataItem) {
        data.remove(dataItem);
        return true;
    }

    /**
     * Retrieves all DataItems from the sheet.
     * @return the list of DataItems
     */
    public List<DataItem> getAllData() {
        return new ArrayList<>(data);
    }
}

/**
 * Represents a DataItem which can be a GeoObject or text.
 */
abstract class DataItem {
    public abstract class Type;
    private final Type type;

    public Type getType() {
        return type;
    }

    public DataItem() {
        this.type = null;
    }

    public void setType(Type type) {
        this.type = type;
    }

    /**
     * Checks if the DataItem is selected.
     * @return true if selected, false otherwise
     */
    public boolean isSelected() {
        if (type != Selected.class) {
            return false;
        }
        return selected.contains(this);
    }

    /**
     * Checks if the DataItem is copied.
     * @return true if copied, false otherwise
     */
    public boolean isCopied() {
        if (type != Copied.class) {
            return false;
        }
        return copied.contains(this);
    }
}

/**
 * Represents a GeoObject, which can be a Circle or Rectangle.
 */
abstract class GeoObject extends DataItem {
    public abstract class Type;
    private final Type type;

    public GeoObject() {
        super();
        this.type = null;
    }

    public GeoObject(String type) {
        super();
        this.type = type;
    }

    public Type getType() {
        return type;
    }

    /**
     * Checks if the GeoObject is selected.
     * @return true if selected, false otherwise
     */
    public boolean isSelected() {
        return super().isSelected();
    }

    /**
     * Checks if the GeoObject is copied.
     * @return true if copied, false otherwise
     */
    public boolean isCopied() {
        return super().isCopied();
    }

    public GeoObject getCopy() {
        if (clipboard != null && clipboard instanceof GeoObject) {
            return (GeoObject) clipboard;
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:09:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample5\src\FJC.java:1: 错误: 需要';'
package com.example.document management;
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample5\src\FJC.java:216: 错误: 需要'{'
    public abstract class Type;
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample5\src\FJC.java:258: 错误: 需要'{'
    public abstract class Type;
                              ^
3 个错误
=== END COMPILE LOG ===*/
