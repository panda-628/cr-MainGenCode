/**
 * Represents a document composed of multiple sheets.
 */
 class Document {
    private List<Sheet> sheets;

    /**
     * Constructs a new document with an empty list of sheets.
     */
    public Document() {
        this.sheets = new ArrayList<>();
    }

    /**
     * Gets the list of sheets in the document.
     * @return The list of sheets.
     */
    public List<Sheet> getSheets() {
        return sheets;
    }

    /**
     * Sets the list of sheets in the document.
     * @param sheets The new list of sheets.
     */
    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
    }

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to add.
     * @return true if the sheet was added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet == null) {
            return false;
        }
        if (!this.sheets.contains(sheet)) {
            this.sheets.add(sheet);
            return true;
        }
        return false;
    }

    /**
     * Removes a sheet from the document. The document must contain at least one sheet;
     * the last remaining sheet cannot be removed.
     * @param sheet The sheet to remove.
     * @return true if the sheet was removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheet == null) {
            return false;
        }
        if (this.sheets.size() == 1) {
            return false;
        }
        return this.sheets.remove(sheet);
    }

    /**
     * Moves a geo object from one sheet to another within the document.
     * @param data The geo object to move.
     * @param sourceSheet The source sheet containing the data.
     * @param targetSheet The target sheet to move the data to.
     * @return true if the move was successful, false otherwise.
     */
    public boolean moveData(GeoObject data, Sheet sourceSheet, Sheet targetSheet) {
        if (data == null || sourceSheet == null || targetSheet == null) {
            return false;
        }
        if (sourceSheet.equals(targetSheet)) {
            return false;
        }
        if (!this.sheets.contains(sourceSheet) || !this.sheets.contains(targetSheet)) {
            return false;
        }
        if (!sourceSheet.getData().contains(data)) {
            return false;
        }

        // Remove from source
        if (!sourceSheet.removeData(data)) {
            return false;
        }

        // Add to target
        if (!targetSheet.addData(data)) {
            // Restore to source if addition fails
            sourceSheet.addData(data);
            return false;
        }
        return true;
    }
}

/**
 * Represents a sheet in the document, containing data such as geo objects and text.
 */
 class Sheet {
    private List<Data> data;

    /**
     * Constructs a new sheet with an empty list of data.
     */
    public Sheet() {
        this.data = new ArrayList<>();
    }

    /**
     * Gets the list of data items in the sheet.
     * @return The list of data items.
     */
    public List<Data> getData() {
        return data;
    }

    /**
     * Sets the list of data items in the sheet.
     * @param data The new list of data items.
     */
    public void setData(List<Data> data) {
        this.data = data;
    }

    /**
     * Adds a data item (GeoObject or Text) to the sheet.
     * @param dataItem The data item to add.
     * @return true if the data was added successfully, false otherwise.
     */
    public boolean addData(Data dataItem) {
        if (dataItem == null) {
            return false;
        }
        if (!this.data.contains(dataItem)) {
            this.data.add(dataItem);
            return true;
        }
        return false;
    }

    /**
     * Removes a data item from the sheet.
     * @param dataItem The data item to remove.
     * @return true if the data item was removed successfully, false otherwise.
     */
    public boolean removeData(Data dataItem) {
        return this.data.remove(dataItem);
    }

    /**
     * Copies a selected geo object from the sheet to the clipboard.
     * Only the selected geo object can be copied.
     * @param geoObject The geo object to copy.
     * @return true if the copy operation succeeded, false otherwise.
     */
    public boolean copyGeoObject(GeoObject geoObject) {
        if (geoObject == null) {
            return false;
        }
        if (!geoObject.isSelected()) {
            return false;
        }
        try {
            GeoObject copied = geoObject.clone();
            Clipboard.getInstance().setCopiedObject(copied);
            return true;
        } catch (CloneNotSupportedException e) {
            return false;
        }
    }

    /**
     * Pastes the geo object from the clipboard into this sheet.
     * @return true if the paste operation succeeded, false otherwise.
     */
    public boolean pasteGeoObject() {
        GeoObject copied = Clipboard.getInstance().getCopiedObject();
        if (copied == null) {
            return false;
        }
        return this.addData(copied);
    }
}

/**
 * Interface for geo objects that can be placed on a sheet.
 * Implements the Cloneable interface to support copying.
 */
 interface GeoObject extends Data, Cloneable {
    /**
     * Selects this geo object.
     */
    void select();

    /**
     * Deselects this geo object.
     */
    void deselect();

    /**
     * Checks if this geo object is selected.
     * @return true if selected, false otherwise.
     */
    boolean isSelected();
}

/**
 * Represents a circle geo object.
 */
 class Circle implements GeoObject {
    private boolean selected;

    public Circle() {
        this.selected = false;
    }

    public void select() {
        this.selected = true;
    }

    public void deselect() {
        this.selected = false;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public Circle clone() throws CloneNotSupportedException {
        Circle copy = (Circle) super.clone();
        return copy;
    }
}

/**
 * Represents a rectangle geo object.
 */
 class Rectangle implements GeoObject {
    private boolean selected;

    public Rectangle() {
        this.selected = false;
    }

    public void select() {
        this.selected = true;
    }

    public void deselect() {
        this.selected = false;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public Rectangle clone() throws CloneNotSupportedException {
        Rectangle copy = (Rectangle) super.clone();
        return copy;
    }
}

/**
 * Represents text data on a sheet.
 */
 class Text implements Data {
    private String content;

public Text() {
    }
    public Text(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}

/**
 * Singleton class representing the clipboard to store copied geo objects.
 */
 class Clipboard {
    private static Clipboard instance;
    private GeoObject copiedObject;

    private Clipboard() {}

    public static Clipboard getInstance() {
        if (instance == null) {
            instance = new Clipboard();
        }
        return instance;
    }

    public void setCopiedObject(GeoObject obj) {
        this.copiedObject = obj;
    }

    public GeoObject getCopiedObject() {
        return this.copiedObject;
    }
}

/**
 * Marker interface for data items that can be placed on a sheet.
 */
interface Data {}
/*=== COMPILE LOG ===
2025-06-29 20:11:09
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample4\src\FJC.java:5: 错误: 找不到符号
    private List<Sheet> sheets;
            ^
  符号:   类 List
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample4\src\FJC.java:18: 错误: 找不到符号
    public List<Sheet> getSheets() {
           ^
  符号:   类 List
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample4\src\FJC.java:26: 错误: 找不到符号
    public void setSheets(List<Sheet> sheets) {
                          ^
  符号:   类 List
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample4\src\FJC.java:102: 错误: 找不到符号
    private List<Data> data;
            ^
  符号:   类 List
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample4\src\FJC.java:115: 错误: 找不到符号
    public List<Data> getData() {
           ^
  符号:   类 List
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample4\src\FJC.java:123: 错误: 找不到符号
    public void setData(List<Data> data) {
                        ^
  符号:   类 List
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample4\src\FJC.java:11: 错误: 找不到符号
        this.sheets = new ArrayList<>();
                          ^
  符号:   类 ArrayList
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample4\src\FJC.java:108: 错误: 找不到符号
        this.data = new ArrayList<>();
                        ^
  符号:   类 ArrayList
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample4\src\FJC.java:166: 错误: 找不到符号
            GeoObject copied = geoObject.clone();
                                        ^
  符号:   方法 clone()
  位置: 类型为GeoObject的变量 geoObject
9 个错误
=== END COMPILE LOG ===*/
