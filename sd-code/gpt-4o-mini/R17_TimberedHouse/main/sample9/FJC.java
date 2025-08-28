import java.util.ArrayList;
import java.util.List;

/**
 * Represents a carpenter with unique identification and wage information.
 */
class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;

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
 * Represents a timbered house constructed with logs, bricks, and nails.
 */
class TimberedHouse {
    private String hid;
    private int numRooms;
    private int numFloors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters;

public TimberedHouse() {
        this.carpenters = new ArrayList<>();
    }
    public TimberedHouse(String hid, int numRooms, int numFloors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.numRooms = numRooms;
        this.numFloors = numFloors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new ArrayList<>();
    }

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

    /**
     * Adds a carpenter to the house if not already assigned to another house.
     * @param carpenter The carpenter to add.
     * @return true if the carpenter was added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenters.contains(carpenter)) {
            return false; // Carpenter is already assigned
        }
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Removes a carpenter from the house.
     * @param cid The unique id of the carpenter to remove.
     * @return true if the carpenter was removed, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        return carpenters.removeIf(carpenter -> carpenter.getCid().equals(cid));
    }

    /**
     * Adds building materials if the resulting totals are within allowed ranges.
     * @param logs Change in log count.
     * @param bricks Change in brick count.
     * @param nails Change in nail count.
     * @return true if the materials were updated successfully, false otherwise.
     */
    public boolean updateMaterials(int logs, int bricks, int nails) {
        int newLogs = this.logs + logs;
        int newBricks = this.bricks + bricks;
        int newNails = this.nails + nails;
        if (newLogs >= 5 && newLogs <= 10 && newBricks >= 200 && newBricks <= 400 && newNails >= 1000 && newNails <= 2000) {
            this.logs = newLogs;
            this.bricks = newBricks;
            this.nails = newNails;
            return true;
        }
        return false; // Update rejected due to limits
    }

    /**
     * Calculates the daily labor cost based on the hourly wages of assigned carpenters.
     * @return The total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLaborCost() {
        double totalWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0; // Total wage for 8 hours
    }
}

/**
 * Manages the construction of timbered houses and carpenters.
 */
class ConstructionManager {
    private List<TimberedHouse> houses;

    public ConstructionManager() {
        this.houses = new ArrayList<>();
    }

    /**
     * Creates a new timbered house if the provided parameters are valid.
     * @param hid Unique ID for the timbered house.
     * @param numRooms Number of rooms in the house.
     * @param numFloors Number of floors in the house.
     * @param logs Number of logs for the house.
     * @param bricks Number of bricks for the house.
     * @param nails Number of nails for the house.
     * @return true if the house was created successfully, false otherwise.
     */
    public boolean createTimberedHouse(String hid, int numRooms, int numFloors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false; // Invalid parameters
        }
        TimberedHouse house = new TimberedHouse(hid, numRooms, numFloors, logs, bricks, nails);
        houses.add(house);
        return true;
    }

    /**
     * Adds a carpenter to a specified house.
     * @param house The house to which the carpenter is to be added.
     * @param carpenter The carpenter to add.
     * @return true if the carpenter was added successfully, false otherwise.
     */
    public boolean addCarpenterToHouse(TimberedHouse house, Carpenter carpenter) {
        return house.addCarpenter(carpenter);
    }

    /**
     * Removes a carpenter from a specified house.
     * @param house The house from which the carpenter is to be removed.
     * @param cid The unique id of the carpenter to remove.
     * @return true if the carpenter was removed successfully, false otherwise.
     */
    public boolean removeCarpenterFromHouse(TimberedHouse house, String cid) {
        return house.removeCarpenter(cid);
    }

    /**
     * Updates the building materials of a specified house.
     * @param house The house to update.
     * @param logs Change in log count.
     * @param bricks Change in brick count.
     * @param nails Change in nail count.
     * @return true if materials were updated successfully, false otherwise.
     */
    public boolean updateHouseMaterials(TimberedHouse house, int logs, int bricks, int nails) {
        return house.updateMaterials(logs, bricks, nails);
    }

    /**
     * Calculates the daily labor cost for a specified house.
     * @param house The house for which to calculate the labor cost.
     * @return The daily labor cost for the house.
     */
    public double calculateHouseDailyLaborCost(TimberedHouse house) {
        return house.calculateDailyLaborCost();
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:51:26
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
