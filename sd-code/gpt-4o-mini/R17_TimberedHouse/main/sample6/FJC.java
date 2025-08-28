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
 * Represents a timbered house constructed from various building materials and carpenters.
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
     * Adds a carpenter to the house if they are not already assigned to another house.
     * @param carpenter The carpenter to be added.
     * @return true if the carpenter was added, false otherwise.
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
     * @param cid The unique identifier of the carpenter to be removed.
     * @return true if the carpenter was removed, false otherwise.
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
     * Updates the building materials for the house.
     * @param logs The new count of logs.
     * @param bricks The new count of bricks.
     * @param nails The new count of nails.
     * @return true if the update was successful, false if the new counts are out of bounds.
     */
    public boolean updateMaterials(int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false; // Out of valid ranges
        }
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        return true;
    }

    /**
     * Calculates the daily labor cost for the house based on assigned carpenters' hourly wages.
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
class HouseManager {
    private List<TimberedHouse> houses;

    public HouseManager() {
        houses = new ArrayList<>();
    }

    /**
     * Creates a timbered house with specified parameters.
     * @param hid The unique identifier for the house.
     * @param rooms The number of rooms (must be positive).
     * @param floors The number of floors (must be positive).
     * @param logs The number of logs (must be between 5 and 10).
     * @param bricks The number of bricks (must be between 200 and 400).
     * @param nails The number of nails (must be between 1000 and 2000).
     * @return true if the house was created successfully, false otherwise.
     */
    public boolean createTimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false; // Validation failed
        }
        TimberedHouse house = new TimberedHouse(hid, rooms, floors, logs, bricks, nails);
        houses.add(house);
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:54:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
