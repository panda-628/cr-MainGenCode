package document management;

import java.util.*;

 interface GeoObject {
    boolean select();
    boolean isSelected();
    @Override String toString();
}

 interface Text extends GeoObject {
    @Override String getContent();
}

 interface Clipboard {
    void copy(GeoObject geoObject);
    boolean hasCopied(GeoObject geoObject);
    void paste(GeoObject geoObject);
}

 class Document implements {
    private List<Sheet> sheets = new ArrayList<>();

    public boolean addSheet(Sheet sheet) {
        if (sheets.isEmpty()) {
            sheets.add(sheet);
            return true;
        } else {
            return false;
        }
    }

    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() == 1) {
            sheets.remove(sheet);
            return true;
        } else {
            return false;
        }
    }

    public boolean addData(Sheet sheet, GeoObject data) {
        if (sheets.containsSheet(sheet)) {
            if (sheets.get(sheet).data.contains(data)) {
                return false;
            }
            sheets.get(sheet).data.add(data);
            return true;
        } else {
            return false;
        }
    }

    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject data) {
        if (!sourceSheet.isSheet()) {
            return false;
        }
        if (!sourceSheet.getData().contains(data)) {
            return false;
        }
        sourceSheet.getData().remove(data);
        targetSheet.getData().add(data);
        return true;
    }

    public boolean selectGeoObject(Sheet sheet, GeoObject data) {
        if (sheet.isSheet()) {
            if (sheet.getData().contains(data)) {
                data.select();
                return true;
            }
        }
        return false;
    }

    public boolean copyGeoObject(Sheet sheet, GeoObject data) {
        if (sheet.isSheet() && sheet.getData().contains(data)) {
            data.select();
            return true;
        }
        return false;
    }

    public boolean pasteGeoObject(Sheet sheet, GeoObject data) {
        if (clipboard.hasCopied(data)) {
            data.unselect();
            sheet.getData().add(data);
            return true;
        }
        return false;
    }
}

 class Sheet implements {
    private final Map<GeoObject, GeoObject> dataMap = new HashMap<>();
    private final List<GeoObject> dataList = new ArrayList<>();

    public Sheet() {
        this.dataMap = new HashMap<>();
        this.dataList = new ArrayList<>();
    }

    public void addData(GeoObject data) {
        if (dataList.contains(data)) {
            return false;
        }
        dataList.add(data);
        return true;
    }

    public boolean isSheet() {
        return true;
    }

    public boolean getDataContains(GeoObject data) {
        return dataMap.containsKey(data);
    }

    public boolean select(GeoObject data) {
        if (dataList.contains(data)) {
            data.select();
            return true;
        }
        return false;
    }

    public boolean isSelected(GeoObject data) {
        return data != null && data.isSelected();
    }

    public void move(GeoObject data, Sheet targetSheet) {
        if (!isSheet()) {
            return false;
        }
        if (!getDataContains(data)) {
            return false;
        }
        dataMap.remove(data);
        dataList.remove(data);
        targetSheet.dataMap.put(data, data);
        targetSheet.dataList.add(data);
        return true;
    }

    public void selectAndCopy(GeoObject data) {
        if (isSheet() && getDataContains(data)) {
            data.select();
            return true;
        }
        return false;
    }

    public void paste(GeoObject data) {
        if (clipboard.hasCopied(data)) {
            data.unselect();
            dataList.add(data);
            return true;
        }
        return false;
    }

    public String getDataAsString() {
        return String.format("Sheet data: %s", dataList);
    }

    public String getSelectedDataAsString() {
        return String.format("Selected data: %s", dataMap.keySet());
    }
}

 class Clipboard implements {
    private List<GeoObject> clipboardList = new ArrayList<>();

    public void copy(GeoObject geoObject) {
        clipboardList.add(geoObject);
        return true;
    }

    public boolean hasCopied(GeoObject geoObject) {
        return clipboardList.contains(geoObject);
    }

    public void paste(GeoObject geoObject) {
        if (hasCopied(geoObject)) {
            clipboardList.remove(geoObject);
            return true;
        }
        return false;
    }

    public String getClipboardAsString() {
        return String.format("Clipboard: %s", clipboardList);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:36:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample2\src\FJC.java:1: 错误: 需要';'
package document management;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample2\src\FJC.java:21: 错误: 非法的类型开始
 class Document implements {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample2\src\FJC.java:94: 错误: 非法的类型开始
 class Sheet implements {
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample2\src\FJC.java:171: 错误: 非法的类型开始
 class Clipboard implements {
                            ^
4 个错误
=== END COMPILE LOG ===*/
