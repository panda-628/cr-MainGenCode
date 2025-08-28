import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Document consisting of one or more sheets.
 */
 class Document {
  private List<Sheet> sheets;

  /**
   * Add a sheet to the document.
   * @param sheet The sheet to be added.
   * @return True if the sheet is added successfully, false otherwise.
   */
  public boolean addSheet(Sheet sheet) {
    if (sheet != null) {
      return sheets.add(sheet);
    }
    return false;
  }

  /**
   * Remove a sheet from the document.
   * @param sheet The sheet to be removed.
   * @return True if the sheet is removed successfully, false otherwise.
   */
  public boolean removeSheet(Sheet sheet) {
    if (sheets.size() > 1 && sheets.contains(sheet)) {
      return sheets.remove(sheet);
    }
    return false;
  }

  /**
   * Get all the sheets in the document.
   * @return A list of sheets in the document.
   */
  public List<Sheet> getSheets() {
    return sheets;
  }

  // Other methods for selecting, moving, copying, pasting geo objects
}

/**
 * Represents a Sheet in the document, including geo objects and text.
 */
 class Sheet {
  private List<DataItem> data;
  private List<DataItem> selected;
  private List<DataItem> copied;

  /**
   * Add data (geo object/text) to the sheet.
   * @param data The data to be added.
   * @return True if the data is added successfully, false otherwise.
   */
  public boolean addData(DataItem data) {
    if (data != null && !this.data.contains(data)) {
      return this.data.add(data);
    }
    return false;
  }

  /**
   * Remove data from the sheet.
   * @param data The data to be removed.
   */
  public void removeData(DataItem data) {
    this.data.remove(data);
  }

  /**
   * Get all the data in the sheet.
   * @return A list of all data in the sheet.
   */
  public List<DataItem> getAllData() {
    return data;
  }

  // Other methods for selecting, copying, cutting, pasting geo objects
}

/**
 * Represents an abstract DataItem.
 */
public abstract class DataItem {
  // Common properties and methods for data items
}

/**
 * Represents an abstract GeoObject, which is a type of DataItem.
 */
public abstract class GeoObject extends DataItem {
  // Common properties and methods for geo objects
}

/**
 * Represents a Circle, which is a type of GeoObject.
 */
 class Circle extends GeoObject {
  // Circle-specific properties and methods
}

/**
 * Represents a Rectangle, which is a type of GeoObject.
 */
 class Rectangle extends GeoObject {
  // Rectangle-specific properties and methods
}

/**
 * Represents a Text, which is a type of DataItem.
 */
 class Text extends DataItem {
  // Text-specific properties and methods
}
/*=== COMPILE LOG ===
2025-06-29 04:16:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R135_DocumentSheets_sample2\src\FJC.java:87: 错误: 类 DataItem 是公共的, 应在名为 DataItem.java 的文件中声明
public abstract class DataItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R135_DocumentSheets_sample2\src\FJC.java:94: 错误: 类 GeoObject 是公共的, 应在名为 GeoObject.java 的文件中声明
public abstract class GeoObject extends DataItem {
                ^
2 个错误
=== END COMPILE LOG ===*/
