import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Represents a timbered house consisting of logs, bricks, nails, and carpenters.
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
     * Constructs a new timbered house with the specified attributes.
     * @param hid Unique house identifier
     * @param rooms Number of rooms
     * @param floors Number of floors
     * @param logs Number of logs
     * @param bricks Number of bricks
     * @param nails Number of nails
     * @return true if the house is created successfully, false otherwise
     */
public TimberedHouse() {
    }
    public boolean createHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false;
        }
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new ArrayList<>();
        return true;
    }

    /**
     * Adds a carpenter to the house.
     * @param carpenter The carpenter to add
     * @return true if the carpenter is added successfully, false otherwise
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
     * @param carpenter The carpenter to remove
     * @return true if the carpenter is removed successfully, false otherwise
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        return carpenters.remove(carpenter);
    }

    /**
     * Adds logs to the house.
     * @param logs Number of logs to add
     * @return true if the logs are added successfully, false otherwise
     */
    public boolean addLogs(int logs) {
        if (this.logs + logs > 10) {
            return false;
        }
        this.logs += logs;
        return true;
    }

    /**
     * Adds bricks to the house.
     * @param bricks Number of bricks to add
     * @return true if the bricks are added successfully, false otherwise
     */
    public boolean addBricks(int bricks) {
        if (this.bricks + bricks > 400) {
            return false;
        }
        this.bricks += bricks;
        return true;
    }

    /**
     * Adds nails to the house.
     * @param nails Number of nails to add
     * @return true if the nails are added successfully, false otherwise
     */
    public boolean addNails(int nails) {
        if (this.nails + nails > 2000) {
            return false;
        }
        this.nails += nails;
        return true;
    }

    /**
     * Calculates the daily labour cost for the house.
     * @return The daily labour cost rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        BigDecimal totalWage = BigDecimal.ZERO;
        for (Carpenter carpenter : carpenters) {
            totalWage = totalWage.add(BigDecimal.valueOf(carpenter.getHourlyWage()).multiply(BigDecimal.valueOf(8)));
        }
        return totalWage.setScale(2, RoundingMode.HALF_UP).doubleValue();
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

/**
 * Represents a carpenter with a unique ID, name, hourly wage, and tools.
 */
 class Carpenter {
    private String cid;
    private String name;
    private int hourlyWage;
    private Tool tools;

    /**
     * Constructs a new carpenter with the specified attributes.
     * @param cid Unique carpenter identifier
     * @param name Name of the carpenter
     * @param hourlyWage Hourly wage of the carpenter
     */
public Carpenter() {
        this.tools = new Tool();
    }
    public Carpenter(String cid, String name, int hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.tools = new Tool();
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

    public Tool getTools() {
        return tools;
    }

    public void setTools(Tool tools) {
        this.tools = tools;
    }
}

/**
 * Represents the tools used by a carpenter, which include a hammer and a saw.
 */
 class Tool {
    private boolean hammer;
    private boolean saw;

    // Getters and Setters
public Tool() {
    }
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
/*=== COMPILE LOG ===
2025-06-30 01:01:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
