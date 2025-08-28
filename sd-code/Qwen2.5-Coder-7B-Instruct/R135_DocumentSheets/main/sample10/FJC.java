/**
 * Represents a geometric object in a sheet.
 */
public abstract class GeoObject {
    private String type;
    private boolean selected;

    /**
     * Constructor for GeoObject.
     * @param type The type of the geo object.
     */
public GeoObject() {
        this.selected = false;
    }
    public GeoObject(String type) {
        this.type = type;
        this.selected = false;
    }

    /**
     * Gets the type of the geo object.
     * @return The type of the geo object.
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the type of the geo object.
     * @param type The type of the geo object.
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Checks if the geo object is selected.
     * @return True if the geo object is selected, false otherwise.
     */
    public boolean isSelected() {
        return selected;
    }

    /**
     * Sets the selected status of the geo object.
     * @param selected True if the geo object is selected, false otherwise.
     */
    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    /**
     * Selects the geo object.
     */
    public void select() {
        this.selected = true;
    }

    /**
     * Copies the selected geo object.
     * @param clipboard The clipboard to store the copied object.
     * @return True if the copy operation succeeds, false otherwise.
     */
    public boolean copy(GeoObject clipboard) {
        if (this.selected) {
            clipboard.setSelected(true);
            clipboard.setType(this.type);
            return true;
        }
        return false;
    }

    /**
     * Moves the geo object to another sheet.
     * @param targetSheet The target sheet to move the geo object to.
     * @return True if the move operation succeeds, false otherwise.
     */
    public boolean move(Sheet targetSheet) {
        if (targetSheet.addData(this)) {
            return true;
        }
        return false;
    }
}

/**
 * Represents a circle geo object.
 */
 class Circle extends GeoObject {
    public Circle() {
        super("circle");
    }
}

/**
 * Represents a rectangle geo object.
 */
 class Rectangle extends GeoObject {
    public Rectangle() {
        super("rectangle");
    }
}

/**
 * Represents text in a sheet.
 */
 class Text {
    private String content;

    /**
     * Constructor for Text.
     * @param content The content of the text.
     */
public Text() {
    }
    public Text(String content) {
        this.content = content;
    }

    /**
     * Gets the content of the text.
     * @return The content of the text.
     */
    public String getContent() {
        return content;
    }

    /**
     * Sets the content of the text.
     * @param content The content of the text.
     */
    public void setContent(String content) {
        this.content = content;
    }
}

