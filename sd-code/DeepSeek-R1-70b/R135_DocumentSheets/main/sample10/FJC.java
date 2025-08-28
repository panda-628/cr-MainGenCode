import java.util.ArrayList;
import java.util.List;

// Represents a document containing sheets
class Document {
    private List<Sheet> sheets;
    private Clipboard clipboard;

    public Document() {
        this.sheets = new ArrayList<>();
        this.clipboard = Clipboard.getInstance();
    }

    /**
     * Adds a sheet to the document if it's not already present.
     * @param sheet The sheet to add
     * @return True if added successfully, false otherwise
     */
    public boolean addSheet(Sheet sheet) {
        if (!sheets.contains(sheet)) {
            sheets.add(sheet);
            return true;
        }
        return false;
    }

    /**
     * Removes a sheet from the document if it's not the last one.
     * @param sheet The sheet to remove
     * @return True if removed successfully, false otherwise
     */
    public boolean removeSheet(Sheet sheet) {
        if (sheets.size() > 1 && sheets.contains(sheet)) {
            sheets.remove(sheet);
            return true;
        }
        return false;
    }

    public List<Sheet> getSheets() {
        return sheets;
    }

    public Clipboard getClipboard() {
        return clipboard;
    }
}

// Represents a sheet in the document
class Sheet {
    private String name;
    private List<GeoObject> geoObjects;
    private List<Text> texts;

public Sheet() {
        this.geoObjects = new ArrayList<>();
        this.texts = new ArrayList<>();
    }
    public Sheet(String name) {
        this.name = name;
        this.geoObjects = new ArrayList<>();
        this.texts = new ArrayList<>();
    }

    /**
     * Adds a geo object to the sheet if it doesn't already exist.
     * @param geoObject The geo object to add
     * @return True if added successfully, false otherwise
     */
    public boolean addGeoObject(GeoObject geoObject) {
        if (!geoObjects.contains(geoObject)) {
            geoObjects.add(geoObject);
            return true;
        }
        return false;
    }

    /**
     * Adds text to the sheet if it doesn't already exist.
     * @param text The text to add
     * @return True if added successfully, false otherwise
     */
    public boolean addText(Text text) {
        if (!texts.contains(text)) {
            texts.add(text);
            return true;
        }
        return false;
    }

    /**
     * Moves a geo object to another sheet.
     * @param geoObject The geo object to move
     * @param targetSheet The target sheet
     * @return True if moved successfully, false otherwise
     */
    public boolean moveGeoObject(GeoObject geoObject, Sheet targetSheet) {
        if (geoObjects.contains(geoObject)) {
            geoObjects.remove(geoObject);
            return targetSheet.addGeoObject(geoObject);
        }
        return false;
    }

    /**
     * Selects a geo object for copy operations.
     * @param geoObject The geo object to select
     * @return True if selected successfully, false otherwise
     */
    public boolean selectGeoObject(GeoObject geoObject) {
        if (geoObjects.contains(geoObject)) {
            geoObject.setSelected(true);
            return true;
        }
        return false;
    }

    public List<GeoObject> getGeoObjects() {
        return geoObjects;
    }

    public List<Text> getTexts() {
        return texts;
    }

    public String getName() {
        return name;
    }
}

// Abstract class representing a geo object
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
}

// Represents a circle geo object
class Circle extends GeoObject {
    private double radius;
    private String color;

public Circle() {
    }
    public Circle(double radius, String color) {
        this.radius = radius;
        this.color = color;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}

// Represents a rectangle geo object
class Rectangle extends GeoObject {
    private double width;
    private double height;
    private String color;

public Rectangle() {
    }
    public Rectangle(double width, double height, String color) {
        this.width = width;
        this.height = height;
        this.color = color;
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

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}

// Represents text on a sheet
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

// Singleton clipboard for copy-paste operations
class Clipboard {
    private static Clipboard instance;
    private GeoObject copiedObject;
    private Sheet sourceSheet;

    private Clipboard() {}

    public static Clipboard getInstance() {
        if (instance == null) {
            instance = new Clipboard();
        }
        return instance;
    }

    /**
     * Copies a selected geo object to the clipboard.
     * @param geoObject The geo object to copy
     * @param sourceSheet The sheet where the object is located
     * @return True if copied successfully, false otherwise
     */
    public boolean copy(GeoObject geoObject, Sheet sourceSheet) {
        if (geoObject.isSelected()) {
            this.copiedObject = geoObject;
            this.sourceSheet = sourceSheet;
            return true;
        }
        return false;
    }

    /**
     * Pastes the copied geo object to the target sheet.
     * @param targetSheet The target sheet
     * @return True if pasted successfully, false otherwise
     */
    public boolean paste(Sheet targetSheet) {
        if (copiedObject != null && targetSheet != sourceSheet) {
            return targetSheet.addGeoObject(copiedObject);
        }
        return false;
    }

    public GeoObject getCopiedObject() {
        return copiedObject;
    }

    public Sheet getSourceSheet() {
        return sourceSheet;
    }
}

 class Main {
public Main() {
    }
    public static void main(String[] args) {
        // Example usage
        Document document = new Document();
        Sheet sheet1 = new Sheet("Sheet1");
        Sheet sheet2 = new Sheet("Sheet2");

        // Add sheets to document
        document.addSheet(sheet1);
        document.addSheet(sheet2);

        // Create geo objects
        Circle circle = new Circle(5.0, "red");
        Rectangle rectangle = new Rectangle(10.0, 20.0, "blue");

        // Add geo objects to sheet1
        sheet1.addGeoObject(circle);
        sheet1.addGeoObject(rectangle);

        // Select and copy circle
        sheet1.selectGeoObject(circle);
        document.getClipboard().copy(circle, sheet1);

        // Paste circle to sheet2
        document.getClipboard().paste(sheet2);

        // Move rectangle from sheet1 to sheet2
        sheet1.moveGeoObject(rectangle, sheet2);
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:20:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
