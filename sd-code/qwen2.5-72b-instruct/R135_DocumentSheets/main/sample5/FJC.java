/**
 * Adds a sheet to the document.
 * @param sheet The sheet to be added.
 * @return true if the sheet is added successfully, false otherwise.
 */
public boolean addSheet(Sheet sheet);

/**
 * Removes a sheet from the document. The document must contain at least one sheet.
 * @param sheet The sheet to be removed.
 * @return true if the sheet is removed successfully, false otherwise.
 */
public boolean removeSheet(Sheet sheet);
/*=== COMPILE LOG ===
2025-06-29 09:19:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R135_DocumentSheets_sample5\src\FJC.java:6: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
public boolean addSheet(Sheet sheet);
       ^
  （请使用 --enable-preview 以启用 隐式声明的类）
1 个错误
=== END COMPILE LOG ===*/
