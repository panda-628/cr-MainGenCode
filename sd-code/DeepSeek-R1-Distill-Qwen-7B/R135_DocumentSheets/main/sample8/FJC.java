package com.example.documentmanagement;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document containing multiple sheets.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();

    /**
     * Adds a new sheet to the document.
     * @param sheet the new sheet to add
     * @return true if sheet was added successfully, false otherwise
     */
public Document() {
    }
    public boolean addSheet(Sheet sheet) {
        if (sheets.isEmpty()) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet the sheet to remove
     * @return true if sheet was removed successfully, false otherwise
     */
    public boolean removeSheet(Sheet sheet) {
        int index = sheets.indexOf(sheet);
        if (index != -1) {
            sheets.remove(index);
            return true;
        }
        return false;
    }

    /**
     * Identifies all available sheets in the document.
     * @return List of available sheets
     */
    public List<Sheet> identifyAvailableSheets() {
        return sheets;
    }
}

/**
 * Represents a sheet containing geo objects and text data.
 */
 class Sheet {
    private List<GeoObject> geoObjects = new ArrayList<>();
    private List<String> text = new ArrayList<>();

    /**
     * Adds data (geo object or text) to the sheet.
     * @param data the item to add
     * @return true if added successfully, false otherwise
     */
public Sheet() {
    }
    public boolean addData(Object data) {
        if (contains(data)) {
            return false;
        }
        add(data);
        return true;
    }

    /**
     * Moves data from one sheet to another.
     * @param data the data to move
     * @param destinationSheet the destination sheet
     * @return true if moved successfully, false otherwise
     */
    public boolean moveData(GeoObject data, Sheet destinationSheet) {
        Sheet sourceSheet = findData(data);
        if (sourceSheet != null && sourceSheet.contains(data)) {
            sourceSheet.remove(data);
            destinationSheet.addData(data);
            return true;
        }
        return false;
    }

    /**
     * Selects a geo object from the sheet.
     * @param geoObject the object to select
     * @return true if selected, false otherwise
     */
    public boolean selectGeoObject(GeoObject geoObject) {
        return replaceFirstSelection(geoObject);
    }

    /**
     * Copies a geo object to the clipboard.
     * @param geoObject the object to copy
     * @return true if copied, false otherwise
     */
    public boolean copyGeoObject(GeoObject geoObject) {
        return selectGeoObject(geoObject) && storeGeoObject();
    }

    /**
     * Pastes a geo object from the clipboard to the current sheet.
     * @param geoObject the object to paste
     * @return true if pasted, false otherwise
     */
    public boolean pasteGeoObject(GeoObject geoObject) {
        if (clipboard.get() == null) {
            return false;
        }
        Sheet destinationSheet = findFirstSheet();
        if (destinationSheet != null) {
            destinationSheet.addData(clipboard.get());
            return true;
        }
        return false;
    }

    private List<GeoObject> getGeoObjects() {
        return geoObjects;
    }

    private List<String> getText() {
        return text;
    }
}

/**
 * Represents a geo object (circle or rectangle).
 */
public abstract class GeoObject {
    public abstract double getArea();
public GeoObject() {
    }
}

/**
 * Represents a circle.
 */
 class Circle extends GeoObject {
    private double radius;

public Circle() {
    }
    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public String toString() {
        return "Circle(" + radius + ")";
    }
}

/**
 * Represents a rectangle.
 */
 class Rectangle extends GeoObject {
    private double width;
    private double height;

public Rectangle() {
    }
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public double getArea() {
        return width * height;
    }

    public String toString() {
        return "Rectangle(" + width + "," + height + ")";
    }
}

/**
 * Stores the copied geo object in the clipboard.
 */
 class Clipboard {
    private GeoObject clipboardContent;

public Clipboard() {
    }
    public void storeGeoObject() {
        clipboardContent = null;
    }

    public GeoObject getClipboardContent() {
        return clipboardContent;
    }
}

/**
 * Finds the first sheet in the document.
 */
 class SheetManager {
    private List<Sheet> sheets;

public SheetManager() {
    }
    public Sheet findFirstSheet() {
        if (sheets == null || sheets.isEmpty()) {
            return null;
        }
        return sheets.get(0);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:36:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:131: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:61: 错误: 找不到符号
public GeoObject() {
        }
        if (contains(data)) {
            ^
  符号:   方法 contains(Object)
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:64: 错误: 找不到符号
        add(data);
        ^
  符号:   方法 add(Object)
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:75: 错误: 找不到符号
        Sheet sourceSheet = findData(data);
                            ^
  符号:   方法 findData(GeoObject)
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:76: 错误: 找不到符号
        if (sourceSheet != null && sourceSheet.contains(data)) {
                                              ^
  符号:   方法 contains(GeoObject)
  位置: 类型为Sheet的变量 sourceSheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:77: 错误: 找不到符号
            sourceSheet.remove(data);
                       ^
  符号:   方法 remove(GeoObject)
  位置: 类型为Sheet的变量 sourceSheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:90: 错误: 找不到符号
        return replaceFirstSelection(geoObject);
               ^
  符号:   方法 replaceFirstSelection(GeoObject)
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:99: 错误: 找不到符号
        return selectGeoObject(geoObject) && storeGeoObject();
                                             ^
  符号:   方法 storeGeoObject()
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:108: 错误: 找不到符号
        if (clipboard.get() == null) {
            ^
  符号:   变量 clipboard
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:111: 错误: 找不到符号
        Sheet destinationSheet = findFirstSheet();
                                 ^
  符号:   方法 findFirstSheet()
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:113: 错误: 找不到符号
            destinationSheet.addData(clipboard.get());
                                     ^
  符号:   变量 clipboard
  位置: 类 Sheet
11 个错误
=== END COMPILE LOG ===*/
