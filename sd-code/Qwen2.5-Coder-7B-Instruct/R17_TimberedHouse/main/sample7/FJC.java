/**
 * Represents a material type (e.g., Logs, Bricks, Nails).
 */
 enum MaterialType {
    LOGS, BRICKS, NAILS
}

/**
 * Represents a material component of a timbered house.
 */
 class Material {
    private MaterialType type;
    private int quantity;

    /**
     * Constructs a Material with the given type and quantity.
     * @param type The type of the material (e.g., Logs, Bricks, Nails).
     * @param quantity The quantity of the material.
     */
public Material() {
    }
    public Material(MaterialType type, int quantity) {
        this.type = type;
        this.quantity = quantity;
    }

    // Getters and setters
    public MaterialType getType() {
        return type;
    }

    public void setType(MaterialType type) {
        this.type = type;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

/**
 * Represents a tool used by a carpenter.
 */
 class Tool {
    private boolean hammer;
    private boolean saw;

    /**
     * Constructs a Tool with the given hammer and saw status.
     * @param hammer True if the tool has a hammer.
     * @param saw True if the tool has a saw.
     */
public Tool() {
    }
    public Tool(boolean hammer, boolean saw) {
        this.hammer = hammer;
        this.saw = saw;
    }

    // Getters and setters
    public boolean isHammer() {
        return hammer;
    }

    public void setHammer(boolean hammer) {
        this.hammer = hammer;
    }

    public boolean isSaw() {
        return saw;
    }

    public void setSaw(boolean saw) {
        this.saw = saw;
    }
}

/**
 * Represents a carpenter who works on timbered houses.
 */
 class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private Tool tool;

    /**
     * Constructs a Carpenter with the given cid, name, hourly wage, and tool.
     * @param cid The unique identifier of the carpenter.
     * @param name The name of the carpenter.
     * @param hourlyWage The hourly wage of the carpenter.
     * @param tool The tool used by the carpenter.
     */
public Carpenter() {
    }
    public Carpenter(String cid, String name, double hourlyWage, Tool tool) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.tool = tool;
    }

    // Getters and setters
    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getHourlyWage() {
        return hourlyWage;
    }

    public void setHourlyWage(double hourlyWage) {
        this.hourlyWage = hourlyWage;
    }

    public Tool getTool() {
        return tool;
    }

    public void setTool(Tool tool) {
        this.tool = tool;
    }
}

/**
 * Represents a timbered house.
 */
 class TimberedHouse {
    private String hid;
    private int numRooms;
    private int numFloors;
    private Material logs;
    private Material bricks;
    private Material nails;
    private List<Carpenter> carpenters;

    /**
     * Constructs a TimberedHouse with the given hid, numRooms, numFloors, and materials.
     * @param hid The unique identifier of the timbered house.
     * @param numRooms The number of rooms in the house.
     * @param numFloors The number of floors in the house.
     * @param logs The logs material.
     * @param bricks The bricks material.
     * @param nails The nails material.
     */
public TimberedHouse() {
        this.carpenters = new ArrayList<>();
    }
    public TimberedHouse(String hid, int numRooms, int numFloors, Material logs, Material bricks, Material nails) {
        this.hid = hid;
        this.numRooms = numRooms;
        this.numFloors = numFloors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new ArrayList<>();
    }

    /**
     * Checks if the house is valid based on material counts.
     * @return True if the house is valid, false otherwise.
     */
    public boolean isValid() {
        return logs.getQuantity() >= 5 && logs.getQuantity() <= 10 &&
               bricks.getQuantity() >= 200 && bricks.getQuantity() <= 400 &&
               nails.getQuantity() >= 1000 && nails.getQuantity() <= 2000;
    }

    /**
     * Adds a carpenter to the house if they are not already assigned.
     * @param carpenter The carpenter to add.
     * @return True if the carpenter was added, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter == null || carpenters.stream().anyMatch(c -> c.getCid().equals(carpenter.getCid()))) {
            return false;
        }
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Removes a carpenter from the house by their cid.
     * @param cid The unique identifier of the carpenter to remove.
     * @return True if the carpenter was removed, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        return carpenters.removeIf(c -> c.getCid().equals(cid));
    }

    /**
     * Adds a specified amount of material to the house.
     * @param type The type of material to add.
     * @param quantity The quantity of material to add.
     * @return True if the material was added, false otherwise.
     */
    public boolean addMaterial(MaterialType type, int quantity) {
        switch (type) {
            case LOGS:
                logs.setQuantity(logs.getQuantity() + quantity);
                break;
            case BRICKS:
                bricks.setQuantity(bricks.getQuantity() + quantity);
                break;
            case NAILS:
                nails.setQuantity(nails.getQuantity() + quantity);
                break;
            default:
                return false;
        }
        return isValid();
    }

    /**
     * Removes a specified amount of material from the house.
     * @param type The type of material to remove.
     * @param quantity The quantity of material to remove.
     * @return True if the material was removed, false otherwise.
     */
    public boolean removeMaterial(MaterialType type, int quantity) {
        switch (type) {
            case LOGS:
                logs.setQuantity(logs.getQuantity() - quantity);
                break;
            case BRICKS:
                bricks.setQuantity(bricks.getQuantity() - quantity);
                break;
            case NAILS:
                nails.setQuantity(nails.getQuantity() - quantity);
                break;
            default:
                return false;
        }
        return isValid();
    }

    /**
     * Calculates the daily labour cost of the house.
     * @return The daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = carpenters.stream().mapToDouble(c -> c.getHourlyWage() * 8).sum();
        return Math.round(totalWage * 100.0) / 100.0;
    }

    // Getters and setters
    public String getHid() {
        return hid;
    }

    public void setHid(String hid) {
        this.hid = hid;
    }

    public int getNumRooms() {
        return numRooms;
    }

    public void setNumRooms(int numRooms) {
        this.numRooms = numRooms;
    }

    public int getNumFloors() {
        return numFloors;
    }

    public void setNumFloors(int numFloors) {
        this.numFloors = numFloors;
    }

    public Material getLogs() {
        return logs;
    }

    public void setLogs(Material logs) {
        this.logs = logs;
    }

    public Material getBricks() {
        return bricks;
    }

    public void setBricks(Material bricks) {
        this.bricks = bricks;
    }

    public Material getNails() {
        return nails;
    }

    public void setNails(Material nails) {
        this.nails = nails;
    }

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    public void setCarpenters(List<Carpenter> carpenters) {
        this.carpenters = carpenters;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:45:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample7\src\FJC.java:145: 错误: 找不到符号
    private List<Carpenter> carpenters;
            ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample7\src\FJC.java:302: 错误: 找不到符号
    public List<Carpenter> getCarpenters() {
           ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample7\src\FJC.java:306: 错误: 找不到符号
    public void setCarpenters(List<Carpenter> carpenters) {
                              ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample7\src\FJC.java:163: 错误: 找不到符号
        this.carpenters = new ArrayList<>();
                              ^
  符号:   类 ArrayList
  位置: 类 TimberedHouse
4 个错误
=== END COMPILE LOG ===*/
