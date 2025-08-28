import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a data item in a sheet, which can be either a GeoObject or Text.
 */
 interface Data {}

/**
 * Represents a text content in a sheet.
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
 * Abstract base class for geometric objects. Supports selection and cloning.
 */
public abstract class GeoObject implements Data, Cloneable {
    private boolean selected;

public GeoObject() {
    }
    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    /**
     * Creates and returns a copy of this GeoObject.
     * @return A clone of this GeoObject.
     */
    @Override
    public GeoObject clone() {
        try {
            return (GeoObject) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}

/**
 * Represents a circle geometric object.
 */
 class Circle extends GeoObject {
    // Additional circle-specific attributes can be added here
public Circle() {
    }
}

/**
 * Represents a rectangle geometric object.
 */
 class Rectangle extends GeoObject {
    // Additional rectangle-specific attributes can be added here
public Rectangle() {
    }
}

/**
 * Represents a sheet containing geometric objects and text items.
 */
 class Sheet {
    private Document document;
    private Set<Data> items = new HashSet<>();

public Sheet() {
    }
    public Document getDocument() {
        return document;
    }

    void setDocument(Document document) {
        this.document = document;
    }

    public Set<Data> getItems() {
        return items;
    }

    public void setItems(Set<Data> items) {
        this.items = items;
    }

    /**
     * Adds a data item (geo object or text) to the sheet. 
     * @param data The data item to add.
     * @return true if the data item is added successfully, false if the data is null or already exists in the sheet.
     */
    public boolean addData(Data data) {
        if (data == null) {
            return false;
        }
        if (items.contains(data)) {
            return false;
        }
        items.add(data);
        return true;
    }

    /**
     * Removes a data item from the sheet.
     * @param data The data item to remove.
     * @return true if the data item was removed, false otherwise.
     */
    public boolean removeData(Data data) {
        if (data == null) {
            return false;
        }
        return items.remove(data);
    }

    /**
     * Checks if the sheet contains a specific data item.
     * @param data The data item to check.
     * @return true if the sheet contains the data, false otherwise.
     */
    public boolean contains(Data data) {
        if (data == null) {
            return false;
        }
        return items.contains(data);
    }
}

/**
 * Represents a document composed of multiple sheets and supports clipboard operations.
 */
 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    public Document() {
        sheets.add(new Sheet());
        sheets.get(0).setDocument(this);
    }

    public List<Sheet> getSheets() {
        return sheets;
    }

    public void setSheets(List<Sheet> sheets) {
        if (sheets == null || sheets.isEmpty()) {
            throw new IllegalArgumentException("Document must have at least one sheet");
        }
        for (Sheet sheet : this.sheets) {
            sheet.setDocument(null);
        }
        this.sheets = new ArrayList<>();
        for (Sheet sheet : sheets) {
            if (sheet.getDocument() != null) {
                throw new IllegalArgumentException("Sheet already belongs to a document");
            }
            sheet.setDocument(this);
            this.sheets.add(sheet);
        }
    }

    public GeoObject getClipboard() {
        return clipboard;
    }

    public void setClipboard(GeoObject clipboard) {
        this.clipboard = clipboard;
    }

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to be added.
     * @return true if the sheet is added successfully, false if the sheet is null, already in the document, or already belongs to another document.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet == null) {
            return false;
        }
        if (sheet.getDocument() != null) {
            return false;
        }
        if (sheets.contains(sheet)) {
            return false;
        }
        sheets.add(sheet);
        sheet.setDocument(this);
        return true;
    }

    /**
     * Removes a sheet from the document. The document must contain at least one sheet; the last remaining sheet cannot be removed.
     * @param sheet The sheet to be removed.
     * @return true if the sheet is removed successfully, false if the sheet is not in the document or if it is the last sheet.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheet == null) {
            return false;
        }
        if (sheets.size() <= 1) {
            return false;
        }
        if (!sheets.contains(sheet)) {
            return false;
        }
        sheets.remove(sheet);
        sheet.setDocument(null);
        return true;
    }

    /**
     * Moves a specific geo object from one sheet to another sheet. 
     * The specified geo object must exist in the source sheet and must not exist in the target sheet. 
     * Both sheets must be part of this document.
     * @param obj The geo object to move.
     * @param from The source sheet.
     * @param to The target sheet.
     * @return true if the move is successful, false otherwise.
     */
    public boolean moveGeoObject(GeoObject obj, Sheet from, Sheet to) {
        if (obj == null || from == null || to == null) {
            return false;
        }
        if (from.getDocument() != this || to.getDocument() != this) {
            return false;
        }
        if (!from.contains(obj)) {
            return false;
        }
        if (to.contains(obj)) {
            return false;
        }
        if (from.removeData(obj)) {
            if (to.addData(obj)) {
                return true;
            } else {
                from.addData(obj);
                return false;
            }
        }
        return false;
    }

    /**
     * Copies a selected geo object to the clipboard. Only copies if the geo object is selected.
     * @param obj The geo object to copy.
     * @return true if the copy operation succeeds (stores the object in the clipboard), false if the object is null or not selected.
     */
    public boolean copyGeoObject(GeoObject obj) {
        if (obj == null) {
            return false;
        }
        if (!obj.isSelected()) {
            return false;
        }
        clipboard = obj.clone();
        return true;
    }

    /**
     * Pastes a geo object from the clipboard to the target sheet. 
     * The clipboard must not be empty and the target sheet must be part of this document.
     * @param target The sheet to which the clipboard content is pasted.
     * @return true if the paste operation succeeds, false otherwise.
     */
    public boolean pasteGeoObject(Sheet target) {
        if (clipboard == null) {
            return false;
        }
        if (target == null || target.getDocument() != this) {
            return false;
        }
        GeoObject copy = clipboard.clone();
        return target.addData(copy);
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:41:27
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R135_DocumentSheets_sample8\src\FJC.java:33: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject implements Data, Cloneable {
                ^
1 个错误
=== END COMPILE LOG ===*/
public GeoObject() {
}
