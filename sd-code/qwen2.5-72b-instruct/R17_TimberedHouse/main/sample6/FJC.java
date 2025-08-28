import java.util.ArrayList;
import java.util.List;

// Abstract class for building materials
abstract class BuildingMaterial {
    protected int count;

public BuildingMaterial() {
    }
    public BuildingMaterial(int count) {
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}

// Concrete classes for building materials
class Log extends BuildingMaterial {
public Log() {
    }
    public Log(int count) {
        super(count);
    }
}

class Brick extends BuildingMaterial {
public Brick() {
    }
    public Brick(int count) {
        super(count);
    }
}

class Nail extends BuildingMaterial {
public Nail() {
    }
    public Nail(int count) {
        super(count);
    }
}

// Carpenter class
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

    public String getCid() {
        return cid;
    }

    public String getName() {
        return name;
    }

    public double getHourlyWage() {
        return hourlyWage;
    }

    public TimberedHouse getAssignedHouse() {
        return assignedHouse;
    }

    public void setAssignedHouse(TimberedHouse assignedHouse) {
        this.assignedHouse = assignedHouse;
    }

    /**
     * Check if the carpenter is assigned to a specific house.
     * @param house The house to check.
     * @return True if the carpenter is assigned to the house, otherwise false.
     */
    public boolean isAssignedToHouse(TimberedHouse house) {
        return this.assignedHouse != null && this.assignedHouse.equals(house);
    }
}

// TimberedHouse class
class TimberedHouse {
    private String hid;
    private int rooms;
    private int floors;
    private Log logs;
    private Brick bricks;
    private Nail nails;
    private List<Carpenter> carpenters;

public TimberedHouse() {
        this.carpenters = new ArrayList<>();
    }
    public TimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = new Log(logs);
        this.bricks = new Brick(bricks);
        this.nails = new Nail(nails);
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

    public Log getLogs() {
        return logs;
    }

    public Brick getBricks() {
        return bricks;
    }

    public Nail getNails() {
        return nails;
    }

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    /**
     * Create a timbered house.
     * @param rooms Number of rooms.
     * @param floors Number of floors.
     * @param logs Number of logs.
     * @param bricks Number of bricks.
     * @param nails Number of nails.
     * @return True if the house is created successfully, otherwise false.
     */
    public static boolean createTimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false;
        }
        new TimberedHouse(hid, rooms, floors, logs, bricks, nails);
        return true;
    }

    /**
     * Add a carpenter to the house.
     * @param carpenter The carpenter to add.
     * @return True if the carpenter is added successfully, otherwise false.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            return false;
        }
        carpenter.setAssignedHouse(this);
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Remove a carpenter from the house.
     * @param carpenter The carpenter to remove.
     * @return True if the carpenter is removed successfully, otherwise false.
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        if (!carpenter.isAssignedToHouse(this)) {
            return false;
        }
        carpenter.setAssignedHouse(null);
        return carpenters.remove(carpenter);
    }

    /**
     * Add building materials to the house.
     * @param logs Number of logs to add.
     * @param bricks Number of bricks to add.
     * @param nails Number of nails to add.
     * @return True if the materials are added successfully, otherwise false.
     */
    public boolean addBuildingMaterials(int logs, int bricks, int nails) {
        this.logs.setCount(this.logs.getCount() + logs);
        this.bricks.setCount(this.bricks.getCount() + bricks);
        this.nails.setCount(this.nails.getCount() + nails);
        return validateMaterialCounts();
    }

    /**
     * Remove building materials from the house.
     * @param logs Number of logs to remove.
     * @param bricks Number of bricks to remove.
     * @param nails Number of nails to remove.
     * @return True if the materials are removed successfully, otherwise false.
     */
    public boolean removeBuildingMaterials(int logs, int bricks, int nails) {
        this.logs.setCount(this.logs.getCount() - logs);
        this.bricks.setCount(this.bricks.getCount() - bricks);
        this.nails.setCount(this.nails.getCount() - nails);
        return validateMaterialCounts();
    }

    /**
     * Validate the counts of building materials.
     * @return True if the counts are within the allowed ranges, otherwise false.
     */
    private boolean validateMaterialCounts() {
        return this.logs.getCount() >= 5 && this.logs.getCount() <= 10 &&
               this.bricks.getCount() >= 200 && this.bricks.getCount() <= 400 &&
               this.nails.getCount() >= 1000 && this.nails.getCount() <= 2000;
    }

    /**
     * Calculate the daily labour cost for the house.
     * @return The daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = carpenters.stream().mapToDouble(Carpenter::getHourlyWage).sum();
        return Math.round(totalWage * 8 * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 11:54:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
