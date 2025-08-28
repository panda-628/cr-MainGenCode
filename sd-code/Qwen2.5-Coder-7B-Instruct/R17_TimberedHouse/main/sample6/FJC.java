import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a timbered house with properties for logs, bricks, nails, and carpenters.
 */
 class TimberedHouse {
    private String hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters;

public TimberedHouse() {
        this.carpenters = new ArrayList<>();
    }
    public TimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            throw new IllegalArgumentException("Invalid material counts");
        }
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new ArrayList<>();
    }

    // Getters and Setters
    public String getHid() {
        return hid;
    }

    public void setHid(String hid) {
        this.hid = hid;
    }

    public int getRooms() {
        return rooms;
    }

    public void setRooms(int rooms) {
        this.rooms = rooms;
    }

    public int getFloors() {
        return floors;
    }

    public void setFloors(int floors) {
        this.floors = floors;
    }

    public int getLogs() {
        return logs;
    }

    public void setLogs(int logs) {
        this.logs = logs;
    }

    public int getBricks() {
        return bricks;
    }

    public void setBricks(int bricks) {
        this.bricks = bricks;
    }

    public int getNails() {
        return nails;
    }

    public void setNails(int nails) {
        this.nails = nails;
    }

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    public void setCarpenters(List<Carpenter> carpenters) {
        this.carpenters = carpenters;
    }

    /**
     * Adds a carpenter to the house if the carpenter is not already assigned elsewhere.
     * @param carpenter The carpenter to add.
     * @return true if the carpenter was added; otherwise false.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (!carpenters.contains(carpenter)) {
            carpenters.add(carpenter);
            return true;
        }
        return false;
    }

    /**
     * Removes a specific carpenter from the house.
     * @param carpenter The carpenter to remove.
     * @return true if the carpenter was removed; otherwise false.
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        return carpenters.remove(carpenter);
    }

    /**
     * Adds building materials to the house while validating the count.
     * @param materialType The type of material to add (logs, bricks, nails).
     * @param count The count of materials to add.
     * @return true if the addition was successful; otherwise false.
     */
    public boolean addMaterial(String materialType, int count) {
        switch (materialType) {
            case "logs":
                if (logs + count <= 10) {
                    logs += count;
                    return true;
                }
                break;
            case "bricks":
                if (bricks + count <= 400) {
                    bricks += count;
                    return true;
                }
                break;
            case "nails":
                if (nails + count <= 2000) {
                    nails += count;
                    return true;
                }
                break;
        }
        return false;
    }

    /**
     * Removes building materials from the house while validating the count.
     * @param materialType The type of material to remove (logs, bricks, nails).
     * @param count The count of materials to remove.
     * @return true if the removal was successful; otherwise false.
     */
    public boolean removeMaterial(String materialType, int count) {
        switch (materialType) {
            case "logs":
                if (logs - count >= 5) {
                    logs -= count;
                    return true;
                }
                break;
            case "bricks":
                if (bricks - count >= 200) {
                    bricks -= count;
                    return true;
                }
                break;
            case "nails":
                if (nails - count >= 1000) {
                    nails -= count;
                    return true;
                }
                break;
        }
        return false;
    }

    /**
     * Calculates the daily labour cost by summing each assigned carpenter's hourly wage and multiplying by 8 hours, rounded to two decimal places.
     * @return The daily labour cost.
     */
    public BigDecimal calculateDailyLabourCost() {
        BigDecimal totalWage = carpenters.stream()
                .map(carpenter -> BigDecimal.valueOf(carpenter.getHourlyWage()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return totalWage.multiply(BigDecimal.valueOf(8)).setScale(2, RoundingMode.HALF_UP);
    }
}

/**
 * Represents a carpenter with properties for name and hourly wage.
 */
 class Carpenter {
    private String cid;
    private String name;
    private int hourlyWage;
    private List<Tool> tools;

public Carpenter() {
        this.tools = new ArrayList<>();
    }
    public Carpenter(String cid, String name, int hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.tools = new ArrayList<>();
    }

    // Getters and Setters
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

    public int getHourlyWage() {
        return hourlyWage;
    }

    public void setHourlyWage(int hourlyWage) {
        this.hourlyWage = hourlyWage;
    }

    public List<Tool> getTools() {
        return tools;
    }

    public void setTools(List<Tool> tools) {
        this.tools = tools;
    }

    /**
     * Adds a tool to the carpenter.
     * @param tool The tool to add.
     */
    public void addTool(Tool tool) {
        tools.add(tool);
        tool.setCarpenter(this);
    }

    /**
     * Removes a specific tool from the carpenter.
     * @param tool The tool to remove.
     * @return true if the tool was removed; otherwise false.
     */
    public boolean removeTool(Tool tool) {
        if (tools.remove(tool)) {
            tool.setCarpenter(null);
            return true;
        }
        return false;
    }
}

/**
 * Represents a tool with properties for name and a reference to a carpenter.
 */
 class Tool {
    private String id;
    private String name;
    private Carpenter carpenter;

public Tool() {
    }
    public Tool(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Carpenter getCarpenter() {
        return carpenter;
    }

    public void setCarpenter(Carpenter carpenter) {
        this.carpenter = carpenter;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:58:46
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
