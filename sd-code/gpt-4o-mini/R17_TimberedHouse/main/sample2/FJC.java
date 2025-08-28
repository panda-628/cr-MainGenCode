import java.util.ArrayList;
import java.util.List;

/**
 * Represents a timbered house constructed from logs, bricks, and nails.
 */
class TimberedHouse {
    private int hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters;

    // Constructor
public TimberedHouse() {
        this.carpenters = new ArrayList<>();
    }
    public TimberedHouse(int hid) {
        this.hid = hid;
        this.carpenters = new ArrayList<>();
    }

    /**
     * Creates a timbered house with specified materials and dimensions.
     * @param rooms Number of rooms (must be > 0).
     * @param floors Number of floors (must be > 0).
     * @param logs Number of logs (5-10).
     * @param bricks Number of bricks (200-400).
     * @param nails Number of nails (1000-2000).
     * @return True if the house is created successfully, otherwise false.
     */
    public boolean createTimberedHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (rooms <= 0 || floors <= 0 || logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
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
     * Adds a carpenter to this house.
     * @param carpenter The carpenter to add.
     * @return True if the carpenter was added, otherwise false.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter != null && !carpenter.isAssigned()) {
            carpenters.add(carpenter);
            carpenter.setAssigned(true);
            return true;
        }
        return false;
    }

    /**
     * Removes a carpenter from this house by their cid.
     * @param cid The cid of the carpenter to remove.
     * @return True if the carpenter was removed, otherwise false.
     */
    public boolean removeCarpenter(int cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid() == cid) {
                carpenters.remove(carpenter);
                carpenter.setAssigned(false);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds building materials to this house.
     * @param logs Number of logs to add.
     * @param bricks Number of bricks to add.
     * @param nails Number of nails to add.
     * @return True if materials were added successfully, otherwise false.
     */
    public boolean addMaterials(int logs, int bricks, int nails) {
        int newLogs = this.logs + logs;
        int newBricks = this.bricks + bricks;
        int newNails = this.nails + nails;

        if (newLogs >= 5 && newLogs <= 10 && newBricks >= 200 && newBricks <= 400 && newNails >= 1000 && newNails <= 2000) {
            this.logs = newLogs;
            this.bricks = newBricks;
            this.nails = newNails;
            return true;
        }
        return false;
    }

    /**
     * Removes building materials from this house.
     * @param logs Number of logs to remove.
     * @param bricks Number of bricks to remove.
     * @param nails Number of nails to remove.
     * @return True if materials were removed successfully, otherwise false.
     */
    public boolean removeMaterials(int logs, int bricks, int nails) {
        int newLogs = this.logs - logs;
        int newBricks = this.bricks - bricks;
        int newNails = this.nails - nails;

        if (newLogs >= 5 && newLogs <= 10 && newBricks >= 200 && newBricks <= 400 && newNails >= 1000 && newNails <= 2000) {
            this.logs = newLogs;
            this.bricks = newBricks;
            this.nails = newNails;
            return true;
        }
        return false;
    }

    /**
     * Calculates the daily labor cost for this house.
     * @return The total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0; // 8 hours of work
    }
}

/**
 * Represents a carpenter with an ID, name, and hourly wage.
 */
class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;
    private boolean assigned;

    // Constructor
public Carpenter() {
        this.assigned = false;
    }
    public Carpenter(int cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.assigned = false;
    }

    public int getCid() {
        return cid;
    }

    public void setCid(int cid) {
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

    public boolean isAssigned() {
        return assigned;
    }

    public void setAssigned(boolean assigned) {
        this.assigned = assigned;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:55:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
