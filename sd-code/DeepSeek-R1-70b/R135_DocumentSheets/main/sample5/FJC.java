import java.util.ArrayList;
import java.util.List;

// Represents a GeoObject with type and selection status
class GeoObject {
    private String type;
    private boolean selected;
    
public GeoObject() {
        this.selected = false;
    }
    public GeoObject(String type) {
        this.type = type;
        this.selected = false;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }
}

// Represents a Text object
class Text {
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

// Manages the clipboard for copying/pasting
class Clipboard {
    private static GeoObject copiedObject;

public Clipboard() {
    }
    public static void setCopiedObject(GeoObject obj) {
        copiedObject = obj;
    }

    public static GeoObject getCopiedObject() {
        return copiedObject;
    }

    public static void clear() {
        copiedObject = null;
    }
}

// Represents a Sheet containing GeoObjects and Text
class Sheet {
    private List<GeoObject> geoObjects;
    private List<Text> texts;
    private GeoObject selectedGeoObject;

    public Sheet() {
        this.geoObjects = new ArrayList<>();
        this.texts = new ArrayList<>();
        this.selectedGeoObject = null;
    }

    public List<GeoObject> getGeoObjects() {
        return geoObjects;
    }

    public List<Text> getTexts() {
        return texts;
    }

    public GeoObject getSelectedGeoObject() {
        return selectedGeoObject;
    }

    public void setSelectedGeoObject(GeoObject selectedGeoObject) {
        if (selectedGeoObject != null && this.geoObjects.contains(selectedGeoObject)) {
            this.selectedGeoObject = selectedGeoObject;
        }
    }

    public boolean addGeoObject(GeoObject obj) {
        if (!geoObjects.contains(obj)) {
            geoObjects.add(obj);
            return true;
        }
        return false;
    }

    public boolean addText(Text text) {
        if (!texts.contains(text)) {
            texts.add(text);
            return true;
        }
        return false;
    }

    public boolean removeGeoObject(GeoObject obj) {
        if (geoObjects.contains(obj)) {
            geoObjects.remove(obj);
            return true;
        }
        return false;
    }

    public boolean removeText(Text text) {
        if (texts.contains(text)) {
            texts.remove(text);
            return true;
        }
        return false;
    }

    /**
     * Selects a geo object if it exists in the sheet.
     * @param obj The geo object to select
     * @return True if the object was selected, false otherwise
     */
    public boolean selectGeoObject(GeoObject obj) {
        if (geoObjects.contains(obj)) {
            this.selectedGeoObject = obj;
            obj.setSelected(true);
            return true;
        }
        return false;
    }

    /**
     * Copies the selected geo object to the clipboard.
     * @return True if the copy operation is successful, false otherwise
     */
    public boolean copySelectedGeoObject() {
        if (this.selectedGeoObject != null) {
            Clipboard.setCopiedObject(this.selectedGeoObject);
            return true;
        }
        return false;
    }

    /**
     * Pastes the geo object from the clipboard to this sheet.
     * @return True if paste operation is successful, false otherwise
     */
    public boolean pasteGeoObject() {
        GeoObject obj = Clipboard.getCopiedObject();
        if (obj != null) {
            if (this.addGeoObject(obj)) {
                Clipboard.clear();
                return true;
            }
        }
        return false;
    }
}

// Main Document class managing sheets
 class Document {
    private List<Sheet> sheets;
    private Sheet activeSheet;

    public Document() {
        this.sheets = new ArrayList<>();
        this.activeSheet = null;
    }

    public List<Sheet> getSheets() {
        return sheets;
    }

    public Sheet getActiveSheet() {
        return activeSheet;
    }

    public void setActiveSheet(Sheet sheet) {
        if (sheets.contains(sheet)) {
            this.activeSheet = sheet;
        }
    }

    /**
     * Adds a new sheet to the document.
     * @param sheet The sheet to add
     * @return True if the sheet was added successfully, false otherwise
     */
    public boolean addSheet(Sheet sheet) {
        if (!sheets.contains(sheet)) {
            sheets.add(sheet);
            if (sheets.size() == 1) {
                this.activeSheet = sheet;
            }
            return true;
        }
        return false;
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to remove
     * @return True if the sheet was removed successfully, false otherwise
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() > 1) {
            if (sheets.contains(sheet)) {
                sheets.remove(sheet);
                if (sheet == activeSheet) {
                    if (!sheets.isEmpty()) {
                        this.activeSheet = sheets.get(0);
                    } else {
                        this.activeSheet = null;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /**
     * Moves a geo object from one sheet to another.
     * @param sourceSheet The source sheet containing the object
     * @param targetSheet The target sheet to move the object to
     * @param obj The geo object to move
     * @return True if the move operation is successful, false otherwise
     */
    public boolean moveGeoObject(Sheet sourceSheet, Sheet targetSheet, GeoObject obj) {
        if (sourceSheet.getGeoObjects().contains(obj)) {
            if (sourceSheet.removeGeoObject(obj) && targetSheet.addGeoObject(obj)) {
                return true;
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:28:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
