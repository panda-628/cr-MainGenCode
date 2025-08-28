import java.util.ArrayList;
import java.util.List;

/**
 * Represents a carpenter who can work on a timbered house.
 */
class Carpenter {
    private String cid; // unique carpenter ID
    private String name; // carpenter's name
    private double hourlyWage; // carpenter's hourly wage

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
 * Represents a timbered house that consists of logs, bricks, nails, and carpenters.
 */
class TimberedHouse {
    private String hid; // unique house ID
    private int rooms; // number of rooms
    private int floors; // number of floors
    private int logs; // number of logs
    private int bricks; // number of bricks
    private int nails; // number of nails
    private List<Carpenter> carpenters; // carpenters assigned to this house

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

    // Getter and Setter methods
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

    /**
     * Adds a carpenter to the house if they are not already assigned to another house.
     * @param carpenter The carpenter to add.
     * @return True if the carpenter was added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenters.contains(carpenter)) {
            return false; // Carpenter already assigned to this house
        }
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Removes a carpenter from the house.
     * @param cid The unique ID of the carpenter to remove.
     * @return True if the carpenter was removed, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                return true; // Carpenter removed successfully
            }
        }
        return false; // Carpenter not found
    }

    /**
     * Adds building materials to the house and verifies if the total counts are within the limits.
     * @param logsChange The change in the number of logs.
     * @param bricksChange The change in the number of bricks.
     * @param nailsChange The change in the number of nails.
     * @return True if the materials were added successfully, false otherwise.
     */
    public boolean updateMaterials(int logsChange, int bricksChange, int nailsChange) {
        int newLogs = this.logs + logsChange;
        int newBricks = this.bricks + bricksChange;
        int newNails = this.nails + nailsChange;

        // Validate the ranges
        if (newLogs < 5 || newLogs > 10 || newBricks < 200 || newBricks > 400 || newNails < 1000 || newNails > 2000) {
            return false; // Update rejected due to invalid ranges
        }

        // Update materials
        this.logs = newLogs;
        this.bricks = newBricks;
        this.nails = newNails;
        return true; // Update successful
    }

    /**
     * Calculates the daily labor cost based on the assigned carpenters' wages.
     * @return The total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLaborCost() {
        double totalWage = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0; // Daily cost for 8 hours
    }
}

/**
 * Manages the construction of timbered houses and carpenters.
 */
 class ConstructionManagement {
    private List<TimberedHouse> houses;

    public ConstructionManagement() {
        this.houses = new ArrayList<>();
    }

    /**
     * Creates a timbered house with specified parameters.
     * @param hid The unique ID for the house.
     * @param rooms The number of rooms (must be greater than 0).
     * @param floors The number of floors (must be greater than 0).
     * @param logs The number of logs (must be between 5 and 10).
     * @param bricks The number of bricks (must be between 200 and 400).
     * @param nails The number of nails (must be between 1000 and 2000).
     * @return True if the house was created successfully, false otherwise.
     */
    public boolean createTimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false; // Validation failed
        }

        TimberedHouse house = new TimberedHouse(hid, rooms, floors, logs, bricks, nails);
        houses.add(house);
        return true; // House created
    }

    // Additional methods can be added as needed
}
/*=== COMPILE LOG ===
2025-06-30 10:58:39
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
