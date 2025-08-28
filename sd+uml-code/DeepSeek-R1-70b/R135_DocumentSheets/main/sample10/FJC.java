import java.util.ArrayList;
import java.util.List;

class Document {
    private List<Sheet> sheets;
    private GeoObject clipboard;

    public Document() {
        this.sheets = new ArrayList<>();
        this.clipboard = null;
    }

    public boolean addSheet(Sheet sheet) {
        if (!sheets.contains(sheet)) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() <= 1) {
            return false;
        }
        return sheets.remove(sheet);
    }

    public List<Sheet> getSheets() {
        return sheets;
    }

    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
    }

    public GeoObject getClipboard() {
        return clipboard;
    }

    public void setClipboard(GeoObject clipboard) {
        this.clipboard = clipboard;
    }

    /**
     * Selects a geo object in the specified sheet.
     * @param sourceSheet the sheet containing the geo object.
     * @param geoObject the geo object to select.
     * @return true if the geo object was selected successfully, false otherwise.
     */
    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (!sourceSheet.getSelected().contains(geoObject)) {
            sourceSheet.addToSelected(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Moves a geo object from the source sheet to the target sheet.
     * @param sourceSheet the sheet where the geo object is currently located.
     * @param targetSheet the sheet where the geo object will be moved to.
     * @param geoObject the geo object to move.
     * @return true if the move was successful, false otherwise.
     */
    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet.getData().contains(geoObject)) {
            // Remove from sourceSheet's data, selected, and copied lists
            sourceSheet.getData().remove(geoObject);
            if (sourceSheet.getSelected().contains(geoObject)) {
                sourceSheet.getSelected().remove(geoObject);
            }
            if (sourceSheet.getCopied().contains(geoObject)) {
                sourceSheet.getCopied().remove(geoObject);
            }
            // Add to targetSheet's data
            targetSheet.getData().add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Copies a selected geo object to the clipboard.
     * @param sourceSheet the sheet containing the geo object.
     * @param geoObject the geo object to copy.
     * @return true if the copy was successful, false otherwise.
     */
    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.getSelected().contains(geoObject)) {
            // Add to sourceSheet's copied list
            sourceSheet.addToCopied(geoObject);
            // Set clipboard
            setClipboard(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Pastes the clipboard's geo object into the target sheet.
     * @param targetSheet the sheet where the geo object will be pasted.
     * @return true if the paste was successful, false otherwise.
     */
    public boolean pasteGeoObject(Sheet targetSheet) {
        if (getClipboard() != null) {
            GeoObject clipboardObj = getClipboard();
            targetSheet.getData().add(clipboardObj);
            return true;
        }
        return false;
    }
}

class Sheet {
    private List<DataItem> data;
    private List<DataItem> selected;
    private List<DataItem> copied;

    public Sheet() {
        this.data = new ArrayList<>();
        this.selected = new ArrayList<>();
        this.copied = new ArrayList<>();
    }

    public void addData(DataItem dataItem) {
        if (!data.contains(dataItem)) {
            data.add(dataItem);
        }
    }

    public void removeData(DataItem dataItem) {
        data.remove(dataItem);
    }

    public List<DataItem> getData() {
        return data;
    }

    public void setData(List<DataItem> data) {
        this.data = data;
    }

    public List<DataItem> getSelected() {
        return selected;
    }

    public void setSelected(List<DataItem> selected) {
        this.selected = selected;
    }

    public List<DataItem> getCopied() {
        return copied;
    }

    public void setCopied(List<DataItem> copied) {
        this.copied = copied;
    }

    public void addToSelected(DataItem item) {
        if (!selected.contains(item)) {
            selected.add(item);
        }
    }

    public void removeFromSelected(DataItem item) {
        selected.remove(item);
    }

    public void addToCopied(DataItem item) {
        if (!copied.contains(item)) {
            copied.add(item);
        }
    }

    public void removeFromCopied(DataItem item) {
        copied.remove(item);
    }
}

abstract class DataItem {
}

abstract class GeoObject extends DataItem {
}

class Circle extends GeoObject {
}

class Rectangle extends GeoObject {
}

class Text extends DataItem {
    private String text;

    public Text(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:40:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