/**
 * Represents a sheet in a document.
 */
 class Sheet {
    private List<GeoObject> geoObjects;
    private Text text;

    /**
     * Constructor for Sheet.
     */
    public Sheet() {
        this.geoObjects = new ArrayList<>();
        this.text = null;
    }

    /**
     * Adds a geo object to the sheet.
     * @param geoObject The geo object to add.
     * @return True if the geo object is added successfully, false otherwise.
     */
    public boolean addData(GeoObject geoObject) {
        if (!geoObjects.contains(geoObject)) {
            geoObjects.add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Adds text to the sheet.
     * @param text The text to add.
     * @return True if the text is added successfully, false otherwise.
     */
    public boolean addData(Text text) {
        if (this.text == null) {
            this.text = text;
            return true;
        }
        return false;
    }

    /**
     * Removes a geo object from the sheet.
     * @param geoObject The geo object to remove.
     * @return True if the geo object is removed successfully, false otherwise.
     */
    public boolean removeData(GeoObject geoObject) {
        if (geoObjects.contains(geoObject)) {
            geoObjects.remove(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Removes text from the sheet.
     * @return True if the text is removed successfully, false otherwise.
     */
    public boolean removeData(Text text) {
        if (this.text != null) {
            this.text = null;
            return true;
        }
        return false;
    }

    /**
     * Moves a geo object from this sheet to another sheet.
     * @param geoObject The geo object to move.
     * @param targetSheet The target sheet to move the geo object to.
     * @return True if the move operation succeeds, false otherwise.
     */
    public boolean moveData(GeoObject geoObject, Sheet targetSheet) {
        if (geoObjects.contains(geoObject) && targetSheet.addData(geoObject)) {
            geoObjects.remove(geoObject);
            return true;
        }
        return false;
    }
}

/**
 * Represents a document with multiple sheets.
 */
 class Document {
    private List<Sheet> sheets;
    private GeoObject clipboard;

    /**
     * Constructor for Document.
     */
    public Document() {
        this.sheets = new ArrayList<>();
        this.clipboard = null;
    }

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
     * @return True if the sheet is added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (!sheets.contains(sheet) && sheets.size() < Integer.MAX_VALUE) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to remove.
     * @return True if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.contains(sheet) && sheets.size() > 1) {
            sheets.remove(sheet);
            return true;
        }
        return false;
    }

    /**
     * Adds a geo object to a specific sheet.
     * @param sheet The sheet to add the geo object to.
     * @param geoObject The geo object to add.
     * @return True if the geo object is added successfully, false otherwise.
     */
    public boolean addData(Sheet sheet, GeoObject geoObject) {
        if (sheets.contains(sheet)) {
            return sheet.addData(geoObject);
        }
        return false;
    }

    /**
     * Adds text to a specific sheet.
     * @param sheet The sheet to add the text to.
     * @param text The text to add.
     * @return True if the text is added successfully, false otherwise.
     */
    public boolean addData(Sheet sheet, Text text) {
        if (sheets.contains(sheet)) {
            return sheet.addData(text);
        }
        return false;
    }

    /**
     * Moves a geo object from one sheet to another sheet.
     * @param sourceSheet The source sheet to move the geo object from.
     * @param geoObject The geo object to move.
     * @param targetSheet The target sheet to move the geo object to.
     * @return True if the move operation succeeds, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, GeoObject geoObject, Sheet targetSheet) {
        if (sheets.contains(sourceSheet) && sheets.contains(targetSheet)) {
            return sourceSheet.moveData(geoObject, targetSheet);
        }
        return false;
    }

    /**
     * Selects and copies a geo object from a sheet.
     * @param sheet The sheet to select and copy the geo object from.
     * @param geoObject The geo object to copy.
     * @return True if the copy operation succeeds, false otherwise.
     */
    public boolean copy(GeoObject geoObject) {
        if (geoObjects.contains(geoObject)) {
            clipboard = new GeoObject(geoObject.getType());
            clipboard.setSelected(true);
            return true;
        }
        return false;
    }

    /**
     * Pastes a geo object into an existing target sheet.
     * @param targetSheet The target sheet to paste the geo object into.
     * @return True if the paste operation succeeds, false otherwise.
     */
    public boolean paste(Sheet targetSheet) {
        if (clipboard != null && sheets.contains(targetSheet)) {
            return targetSheet.addData(clipboard);
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:41:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample10\src\FJC.java:4: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample10\src\FJC.java:136: 错误: 找不到符号
    private List<GeoObject> geoObjects;
            ^
  符号:   类 List
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample10\src\FJC.java:217: 错误: 找不到符号
    private List<Sheet> sheets;
            ^
  符号:   类 List
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample10\src\FJC.java:143: 错误: 找不到符号
        this.geoObjects = new ArrayList<>();
                              ^
  符号:   类 ArrayList
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample10\src\FJC.java:224: 错误: 找不到符号
        this.sheets = new ArrayList<>();
                          ^
  符号:   类 ArrayList
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample10\src\FJC.java:301: 错误: 找不到符号
public GeoObject() {
        }
        if (geoObjects.contains(geoObject)) {
            ^
  符号:   变量 geoObjects
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample10\src\FJC.java:302: 错误: GeoObject是抽象的; 无法实例化
            clipboard = new GeoObject(geoObject.getType());
                        ^
7 个错误
=== END COMPILE LOG ===*/
