import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

 class TimberedHouse {
    private String hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters = new ArrayList<>();

    /**
     * Validates material counts (logs: 5-10, bricks: 200-400, nails: 1000-2000).
     * 
     * @return true if all materials are within valid ranges; false otherwise.
     */
public TimberedHouse() {
    }
    private boolean validateMaterials() {
        return logs >= 5 && logs <= 10 && 
               bricks >= 200 && bricks <= 400 && 
               nails >= 1000 && nails <= 2000;
    }

    /**
     * Creates a new TimberedHouse if material counts are valid.
     * 
     * @param hid Unique house ID.
     * @param rooms Number of rooms.
     * @param floors Number of floors.
     * @param logs Count of logs (must be 5-10).
     * @param bricks Count of bricks (must be 200-400).
     * @param nails Count of nails (must be 1000-2000).
     * @return New TimberedHouse instance if valid; null otherwise.
     */
    public static TimberedHouse createTimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return null;
        }
        return new TimberedHouse(hid, rooms, floors, logs, bricks, nails);
    }

    // Private constructor for factory method
    private TimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
    }

    /**
     * Adds a carpenter to this house if they are not assigned elsewhere.
     * 
     * @param carpenter Carpenter to add.
     * @return true if carpenter was added; false if carpenter is already assigned to another house.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getCurrentHouse() != null) {
            return false;
        }
        carpenters.add(carpenter);
        carpenter.setCurrentHouse(this);
        return true;
    }

    /**
     * Removes a carpenter from this house by cid.
     * 
     * @param cid Unique ID of the carpenter to remove.
     * @return true if carpenter was found and removed; false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        Iterator<Carpenter> iterator = carpenters.iterator();
        while (iterator.hasNext()) {
            Carpenter c = iterator.next();
            if (c.getCid().equals(cid)) {
                iterator.remove();
                c.setCurrentHouse(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Updates the log count and validates the new material totals.
     * 
     * @param delta Change in log count (positive to add, negative to remove).
     * @return true if update is valid and applied; false otherwise.
     */
    public boolean updateLogs(int delta) {
        int newLogs = logs + delta;
        if (newLogs < 0) return false; // Prevent negative counts

        int oldLogs = logs;
        logs = newLogs;
        if (validateMaterials()) {
            return true;
        }
        logs = oldLogs; // Revert if invalid
        return false;
    }

    /**
     * Updates the brick count and validates the new material totals.
     * 
     * @param delta Change in brick count (positive to add, negative to remove).
     * @return true if update is valid and applied; false otherwise.
     */
    public boolean updateBricks(int delta) {
        int newBricks = bricks + delta;
        if (newBricks < 0) return false;

        int oldBricks = bricks;
        bricks = newBricks;
        if (validateMaterials()) {
            return true;
        }
        bricks = oldBricks;
        return false;
    }

    /**
     * Updates the nail count and validates the new material totals.
     * 
     * @param delta Change in nail count (positive to add, negative to remove).
     * @return true if update is valid and applied; false otherwise.
     */
    public boolean updateNails(int delta) {
        int newNails = nails + delta;
        if (newNails < 0) return false;

        int oldNails = nails;
        nails = newNails;
        if (validateMaterials()) {
            return true;
        }
        nails = oldNails;
        return false;
    }

    /**
     * Calculates the daily labor cost for all carpenters assigned to this house.
     * (Hourly wages summed and multiplied by 8 hours, rounded to two decimal places).
     * 
     * @return Daily labor cost as a double rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalHourlyWage = carpenters.stream()
            .mapToDouble(Carpenter::getHourlyWage)
            .sum();
        double dailyCost = totalHourlyWage * 8;
        return Math.round(dailyCost * 100.0) / 100.0;
    }

    // Getters and Setters
    public String getHid() { return hid; }
    public void setHid(String hid) { this.hid = hid; }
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

 class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse currentHouse;

    /**
     * Sets the current house for this carpenter.
     * (Package-private to enforce bidirectional updates via TimberedHouse methods).
     * 
     * @param house TimberedHouse to assign.
     */
public Carpenter() {
    }
    void setCurrentHouse(TimberedHouse house) {
        this.currentHouse = house;
    }

    // Getters and Setters
    public String getCid() { return cid; }
    public void setCid(String cid) { this.cid = cid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public TimberedHouse getCurrentHouse() { return currentHouse; }
}
/*=== COMPILE LOG ===
2025-07-01 19:09:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
