import java.util.ArrayList;
import java.util.List;

/**
 * Represents a carpenter with a unique ID, name, and hourly wage.
 */
class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse currentHouse;

public Carpenter() {
        this.currentHouse = null;
    }
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.currentHouse = null;
    }

    // Getters and setters
    public String getCid() { return cid; }
    public void setCid(String cid) { this.cid = cid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public TimberedHouse getCurrentHouse() { return currentHouse; }
    public void setCurrentHouse(TimberedHouse currentHouse) { this.currentHouse = currentHouse; }
}

/**
 * Represents a timbered house with building materials and assigned carpenters.
 */
class TimberedHouse {
    private int hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters;

public TimberedHouse() {
        this.carpenters = new ArrayList<>();
    }
    public TimberedHouse(int hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new ArrayList<>();
    }

    /**
     * Factory method to create a new TimberedHouse instance if the parameters are valid.
     * @param hid The unique house ID.
     * @param rooms The number of rooms.
     * @param floors The number of floors.
     * @param logs The number of logs (5-10).
     * @param bricks The number of bricks (200-400).
     * @param nails The number of nails (1000-2000).
     * @return A new TimberedHouse instance if valid, otherwise null.
     */
    public static TimberedHouse createTimberedHouse(int hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10) return null;
        if (bricks < 200 || bricks > 400) return null;
        if (nails < 1000 || nails > 2000) return null;
        return new TimberedHouse(hid, rooms, floors, logs, bricks, nails);
    }

    /**
     * Adds a carpenter to this house if they are not already assigned elsewhere.
     * @param c The carpenter to add.
     * @return true if successfully added, false otherwise.
     */
    public boolean addCarpenter(Carpenter c) {
        if (c.getCurrentHouse() == null) {
            this.carpenters.add(c);
            c.setCurrentHouse(this);
            return true;
        }
        return false;
    }

    /**
     * Removes a carpenter from this house by their CID.
     * @param cid The carpenter's ID to remove.
     * @return true if successfully removed, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter c : carpenters) {
            if (c.getCid().equals(cid)) {
                this.carpenters.remove(c);
                c.setCurrentHouse(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a specified number of logs to this house, if within the allowed range.
     * @param amount The number of logs to add.
     * @return true if successful, false otherwise.
     */
    public boolean addLogs(int amount) {
        int newLogs = this.logs + amount;
        if (newLogs >= 5 && newLogs <= 10) {
            this.logs = newLogs;
            return true;
        }
        return false;
    }

    /**
     * Removes a specified number of logs from this house, if within the allowed range.
     * @param amount The number of logs to remove.
     * @return true if successful, false otherwise.
     */
    public boolean removeLogs(int amount) {
        int newLogs = this.logs - amount;
        if (newLogs >= 5 && newLogs <= 10) {
            this.logs = newLogs;
            return true;
        }
        return false;
    }

    /**
     * Adds a specified number of bricks to this house, if within the allowed range.
     * @param amount The number of bricks to add.
     * @return true if successful, false otherwise.
     */
    public boolean addBricks(int amount) {
        int newBricks = this.bricks + amount;
        if (newBricks >= 200 && newBricks <= 400) {
            this.bricks = newBricks;
            return true;
        }
        return false;
    }

    /**
     * Removes a specified number of bricks from this house, if within the allowed range.
     * @param amount The number of bricks to remove.
     * @return true if successful, false otherwise.
     */
    public boolean removeBricks(int amount) {
        int newBricks = this.bricks - amount;
        if (newBricks >= 200 && newBricks <= 400) {
            this.bricks = newBricks;
            return true;
        }
        return false;
    }

    /**
     * Adds a specified number of nails to this house, if within the allowed range.
     * @param amount The number of nails to add.
     * @return true if successful, false otherwise.
     */
    public boolean addNails(int amount) {
        int newNails = this.nails + amount;
        if (newNails >= 1000 && newNails <= 2000) {
            this.nails = newNails;
            return true;
        }
        return false;
    }

    /**
     * Removes a specified number of nails from this house, if within the allowed range.
     * @param amount The number of nails to remove.
     * @return true if successful, false otherwise.
     */
    public boolean removeNails(int amount) {
        int newNails = this.nails - amount;
        if (newNails >= 1000 && newNails <= 2000) {
            this.nails = newNails;
            return true;
        }
        return false;
    }

    /**
     * Calculates the daily labour cost for this house.
     * @return The total daily cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double total = 0.0;
        for (Carpenter c : carpenters) {
            total += c.getHourlyWage();
        }
        total *= 8;
        return Math.round(total * 100.0) / 100.0;
    }

    // Getters and setters for all fields
    public int getHid() { return hid; }
    public void setHid(int hid) { this.hid = hid; }
    public int getRooms() { return rooms; }
    public void setRooms(int rooms) { this.rooms = rooms; }
    public int getFloors() { return floors; }
    public void setFloors(int floors) { this.floors = floors; }
    public int getLogs() { return logs; }
    public void setLogs(int logs) { this.logs = logs; }
    public int getBricks() { return bricks; }
    public void setBricks(int bricks) { this.bricks = bricks; }
    public int getNails() { return nails; }
    public void setNails(int nails) { this.nails = nails; }
    public List<Carpenter> getCarpenters() { return carpenters; }
    public void setCarpenters(List<Carpenter> carpenters) { this.carpenters = carpenters; }
}
/*=== COMPILE LOG ===
2025-06-29 21:32:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
