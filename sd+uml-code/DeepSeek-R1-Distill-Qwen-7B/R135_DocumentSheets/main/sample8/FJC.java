import java.util.ArrayList;
import java.util.List;

abstract class DataItem {
    private final Object data;

    public DataItem(Object data) {
        this.data = data;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}

class Text extends DataItem {
    private String text;

    public Text(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}

abstract class GeoObject extends DataItem {
    private final GeoObject geoObject;

    public GeoObject(GeoObject geoObject) {
        this.geoObject = geoObject;
    }

    public GeoObject getGeoObject() {
        return geoObject;
    }

    public void setGeoObject(GeoObject geoObject) {
        this.geoObject = geoObject;
    }
}

class Circle extends GeoObject {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}

class Rectangle extends GeoObject {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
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

class Text extends DataItem {
    private String text;

    public Text(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}

class Sheet {
    private final List<DataItem> data;
    private final List<DataItem> selected;
    private final List<DataItem> copied;
    private final GeoObject clipboard;

    public Sheet() {
        this.data = new ArrayList<>();
        this.selected = new ArrayList<>();
        this.copied = new ArrayList<>();
        this.clipboard = null;
    }

    public void addData(DataItem dataItem) {
        if (dataItem == null) {
            throw new IllegalArgumentException("DataItem cannot be null");
        }
        for (DataItem existing : data) {
            if (existing.equals(dataItem)) {
                return false;
            }
        }
        data.add(dataItem);
        return true;
    }

    public boolean removeData(DataItem dataItem) {
        if (dataItem == null) {
            throw new IllegalArgumentException("DataItem cannot be null");
        }
        DataItem removed = null;
        for (int i = data.size(); i > 0; i--) {
            DataItem current = data.get(i - 1);
            if (current.equals(dataItem)) {
                removed = current;
                data.remove(i - 1);
                break;
            }
        }
        return removed != null;
    }

    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet == null || geoObject == null) {
            return false;
        }

        // Check data list
        for (DataItem item : sourceSheet.getData()) {
            if (item instanceof GeoObject && ((GeoObject) item).equals(geoObject)) {
                sourceSheet.data.remove(item);
                sourceSheet.selected.add(item);
                return true;
            }
        }

        // Check selected list
        for (DataItem item : sourceSheet.getSelected()) {
            if (item instanceof GeoObject && ((GeoObject) item).equals(geoObject)) {
                sourceSheet.selected.remove(item);
                sourceSheet.data.add(item);
                return true;
            }
        }

        // Check copied list
        for (DataItem item : sourceSheet.getCopied()) {
            if (item instanceof GeoObject && ((GeoObject) item).equals(geoObject)) {
                sourceSheet.copied.remove(item);
                sourceSheet.data.add(item);
                return true;
            }
        }

        return false;
    }

    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet == null || geoObject == null) {
            return false;
        }

        // Check data list
        for (DataItem item : sourceSheet.getData()) {
            if (item instanceof GeoObject && ((GeoObject) item).equals(geoObject)) {
                clipboard = (GeoObject) item;
                return true;
            }
        }

        // Check selected list
        for (DataItem item : sourceSheet.getSelected()) {
            if (item instanceof GeoObject && ((GeoObject) item).equals(geoObject)) {
                clipboard = (GeoObject) item;
                return true;
            }
        }

        // Check copied list
        for (DataItem item : sourceSheet.getCopied()) {
            if (item instanceof GeoObject && ((GeoObject) item).equals(geoObject)) {
                clipboard = (GeoObject) item;
                return true;
            }
        }

        return false;
    }

    public boolean pasteGeoObject(Sheet targetSheet, GeoObject geoObject) {
        if (clipboard == null) {
            return false;
        }
        if (!geoObject.equals(clipboard)) {
            return false;
        }
        targetSheet.addData(clipboard);
        return true;
    }
}

class Document {
    private final List<Sheet> sheets;
    private final GeoObject clipboard;

    public Document() {
        this.sheets = new ArrayList<>();
        this.clipboard = null;
    }

    public void addSheet(Sheet sheet) {
        if (sheets.contains(sheet)) {
            return false;
        }
        sheets.add(sheet);
        return true;
    }

