package com.example.documentation;

import java.util.ArrayList;
import java.util.List;

 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    
public Document() {
    }
    public boolean addSheet(Sheet sheet) {
        sheets.add(sheet);
        return true;
    }

    public boolean removeSheet() {
        if (sheets.isEmpty()) {
            return false;
        }
        sheets.remove(sheets.size() - 1);
        return true;
    }

    public boolean addData(Sheet sheet, GeoObject data) {
        if (sheet.containsGeoObject(data)) {
            return false;
        }
        sheet.addData(data);
        return true;
    }

    public boolean selectGeoObject(Sheet sheet, GeoObject object) {
        // Implementation for selection logic
        return true;
    }

    public boolean copyGeoObject(GeoObject object) {
        // Copies the object into the clipboard
        clipboard = object;
        return true;
    }

    public boolean pasteGeoObject(Sheet targetSheet) {
        if (clipboard == null || targetSheet == null) {
            return false;
        }
        targetSheet.addData(clipboard);
        clipboard = null;
        return true;
    }

    private GeoObject clipboard = null;

    public boolean containsGeoObject(Sheet sheet, GeoObject object) {
        for (GeoObject data : sheet.getData()) {
            if (data.equals(object)) {
                return true;
            }
        }
        return false;
    }

    public boolean selectAllSheets() {
        // Select all available sheets
        for (Sheet sheet : sheets) {
            selectSheet(sheet);
        }
        return true;
    }

    public void selectSheet(Sheet sheet) {
        // Select a specific sheet
        // Implementation logic
    }

    public void copyFromSheet(Sheet sourceSheet, GeoObject target) {
        // Copy a geo object from source sheet
        // Implementation logic
    }

    public void pasteToSheet(Sheet targetSheet) {
        // Paste a geo object into target sheet
        // Implementation logic
    }

    public void moveGeoObject(Sheet sourceSheet, GeoObject object, Sheet targetSheet) {
        // Move a geo object from source to target sheet
        // Implementation logic
    }
}

public abstract class GeoObject {
    public abstract void select();
    public abstract void copy();
    public abstract void move(GeoObject target);
    public abstract void paste();
public GeoObject() {
    }
    public boolean contains(GeoObject other) {
        return this.equals(other);
    }

    public GeoObject getCopy() {
        // Implementation for copying
    }
}

 class Circle extends GeoObject {
    private double radius;

public Circle() {
    }
    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void select() {
        System.out.println("Circle selected.");
    }

    @Override
    public void copy() {
        clipboard = new Circle(radius);
    }

    @Override
    public void move(GeoObject target) {
        // Implementation for moving
    }

    @Override
    public void paste() {
        if (clipboard != null) {
            targetSheet.addData(clipboard);
            clipboard = null;
        }
    }

    public double getRadius() {
        return radius;
    }
}

 class Rectangle extends GeoObject {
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
        System.out.println("Rectangle selected.");
    }

    @Override
    public void copy() {
        clipboard = new Rectangle(width, height);
    }

    @Override
    public void move(GeoObject target) {
        // Implementation for moving
    }

    @Override
    public void paste() {
        if (clipboard != null) {
            targetSheet.addData(clipboard);
            clipboard = null;
        }
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}

 class Text extends GeoObject {
    private String content;

public Text() {
    }
    public Text(String content) {
        this.content = content;
    }

    @Override
    public void select() {
        System.out.println("Text selected.");
    }

    @Override
    public void copy() {
        clipboard = new Text(content);
    }

    @Override
    public void move(GeoObject target) {
        // Implementation for moving
    }

    @Override
    public void paste() {
        if (clipboard != null) {
            targetSheet.addData(clipboard);
            clipboard = null;
        }
    }

    public String getContent() {
        return content;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:36:09
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:90: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:7: 错误: 找不到符号
    private List<Sheet> sheets = new ArrayList<>();
                 ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:9: 错误: 找不到符号
public GeoObject() {
    }
    public boolean addSheet(Sheet sheet) {
                            ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:22: 错误: 找不到符号
    public boolean addData(Sheet sheet, GeoObject data) {
                           ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:30: 错误: 找不到符号
    public boolean selectGeoObject(Sheet sheet, GeoObject object) {
                                   ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:41: 错误: 找不到符号
    public boolean pasteGeoObject(Sheet targetSheet) {
                                  ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:52: 错误: 找不到符号
    public boolean containsGeoObject(Sheet sheet, GeoObject object) {
                                     ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:69: 错误: 找不到符号
    public void selectSheet(Sheet sheet) {
                            ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:74: 错误: 找不到符号
    public void copyFromSheet(Sheet sourceSheet, GeoObject target) {
                              ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:79: 错误: 找不到符号
    public void pasteToSheet(Sheet targetSheet) {
                             ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:84: 错误: 找不到符号
    public void moveGeoObject(Sheet sourceSheet, GeoObject object, Sheet targetSheet) {
                              ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:84: 错误: 找不到符号
    public void moveGeoObject(Sheet sourceSheet, GeoObject object, Sheet targetSheet) {
                                                                   ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:63: 错误: 找不到符号
        for (Sheet sheet : sheets) {
             ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:118: 错误: 找不到符号
        clipboard = new Circle(radius);
        ^
  符号:   变量 clipboard
  位置: 类 Circle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:128: 错误: 找不到符号
        if (clipboard != null) {
            ^
  符号:   变量 clipboard
  位置: 类 Circle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:129: 错误: 找不到符号
            targetSheet.addData(clipboard);
                                ^
  符号:   变量 clipboard
  位置: 类 Circle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:129: 错误: 找不到符号
            targetSheet.addData(clipboard);
            ^
  符号:   变量 targetSheet
  位置: 类 Circle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:130: 错误: 找不到符号
            clipboard = null;
            ^
  符号:   变量 clipboard
  位置: 类 Circle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:155: 错误: 找不到符号
        clipboard = new Rectangle(width, height);
        ^
  符号:   变量 clipboard
  位置: 类 Rectangle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:165: 错误: 找不到符号
        if (clipboard != null) {
            ^
  符号:   变量 clipboard
  位置: 类 Rectangle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:166: 错误: 找不到符号
            targetSheet.addData(clipboard);
                                ^
  符号:   变量 clipboard
  位置: 类 Rectangle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:166: 错误: 找不到符号
            targetSheet.addData(clipboard);
            ^
  符号:   变量 targetSheet
  位置: 类 Rectangle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:167: 错误: 找不到符号
            clipboard = null;
            ^
  符号:   变量 clipboard
  位置: 类 Rectangle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:194: 错误: 找不到符号
        clipboard = new Text(content);
        ^
  符号:   变量 clipboard
  位置: 类 Text
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:204: 错误: 找不到符号
        if (clipboard != null) {
            ^
  符号:   变量 clipboard
  位置: 类 Text
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:205: 错误: 找不到符号
            targetSheet.addData(clipboard);
                                ^
  符号:   变量 clipboard
  位置: 类 Text
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:205: 错误: 找不到符号
            targetSheet.addData(clipboard);
            ^
  符号:   变量 targetSheet
  位置: 类 Text
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:206: 错误: 找不到符号
            clipboard = null;
            ^
  符号:   变量 clipboard
  位置: 类 Text
28 个错误
=== END COMPILE LOG ===*/
