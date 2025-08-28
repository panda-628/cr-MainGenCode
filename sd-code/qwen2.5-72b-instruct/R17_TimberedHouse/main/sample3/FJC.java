import java.util.ArrayList;
import java.util.List;

/**
 * Utility class to validate building material ranges.
 */
class BuildingMaterialValidator {
    private static final int MIN_LOGS = 5, MAX_LOGS = 10;
    private static final int MIN_BRICKS = 200, MAX_BRICKS = 400;
    private static final int MIN_NAILS = 1000, MAX_NAILS = 2000;

    /**
     * Validates the number of logs.
     * @param logs The number of logs to validate.
     * @return true if logs are within the valid range, false otherwise.
     */
public BuildingMaterialValidator() {
    }
    public static boolean validateLogs(int logs) {
        return logs >= MIN_LOGS && logs <= MAX_LOGS;
    }

    /**
     * Validates the number of bricks.
     * @param bricks The number of bricks to validate.
     * @return true if bricks are within the valid range, false otherwise.
     */
    public static boolean validateBricks(int bricks) {
        return bricks >= MIN_BRICKS && bricks <= MAX_BRICKS;
    }

    /**
     * Validates the number of nails.
     * @param nails The number of nails to validate.
     * @return true if nails are within the valid range, false otherwise.
     */
    public static boolean validateNails(int nails) {
        return nails >= MIN_NAILS && nails <= MAX_NAILS;
    }
}

/**
 * Represents a carpenter who works on timbered houses.
 */
class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse assignedHouse;

public Carpenter() {
    }
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

    /**
     * Assigns the carpenter to a house.
     * @param house The house to assign the carpenter to.
     * @return true if the assignment is successful, false if already assigned.
     */
    public boolean assignToHouse(TimberedHouse house) {
        if (this.assignedHouse != null) {
            return false; // Already assigned to another house
        }
        this.assignedHouse = house;
        return true;
    }

    /**
     * Unassigns the carpenter from their current house.
     */
    public void unassignFromHouse() {
        this.assignedHouse = null;
    }

    // Getters and setters
    public String getCid() {
        return cid;
    }

    public double getHourlyWage() {
        return hourlyWage;
    }

    public TimberedHouse getAssignedHouse() {
        return assignedHouse;
    }
}

/**
 * Represents a timbered house with building materials and carpenters.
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
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new ArrayList<>();
    }

    /**
     * Creates a timbered house after validating building material ranges.
     * @param rooms The number of rooms.
     * @param floors The number of floors.
     * @param logs The number of logs.
     * @param bricks The number of bricks.
     * @param nails The number of nails.
     * @return true if the house is created successfully, false otherwise.
     */
    public static boolean createTimberedHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (!BuildingMaterialValidator.validateLogs(logs) ||
            !BuildingMaterialValidator.validateBricks(bricks) ||
            !BuildingMaterialValidator.validateNails(nails)) {
            return false;
        }
        // Create the house (logic omitted for brevity)
        return true;
    }

    /**
     * Adds a carpenter to the house if they are not assigned elsewhere.
     * @param carpenter The carpenter to add.
     * @return true if the carpenter is added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            return false; // Carpenter is already assigned to another house
        }
        if (carpenter.assignToHouse(this)) {
            carpenters.add(carpenter);
            return true;
        }
        return false;
    }

    /**
     * Removes a carpenter from the house.
     * @param cid The ID of the carpenter to remove.
     * @return true if the carpenter is removed successfully, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenter.unassignFromHouse();
                carpenters.remove(carpenter);
                return true;
            }
        }
        return false;
    }

    /**
     * Updates the building materials while ensuring ranges are valid.
     * @param deltaLogs Change in the number of logs.
     * @param deltaBricks Change in the number of bricks.
     * @param deltaNails Change in the number of nails.
     * @return true if the update is successful, false otherwise.
     */
    public boolean updateBuildingMaterials(int deltaLogs, int deltaBricks, int deltaNails) {
        int newLogs = logs + deltaLogs;
        int newBricks = bricks + deltaBricks;
        int newNails = nails + deltaNails;

        if (!BuildingMaterialValidator.validateLogs(newLogs) ||
            !BuildingMaterialValidator.validateBricks(newBricks) ||
            !BuildingMaterialValidator.validateNails(newNails)) {
            return false;
        }

        logs = newLogs;
        bricks = newBricks;
        nails = newNails;
        return true;
    }

    /**
     * Calculates the daily labour cost for the house.
     * @return The daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalHourlyWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalHourlyWage += carpenter.getHourlyWage();
        }
        double dailyCost = totalHourlyWage * 8; // 8 hours per day
        return Math.round(dailyCost * 100.0) / 100.0; // Round to two decimal places
    }

    // Getters and setters
    public String getHid() {
        return hid;
    }

    public int getRooms() {
        return rooms;
    }

    public int getFloors() {
        return floors;
    }

    public int getLogs() {
        return logs;
    }

    public int getBricks() {
        return bricks;
    }

    public int getNails() {
        return nails;
    }
}
/*=== COMPILE LOG ===
2025-06-29 11:55:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