    public boolean removeSheet(Sheet sheet) {
        if (sheets.isEmpty()) {
            return false;
        }
        Sheet removedSheet = null;
        for (int i = sheets.size(); i > 0; i--) {
            Sheet currentSheet = sheets.get(i - 1);
            if (currentSheet.equals(sheet)) {
                removedSheet = currentSheet;
                sheets.remove(i - 1);
                break;
            }
        }
        return removedSheet != null;
    }

    public List<Sheet> getSheets() {
        return sheets;
    }

    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        return sourceSheet.selectGeoObject(geoObject);
    }

    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        return sourceSheet.copyGeoObject(geoObject);
    }

    public boolean pasteGeoObject(Sheet targetSheet, GeoObject geoObject) {
        return targetSheet.pasteGeoObject(geoObject);
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:10:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:94: 错误: 类重复: Text
class Text extends DataItem {
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:16: 错误: 无法为 final 变量 data 分配值
        this.data = data;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:23: 错误: 无法将类 DataItem中的构造器 DataItem应用到给定类型;
    public Text(String text) {
                             ^
  需要: Object
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:39: 错误: 无法将类 DataItem中的构造器 DataItem应用到给定类型;
    public GeoObject(GeoObject geoObject) {
                                          ^
  需要: Object
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:48: 错误: 无法为 final 变量 geoObject 分配值
        this.geoObject = geoObject;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:55: 错误: 无法将类 GeoObject中的构造器 GeoObject应用到给定类型;
    public Circle(double radius) {
                                 ^
  需要: GeoObject
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:72: 错误: 无法将类 GeoObject中的构造器 GeoObject应用到给定类型;
    public Rectangle(double width, double height) {
                                                  ^
  需要: GeoObject
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:129: 错误: 不兼容的类型: 意外的返回值
                return false;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:133: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:158: 错误: 找不到符号
        for (DataItem item : sourceSheet.getData()) {
                                        ^
  符号:   方法 getData()
  位置: 类型为Sheet的变量 sourceSheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:167: 错误: 找不到符号
        for (DataItem item : sourceSheet.getSelected()) {
                                        ^
  符号:   方法 getSelected()
  位置: 类型为Sheet的变量 sourceSheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:176: 错误: 找不到符号
        for (DataItem item : sourceSheet.getCopied()) {
                                        ^
  符号:   方法 getCopied()
  位置: 类型为Sheet的变量 sourceSheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:193: 错误: 找不到符号
        for (DataItem item : sourceSheet.getData()) {
                                        ^
  符号:   方法 getData()
  位置: 类型为Sheet的变量 sourceSheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:195: 错误: 无法为 final 变量 clipboard 分配值
                clipboard = (GeoObject) item;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:201: 错误: 找不到符号
        for (DataItem item : sourceSheet.getSelected()) {
                                        ^
  符号:   方法 getSelected()
  位置: 类型为Sheet的变量 sourceSheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:203: 错误: 无法为 final 变量 clipboard 分配值
                clipboard = (GeoObject) item;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:209: 错误: 找不到符号
        for (DataItem item : sourceSheet.getCopied()) {
                                        ^
  符号:   方法 getCopied()
  位置: 类型为Sheet的变量 sourceSheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:211: 错误: 无法为 final 变量 clipboard 分配值
                clipboard = (GeoObject) item;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:242: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:245: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:269: 错误: 无法将类 Sheet中的方法 selectGeoObject应用到给定类型;
        return sourceSheet.selectGeoObject(geoObject);
                          ^
  需要: Sheet,GeoObject
  找到:    GeoObject
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:273: 错误: 无法将类 Sheet中的方法 copyGeoObject应用到给定类型;
        return sourceSheet.copyGeoObject(geoObject);
                          ^
  需要: Sheet,GeoObject
  找到:    GeoObject
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample8\src\FJC.java:277: 错误: 无法将类 Sheet中的方法 pasteGeoObject应用到给定类型;
        return targetSheet.pasteGeoObject(geoObject);
                          ^
  需要: Sheet,GeoObject
  找到:    GeoObject
  原因: 实际参数列表和形式参数列表长度不同
23 个错误
=== END COMPILE LOG ===*/
