import java.util.ArrayList;
import java.util.List;

/**
 * Represents a carpenter who can work on timbered houses.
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
 * Represents a timbered house with building materials and carpenters.
 */
class TimberedHouse {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters;

public TimberedHouse() {
        this.carpenters = new ArrayList<>();
    }
    public TimberedHouse(String hid, int numberOfRooms, int numberOfFloors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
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

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public void setNumberOfRooms(int numberOfRooms) {
        this.numberOfRooms = numberOfRooms;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public void setNumberOfFloors(int numberOfFloors) {
        this.numberOfFloors = numberOfFloors;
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
     * Creates a timbered house after validating the building material counts.
     * @param numberOfRooms Number of rooms in the house.
     * @param numberOfFloors Number of floors in the house.
     * @param logs Number of logs to be used (5-10).
     * @param bricks Number of bricks to be used (200-400).
     * @param nails Number of nails to be used (1000-2000).
     * @return true if the house is created successfully, false otherwise.
     */
    public boolean createTimberedHouse(int numberOfRooms, int numberOfFloors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false;
        }
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        return true;
    }

    /**
     * Adds a carpenter to the timbered house.
     * @param carpenter The carpenter to be added.
     * @return true if the carpenter is added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        for (Carpenter c : carpenters) {
            if (c.getCid().equals(carpenter.getCid())) {
                return false; // Carpenter already assigned
            }
        }
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Removes a carpenter from the timbered house.
     * @param cid The id of the carpenter to be removed.
     * @return true if the carpenter was removed successfully, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter c : carpenters) {
            if (c.getCid().equals(cid)) {
                carpenters.remove(c);
                return true;
            }
        }
        return false; // Carpenter not found
    }

    /**
     * Updates the number of logs in the house.
     * @param newLogs The new number of logs.
     * @return true if the update is successful, false otherwise.
     */
    public boolean updateLogs(int newLogs) {
        if (newLogs < 5 || newLogs > 10) {
            return false;
        }
        this.logs = newLogs;
        return true;
    }

    /**
     * Updates the number of bricks in the house.
     * @param newBricks The new number of bricks.
     * @return true if the update is successful, false otherwise.
     */
    public boolean updateBricks(int newBricks) {
        if (newBricks < 200 || newBricks > 400) {
            return false;
        }
        this.bricks = newBricks;
        return true;
    }

    /**
     * Updates the number of nails in the house.
     * @param newNails The new number of nails.
     * @return true if the update is successful, false otherwise.
     */
    public boolean updateNails(int newNails) {
        if (newNails < 1000 || newNails > 2000) {
            return false;
        }
        this.nails = newNails;
        return true;
    }

    /**
     * Calculates the daily labor cost for the timbered house based on assigned carpenters.
     * @return The total daily labor cost, rounded to two decimal places.
     */
    public double calculateDailyLaborCost() {
        double totalWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0; // 8 hours work
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:48:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
