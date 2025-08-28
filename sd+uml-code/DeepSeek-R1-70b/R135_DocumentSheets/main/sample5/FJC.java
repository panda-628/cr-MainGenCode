import java.util.ArrayList;
import java.util.List;

// DataItem class
abstract class DataItem {
    @Override
    public abstract boolean equals(Object obj);

    @Override
    public abstract int hashCode();
}

// GeoObject class
abstract class GeoObject extends DataItem {
    private boolean selected;

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof GeoObject)) return false;
        GeoObject geoObject = (GeoObject) obj;
        return hashCode() == geoObject.hashCode();
    }
}

// Circle class
class Circle extends GeoObject {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public int hashCode() {
        long result = Double.doubleToLongBits(radius);
        return (int) (result ^ (result >>> 32));
    }
}

// Rectangle class
class Rectangle extends GeoObject {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public int hashCode() {
        int result = Double.hashCode(width);
        result = 31 * result + Double.hashCode(height);
        return result;
    }
}

// Text class
class Text extends DataItem {
    private String content;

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
        return getContent().equals(text.getContent());
    }

    @Override
    public int hashCode() {
        return getContent().hashCode();
    }
}

// Sheet class
class Sheet {
    private List<DataItem> data;
    private List<DataItem> selected;
    private List<DataItem> copied;

    public Sheet() {
        this.data = new ArrayList<>();
        this.selected = new ArrayList<>();
        this.copied = new ArrayList<>();
    }

    public boolean addData(DataItem dataItem) {
        if (!data.contains(dataItem)) {
            data.add(dataItem);
            return true;
        }
        return false;
    }

    public boolean removeData(DataItem dataItem) {
        if (data.contains(dataItem)) {
            data.remove(dataItem);
            return true;
        }
        return false;
    }

    public List<DataItem> getAllData() {
        return new ArrayList<>(data);
    }

    public List<DataItem> getSelected() {
        return new ArrayList<>(selected);
    }

    public List<DataItem> getCopied() {
        return new ArrayList<>(copied);
    }

    public void addToSelected(DataItem dataItem) {
        if (!selected.contains(dataItem)) {
            selected.add(dataItem);
        }
    }

    public void removeFromSelected(DataItem dataItem) {
        selected.remove(dataItem);
    }

    public void addToCopied(DataItem dataItem) {
        if (!copied.contains(dataItem)) {
            copied.add(dataItem);
        }
    }

    public void removeFromCopied(DataItem dataItem) {
        copied.remove(dataItem);
    }
}

// Document class
class Document {
    private List<Sheet> sheets;
    private GeoObject clipboard;

    public Document() {
        this.sheets = new ArrayList<>();
    }

    public boolean addSheet(Sheet sheet) {
        if (!sheets.contains(sheet)) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() > 1 && sheets.contains(sheet)) {
            sheets.remove(sheet);
            return true;
        }
        return false;
    }

    public List<Sheet> getSheets() {
        return new ArrayList<>(sheets);
    }

    public boolean selectGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (sourceSheet.getAllData().contains(geoObject)) {
            geoObject.setSelected(true);
            sourceSheet.addToSelected(geoObject);
            return true;
        }
        return false;
    }

    public boolean moveData(Sheet sourceSheet, Sheet targetSheet, GeoObject geoObject) {
        if (sourceSheet.getAllData().contains(geoObject)) {
            sourceSheet.removeData(geoObject);
            targetSheet.addData(geoObject);
            return true;
        }
        return false;
    }

    public boolean copyGeoObject(Sheet sourceSheet, GeoObject geoObject) {
        if (geoObject.isSelected()) {
            this.clipboard = geoObject;
            sourceSheet.addToCopied(geoObject);
            return true;
        }
        return false;
    }

    public boolean pasteGeoObject(Sheet targetSheet) {
        if (clipboard != null && !targetSheet.getAllData().contains(clipboard)) {
            targetSheet.addData(clipboard);
            return true;
        }
        return false;
    }

    public void setClipboard(GeoObject geoObject) {
        this.clipboard = geoObject;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:31:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
