import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document that contains multiple sheets.
 */
 class Document {
    private List<Sheet> sheets;
    private List<Data> clipboard;

    public Document() {
        this.sheets = new ArrayList<>();
        this.clipboard = new ArrayList<>();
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
        if (sheet == null || sheets.size() == 1) {
            return false;
        }
        return sheets.remove(sheet);
    }

    // Getters and Setters
    public List<Sheet> getSheets() {
        return sheets;
    }

    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
    }

    public List<Data> getClipboard() {
        return clipboard;
    }

    public void setClipboard(List<Data> clipboard) {
        this.clipboard = clipboard;
    }
}

/**
 * Represents a sheet in the document that can contain data.
 */
 class Sheet {
    private List<Data> data;

    public Sheet() {
        this.data = new ArrayList<>();
    }

    /**
     * Adds data to the sheet.
     * @param data The data to add.
     * @return true if the data is added successfully, false otherwise.
     */
    public boolean addData(Data data) {
        if (data == null || dataExists(data)) {
            return false;
        }
        data.add(this);
        return data.add(data);
    }

    /**
     * Moves data from one sheet to another.
     * @param data The data to move.
     * @param targetSheet The target sheet to move the data to.
     * @return true if the data is moved successfully, false otherwise.
     */
    public boolean moveData(Data data, Sheet targetSheet) {
        if (data == null || !dataExists(data) || targetSheet == null) {
            return false;
        }
        data.remove(this);
        return targetSheet.addData(data);
    }

    /**
     * Selects and copies a data object.
     * @param data The data to copy.
     * @return true if the copy operation succeeds, false otherwise.
     */
    public boolean selectCopyData(Data data) {
        if (data == null || !dataExists(data)) {
            return false;
        }
        clipboard.clear();
        clipboard.add(data.copy());
        return true;
    }

    /**
     * Pastes the copied data into a target sheet.
     * @param targetSheet The target sheet to paste the data into.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteData(Sheet targetSheet) {
        if (targetSheet == null || clipboard.isEmpty()) {
            return false;
        }
        Data data = clipboard.get(0);
        return targetSheet.addData(data.copy());
    }

    private boolean dataExists(Data data) {
        return data != null && data.getSheet() == this;
    }

    // Getters and Setters
    public List<Data> getData() {
        return data;
    }

    public void setData(List<Data> data) {
        this.data = data;
    }
}

/**
 * Represents the base class for all data objects.
 */
public abstract class Data {
    private Sheet sheet;

public Data() {
    }
    public Data(Sheet sheet) {
        this.sheet = sheet;
    }

    /**
     * Copies the data object.
     * @return A copy of the data object.
     */
    public abstract Data copy();

    /**
     * Pastes the data object into another sheet.
     * @param data The data to paste.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public abstract boolean paste(Data data);

    // Getters and Setters
    public Sheet getSheet() {
        return sheet;
    }

    public void setSheet(Sheet sheet) {
        this.sheet = sheet;
    }
}

/**
 * Represents a circle as a data object.
 */
 class Circle extends Data {
    private double radius;

public Circle() {
    }
    public Circle(double radius, Sheet sheet) {
        super(sheet);
        this.radius = radius;
    }

    @Override
    public Data copy() {
        return new Circle(radius, null);
    }

    @Override
    public boolean paste(Data data) {
        if (data instanceof Circle) {
            Circle circle = (Circle) data;
            circle.setSheet(this.getSheet());
            return true;
        }
        return false;
    }

    // Getters and Setters
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}

/**
 * Represents a rectangle as a data object.
 */
 class Rectangle extends Data {
    private double width;
    private double height;

public Rectangle() {
    }
    public Rectangle(double width, double height, Sheet sheet) {
        super(sheet);
        this.width = width;
        this.height = height;
    }

    @Override
    public Data copy() {
        return new Rectangle(width, height, null);
    }

    @Override
    public boolean paste(Data data) {
        if (data instanceof Rectangle) {
            Rectangle rectangle = (Rectangle) data;
            rectangle.setSheet(this.getSheet());
            return true;
        }
        return false;
    }

    // Getters and Setters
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

/**
 * Represents text as a data object.
 */
 class Text extends Data {
    private String content;

public Text() {
    }
    public Text(String content, Sheet sheet) {
        super(sheet);
        this.content = content;
    }

    @Override
    public Data copy() {
        return new Text(content, null);
    }

    @Override
    public boolean paste(Data data) {
        if (data instanceof Text) {
            Text text = (Text) data;
            text.setSheet(this.getSheet());
            return true;
        }
        return false;
    }

    // Getters and Setters
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:41:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:139: 错误: 类 Data 是公共的, 应在名为 Data.java 的文件中声明
public abstract class Data {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:77: 错误: 找不到符号
        data.add(this);
            ^
  符号:   方法 add(Sheet)
  位置: 类型为Data的变量 data
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:78: 错误: 找不到符号
        return data.add(data);
                   ^
  符号:   方法 add(Data)
  位置: 类型为Data的变量 data
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:91: 错误: 找不到符号
        data.remove(this);
            ^
  符号:   方法 remove(Sheet)
  位置: 类型为Data的变量 data
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:104: 错误: 找不到符号
        clipboard.clear();
        ^
  符号:   变量 clipboard
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:105: 错误: 找不到符号
        clipboard.add(data.copy());
        ^
  符号:   变量 clipboard
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:115: 错误: 找不到符号
public Data() {
        }
        if (targetSheet == null || clipboard.isEmpty()) {
                                   ^
  符号:   变量 clipboard
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample4\src\FJC.java:118: 错误: 找不到符号
        Data data = clipboard.get(0);
                    ^
  符号:   变量 clipboard
  位置: 类 Sheet
8 个错误
=== END COMPILE LOG ===*/
