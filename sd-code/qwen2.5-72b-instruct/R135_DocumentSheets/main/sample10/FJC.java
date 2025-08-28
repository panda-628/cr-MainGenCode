/**
 * Adds a sheet to the document.
 * @param sheet The sheet to be added.
 * @return True if the sheet is added successfully, false otherwise.
 */
public boolean addSheet(Sheet sheet);

/**
 * Removes a sheet from the document. The document must contain at least one sheet.
 * @param sheet The sheet to be removed.
 * @return True if the sheet is removed successfully, false otherwise.
 */
public boolean removeSheet(Sheet sheet);

/**
 * Adds a geo object or text to the sheet.
 * @param data The data to be added.
 * @return True if the data is added successfully, false otherwise.
 */
public boolean addData(Data data);

/**
 * Moves a specific geo object from this sheet to another sheet.
 * @param data The geo object to be moved.
 * @param targetSheet The target sheet where the geo object will be moved.
 * @return True if the geo object is moved successfully, false otherwise.
 */
public boolean moveData(Data data, Sheet targetSheet);

/**
 * Selects and copies a geo object to the clipboard.
 * @param geoObject The geo object to be copied.
 * @return True if the copy operation succeeds, false otherwise.
 */
public boolean selectAndCopy(GeoObject geoObject);

/**
 * Pastes a geo object from the clipboard into the sheet.
 * @return True if the paste operation succeeds, false otherwise.
 */
public boolean pasteFromClipboard();
/*=== COMPILE LOG ===
2025-06-29 09:19:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R135_DocumentSheets_sample10\src\FJC.java:6: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
public boolean addSheet(Sheet sheet);
       ^
  （请使用 --enable-preview 以启用 隐式声明的类）
1 个错误
=== END COMPILE LOG ===*/
