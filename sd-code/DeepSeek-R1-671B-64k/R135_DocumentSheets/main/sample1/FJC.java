import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

class Point {
    private double x;
    private double y;

public Point() {
    }
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }
}

abstract class GeoObject {
    private boolean selected;

public GeoObject() {
    }
    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    public abstract GeoObject clone();
}

class Circle extends GeoObject {
    private Point center;
    private double radius;

public Circle() {
    }
    public Circle(Point center, double radius) {
        this.center = center;
        this.radius = radius;
    }

    public Point getCenter() {
        return center;
    }

    public void setCenter(Point center) {
        this.center = center;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public GeoObject clone() {
        Point clonedCenter = new Point(center.getX(), center.getY());
        Circle cloned = new Circle(clonedCenter, radius);
        cloned.setSelected(this.isSelected());
        return cloned;
    }
}

class Rectangle extends GeoObject {
    private Point topLeft;
    private Point bottomRight;

public Rectangle() {
    }
    public Rectangle(Point topLeft, Point bottomRight) {
        this.topLeft = topLeft;
        this.bottomRight = bottomRight;
    }

    public Point getTopLeft() {
        return topLeft;
    }

    public void setTopLeft(Point topLeft) {
        this.topLeft = topLeft;
    }

    public Point getBottomRight() {
        return bottomRight;
    }

    public void setBottomRight(Point bottomRight) {
        this.bottomRight = bottomRight;
    }

    @Override
    public GeoObject clone() {
        Point clonedTopLeft = new Point(topLeft.getX(), topLeft.getY());
        Point clonedBottomRight = new Point(bottomRight.getX(), bottomRight.getY());
        Rectangle cloned = new Rectangle(clonedTopLeft, clonedBottomRight);
        cloned.setSelected(this.isSelected());
        return cloned;
    }
}

class Text {
    private String content;

public Text() {
    }
    public Text(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}

class Sheet {
    private List<GeoObject> geoObjects = new ArrayList<>();
    private List<Text> texts = new ArrayList<>();

public Sheet() {
    }
    public List<GeoObject> getGeoObjects() {
        return geoObjects;
    }

    public void setGeoObjects(List<GeoObject> geoObjects) {
        this.geoObjects = geoObjects;
    }

    public List<Text> getTexts() {
        return texts;
    }

    public void setTexts(List<Text> texts) {
        this.texts = texts;
    }

    public boolean addGeoObject(GeoObject geo) {
        if (geoObjects.contains(geo)) {
            return false;
        }
        geoObjects.add(geo);
        return true;
    }

    public boolean addText(Text text) {
        if (texts.contains(text)) {
            return false;
        }
        texts.add(text);
        return true;
    }

    public boolean removeGeoObject(GeoObject geo) {
        return geoObjects.remove(geo);
    }
}

 class Document {
    private List<Sheet> sheets = new ArrayList<>();
    private GeoObject clipboard;

    public Document() {
        sheets.add(new Sheet());
    }

    public List<Sheet> getSheets() {
        return sheets;
    }

    public void setSheets(List<Sheet> sheets) {
        this.sheets = sheets;
    }

    public GeoObject getClipboard() {
        return clipboard;
    }

    public void setClipboard(GeoObject clipboard) {
        this.clipboard = clipboard;
    }

    /**
     * Adds a new sheet to the document.
     * 
     * @return true since the sheet is always added successfully.
     */
    public boolean addSheet() {
        sheets.add(new Sheet());
        return true;
    }

    /**
     * Removes a sheet from the document at the specified index.
     * The document must contain at least one sheet; the last sheet cannot be removed.
     * 
     * @param index The index of the sheet to remove.
     * @return true if the sheet is removed successfully, false if the index is invalid or 
     *         if the document only has one sheet.
     */
    public boolean removeSheet(int index) {
        if (sheets.size() <= 1 || index < 0 || index >= sheets.size()) {
            return false;
        }
        sheets.remove(index);
        return true;
    }

    /**
     * Adds a geometric object to the specified sheet.
     * Verifies that the sheet does not already contain the object.
     * 
     * @param sheetIndex The index of the target sheet.
     * @param geo The geometric object to add.
     * @return true if added successfully, false if the sheet index is invalid or 
     *         the sheet already contains the object.
     */
    public boolean addGeoObjectToSheet(int sheetIndex, GeoObject geo) {
        if (sheetIndex < 0 || sheetIndex >= sheets.size()) {
            return false;
        }
        return sheets.get(sheetIndex).addGeoObject(geo);
    }

    /**
     * Adds a text object to the specified sheet.
     * Verifies that the sheet does not already contain the text.
     * 
     * @param sheetIndex The index of the target sheet.
     * @param text The text object to add.
     * @return true if added successfully, false if the sheet index is invalid or 
     *         the sheet already contains the text.
     */
    public boolean addTextToSheet(int sheetIndex, Text text) {
        if (sheetIndex < 0 || sheetIndex >= sheets.size()) {
            return false;
        }
        return sheets.get(sheetIndex).addText(text);
    }

    /**
     * Moves a geometric object from one sheet to another.
     * Verifies the object exists in the source sheet and doesn't exist in the target.
     * 
     * @param geo The geometric object to move.
     * @param fromSheetIndex The source sheet index.
     * @param toSheetIndex The target sheet index.
     * @return true if moved successfully, false if sheet indices are invalid, 
     *         the object is not in the source, or exists in the target.
     */
    public boolean moveGeoObject(GeoObject geo, int fromSheetIndex, int toSheetIndex) {
        if (fromSheetIndex < 0 || fromSheetIndex >= sheets.size() || 
            toSheetIndex < 0 || toSheetIndex >= sheets.size()) {
            return false;
        }
        Sheet fromSheet = sheets.get(fromSheetIndex);
        Sheet toSheet = sheets.get(toSheetIndex);
        
        if (!fromSheet.removeGeoObject(geo)) {
            return false;
        }
        if (!toSheet.addGeoObject(geo)) {
            fromSheet.addGeoObject(geo);
            return false;
        }
        return true;
    }

    /**
     * Copies a selected geometric object to the clipboard.
     * Only copies if the object exists in the sheet and is selected.
     * 
     * @param sheetIndex The sheet index containing the object.
     * @param geo The geometric object to copy.
     * @return true if copied successfully, false if the sheet index is invalid, 
     *         the object is not selected, or not found in the sheet.
     */
    public boolean copyGeoObject(int sheetIndex, GeoObject geo) {
        if (sheetIndex < 0 || sheetIndex >= sheets.size()) {
            return false;
        }
        Sheet sheet = sheets.get(sheetIndex);
        if (!sheet.getGeoObjects().contains(geo) || !geo.isSelected()) {
            return false;
        }
        clipboard = geo.clone();
        return true;
    }

    /**
     * Pastes the geometric object from the clipboard to a sheet.
     * Verifies the clipboard is not empty.
     * 
     * @param targetSheetIndex The target sheet index.
     * @return true if pasted successfully, false if the clipboard is empty, 
     *         the sheet index is invalid, or the sheet already contains the object.
     */
    public boolean pasteGeoObject(int targetSheetIndex) {
        if (clipboard == null || targetSheetIndex < 0 || targetSheetIndex >= sheets.size()) {
            return false;
        }
        GeoObject cloned = clipboard.clone();
        return sheets.get(targetSheetIndex).addGeoObject(cloned);
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:07:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
