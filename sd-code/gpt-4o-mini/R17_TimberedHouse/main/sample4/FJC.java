import java.util.ArrayList;
import java.util.List;

/**
 * Represents a carpenter who can work on timbered houses.
 */
class Carpenter {
    private String cid; // Unique ID for the carpenter
    private String name; // Name of the carpenter
    private double hourlyWage; // Hourly wage of the carpenter

public Carpenter() {
    }
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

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
}

/**
 * Represents a timbered house consisting of logs, bricks, nails, and carpenters.
 */
class TimberedHouse {
    private static final int MIN_LOGS = 5;
    private static final int MAX_LOGS = 10;
    private static final int MIN_BRICKS = 200;
    private static final int MAX_BRICKS = 400;
    private static final int MIN_NAILS = 1000;
    private static final int MAX_NAILS = 2000;

    private List<Carpenter> carpenters;
    private int logs;
    private int bricks;
    private int nails;
    private int rooms;
    private int floors;
    private String hid; // Unique ID for the timbered house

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
     * Creates a timbered house with validation of materials.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logs Number of logs for the house.
     * @param bricks Number of bricks for the house.
     * @param nails Number of nails for the house.
     * @return True if the house is created successfully; false otherwise.
     */
    public boolean createTimberedHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < MIN_LOGS || logs > MAX_LOGS || 
            bricks < MIN_BRICKS || bricks > MAX_BRICKS || 
            nails < MIN_NAILS || nails > MAX_NAILS) {
            return false;
        }
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        return true;
    }

    /**
     * Adds a carpenter to the house.
     * @param carpenter The carpenter to be added.
     * @return True if the carpenter is added successfully; false if already assigned elsewhere.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenters.contains(carpenter)) {
            return false; // Carpenter already assigned
        }
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Removes a carpenter from the house.
     * @param cid Unique ID of the carpenter to be removed.
     * @return True if the carpenter was removed; false if not found.
     */
    public boolean removeCarpenter(String cid) {
        return carpenters.removeIf(carpenter -> carpenter.getCid().equals(cid));
    }

    /**
     * Adds building materials to the house.
     * @param logs Number of logs to add.
     * @param bricks Number of bricks to add.
     * @param nails Number of nails to add.
     * @return True if the materials were added successfully; false otherwise.
     */
    public boolean addBuildingMaterials(int logs, int bricks, int nails) {
        int newLogs = this.logs + logs;
        int newBricks = this.bricks + bricks;
        int newNails = this.nails + nails;

        if (newLogs < MIN_LOGS || newLogs > MAX_LOGS ||
            newBricks < MIN_BRICKS || newBricks > MAX_BRICKS ||
            newNails < MIN_NAILS || newNails > MAX_NAILS) {
            return false;
        }

        this.logs = newLogs;
        this.bricks = newBricks;
        this.nails = newNails;
        return true;
    }

    /**
     * Removes building materials from the house.
     * @param logs Number of logs to remove.
     * @param bricks Number of bricks to remove.
     * @param nails Number of nails to remove.
     * @return True if the materials were removed successfully; false otherwise.
     */
    public boolean removeBuildingMaterials(int logs, int bricks, int nails) {
        return addBuildingMaterials(-logs, -bricks, -nails);
    }

    /**
     * Calculates the daily labor cost for the carpenters assigned to the house.
     * @return The daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLaborCost() {
        double totalWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0; // 8 hours in a day
    }

    // Getters and Setters
    public String getHid() {
        return hid;
    }

    public void setHid(String hid) {
        this.hid = hid;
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

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:51:46
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
