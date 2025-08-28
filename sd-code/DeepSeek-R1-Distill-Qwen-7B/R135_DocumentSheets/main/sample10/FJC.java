package document management;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a sheet containing geo objects and text.
 */
 class Sheet {
    private List<GeoObject> geoObjects;
    private List<Text> texts;

    public Sheet() {
        this.geoObjects = new ArrayList<>();
        this.texts = new ArrayList<>();
    }

    /**
     * Adds a piece of data (geo object or text) to the sheet if it doesn't already exist.
     * @param data The data to add.
     * @return true if the data was successfully added, false otherwise.
     */
    public boolean addData(Object data) {
        if (contains(data)) {
            return false;
        }
        add(data);
        return true;
    }

    /**
     * Adds a piece of data to the sheet.
     * @param data The data to add.
     * @throws IllegalArgumentException if data is null.
     */
    public boolean add(Object data) {
        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null.");
        }
        if (data instanceof GeoObject) {
            geoObjects.add(data);
        } else if (data instanceof Text) {
            texts.add(data);
        } else {
            throw new IllegalArgumentException("Data must be a GeoObject or Text.");
        }
        return true;
    }

    /**
     * Removes a specific data from the sheet if it exists.
     * @param data The data to remove.
     * @throws IllegalArgumentException if data is null.
     */
    public boolean remove(Object data) {
        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null.");
        }
        if (!contains(data)) {
            return false;
        }
        removeData(data);
        return true;
    }

    /**
     * Removes a specific data from the sheet.
     * @param data The data to remove.
     */
    private void removeData(Object data) {
        if (data instanceof GeoObject) {
            geoObjects.remove(data);
        } else if (data instanceof Text) {
            texts.remove(data);
        }
    }

    /**
     * Moves data from one sheet to another if it exists in the source sheet.
     * @param sourceSheet The source sheet containing the data.
     * @param destSheet The destination sheet to add the data.
     * @param data The data to move.
     * @throws IllegalArgumentException if data is null, sourceSheet or destSheet are null.
     */
    public boolean moveData(Sheet sourceSheet, Sheet destSheet, Object data) {
        if (sourceSheet == null || destSheet == null || data == null) {
            throw new IllegalArgumentException("Arguments cannot be null.");
        }
        if (!sourceSheet.contains(data)) {
            return false;
        }
        sourceSheet.removeData(data);
        destSheet.addData(data);
        return true;
    }

    /**
     * Selects a geo object in the sheet.
     * @param object The object to select.
     * @throws IllegalArgumentException if object is null.
     */
    public boolean select(GeoObject object) {
        if (object == null) {
            throw new IllegalArgumentException("Object cannot be null.");
        }
        for (GeoObject geo : geoObjects) {
            if (geo == object) {
                geo.setSelected(true);
                return true;
            }
        }
        return false;
    }

    /**
     * Copies a selected geo object into the clipboard.
     * @throws IllegalStateException if there is no selected object.
     */
    public void copy() {
        if (select == null) {
            throw new IllegalStateException("No object is selected.");
        }
        clipboard.set(select);
        select.setSelected(false);
    }

    /**
     * Pastes the clipboard content into the destination sheet.
     * @throws IllegalStateException if clipboard is empty.
     */
    public boolean paste(Sheet destinationSheet) {
        if (clipboard == null) {
            throw new IllegalStateException("No object was copied.");
        }
        destinationSheet.addData(clipboard.get());
        return true;
    }

    private static final Clipboard_CLIPBOARD = new Clipboard();

    private final Object clipboard;
    private final String CLIPBOARD_KEY = "clipboard";

    public Clipboard(Object object) {
        this(clipboard == null ? null : object, CLIPBOARD_KEY, clipboard);
    }

    public Clipboard(Object object, String key, Object clipboard) {
        this;
        set(object, key, clipboard);
    }

    public Object get() {
        return Objects.equals(clipboard, null) ? null : clipboard;
    }

    public void set(Object object, String key, Object clipboard) {
        this.clipboard = clipboard;
        this.key = key;
    }

    @Override
    public String toString() {
        return String.format("Clipboard: %s - %s", key, clipboard != null ? clipboard.toString() : "null");
    }

    /**
     * Checks if the object is present in the collection.
     * @param object The object to check.
     * @return true if the object exists, false otherwise.
     */
    private boolean contains(Object object) {
        for (GeoObject geo : geoObjects) {
            if (geo == object) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(geoObjects, ((Sheet) obj).geoObjects)
                && Objects.equals(texts, ((Sheet) obj).texts);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = result * 31 + geoObjects.hashCode();
        result = result * 31 + texts.hashCode();
        return result;
    }

    @Override
    public String toString() {
        return String.format("Sheet: %d objects", geoObjects.size());
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:36:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample10\src\FJC.java:1: 错误: 需要';'
package document management;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample10\src\FJC.java:139: 错误: 需要<标识符>
    private static final Clipboard_CLIPBOARD = new Clipboard();
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample10\src\FJC.java:144: 错误: 方法声明无效; 需要返回类型
    public Clipboard(Object object) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample10\src\FJC.java:148: 错误: 方法声明无效; 需要返回类型
    public Clipboard(Object object, String key, Object clipboard) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R135_DocumentSheets_sample10\src\FJC.java:149: 错误: 不是语句
        this;
        ^
5 个错误
=== END COMPILE LOG ===*/
