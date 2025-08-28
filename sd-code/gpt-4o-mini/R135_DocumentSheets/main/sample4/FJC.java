import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document that contains multiple sheets.
 */
class Document {
    private List<Sheet> sheets = new ArrayList<>();

    /**
     * Adds a sheet to the document.
     * @return true if the sheet is added successfully, false otherwise.
     */
public Document() {
    }
    public boolean addSheet() {
        return sheets.add(new Sheet());
    }

    /**
     * Removes a sheet from the document.
     * @return true if the sheet is removed successfully, false otherwise.
     * @throws IllegalStateException if attempting to remove the last remaining sheet.
     */
    public boolean removeSheet() {
        if (sheets.size() <= 1) {
            throw new IllegalStateException("Cannot remove the last remaining sheet.");
        }
        return sheets.remove(sheets.size() - 1);
    }

    public List<Sheet> getSheets() {
        return sheets;
    }

    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
    }
}

/**
 * Represents a sheet that can contain geo objects and text.
 */
class Sheet {
    private List<GeoObject> geoObjects = new ArrayList<>();
    private List<String> texts = new ArrayList<>();

    /**
     * Adds a geo object or text to the sheet.
     * @param geoObject the geo object to add.
     * @return true if the item is added successfully, false otherwise.
     */
public Sheet() {
    }
    public boolean addData(GeoObject geoObject) {
        if (!geoObjects.contains(geoObject)) {
            return geoObjects.add(geoObject);
        }
        return false;
    }

    /**
     * Adds text to the sheet.
     * @param text the text to add.
     * @return true if the text is added successfully, false otherwise.
     */
    public boolean addText(String text) {
        if (!texts.contains(text)) {
            return texts.add(text);
        }
        return false;
    }

    /**
     * Moves a geo object to another sheet.
     * @param geoObject the geo object to move.
     * @param targetSheet the sheet to move to.
     * @return true if the item is moved successfully, false otherwise.
     */
    public boolean moveGeoObject(GeoObject geoObject, Sheet targetSheet) {
        if (geoObjects.contains(geoObject) && targetSheet.addData(geoObject)) {
            geoObjects.remove(geoObject);
            return true;
        }
        return false;
    }

    public List<GeoObject> getGeoObjects() {
        return geoObjects;
    }

    public void setGeoObjects(List<GeoObject> geoObjects) {
        this.geoObjects = geoObjects;
    }

    public List<String> getTexts() {
        return texts;
    }

    public void setTexts(List<String> texts) {
        this.texts = texts;
    }
}

/**
 * Abstract class representing a geometric object.
 */
abstract class GeoObject {
    private boolean selected;

public GeoObject() {
    }
    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    public abstract String getType();
}

/**
 * Represents a circle geo object.
 */
class Circle extends GeoObject {
    @Override
public Circle() {
    }
    public String getType() {
        return "Circle";
    }
}

/**
 * Represents a rectangle geo object.
 */
class Rectangle extends GeoObject {
    @Override
public Rectangle() {
    }
    public String getType() {
        return "Rectangle";
    }
}

/**
 * Represents a clipboard that temporarily holds a copied geo object.
 */
class Clipboard {
    private GeoObject copiedObject;

    /**
     * Copies the selected geo object to the clipboard.
     * @param geoObject the geo object to copy.
     * @return true if the copy operation succeeds, false otherwise.
     */
public Clipboard() {
    }
    public boolean copy(GeoObject geoObject) {
        if (geoObject.isSelected()) {
            this.copiedObject = geoObject;
            return true;
        }
        return false;
    }

    /**
     * Pastes the copied geo object into the target sheet.
     * @param targetSheet the sheet to paste into.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean paste(Sheet targetSheet) {
        if (copiedObject != null) {
            return targetSheet.addData(copiedObject);
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:32:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R135_DocumentSheets_sample4\src\FJC.java:27: 错误: 不兼容的类型: Sheet无法转换为boolean
        return sheets.remove(sheets.size() - 1);
                            ^
1 个错误
=== END COMPILE LOG ===*/
