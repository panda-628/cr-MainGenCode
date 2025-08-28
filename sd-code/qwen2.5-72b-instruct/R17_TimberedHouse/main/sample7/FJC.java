import java.util.ArrayList;
import java.util.List;

class BuildingMaterial {
    private String type;
    private int count;
    private TimberedHouse house;

public BuildingMaterial() {
    }
    public BuildingMaterial(String type, int count) {
        this.type = type;
        this.count = count;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public TimberedHouse getHouse() {
        return house;
    }

    public void setHouse(TimberedHouse house) {
        this.house = house;
    }
}

class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse currentHouse;
    private Tool hammer;
    private Tool saw;

public Carpenter() {
        this.hammer = new Tool("Hammer");
        this.saw = new Tool("Saw");
    }
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.hammer = new Tool("Hammer");
        this.saw = new Tool("Saw");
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

    public TimberedHouse getCurrentHouse() {
        return currentHouse;
    }

    public void setCurrentHouse(TimberedHouse currentHouse) {
        this.currentHouse = currentHouse;
    }

    public Tool getHammer() {
        return hammer;
    }

    public Tool getSaw() {
        return saw;
    }

    public List<Tool> getTools() {
        List<Tool> tools = new ArrayList<>();
        tools.add(hammer);
        tools.add(saw);
        return tools;
    }
}

class Tool {
    private String name;

public Tool() {
    }
    public Tool(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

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

    /**
     * Create a timbered house.
     * @param hid The unique identifier for the house.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logs The number of logs for the house.
     * @param bricks The number of bricks for the house.
     * @param nails The number of nails for the house.
     * @return True if the house is created successfully, otherwise false.
     */
    public static boolean createHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false;
        }
        TimberedHouse house = new TimberedHouse(hid, rooms, floors, logs, bricks, nails);
        // Add the house to a collection or database if needed
        return true;
    }

    /**
     * Add a carpenter to a house.
     * @param cid The unique identifier for the carpenter.
     * @param carpenter The carpenter to add.
     * @return True if the carpenter is added successfully, otherwise false.
     */
    public boolean addCarpenter(String cid, Carpenter carpenter) {
        if (carpenter.getCurrentHouse() != null) {
            return false;
        }
        carpenter.setCurrentHouse(this);
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Remove a carpenter from a house.
     * @param cid The unique identifier for the carpenter.
     * @return True if the carpenter is removed successfully, otherwise false.
     */
    public boolean removeCarpenter(String cid) {
        Carpenter carpenterToRemove = null;
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenterToRemove = carpenter;
                break;
            }
        }
        if (carpenterToRemove == null) {
            return false;
        }
        carpenterToRemove.setCurrentHouse(null);
        carpenters.remove(carpenterToRemove);
        return true;
    }

    /**
     * Add building materials to a house.
     * @param logs The number of logs to add.
     * @param bricks The number of bricks to add.
     * @param nails The number of nails to add.
     * @return True if the materials are added successfully, otherwise false.
     */
    public boolean addBuildingMaterials(int logs, int bricks, int nails) {
        this.logs += logs;
        this.bricks += bricks;
        this.nails += nails;
        return validateMaterials();
    }

    /**
     * Remove building materials from a house.
     * @param logs The number of logs to remove.
     * @param bricks The number of bricks to remove.
     * @param nails The number of nails to remove.
     * @return True if the materials are removed successfully, otherwise false.
     */
    public boolean removeBuildingMaterials(int logs, int bricks, int nails) {
        this.logs -= logs;
        this.bricks -= bricks;
        this.nails -= nails;
        return validateMaterials();
    }

    /**
     * Validate the range of building materials.
     * @return True if the materials are within the allowed range, otherwise false.
     */
    private boolean validateMaterials() {
        return this.logs >= 5 && this.logs <= 10 &&
               this.bricks >= 200 && this.bricks <= 400 &&
               this.nails >= 1000 && this.nails <= 2000;
    }

    /**
     * Calculate the daily labour cost for the house.
     * @return The daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:07:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
