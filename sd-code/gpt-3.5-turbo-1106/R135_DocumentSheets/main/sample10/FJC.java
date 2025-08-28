/**
 * Represents a geo object in the document.
 */
 class GeoObject {
    private String type;

public GeoObject() {
    }
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

/**
 * Represents a sheet in the document.
 */
 class Sheet {
    private List<GeoObject> geoObjects;
    private List<String> text;

public Sheet() {
    }
    public boolean addGeoObject(GeoObject geoObject) {
        // Add the geo object to the sheet
    }

    public boolean removeGeoObject(GeoObject geoObject) {
        // Remove the geo object from the sheet
    }

    public boolean addText(String text) {
        // Add text to the sheet
    }

    public boolean removeText(String text) {
        // Remove text from the sheet
    }
}

/**
 * Represents the document containing multiple sheets.
 */
 class Document {
    private List<Sheet> sheets;

public Document() {
    }
    public boolean addSheet(Sheet sheet) {
        // Add a sheet to the document
    }

    public boolean removeSheet(Sheet sheet) {
        // Remove a sheet from the document
    }

    public boolean addGeoObjectToSheet(GeoObject geoObject, Sheet sheet) {
        // Add a geo object to the specified sheet
    }

    public boolean moveGeoObjectToSheet(GeoObject geoObject, Sheet sourceSheet, Sheet targetSheet) {
        // Move a geo object from one sheet to another
    }

    public boolean selectAndCopyGeoObject(GeoObject geoObject, Sheet sheet) {
        // Select and copy a geo object from a sheet
    }

    public boolean pasteGeoObjectToSheet(Sheet sheet) {
        // Paste a geo object into the specified sheet
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:05:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R135_DocumentSheets_sample10\src\FJC.java:20: 错误: 找不到符号
    private List<GeoObject> geoObjects;
            ^
  符号:   类 List
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R135_DocumentSheets_sample10\src\FJC.java:21: 错误: 找不到符号
    private List<String> text;
            ^
  符号:   类 List
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R135_DocumentSheets_sample10\src\FJC.java:44: 错误: 找不到符号
    private List<Sheet> sheets;
            ^
  符号:   类 List
  位置: 类 Document
3 个错误
=== END COMPILE LOG ===*/
