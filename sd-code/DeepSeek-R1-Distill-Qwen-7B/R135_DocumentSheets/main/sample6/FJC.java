import java.util.ArrayList;
import java.util.List;

 interface Geo {
    String getType();
    void select();
    void copy();
    void move(Geo target);
    boolean equals(Geo other);
}

 interface Text extends Geo {
    boolean isText();
}

 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private Geo clipboard = null;

public Document() {
    }
    public boolean addSheet() {
        if (sheets.isEmpty()) {
            sheets.add(new Sheet());
            return true;
        }
        return false;
    }

    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() == 1) {
            sheets.remove(sheet);
            return true;
        }
        return false;
    }

    public boolean addData(Geo data, String sheetName) {
        Sheet sheet = sheets.stream()
                .filter(s -> s.getName().equals(sheetName))
                .findFirst()
                .orElse(null);
        if (sheet == null) {
            sheet = new Sheet();
            sheet.setName(sheetName);
            sheets.add(sheet);
        }
        return sheet.addData(data);
    }

    public boolean moveData(Geo data, String fromSheetName, String toSheetName) {
        Sheet fromSheet = sheets.stream()
                .filter(s -> s.getName().equals(fromSheetName))
                .findFirst()
                .orElse(null);
        if (fromSheet == null || !fromSheet.selectData(data)) {
            return false;
        }

        Sheet toSheet = sheets.stream()
                .filter(s -> s.getName().equals(toSheetName))
                .findFirst()
                .orElse(null);
        if (toSheet == null) {
            toSheet = new Sheet();
            toSheet.setName(toSheetName);
            sheets.add(toSheet);
        }
        return toSheet.moveData(data);
    }

    public boolean selectGeo(Geo data, String sheetName) {
        Sheet sheet = sheets.stream()
                .filter(s -> s.getName().equals(sheetName))
                .findFirst()
                .orElse(null);
        if (sheet == null || !sheet.selectObject(data)) {
            return false;
        }
        return true;
    }

    public boolean copyGeo(Geo data, String sheetName) {
        if (!selectGeo(data, sheetName)) {
            return false;
        }
        clipboard = data;
        return true;
    }

    public boolean pasteGeo(Geo data, String sheetName) {
        if (clipboard == null) {
            return false;
        }
        Sheet targetSheet = sheets.stream()
                .filter(s -> s.getName().equals(sheetName))
                .findFirst()
                .orElse(null);
        if (targetSheet == null) {
            targetSheet = new Sheet();
            targetSheet.setName(sheetName);
            sheets.add(targetSheet);
        }
        return targetSheet.pasteObject(clipboard);
    }

    public boolean clearSheet(String sheetName) {
        Sheet sheet = sheets.stream()
                .filter(s -> s.getName().equals(sheetName))
                .findFirst()
                .orElse(null);
        if (sheet != null) {
            sheet.clearAll();
            sheets.remove(sheet);
        }
        return true;
    }

    public String renameSheet(String oldName, String newName) {
        Sheet targetSheet = sheets.stream()
                .filter(s -> s.getName().equals(oldName))
                .findFirst()
                .orElse(null);
        if (targetSheet == null) {
            return "";
        }
        targetSheet.setName(newName);
        return newName;
    }
}

 class Sheet {
    private List<Geo> objects = new ArrayList<>();
    private List<Text> texts = new ArrayList<>();

public Sheet() {
    }
    public void addGeo(Geo geo) {
        if (objects.contains(geo)) {
            return false;
        }
        objects.add(geo);
        return true;
    }

    public boolean selectObject(Geo geo) {
        if (!objects.contains(geo)) {
            return false;
        }
        objects.remove(geo);
        return true;
    }

    public void copyObject(Geo geo) {
        clipboard = geo;
        return true;
    }

    public boolean pasteObject(Geo geo) {
        if (clipboard == null) {
            return false;
        }
        if (!objects.contains(geo)) {
            objects.add(geo);
            return true;
        }
        return false;
    }

    public void clearAll() {
        objects.clear();
        texts.clear();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        name = name;
    }

    public List<Geo> getObjects() {
        return objects;
    }

    public List<Text> getText() {
        return texts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:35:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample6\src\FJC.java:46: 错误: 找不到符号
        return sheet.addData(data);
                    ^
  符号:   方法 addData(Geo)
  位置: 类型为Sheet的变量 sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample6\src\FJC.java:54: 错误: 找不到符号
        if (fromSheet == null || !fromSheet.selectData(data)) {
                                           ^
  符号:   方法 selectData(Geo)
  位置: 类型为Sheet的变量 fromSheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample6\src\FJC.java:67: 错误: 找不到符号
        return toSheet.moveData(data);
                      ^
  符号:   方法 moveData(Geo)
  位置: 类型为Sheet的变量 toSheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample6\src\FJC.java:136: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample6\src\FJC.java:139: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample6\src\FJC.java:151: 错误: 找不到符号
        clipboard = geo;
        ^
  符号:   变量 clipboard
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample6\src\FJC.java:152: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample6\src\FJC.java:156: 错误: 找不到符号
        if (clipboard == null) {
            ^
  符号:   变量 clipboard
  位置: 类 Sheet
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample6\src\FJC.java:172: 错误: 找不到符号
        return name;
               ^
  符号:   变量 name
  位置: 类 Sheet
9 个错误
=== END COMPILE LOG ===*/
