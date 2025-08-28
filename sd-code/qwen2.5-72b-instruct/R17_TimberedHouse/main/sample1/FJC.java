import java.util.ArrayList;
import java.util.List;

// Enum for building materials
enum MaterialType {
    LOG, BRICK, NAIL
}

// Class for Building Material
class BuildingMaterial {
    private MaterialType type;
    private int count;

public BuildingMaterial() {
    }
    public BuildingMaterial(MaterialType type, int count) {
        this.type = type;
        this.count = count;
    }

    public MaterialType getType() {
        return type;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}

// Class for Carpenter
class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private Hammer hammer;
    private Saw saw;
    private TimberedHouse assignedHouse;

public Carpenter() {
        this.hammer = new Hammer();
        this.saw = new Saw();
    }
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.hammer = new Hammer();
        this.saw = new Saw();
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

    public Hammer getHammer() {
        return hammer;
    }

    public Saw getSaw() {
        return saw;
    }

    public boolean isAssignedToHouse() {
        return assignedHouse != null;
    }

    public TimberedHouse getAssignedHouse() {
        return assignedHouse;
    }

    public void setAssignedHouse(TimberedHouse assignedHouse) {
        this.assignedHouse = assignedHouse;
    }
}

// Class for Hammer
class Hammer {
    // Add any properties or methods specific to a hammer if needed
public Hammer() {
    }
}

// Class for Saw
class Saw {
    // Add any properties or methods specific to a saw if needed
public Saw() {
    }
}

// Class for Timbered House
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

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    public void setHid(String hid) {
        this.hid = hid;
    }

    public void setRooms(int rooms) {
        this.rooms = rooms;
    }

    public void setFloors(int floors) {
        this.floors = floors;
    }

    public void setLogs(int logs) {
        this.logs = logs;
    }

    public void setBricks(int bricks) {
        this.bricks = bricks;
    }

    public void setNails(int nails) {
        this.nails = nails;
    }

    /**
     * Create a new timbered house.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logs Number of logs required.
     * @param bricks Number of bricks required.
     * @param nails Number of nails required.
     * @return True if the house is created successfully, otherwise false.
     */
    public static boolean createHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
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
        if (carpenter.isAssignedToHouse()) {
            return false;
        }
        carpenters.add(carpenter);
        carpenter.setAssignedHouse(this);
        return true;
    }

    /**
     * Remove a carpenter from the house.
     * @param carpenter The carpenter to remove.
     * @return True if the carpenter is removed successfully, otherwise false.
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        if (!carpenters.remove(carpenter)) {
            return false;
        }
        carpenter.setAssignedHouse(null);
        return true;
    }

    /**
     * Add building materials to the house.
     * @param logs Number of logs to add.
     * @param bricks Number of bricks to add.
     * @param nails Number of nails to add.
     * @return True if the materials are added successfully, otherwise false.
     */
    public boolean addMaterials(int logs, int bricks, int nails) {
        this.logs += logs;
        this.bricks += bricks;
        this.nails += nails;
        return validateMaterials();
    }

    /**
     * Remove building materials from the house.
     * @param logs Number of logs to remove.
     * @param bricks Number of bricks to remove.
     * @param nails Number of nails to remove.
     * @return True if the materials are removed successfully, otherwise false.
     */
    public boolean removeMaterials(int logs, int bricks, int nails) {
        this.logs -= logs;
        this.bricks -= bricks;
        this.nails -= nails;
        return validateMaterials();
    }

    /**
     * Validate the number of building materials.
     * @return True if the materials are within the allowed range, otherwise false.
     */
    private boolean validateMaterials() {
        return logs >= 5 && logs <= 10 && bricks >= 200 && bricks <= 400 && nails >= 1000 && nails <= 2000;
    }

    /**
     * Calculate the daily labor cost for the house.
     * @return The daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = carpenters.stream().mapToDouble(Carpenter::getHourlyWage).sum();
        return Math.round(totalWage * 8 * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:06:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
