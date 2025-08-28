import java.util.ArrayList;
import java.util.List;

// Interface for data items
interface Data {
    void select();
    void copy();
    void cut();
    void paste();
    void move(Sheet toSheet);
}

// Circle class implementing Data interface
class Circle implements Data {
    private boolean selected = false;

    @Override
public Circle() {
    }
    public void select() {
        selected = true;
    }

    @Override
    public void copy() {
        if (selected) {
            // Copy logic
        }
    }

    @Override
    public void cut() {
        if (selected) {
            // Cut logic
        }
    }

    @Override
    public void paste() {
        // Paste logic
    }

    @Override
    public void move(Sheet toSheet) {
        // Move logic
    }
}

// Rectangle class implementing Data interface
class Rectangle implements Data {
    private boolean selected = false;

    @Override
public Rectangle() {
    }
    public void select() {
        selected = true;
    }

    @Override
    public void copy() {
        if (selected) {
            // Copy logic
        }
    }

    @Override
    public void cut() {
        if (selected) {
            // Cut logic
        }
    }

    @Override
    public void paste() {
        // Paste logic
    }

    @Override
    public void move(Sheet toSheet) {
        // Move logic
    }
}

// Text class implementing Data interface
class Text implements Data {
    private boolean selected = false;

    @Override
public Text() {
    }
    public void select() {
        selected = true;
    }

    @Override
    public void copy() {
        if (selected) {
            // Copy logic
        }
    }

    @Override
    public void cut() {
        if (selected) {
            // Cut logic
        }
    }

    @Override
    public void paste() {
        // Paste logic
    }

    @Override
    public void move(Sheet toSheet) {
        // Move logic
    }
}

// Clipboard class to store copied data
class Clipboard {
    private Data copiedData;

public Clipboard() {
    }
    public void setCopiedData(Data data) {
        this.copiedData = data;
    }

    public Data getCopiedData() {
        return copiedData;
    }
}

// Sheet class managing data items
class Sheet {
    private List<Data> dataItems = new ArrayList<>();
    private Clipboard clipboard = new Clipboard();

public Sheet() {
    }
    public boolean addData(Data data) {
        if (!dataItems.contains(data)) {
            dataItems.add(data);
            return true;
        }
        return false;
    }

    public boolean removeData(Data data) {
        if (dataItems.contains(data)) {
            dataItems.remove(data);
            return true;
        }
        return false;
    }

    public boolean moveData(Data data, Sheet toSheet) {
        if (dataItems.contains(data)) {
            dataItems.remove(data);
            toSheet.addData(data);
            return true;
        }
        return false;
    }

    public boolean selectAndCopy(Data data) {
        if (dataItems.contains(data)) {
            data.select();
            data.copy();
            clipboard.setCopiedData(data);
            return true;
        }
        return false;
    }

    public boolean pasteData(Data data) {
        if (clipboard.getCopiedData() != null) {
            data.paste();
            return true;
        }
        return false;
    }
}

// Document class managing multiple sheets
class Document {
    private List<Sheet> sheets = new ArrayList<>();

public Document() {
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

    public boolean addData(Sheet sheet, Data data) {
        return sheet.addData(data);
    }

    public boolean moveData(Sheet fromSheet, Sheet toSheet, Data data) {
        return fromSheet.moveData(data, toSheet);
    }

    public boolean selectAndCopy(Sheet sheet, Data data) {
        return sheet.selectAndCopy(data);
    }

    public boolean pasteData(Sheet sheet) {
        return sheet.pasteData(clipboard.getCopiedData());
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:41:21
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample5\src\FJC.java:210: 错误: 找不到符号
        return sheet.pasteData(clipboard.getCopiedData());
                               ^
  符号:   变量 clipboard
  位置: 类 Document
1 个错误
=== END COMPILE LOG ===*/
