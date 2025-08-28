import java.util.ArrayList;
import java.util.List;

/**
 * Represents a carpenter who can work on a timbered house.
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
 * Represents a timbered house composed of logs, bricks, and nails.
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
    public TimberedHouse(String hid) {
        this.hid = hid;
        this.carpenters = new ArrayList<>();
    }

    public String getHid() {
        return hid;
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

    public int getBricks() {
        return bricks;
    }

    public int getNails() {
        return nails;
    }

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    /**
     * Validates the parameters and creates a timbered house.
     * @param rooms Number of rooms.
     * @param floors Number of floors.
     * @param logs Number of logs (5-10).
     * @param bricks Number of bricks (200-400).
     * @param nails Number of nails (1000-2000).
     * @return True if the house is created, false otherwise.
     */
    public boolean createHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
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
     * @param carpenter The carpenter to add.
     * @return True if the carpenter is added, false if they are already assigned to another house.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter == null || carpenters.contains(carpenter)) {
            return false;
        }
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Removes a carpenter from the house.
     * @param cid The ID of the carpenter to remove.
     * @return True if the carpenter is removed, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds building materials to the house.
     * @param logs Change in the number of logs.
     * @param bricks Change in the number of bricks.
     * @param nails Change in the number of nails.
     * @return True if the materials are added successfully, false if it exceeds limits.
     */
    public boolean addBuildingMaterials(int logs, int bricks, int nails) {
        int newLogs = this.logs + logs;
        int newBricks = this.bricks + bricks;
        int newNails = this.nails + nails;

        if (newLogs < 5 || newLogs > 10 || newBricks < 200 || newBricks > 400 || newNails < 1000 || newNails > 2000) {
            return false;
        }

        this.logs = newLogs;
        this.bricks = newBricks;
        this.nails = newNails;
        return true;
    }

    /**
     * Calculates the daily labor cost for the assigned carpenters.
     * @return The total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLaborCost() {
        double totalWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0; // 8 hours of work
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:54:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
