import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a carpenter with a unique ID, name, hourly wage, and current house assignment.
 */
class Carpenter {
    private static Map<Integer, Carpenter> carpenters = new HashMap<>();
    private int cid;
    private String name;
    private double hourlyWage;
    private House currentHouse;

public Carpenter() {
        this.currentHouse = null;
    }
    private Carpenter(int cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.currentHouse = null;
        carpenters.put(cid, this);
    }

    public static Carpenter createCarpenter(int cid, String name, double hourlyWage) {
        return new Carpenter(cid, name, hourlyWage);
    }

    public static Carpenter getCarpenterByCid(int cid) {
        return carpenters.get(cid);
    }

    public int getCid() {
        return cid;
    }

    public void setCid(int cid) {
        this.cid = cid;
        carpenters.put(cid, this);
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

    public House getCurrentHouse() {
        return currentHouse;
    }

    public void setCurrentHouse(House currentHouse) {
        this.currentHouse = currentHouse;
    }
}

/**
 * Represents a timbered house with building materials and assigned carpenters.
 */
class House {
    private int hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters;

public House() {
        this.carpenters = new ArrayList<>();
    }
    public House(int hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new ArrayList<>();
    }

    /**
     * Validates the parameters for creating a timbered house.
     *
     * @param rooms  The number of rooms.
     * @param floors The number of floors.
     * @param logs  The number of logs.
     * @param bricks The number of bricks.
     * @param nails The number of nails.
     * @return True if parameters are valid, false otherwise.
     */
    public static boolean validateParameters(int rooms, int floors, int logs, int bricks, int nails) {
        if (rooms < 1 || floors < 1) return false;
        if (logs < 5 || logs > 10) return false;
        if (bricks < 200 || bricks > 400) return false;
        if (nails < 1000 || nails > 2000) return false;
        return true;
    }

    /**
     * Adds a carpenter to this house if they are not already assigned elsewhere.
     *
     * @param cid The carpenter's ID.
     * @return True if the carpenter was added successfully, false otherwise.
     */
    public boolean addCarpenter(int cid) {
        Carpenter carpenter = Carpenter.getCarpenterByCid(cid);
        if (carpenter != null && carpenter.getCurrentHouse() == null) {
            this.carpenters.add(carpenter);
            carpenter.setCurrentHouse(this);
            return true;
        }
        return false;
    }

    /**
     * Removes a carpenter from this house.
     *
     * @param cid The carpenter's ID.
     * @return True if the carpenter was removed successfully, false otherwise.
     */
    public boolean removeCarpenter(int cid) {
        Carpenter carpenter = Carpenter.getCarpenterByCid(cid);
        if (carpenter != null) {
            if (this.carpenters.remove(carpenter)) {
                carpenter.setCurrentHouse(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a specified number of logs to the house if within the valid range.
     *
     * @param quantity The number of logs to add.
     * @return True if the addition was successful, false otherwise.
     */
    public boolean addLogs(int quantity) {
        int newLogs = this.logs + quantity;
        if (newLogs >= 5 && newLogs <= 10) {
            this.logs = newLogs;
            return true;
        }
        return false;
    }

    /**
     * Removes a specified number of logs from the house if within the valid range.
     *
     * @param quantity The number of logs to remove.
     * @return True if the removal was successful, false otherwise.
     */
    public boolean removeLogs(int quantity) {
        int newLogs = this.logs - quantity;
        if (newLogs >= 5 && newLogs <= 10) {
            this.logs = newLogs;
            return true;
        }
        return false;
    }

    /**
     * Adds a specified number of bricks to the house if within the valid range.
     *
     * @param quantity The number of bricks to add.
     * @return True if the addition was successful, false otherwise.
     */
    public boolean addBricks(int quantity) {
        int newBricks = this.bricks + quantity;
        if (newBricks >= 200 && newBricks <= 400) {
            this.bricks = newBricks;
            return true;
        }
        return false;
    }

    /**
     * Removes a specified number of bricks from the house if within the valid range.
     *
     * @param quantity The number of bricks to remove.
     * @return True if the removal was successful, false otherwise.
     */
    public boolean removeBricks(int quantity) {
        int newBricks = this.bricks - quantity;
        if (newBricks >= 200 && newBricks <= 400) {
            this.bricks = newBricks;
            return true;
        }
        return false;
    }

    /**
     * Adds a specified number of nails to the house if within the valid range.
     *
     * @param quantity The number of nails to add.
     * @return True if the addition was successful, false otherwise.
     */
    public boolean addNails(int quantity) {
        int newNails = this.nails + quantity;
        if (newNails >= 1000 && newNails <= 2000) {
            this.nails = newNails;
            return true;
        }
        return false;
    }

    /**
     * Removes a specified number of nails from the house if within the valid range.
     *
     * @param quantity The number of nails to remove.
     * @return True if the removal was successful, false otherwise.
     */
    public boolean removeNails(int quantity) {
        int newNails = this.nails - quantity;
        if (newNails >= 1000 && newNails <= 2000) {
            this.nails = newNails;
            return true;
        }
        return false;
    }

    /**
     * Calculates the daily labor cost for this house based on the assigned carpenters.
     *
     * @return The daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLaborCost() {
        double totalHourlyWage = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalHourlyWage += carpenter.getHourlyWage();
        }
        double dailyCost = totalHourlyWage * 8; // 8 hours per day
        return Math.round(dailyCost * 100.0) / 100.0;
    }

    // Getters and Setters
    public int getHid() {
        return hid;
    }

    public void setHid(int hid) {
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
2025-06-29 21:40:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
