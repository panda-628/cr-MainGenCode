import java.util.ArrayList;
import java.util.List;

 interface DataItem {
    boolean equals(Object obj);
    int hashCode();
    String toString();
}

 interface GeoObject extends DataItem {
    String getType();
}

 interface Text extends DataItem {
    String getValue();
}

 class Circle extends GeoObject {
    private double radius;
    private double centerX;
    private double centerY;

public Circle() {
    }
    public Circle(double radius, double centerX, double centerY) {
        this.radius = radius;
        this.centerX = centerX;
        this.centerY = centerY;
    }

    @Override
    public String toString() {
        return "Circle(" + radius + ", " + centerX + ", " + centerY + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Circle other = (Circle) obj;
        return Objects.equals(radius, other.radius) &&
                Objects.equals(centerX, other.centerX) &&
                Objects.equals(centerY, other.centerY);
    }

    @Override
    public int hashCode() {
        return Objects.hash(radius, centerX, centerY);
    }

    @Override
    public GeoObject getCoordinates() {
        return this;
    }

    @Override
    public String getType() {
        return "Circle";
    }
}

 class Rectangle extends GeoObject {
    private double width;
    private double height;
    private double centerX;
    private double centerY;

public Rectangle() {
    }
    public Rectangle(double width, double height, double centerX, double centerY) {
        this.width = width;
        this.height = height;
        this.centerX = centerX;
        this.centerY = centerY;
    }

    @Override
    public String toString() {
        return "Rectangle(" + width + "," + height + "," + centerX + "," + centerY + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Rectangle other = (Rectangle) obj;
        return Objects.equals(width, other.width) &&
                Objects.equals(height, other.height) &&
                Objects.equals(centerX, other.centerX) &&
                Objects.equals(centerY, other.centerY);
    }

    @Override
    public int hashCode() {
        return Objects.hash(width, height, centerX, centerY);
    }
}

 class Text extends DataItem {
    private String value;

public Text() {
    }
    public Text(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Text other = (Text) obj;
        return Objects.equals(value, other.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}

 class Sheet implements Runnable {
    private DataItem[] items;

    public Sheet() {
        items = new DataItem[0];
    }

    public boolean addData(DataItem data) {
        if (this.items == null || this.items.length == 0) {
            this.items = new DataItem[1];
        }
        items[0] = data;
        return true;
    }

    public void moveData(DataItem data, Sheet target) {
        int index = -1;
        for (int i = 0; i < items.length; i++) {
            if (items[i].equals(data)) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            items = new DataItem[items.length - 1];
            items = Arrays.copyOfRange(items, 0, index);
            target.items.add(data);
            target.items = Arrays.copyOfRange(target.items, 0, target.items.length - 1);
        }
        return false;
    }

    public void copy(DataItem data) {
        clipboard.setData(data);
    }

    public void paste(Sheet target) {
        if (clipboard != null && !clipboard.isEmpty()) {
            target.addData(clipboard.getData());
        }
    }

    public void remove() {
        if (sheets.size() == 0) {
            return;
        }
        Sheet sheet = sheets.pop();
        if (sheet != null) {
            sheets.add(sheet);
        }
    }

    public List<Sheet> getSheets() {
        return sheets;
    }

    private List<Sheet> sheets = new ArrayList<>();
}

 class Document implements Runnable {
    private List<Sheet> sheets = new ArrayList<>();
    private Clipboard clipboard = new Clipboard();

public Document() {
    }
    public void addSheet(Sheet sheet) {
        sheets.add(sheet);
    }

    public boolean removeSheet(Sheet sheet) {
        List<Sheet> newSheets = new ArrayList<>();
        for (Sheet s : sheets) {
            if (!s.equals(sheet)) {
                newSheets.add(s);
            }
        }
        sheets = newSheets;
        if (sheets.isEmpty()) {
            return false;
        } else {
            return true;
        }
    }

    public boolean addData(DataItem data) {
        for (Sheet sheet : sheets) {
            if (!sheet.containsData(data)) {
                sheet.addData(data);
                return true;
            }
        }
        return false;
    }

    public void copy(DataItem data) {
        clipboard.setData(data);
    }

    public void paste(Sheet target) {
        if (clipboard != null && !clipboard.isEmpty()) {
            target.addData(clipboard.getData());
        }
    }

    public void run() {
        System.out.println("Document is running");
    }
}

 class Clipboard {
    private DataItem data;

public Clipboard() {
    }
    public void setData(DataItem data) {
        this.data = data;
    }

    public boolean isEmpty() {
        return data == null;
    }

    public DataItem getData() {
        return data;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:37:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:95: 错误: 类重复: Text
 class Text extends DataItem {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:18: 错误: 此处不需要接口
 class Circle extends GeoObject {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:60: 错误: 此处不需要接口
 class Rectangle extends GeoObject {
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:29: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:34: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:37: 错误: 找不到符号
        if (obj == null || getClass() != obj.getClass()) return false;
                           ^
  符号:   方法 getClass()
  位置: 类 Circle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:39: 错误: 找不到符号
        return Objects.equals(radius, other.radius) &&
               ^
  符号:   变量 Objects
  位置: 类 Circle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:40: 错误: 找不到符号
                Objects.equals(centerX, other.centerX) &&
                ^
  符号:   变量 Objects
  位置: 类 Circle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:41: 错误: 找不到符号
                Objects.equals(centerY, other.centerY);
                ^
  符号:   变量 Objects
  位置: 类 Circle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:44: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:46: 错误: 找不到符号
        return Objects.hash(radius, centerX, centerY);
               ^
  符号:   变量 Objects
  位置: 类 Circle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:49: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:51: 错误: 不兼容的类型: Circle无法转换为GeoObject
        return this;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:54: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:73: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:78: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:81: 错误: 找不到符号
        if (obj == null || getClass() != obj.getClass()) return false;
                           ^
  符号:   方法 getClass()
  位置: 类 Rectangle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:83: 错误: 找不到符号
        return Objects.equals(width, other.width) &&
               ^
  符号:   变量 Objects
  位置: 类 Rectangle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:84: 错误: 找不到符号
                Objects.equals(height, other.height) &&
                ^
  符号:   变量 Objects
  位置: 类 Rectangle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:85: 错误: 找不到符号
                Objects.equals(centerX, other.centerX) &&
                ^
  符号:   变量 Objects
  位置: 类 Rectangle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:86: 错误: 找不到符号
                Objects.equals(centerY, other.centerY);
                ^
  符号:   变量 Objects
  位置: 类 Rectangle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:89: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:91: 错误: 找不到符号
        return Objects.hash(width, height, centerX, centerY);
               ^
  符号:   变量 Objects
  位置: 类 Rectangle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:121: 错误: Sheet不是抽象的, 并且未覆盖Runnable中的抽象方法run()
 class Sheet implements Runnable {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:146: 错误: 找不到符号
            items = Arrays.copyOfRange(items, 0, index);
                    ^
  符号:   变量 Arrays
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:147: 错误: 找不到符号
            target.items.add(data);
                        ^
  符号:   方法 add(DataItem)
  位置: 类型为DataItem[]的变量 items
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:148: 错误: 找不到符号
            target.items = Arrays.copyOfRange(target.items, 0, target.items.length - 1);
                           ^
  符号:   变量 Arrays
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:150: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:154: 错误: 找不到符号
        clipboard.setData(data);
        ^
  符号:   变量 clipboard
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:158: 错误: 找不到符号
public Text() {
        }
        if (clipboard != null && !clipboard.isEmpty()) {
            ^
  符号:   变量 clipboard
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:158: 错误: 找不到符号
        if (clipboard != null && !clipboard.isEmpty()) {
                                  ^
  符号:   变量 clipboard
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:159: 错误: 找不到符号
            target.addData(clipboard.getData());
                           ^
  符号:   变量 clipboard
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:167: 错误: 找不到符号
        Sheet sheet = sheets.pop();
                            ^
  符号:   方法 pop()
  位置: 类型为List<Sheet>的变量 sheets
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample1\src\FJC.java:205: 错误: 找不到符号
            if (!sheet.containsData(data)) {
                      ^
  符号:   方法 containsData(DataItem)
  位置: 类型为Sheet的变量 sheet
34 个错误
=== END COMPILE LOG ===*/
误
=== END COMPILE LOG ===*/
 个错误
=== END COMPILE LOG ===*/

=== END COMPILE LOG ===*/
