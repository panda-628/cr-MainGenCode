package document management;

import java.util.ArrayList;
import java.util.List;

 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private String clipboard;

public Document() {
    }
    public void addSheet(Sheet sheet) {
        sheets.add(sheet);
        return true;
    }

    public boolean removeSheet(Sheet sheet) {
        if (sheets.isEmpty()) {
            return false;
        }
        for (int i = sheets.size() - 1; i >= 0; i--) {
            Sheet currentSheet = sheets.get(i);
            if (currentSheet.equals(sheet)) {
                sheets.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean addData(Object data) {
        for (Sheet sheet : sheets) {
            if (sheet.addData(data)) {
                return true;
            }
        }
        return false;
    }

    public boolean moveData(Sheet sourceSheet, Sheet targetSheet) {
        if (!sourceSheet.containsData()) {
            return false;
        }
        Object data = sourceSheet.getData();
        sourceSheet.removeData();
        targetSheet.addData(data);
        return true;
    }

    public boolean select(Object data) {
        for (Sheet sheet : sheets) {
            if (sheet.containsData(data)) {
                clipboard = data;
                return true;
            }
        }
        return false;
    }

    public boolean copy() {
        return clipboard != null;
    }

    public boolean paste(Sheet targetSheet) {
        if (clipboard == null || !targetSheet.containsSheet()) {
            return false;
        }
        Object data = clipboard;
        targetSheet.addData(data);
        clipboard = null;
        return true;
    }

    public List<Sheet> getSheets() {
        return sheets;
    }

    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
    }

    public String getClipboard() {
        return clipboard;
    }

    public void setClipboard(String clipboard) {
        this.clipboard = clipboard;
    }
}

 interface GeoObject {
    boolean existsIn(Sheet sheet);
    String getType();
}

 class Circle extends GeoObject {
    private double radius;

public Circle() {
    }
    public Circle(double radius) {
        this.radius = radius;
    }

    public String getType() {
        return "circle";
    }

    public boolean existsIn(Sheet sheet) {
        for (GeoObject go : sheet.getGeos()) {
            if (go.getType().equals("circle") && go.radius == radius) {
                return true;
            }
        }
        return false;
    }
}

 class Rectangle extends GeoObject {
    private double length;
    private double width;

public Rectangle() {
    }
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public String getType() {
        return "rectangle";
    }

    public boolean existsIn(Sheet sheet) {
        for (GeoObject go : sheet.getGeos()) {
            if (go.getType().equals("rectangle") && go.length == length && go.width == width) {
                return true;
            }
        }
        return false;
    }
}

 class Text extends GeoObject {
    private String content;

public Text() {
    }
    public Text(String content) {
        this.content = content;
    }

    public String getType() {
        return "text";
    }

    public boolean existsIn(Sheet sheet) {
        for (Text text : sheet.getText()) {
            if (text.content.equals(content)) {
                return true;
            }
        }
        return false;
    }
}

 class Sheet implements Serializable {
    private List<GeoObject> geos = new ArrayList<>();
    private List<Text> texts = new ArrayList<>();

    public Sheet() {
        this.geos = new ArrayList<>();
        this.texts = new ArrayList<>();
    }

    public void addGeo(GeoObject geo) {
        if (geo.existsIn(this)) {
            return false;
        }
        geos.add(geo);
        return true;
    }

    public boolean containsGeo(GeoObject geo) {
        return geo.existsIn(this);
    }

    public void removeGeo(GeoObject geo) {
        geos.remove(geo);
        return true;
    }

    public boolean addText(String text) {
        if (texts.contains(text)) {
            return false;
        }
        texts.add(text);
        return true;
    }

    public boolean containsText(String text) {
        return texts.contains(text);
    }

    public void removeText(String text) {
        texts.remove(text);
        return true;
    }

    public boolean addData(Object data) {
        if (data instanceof GeoObject) {
            return addGeo((GeoObject) data);
        } else if (data instanceof Text) {
            return addText((Text) data);
        } else {
            return false;
        }
    }

    public boolean moveData(Sheet sourceSheet, Sheet targetSheet) {
        if (!sourceSheet.containsData()) {
            return false;
        }
        Object data = sourceSheet.getData();
        sourceSheet.removeData();
        targetSheet.addData(data);
        return true;
    }

    public boolean select(GeoObject data) {
        if (this.containsGeo(data)) {
            clipboard = data;
            return true;
        }
        return false;
    }

    public boolean copy() {
        return clipboard != null;
    }

    public boolean paste(Sheet targetSheet) {
        if (clipboard == null || !targetSheet.containsSheet()) {
            return false;
        }
        Object data = clipboard;
        targetSheet.addData(data);
        clipboard = null;
        return true;
    }

    public GeoObject getData() {
        return clipboard;
    }

    public void setData(GeoObject data) {
        clipboard = data;
    }

    public boolean containsData(GeoObject data) {
        return data.existsIn(this);
    }

    public void removeData(GeoObject data) {
        data.existsIn(this) ? data : null;
        return true;
    }

    public void removeData(String text) {
        if (containsText(text)) {
            removeText(text);
            return true;
        }
        return false;
    }

    public boolean containsData(String text) {
        return containsText(text);
    }

    public String getGeos() {
        return geos;
    }

    public void setGeos(List<GeoObject> geos) {
        this.geos = geos;
    }

    public String getText() {
        return texts.toString();
    }

    public void setText(String text) {
        this.texts = new ArrayList<>();
        if (texts.contains(text)) {
            texts.remove(text);
        }
        texts.add(text);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:36:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample5\src\FJC.java:1: 错误: 需要';'
package document management;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample5\src\FJC.java:257: 错误: 不是语句
        data.existsIn(this) ? data : null;
                            ^
2 个错误
=== END COMPILE LOG ===*/
