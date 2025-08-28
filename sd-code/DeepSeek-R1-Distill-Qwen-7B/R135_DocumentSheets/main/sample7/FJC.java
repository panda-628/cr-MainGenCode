import java.util.ArrayList;
import java.util.List;

 class GeoObject {
    public abstract double getArea();
public GeoObject() {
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
    public double getArea() {
        return Math.PI * radius * radius;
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
    public double getArea() {
        return width * height;
    }
}

 class Sheet {
    private List<GeoObject> geoObjects = new ArrayList<>();
    private String text = "";
    
    public Sheet() {
        this.text = "";
    }

    public boolean addData(GeoObject data) {
        if (geoObjects.contains(data)) {
            return false;
        }
        geoObjects.add(data);
        return true;
    }

    public boolean removeData(GeoObject data) {
        geoObjects.remove(data);
        return true;
    }

    public boolean moveData(GeoObject data, Sheet targetSheet) {
        if (!removeData(data)) {
            return false;
        }
        targetSheet.addData(data);
        return true;
    }

    public boolean select(GeoObject data) {
        if (geoObjects.contains(data)) {
            return true;
        }
        return false;
    }
}

 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard = null;
    
public Document() {
    }
    public void addSheet(Sheet sheet) {
        if (sheets.add(sheet)) {
            return true;
        }
        return false;
    }

    public boolean removeSheet(Sheet sheet) {
        sheets.remove(sheet);
        return true;
    }

    public boolean addData(GeoObject data, Sheet sheet) {
        if (sheet.addData(data)) {
            return true;
        }
        return false;
    }

    public boolean removeData(GeoObject data, Sheet sheet) {
        if (sheet.removeData(data)) {
            return true;
        }
        return false;
    }

    public boolean moveData(GeoObject data, Sheet targetSheet, Sheet sourceSheet) {
        if (!sourceSheet.moveData(data)) {
            return false;
        }
        targetSheet.addData(data);
        return true;
    }

    public boolean select(GeoObject data) {
        if (geoObjects.contains(data)) {
            clipboard = data;
            return true;
        }
        return false;
    }

    public boolean paste(GeoObject data, Sheet sheet) {
        if (clipboard != null && sheet.addData(clipboard)) {
            clipboard = null;
            return true;
        }
        return false;
    }
}

// Example usage:
// 
// public class Program {
//     public static void main(String[] args) {
//         Document document = new Document();
//         Sheet sheet1 = new Sheet();
//         Sheet sheet2 = new Sheet();
//         document.addSheet(sheet1);
//         document.addSheet(sheet2);
// 
//         Circle circle = new Circle(5);
//         Rectangle rect = new Rectangle(4, 6);
// 
//         document.select(circle);
//         documentpaste(circle, sheet1);
// 
//         // Remove sheet1
//         document.removeSheet(sheet1);
//         // Move circle from sheet2 to sheet1
//         document.moveData(circle, sheet1, sheet2);
//     }
// }
/*=== COMPILE LOG ===
2025-06-29 17:35:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample7\src\FJC.java:4: 错误: GeoObject不是抽象的, 并且未覆盖GeoObject中的抽象方法getArea()
 class GeoObject {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample7\src\FJC.java:79: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample7\src\FJC.java:81: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample7\src\FJC.java:104: 错误: 无法将类 Sheet中的方法 moveData应用到给定类型;
public GeoObject() {
        }
        if (!sourceSheet.moveData(data)) {
                        ^
  需要: GeoObject,Sheet
  找到:    GeoObject
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample7\src\FJC.java:112: 错误: 找不到符号
        if (geoObjects.contains(data)) {
            ^
  符号:   变量 geoObjects
  位置: 类 Document
5 个错误
=== END COMPILE LOG ===*/
