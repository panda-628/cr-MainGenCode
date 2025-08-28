import java.util.ArrayList;
import java.util.List;

/**
 * Represents a carpenter working on timbered houses.
 */
 class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse currentHouse;

    /**
     * Constructs a new Carpenter with the specified details.
     *
     * @param cid         The unique ID of the carpenter
     * @param name        The name of the carpenter
     * @param hourlyWage  The hourly wage of the carpenter
     */
public Carpenter() {
    }
    public Carpenter(int cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

    // Getters and setters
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

    public TimberedHouse getCurrentHouse() {
        return currentHouse;
    }

    public void setCurrentHouse(TimberedHouse currentHouse) {
        this.currentHouse = currentHouse;
    }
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
    private List<Carpenter> carpenters = new ArrayList<>();

    /**
     * Validates building material counts.
     *
     * @param logs   Number of logs
     * @param bricks Number of bricks
     * @param nails  Number of nails
     * @return true if materials are within valid ranges, false otherwise
     */
public TimberedHouse() {
    }
    public static boolean areMaterialCountsValid(int logs, int bricks, int nails) {
        return (logs >= 5 && logs <= 10) &&
               (bricks >= 200 && bricks <= 400) &&
               (nails >= 1000 && nails <= 2000);
    }

    /**
     * Constructs a new TimberedHouse after validating material counts.
     *
     * @param rooms  Number of rooms
     * @param floors Number of floors
     * @param logs   Number of logs (5-10)
     * @param bricks Number of bricks (200-400)
     * @param nails  Number of nails (1000-2000)
     * @throws IllegalArgumentException If material counts are invalid
     */
    public TimberedHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (!areMaterialCountsValid(logs, bricks, nails)) {
            throw new IllegalArgumentException("Invalid material counts");
        }
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
    }

    // Getters and setters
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
        return new ArrayList<>(carpenters);
    }

    public void setCarpenters(List<Carpenter> carpenters) {
        this.carpenters = carpenters;
    }

    /**
     * Adds a carpenter to this house if not already assigned elsewhere.
     *
     * @param carpenter Carpenter to add
     * @return true if added successfully, false if carpenter is unavailable
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter == null) {
            return false;
        }
        TimberedHouse currentAssignment = carpenter.getCurrentHouse();
        if (currentAssignment != null && currentAssignment != this) {
            return false; // Carpenter is assigned to a different house
        }
        if (carpenters.contains(carpenter)) {
            return false; // Carpenter already assigned to this house
        }
        carpenters.add(carpenter);
        carpenter.setCurrentHouse(this);
        return true;
    }

    /**
     * Removes a carpenter from this house by CID.
     *
     * @param cid Carpenter ID to remove
     * @return true if found and removed, false otherwise
     */
    public boolean removeCarpenter(int cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid() == cid) {
                carpenters.remove(carpenter);
                carpenter.setCurrentHouse(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Changes log count if new total is valid.
     *
     * @param delta Change in log count
     * @return true if change successful, false if invalid range
     */
    public boolean changeLogs(int delta) {
        int newLogs = logs + delta;
        if (newLogs < 5 || newLogs > 10) {
            return false;
        }
        logs = newLogs;
        return true;
    }

    /**
     * Changes brick count if new total is valid.
     *
     * @param delta Change in brick count
     * @return true if change successful, false if invalid range
     */
    public boolean changeBricks(int delta) {
        int newBricks = bricks + delta;
        if (newBricks < 200 || newBricks > 400) {
            return false;
        }
        bricks = newBricks;
        return true;
    }

    /**
     * Changes nail count if new total is valid.
     *
     * @param delta Change in nail count
     * @return true if change successful, false if invalid range
     */
    public boolean changeNails(int delta) {
        int newNails = nails + delta;
        if (newNails < 1000 || newNails > 2000) {
            return false;
        }
        nails = newNails;
        return true;
    }

    /**
     * Calculates daily labor cost for assigned carpenters.
     *
     * @return Daily labor cost rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        double totalHourlyWage = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalHourlyWage += carpenter.getHourlyWage();
        }
        double dailyCost = totalHourlyWage * 8;
        return Math.round(dailyCost * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:04:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
