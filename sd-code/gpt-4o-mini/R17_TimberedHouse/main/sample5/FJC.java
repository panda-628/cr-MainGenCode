import java.util.ArrayList;
import java.util.List;

/**
 * Represents a carpenter who can work on constructing timbered houses.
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

    public String getName() {
        return name;
    }

    public double getHourlyWage() {
        return hourlyWage;
    }

    public void setHourlyWage(double hourlyWage) {
        this.hourlyWage = hourlyWage;
    }
}

/**
 * Represents a timbered house constructed using logs, bricks, and nails.
 */
class TimberedHouse {
    private String hid;
    private int rooms;
    private int floors;
    private BuildingMaterials materials;
    private List<Carpenter> carpenters;

public TimberedHouse() {
        this.carpenters = new ArrayList<>();
    }
    public TimberedHouse(String hid, int rooms, int floors, BuildingMaterials materials) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.materials = materials;
        this.carpenters = new ArrayList<>();
    }

    public String getHid() {
        return hid;
    }

    public int getRooms() {
        return rooms;
    }

    public int getFloors() {
        return floors;
    }

    public BuildingMaterials getMaterials() {
        return materials;
    }

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    /**
     * Adds a carpenter to this house.
     * @param carpenter The carpenter to be added.
     * @return true if the carpenter was added, false if already assigned elsewhere.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenters.contains(carpenter)) {
            return false; // Carpenter already assigned
        }
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Removes a carpenter from this house.
     * @param cid The ID of the carpenter to remove.
     * @return true if the carpenter was removed, false if not found.
     */
    public boolean removeCarpenter(String cid) {
        return carpenters.removeIf(carpenter -> carpenter.getCid().equals(cid));
    }

    /**
     * Adjusts the building materials for this house.
     * @param logs The number of logs to add (can be negative).
     * @param bricks The number of bricks to add (can be negative).
     * @param nails The number of nails to add (can be negative).
     * @return true if the materials were adjusted successfully, false if limits are exceeded.
     */
    public boolean adjustBuildingMaterials(int logs, int bricks, int nails) {
        int newLogs = materials.getLogs() + logs;
        int newBricks = materials.getBricks() + bricks;
        int newNails = materials.getNails() + nails;

        if (newLogs < 5 || newLogs > 10 || newBricks < 200 || newBricks > 400 || newNails < 1000 || newNails > 2000) {
            return false; // Invalid material counts
        }

        materials.setLogs(newLogs);
        materials.setBricks(newBricks);
        materials.setNails(newNails);
        return true;
    }

    /**
     * Calculates the daily labor cost based on the assigned carpenters' hourly wages.
     * @return The total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLaborCost() {
        double totalCost = carpenters.stream().mapToDouble(Carpenter::getHourlyWage).sum();
        return Math.round(totalCost * 8 * 100.0) / 100.0; // 8 hours workday
    }
}

/**
 * Represents the building materials used in constructing a timbered house.
 */
class BuildingMaterials {
    private int logs;
    private int bricks;
    private int nails;

public BuildingMaterials() {
    }
    public BuildingMaterials(int logs, int bricks, int nails) {
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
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
}

/**
 * Manages the construction of timbered houses including carpenters and building materials.
 */
class ConstructionManagement {
    private List<TimberedHouse> houses;

    public ConstructionManagement() {
        this.houses = new ArrayList<>();
    }

    /**
     * Creates a new timbered house if the requirements are met.
     * @param hid The unique ID of the house.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logs The number of logs.
     * @param bricks The number of bricks.
     * @param nails The number of nails.
     * @return true if the house was created, false if validation failed.
     */
    public boolean createTimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false; // Validation failed
        }

        BuildingMaterials materials = new BuildingMaterials(logs, bricks, nails);
        TimberedHouse house = new TimberedHouse(hid, rooms, floors, materials);
        houses.add(house);
        return true;
    }

    public List<TimberedHouse> getHouses() {
        return houses;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:52:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
