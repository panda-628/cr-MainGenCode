import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a carpenter with a unique ID, name, and hourly wage.
 */
 class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private Tool tool;

    /**
     * Constructor for Carpenter.
     * @param cid Unique carpenter ID.
     * @param name Name of the carpenter.
     * @param hourlyWage Hourly wage of the carpenter.
     */
public Carpenter() {
    }
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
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
 * Represents a tool (either hammer or saw).
 */
 class Tool {
    private String type;

    /**
     * Constructor for Tool.
     * @param type Type of the tool (either "hammer" or "saw").
     */
public Tool() {
    }
    public Tool(String type) {
        this.type = type;
    }

    // Getter and Setter
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

/**
 * Represents a timbered house.
 */
 class TimberedHouse {
    private String hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters;

    /**
     * Constructor for TimberedHouse.
     * @param hid Unique house ID.
     * @param rooms Number of rooms.
     * @param floors Number of floors.
     * @param logs Number of logs.
     * @param bricks Number of bricks.
     * @param nails Number of nails.
     */
public TimberedHouse() {
        this.carpenters = new ArrayList<>();
    }
    public TimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new ArrayList<>();
    }

    /**
     * Creates a timbered house with validated counts of materials.
     * @param hid Unique house ID.
     * @param rooms Number of rooms.
     * @param floors Number of floors.
     * @param logs Number of logs.
     * @param bricks Number of bricks.
     * @param nails Number of nails.
     * @return true if house is created successfully, false otherwise.
     */
    public static boolean createTimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false;
        }
        new TimberedHouse(hid, rooms, floors, logs, bricks, nails);
        return true;
    }

    /**
     * Adds a carpenter to the house.
     * @param carpenter Carpenter to add.
     * @return true if carpenter is added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenters.contains(carpenter)) {
            return false;
        }
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Removes a carpenter from the house.
     * @param carpenter Carpenter to remove.
     * @return true if carpenter is removed successfully, false otherwise.
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        return carpenters.remove(carpenter);
    }

    /**
     * Adds building materials (logs, bricks, nails) to the house.
     * @param logs Number of logs to add.
     * @param bricks Number of bricks to add.
     * @param nails Number of nails to add.
     * @return true if materials are added successfully, false otherwise.
     */
    public boolean addMaterials(int logs, int bricks, int nails) {
        this.logs += logs;
        this.bricks += bricks;
        this.nails += nails;
        return validateMaterials();
    }

    /**
     * Removes building materials (logs, bricks, nails) from the house.
     * @param logs Number of logs to remove.
     * @param bricks Number of bricks to remove.
     * @param nails Number of nails to remove.
     * @return true if materials are removed successfully, false otherwise.
     */
    public boolean removeMaterials(int logs, int bricks, int nails) {
        this.logs -= logs;
        this.bricks -= bricks;
        this.nails -= nails;
        return validateMaterials();
    }

    /**
     * Validates the counts of materials.
     * @return true if counts are within valid ranges, false otherwise.
     */
    private boolean validateMaterials() {
        return logs >= 5 && logs <= 10 && bricks >= 200 && bricks <= 400 && nails >= 1000 && nails <= 2000;
    }

    /**
     * Calculates the daily labour cost of the house.
     * @return The daily labour cost rounded to two decimal places.
     */
    public BigDecimal calculateDailyLabourCost() {
        BigDecimal totalWage = BigDecimal.ZERO;
        for (Carpenter carpenter : carpenters) {
            totalWage = totalWage.add(BigDecimal.valueOf(carpenter.getHourlyWage()).multiply(BigDecimal.valueOf(8)));
        }
        return totalWage.setScale(2, RoundingMode.HALF_UP);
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
}
/*=== COMPILE LOG ===
2025-06-30 01:01:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
