package com.example.document management;

import java.util.ArrayList;
import java.util.List;

 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private String clipboard = null;

public Document() {
    }
    public boolean addSheet(Sheet sheet) {
        if (this.sheets.isEmpty()) {
            this.sheets.add(sheet);
            return true;
        } else {
            return false;
        }
    }

    public boolean removeSheet(Sheet sheet) {
        this.sheets.remove(sheet);
        return true;
    }

    public boolean addData(GeoObject data, Sheet sheet) {
        if (sheet.containsData(data)) {
            return false;
        }
        sheet.addGeoObject(data);
        return true;
    }

    public boolean moveData(GeoObject data, Sheet sourceSheet, Sheet destinationSheet) {
        if (!sourceSheet.containsData(data)) {
            return false;
        }
        sourceSheet.removeGeoObject(data);
        destinationSheet.addGeoObject(data);
        return true;
    }

    public boolean selectGeoObject(GeoObject object, Sheet sheet) {
        object.setSelected(true);
        return true;
    }

    public boolean copyGeoObject(GeoObject object) {
        if (clipboard == null) {
            return false;
        }
        object.CopyToClipboard(clipboard);
        clipboard = null;
        return true;
    }

    public boolean pasteGeoObject(GeoObject object, Sheet destinationSheet) {
        if (clipboard == null || !destinationSheet.containsGeoObject(object)) {
            return false;
        }
        destinationSheet.addGeoObject(object);
        return true;
    }

    private boolean isSelected(GeoObject object) {
        return object.isSelected();
    }

    private void selectData(GeoObject object) {
        object.select();
    }

    private void deselectData(GeoObject object) {
        object.deselect();
    }
}

 class Sheet implements Serializable {
    private List<GeoObject> geoObjects = new ArrayList<>();
    private String text = "";

    public Sheet() {
        this.text = "";
    }

    public boolean containsData(GeoObject data) {
        return data != null && data.isSelected() && data.geoObject == this.geoObjects.stream()
            .anyMatch(g -> g.equals(data));
    }

    public boolean containsGeoObject(GeoObject data) {
        return data != null && data.geoObject == this.geoObjects.stream()
            .anyMatch(g -> g.equals(data));
    }

    public void addGeoObject(GeoObject data) {
        this.geoObjects.add(data);
        return true;
    }

    public boolean removeGeoObject(GeoObject data) {
        this.geoObjects.removeIf(g -> g.equals(data));
        return true;
    }

    public void addText(String text) {
        this.text += text;
        return true;
    }

    public String getText() {
        return this.text;
    }

    public void clearText() {
        this.text = "";
    }
}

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

    public GeoObject(String type, String value) {
        this.type = type;
        this.selected = false;
        this.value = value;
    }

    public String getType() {
        return type;
    }

    public void select() {
        this.selected = true;
    }

    public void deselect() {
        this.selected = false;
    }

    public boolean isSelected() {
        return selected;
    }

    public void selectData(GeoObject object) {
        object.select();
    }

    public void deselectData(GeoObject object) {
        object.deselect();
    }

    public boolean containsData(GeoObject data) {
        return data != null && data.isSelected() && data.type.equals(type) && data.value.equals(value);
    }

    public void copyToClipboard(GeoObject object) {
        clipboard = new GeoObjectCopyReference(object);
    }

    public void pasteFromClipboard(GeoObject clipboardObject) {
        if (clipboard != null && clipboard.isGeoObject()) {
            addGeoObject(clipboardObject);
        }
    }
}

 class GeoObjectCopyReference {
    private GeoObject object;

public GeoObjectCopyReference() {
    }
    public GeoObjectCopyReference(GeoObject object) {
        this.object = object;
    }

    public boolean isGeoObject() {
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:36:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample9\src\FJC.java:1: 错误: 需要';'
package com.example.document management;
                            ^
1 个错误
=== END COMPILE LOG ===*/
