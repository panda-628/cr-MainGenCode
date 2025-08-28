// Define the GeoType enum
enum GeoType {
    CIRCLE,
    RECTANGLE
}

// Data interface
interface Data {
}

// GeoObject class
class GeoObject implements Data {
    private boolean selected;
    private GeoType type;
    private String id;

    /**
     * Constructs a new GeoObject with the given ID and type.
     * @param id The unique identifier for this GeoObject.
     * @param type The type of this GeoObject (CIRCLE or RECTANGLE).
     */
public GeoObject() {
        this.selected = false;
    }
    public GeoObject(String id, GeoType type) {
        this.id = id;
        this.type = type;
        this.selected = false;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    public GeoType getType() {
        return type;
    }

    public void setType(GeoType type) {
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof GeoObject)) return false;
        GeoObject geo = (GeoObject) obj;
        return this.id.equals(geo.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}

// Text class
class Text implements Data {
    private String content;

    /**
     * Constructs a new Text object with the given content.
     * @param content The text content.
     */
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Text)) return false;
        Text text = (Text) obj;
        return this.content.equals(text.content);
    }

    @Override
    public int hashCode() {
        return content.hashCode();
    }
}

// Sheet class
class Sheet {
    private List<Data> data;
    private Document parentDocument;
    private GeoObject selectedGeoObject;

    /**
     * Constructs a new Sheet associated with the given Document.
     * @param document The Document this Sheet belongs to.
     */
public Sheet() {
        this.data = new ArrayList<>();
        this.selectedGeoObject = null;
    }
    public Sheet(Document document) {
        this.parentDocument = document;
        this.data = new ArrayList<>();
        this.selectedGeoObject = null;
    }

    /**
     * Adds data to this sheet if it is not already present.
     * @param data The Data object to add.
     * @return true if the data was added successfully, false otherwise.
     */
    public boolean addData(Data data) {
        if (!this.data.contains(data)) {
            this.data.add(data);
            return true;
        }
        return false;
    }

    /**
     * Removes the specified data from this sheet.
     * @param data The Data object to remove.
     * @return true if the data was removed, false otherwise.
     */
    public boolean removeData(Data data) {
        return this.data.remove(data);
    }

    /**
     * Selects the specified GeoObject in this sheet.
     * @param geo The GeoObject to select.
     */
    public void selectGeoObject(GeoObject geo) {
        if (this.data.contains(geo)) {
            this.selectedGeoObject = geo;
            geo.setSelected(true);
        }
    }

    /**
     * Deselects the specified GeoObject in this sheet.
     * @param geo The GeoObject to deselect.
     */
    public void deselectGeoObject(GeoObject geo) {
        if (this.selectedGeoObject == geo) {
            this.selectedGeoObject = null;
            geo.setSelected(false);
        }
    }

    /**
     * Copies the selected GeoObject in this sheet to the clipboard.
     * @return true if the copy operation was successful, false otherwise.
     */
    public boolean copySelectedGeoObject() {
        if (this.selectedGeoObject != null) {
            this.parentDocument.setCopiedGeoObject(this.selectedGeoObject);
            return true;
        }
        return false;
    }

    /**
     * Pastes the GeoObject from the clipboard into this sheet.
     * @return true if the paste operation was successful, false otherwise.
     */
    public boolean pasteGeoObject() {
        GeoObject copied = this.parentDocument.getCopiedGeoObject();
        if (copied != null) {
            return this.addData(copied);
        }
        return false;
    }

    /**
     * Gets the parent Document of this Sheet.
     * @return The parent Document.
     */
    public Document getParentDocument() {
        return parentDocument;
    }
}

// Document class
class Document {
    private List<Sheet> sheets;
    private GeoObject copiedGeoObject;

    /**
     * Constructs a new Document with an empty list of sheets.
     */
    public Document() {
        this.sheets = new ArrayList<>();
        this.copiedGeoObject = null;
    }

    /**
     * Adds a sheet to this Document if it is not already present.
     * @param sheet The Sheet to add.
     * @return true if the sheet was added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (!sheets.contains(sheet)) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    /**
     * Removes the specified sheet from this Document if it is not the last remaining sheet.
     * @param sheet The Sheet to remove.
     * @return true if the sheet was removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() == 1) {
            return false;
        }
        return sheets.remove(sheet);
    }

    /**
     * Moves a GeoObject from the source sheet to the target sheet.
     * @param geo The GeoObject to move.
     * @param sourceSheet The source Sheet.
     * @param targetSheet The target Sheet.
     * @return true if the move was successful, false otherwise.
     */
    public boolean moveGeoObject(GeoObject geo, Sheet sourceSheet, Sheet targetSheet) {
        if (sourceSheet.getData().contains(geo)) {
            sourceSheet.removeData(geo);
            targetSheet.addData(geo);
            return true;
        }
        return false;
    }

    /**
     * Sets the copied GeoObject in the clipboard.
     * @param geo The GeoObject to copy.
     */
    void setCopiedGeoObject(GeoObject geo) {
        this.copiedGeoObject = geo;
    }

    /**
     * Gets the copied GeoObject from the clipboard.
     * @return The copied GeoObject, or null if none is copied.
     */
    GeoObject getCopiedGeoObject() {
        return copiedGeoObject;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:11:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample3\src\FJC.java:102: 错误: 找不到符号
    private List<Data> data;
            ^
  符号:   类 List
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample3\src\FJC.java:195: 错误: 找不到符号
    private List<Sheet> sheets;
            ^
  符号:   类 List
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample3\src\FJC.java:112: 错误: 找不到符号
        this.data = new ArrayList<>();
                        ^
  符号:   类 ArrayList
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample3\src\FJC.java:202: 错误: 找不到符号
        this.sheets = new ArrayList<>();
                          ^
  符号:   类 ArrayList
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R135_DocumentSheets_sample3\src\FJC.java:239: 错误: 找不到符号
        if (sourceSheet.getData().contains(geo)) {
                       ^
  符号:   方法 getData()
  位置: 类型为Sheet的变量 sourceSheet
5 个错误
=== END COMPILE LOG ===*/
