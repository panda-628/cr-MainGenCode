import java.util.ArrayList;
import java.util.List;

/**
 * Represents a document which can contain multiple sheets.
 */
 class Document {
    private List<Sheet> sheets;

    public Document() {
        this.sheets = new ArrayList<>();
    }

    /**
     * Adds a sheet to the document.
     * @param sheet The sheet to be added.
     * @return true if the sheet is added successfully, false otherwise.
     */
    public boolean addSheet(Sheet sheet) {
        if (sheet == null) {
            return false;
        }
        return sheets.add(sheet);
    }

    /**
     * Removes a sheet from the document.
     * @param sheet The sheet to be removed.
     * @return true if the sheet is removed successfully, false otherwise.
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheet == null || sheets.size() < 2) {
            return false;
        }
        return sheets.remove(sheet);
    }

    /**
     * Gets all sheets in the document.
     * @return A list of sheets.
     */
    public List<Sheet> getSheets() {
        return new ArrayList<>(sheets);
    }

    // Getters and setters
    public List<Sheet> getSheetsInternal() {
        return sheets;
    }

    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:41:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:8: 错误: 找不到符号
    private List<Sheet> sheets;
                 ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:19: 错误: 找不到符号
    public boolean addSheet(Sheet sheet) {
                            ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:31: 错误: 找不到符号
    public boolean removeSheet(Sheet sheet) {
                               ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:42: 错误: 找不到符号
    public List<Sheet> getSheets() {
                ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:47: 错误: 找不到符号
    public List<Sheet> getSheetsInternal() {
                ^
  符号:   类 Sheet
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R135_DocumentSheets_sample6\src\FJC.java:51: 错误: 找不到符号
    public void setSheets(List<Sheet> sheets) {
                               ^
  符号:   类 Sheet
  位置: 类 Document
6 个错误
=== END COMPILE LOG ===*/
