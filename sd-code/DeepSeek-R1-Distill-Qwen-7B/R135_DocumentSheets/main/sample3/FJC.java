import java.util.ArrayList;
import java.util.List;

 interface Data {
    // Data can be either a GeoObject or text
    public abstract class GeoObject;
    public abstract void select();
    public abstract void copy();
    public abstract void move(final Sheet targetSheet);
}

 class Circle extends GeoObject {
    private double radius;

public Circle() {
    }
    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void select() {
        // Implementation to mark the circle as selected
    }
}

 class Rectangle extends GeoObject {
    private double width;
    private double height;

public Rectangle() {
    }
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void select() {
        // Implementation to mark the rectangle as selected
    }
}

 interface GeoObject {
    void select(); // Mark as selected
    void copy(); // Copy to clipboard
    void move(final Sheet targetSheet); // Move to target sheet
}

 class Data implements Data {
    private final Object object;

public Data() {
    }
    public Data(Object object) {
        this.object = object;
    }

    public boolean isSelected() {
        // Check if the data is selected
    }
}

 class Sheet implements Serializable {
    private final List<Data> data;

    public Sheet() {
        this.data = new ArrayList<>();
    }

    public boolean addData(Data data) {
        if (data.isSelected()) {
            return false; // Cannot add already selected data
        }
        data.add(data);
        return true;
    }

    public boolean moveData(Data data, Sheet targetSheet) {
        if (!data.isSelected()) {
            return false; // Cannot move unselected data
        }
        data.remove(); // Remove from current sheet
        targetSheet.addData(data); // Add to target sheet
        return true;
    }

    public void selectData(Data data) {
        data setSelected(true);
    }

    public void copyData() {
        // Copy data to clipboard
        clipboard.set(data);
    }

    public boolean pasteData(Sheet targetSheet) {
        if (clipboard.isBlank()) {
            return false; // Cannot paste without copying first
        }
        targetSheet.addData(clipboard.getData());
        clipboard.clear();
        return true;
    }
}

 class Document implements Serializable {
    private final List<Sheet> sheets;
    private final Clipboard clipboard;

    public Document() {
        this.sheets = new ArrayList<>();
        this.clipboard = new Clipboard();
    }

    public boolean addSheet(Sheet sheet) {
        if (!sheets.add(sheet)) {
            return false;
        }
        return true;
    }

    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() == 0) {
            return false;
        }
        sheets.remove(sheets.size() - 1);
        return true;
    }

    public boolean addData(Data data) {
        if (!sheets.get(0).addData(data)) { // Check first sheet only
            return false;
        }
        return true;
    }

    public boolean moveSheet(Sheet fromSheet, Sheet toSheet) {
        if (fromSheet == null || toSheet == null) {
            return false;
        }
        if (fromSheet.size() == 0 || toSheet.size() == 0) {
            return false;
        }
        toSheet.moveData(fromSheet.get(0));
        fromSheet.remove(0);
        return true;
    }

    public void selectSheet(Sheet sheet) {
        sheets.remove(sheet);
        sheets.add(sheet);
    }

    public void copyGeoObject(GeoObject geoObject) {
        clipboard.set(new Data(geoObject));
    }

    public boolean pasteGeoObject(Sheet targetSheet) {
        if (clipboard.isBlank()) {
            return false;
        }
        targetSheet.addData(clipboard.getData());
        clipboard.clear();
        return true;
    }
}

 interface Clipboard {
    public Data getData() throws Exception;
    public void clear() throws Exception;
    public boolean isBlank() throws Exception;
}

// Example implementation of Clipboard
 class SimpleClipboard implements Clipboard {
    private Data data;

    public SimpleClipboard() {
        this.data = null;
    }

    @Override
    public Data getData() {
        if (data != null) {
            Data copy = (Data) data;
            data = null;
            return copy;
        }
        return null;
    }

    @Override
    public void clear() {
        data = null;
    }

    @Override
    public boolean isBlank() {
        return data == null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:36:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample3\src\FJC.java:6: 错误: 需要'{'
    public abstract class GeoObject;
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample3\src\FJC.java:83: 错误: 需要';'
        data setSelected(true);
                        ^
2 个错误
=== END COMPILE LOG ===*/
