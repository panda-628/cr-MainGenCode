import java.util.ArrayList;
import java.util.List;

public abstract class DataItem {
    private Object value;

    public DataItem(Object value) {
        this.value = value;
    }

    public boolean contains(DataItem other) {
        return Objects.equals(value, other.getValue());
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DataItem)) return false;
        DataItem that = (DataItem) o;
        return Objects.equals(value, that.value);
    }

    public int hashCode() {
        return Objects.hash(value);
    }

    public Object getValue() {
        return value;
    }
}

 class Text extends DataItem {
    public Text(String value) {
        super(value);
    }

    @Override
    public String getValue() {
        return value;
    }
}

 class Circle extends DataItem {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getRadius() {
        return radius;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DataItem)) return false;
        DataItem that = (DataItem) o;
        return Objects.equals(radius, that.getRadius());
    }

    @Override
    public int hashCode() {
        return Objects.hash(radius);
    }
}

 class Rectangle extends DataItem {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof DataItem)) return false;
    DataItem that = (DataItem) o;
    return Objects.equals(width, that.width) && Objects.equals(height, that.height);
}

@Override
public int hashCode() {
    return Objects.hash(width, height);
}

@Override
public double getWidth() {
    return width;
}

@Override
public double getHeight() {
    return height;
}

public String toString() {
    return "Rectangle(" + width + "," + height + ")";
}

 class Sheet implements Serializable {
    private List<DataItem> data;
    private List<DataItem> selected;
    private List<DataItem> copied;

    public Sheet() {
        data = new ArrayList<>();
        selected = new ArrayList<>();
        copied = new ArrayList<>();
    }

    public boolean addData(DataItem dataItem) {
        for (DataItem item : data) {
            if (item.equals(dataItem)) {
                return false;
            }
        }
        data.add(dataItem);
        return true;
    }

    public boolean removeData(DataItem dataItem) {
        for (int i = data.size(); i > 0; i--) {
            DataItem item = data.remove(i - 1);
            if (item.equals(dataItem)) {
                return true;
            }
        }
        return false;
    }

    public List<DataItem> getAllData() {
        return new ArrayList<>(data);
    }

    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.getSheets().isEmpty()) {
            return false;
        }
        Sheet sourceSheetSheet = sourceSheet.getSheets().get(0);
        for (DataItem dataItem : sourceSheetSheet.getSheets().get(0).data) {
            if (dataItem instanceof GeoObject && ((GeoObject) dataItem).equals(geoObject)) {
                sourceSheet.selected.add(dataItem);
                return true;
            }
        }
        return false;
    }

    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.getSheets().isEmpty()) {
            return false;
        }
        Sheet sourceSheetSheet = sourceSheet.getSheets().get(0);
        for (DataItem dataItem : sourceSheetSheet.getSheets().get(0).data) {
            if (dataItem instanceof GeoObject && ((GeoObject) dataItem).equals(geoObject)) {
                clipboard = dataItem;
                return true;
            }
        }
        return false;
    }

    public boolean pasteGeoObject(Sheet targetSheet, Sheet sourceSheet) {
        if (clipboard == null) {
            return false;
        }
        targetSheet.addData(clipboard);
        clipboard = null;
        return true;
    }

    public void setClipboard(GeoObject geoObject) {
        clipboard = geoObject;
    }
}

 class Document {
    private List<Sheet> sheets;
    private GeoObject clipboard;

    public Document() {
        sheets = new ArrayList<>();
        clipboard = null;
    }

    public boolean addSheet(Sheet sheet) {
        if (sheets.contains(sheet)) {
            return false;
        }
        sheets.add(sheet);
        return true;
    }

    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() == 1) {
            return false;
        } else {
            sheets.remove(sheet);
            return true;
        }
    }

    public List<Sheet> getSheets() {
        return sheets;
    }

    public List<DataItem> getAllSheets() {
        List<DataItem> allData = new ArrayList<>();
        for (Sheet sheet : sheets) {
            allData.addAll(sheet.getAllData());
        }
        return allData;
    }

    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.getSheets().isEmpty()) {
            return false;
        }
        Sheet sourceSheetSheet = sourceSheet.getSheets().get(0);
        for (DataItem dataItem : sourceSheetSheet.getSheets().get(0).data) {
            if (dataItem instanceof GeoObject && ((GeoObject) dataItem).equals(geoObject)) {
                sourceSheet.selected.add(dataItem);
                return true;
            }
        }
        return false;
    }

    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.getSheets().isEmpty()) {
            return false;
        }
        Sheet sourceSheetSheet = sourceSheet.getSheets().get(0);
        for (DataItem dataItem : sourceSheetSheet.getSheets().get(0).data) {
            if (dataItem instanceof GeoObject && ((GeoObject) dataItem).equals(geoObject)) {
                clipboard = dataItem;
                return true;
            }
        }
        return false;
    }

    public boolean pasteGeoObject(Sheet targetSheet, Sheet sourceSheet) {
        if (clipboard == null) {
            return false;
        }
        targetSheet.addData(clipboard);
        clipboard = null;
        return true;
    }

    public void setClipboard(GeoObject geoObject) {
        clipboard = geoObject;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:10:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample6\src\FJC.java:259: 错误: 进行语法分析时已到达文件结尾
}
 ^
1 个错误
=== END COMPILE LOG ===*/
