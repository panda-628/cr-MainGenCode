import java.util.ArrayList;
import java.util.List;

 class Document {
    private List<Sheet> sheets;
    private GeoObject clipboard;

    public Document() {
        this.sheets = new ArrayList<>();
        this.clipboard = null;
    }

    public boolean addSheet(Sheet sheet) {
        return sheets.add(sheet);
    }

    public boolean removeSheet(Sheet sheet) {
        if (sheets.isEmpty()) {
            return false;
        }
        int idx = sheets.remove(sheet);
        if (idx == -1) {
            return false;
        }
        if (sheets.size() == 1) {
            return false;
        }
        return true;
    }

    public boolean addData(DataItem data) {
        if (dataList.contains(data)) {
            return false;
        }
        dataList.add(data);
        return true;
    }

    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (!sourceSheet.getData().contains(geoObject)) {
            return false;
        }
        sourceSheet.getData().remove(geoObject);
        sourceSheet.getSelected().remove(geoObject);
        targetSheet.getData().add(geoObject);
        targetSheet.getSelected().add(geoObject);
        return true;
    }

    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        List<DataItem> selected = sourceSheet.getSelected();
        if (!selected.contains(geoObject)) {
            selected.add(geoObject);
        }
        return true;
    }

    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        clipboard = geoObject;
        return true;
    }

    public boolean pasteGeoObject(Sheet targetSheet, GeoObject geoObject) {
        if (clipboard == null) {
            return false;
        }
        targetSheet.getData().add(clipboard);
        targetSheet.getSelected().add(clipboard);
        return true;
    }
}

public abstract class DataItem {
    // Abstract methods
}

public abstract class GeoObject extends DataItem {
    // Abstract methods
}

 class Circle extends GeoObject {
    private double radius;

    public Circle(double radius) {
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
}

 class Text extends DataItem {
    private String content;

    public Text(String content) {
        this.content = content;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:10:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:73: 错误: 类 DataItem 是公共的, 应在名为 DataItem.java 的文件中声明
public abstract class DataItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:77: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends DataItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:5: 错误: 找不到符号
    private List<Sheet> sheets;
                 ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:13: 错误: 找不到符号
    public boolean addSheet(Sheet sheet) {
                            ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:17: 错误: 找不到符号
    public boolean removeSheet(Sheet sheet) {
                               ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:39: 错误: 找不到符号
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
                            ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:39: 错误: 找不到符号
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
                                               ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:50: 错误: 找不到符号
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
                                   ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:58: 错误: 找不到符号
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
                                 ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:63: 错误: 找不到符号
    public boolean pasteGeoObject(Sheet targetSheet, GeoObject geoObject) {
                                  ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:32: 错误: 找不到符号
        if (dataList.contains(data)) {
            ^
  符号:   变量 dataList
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample4\src\FJC.java:35: 错误: 找不到符号
        dataList.add(data);
        ^
  符号:   变量 dataList
  位置: 类 Document
12 个错误
=== END COMPILE LOG ===*/
