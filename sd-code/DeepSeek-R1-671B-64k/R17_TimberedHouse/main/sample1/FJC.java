import java.util.ArrayList;
import java.util.List;

 class TimberedHouse {
    private int hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters = new ArrayList<>();

public TimberedHouse() {
    }
    public TimberedHouse(int hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
    }

    // Getters and Setters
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

    /**
     * Adjusts logs, bricks, and nails by specified deltas.
     * Validates new counts are within allowed ranges before applying changes.
     * 
     * @param logsDelta Change in logs (positive to add, negative to remove)
     * @param bricksDelta Change in bricks
     * @param nailsDelta Change in nails
     * @return true if all adjustments are within range and applied; false otherwise
     */
    public boolean adjustBuildingMaterials(int logsDelta, int bricksDelta, int nailsDelta) {
        int newLogs = logs + logsDelta;
        int newBricks = bricks + bricksDelta;
        int newNails = nails + nailsDelta;
        
        if (newLogs < 5 || newLogs > 10) return false;
        if (newBricks < 200 || newBricks > 400) return false;
        if (newNails < 1000 || newNails > 2000) return false;
        
        logs = newLogs;
        bricks = newBricks;
        nails = newNails;
        return true;
    }

    /**
     * Adds a carpenter to this house if not already assigned elsewhere.
     * Updates bidirectional relationship.
     * 
     * @param carpenter Carpenter to add
     * @return true if added; false if carpenter is already assigned to another house
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getCurrentHouse() != null) return false;
        carpenters.add(carpenter);
        carpenter.setCurrentHouse(this);
        return true;
    }

    /**
     * Removes a carpenter from this house.
     * Updates bidirectional relationship.
     * 
     * @param carpenter Carpenter to remove
     * @return true if removed; false if carpenter was not assigned to this house
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        if (carpenter.getCurrentHouse() != this) return false;
        boolean removed = carpenters.remove(carpenter);
        if (removed) carpenter.setCurrentHouse(null);
        return removed;
    }

    /**
     * Calculates daily labor cost for this house.
     * Sums hourly wages of all carpenters and multiplies by 8 hours.
     * 
     * @return Daily labor cost rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        double totalHourlyWage = carpenters.stream()
            .mapToDouble(Carpenter::getHourlyWage)
            .sum();
        double dailyCost = totalHourlyWage * 8;
        return Math.round(dailyCost * 100.0) / 100.0;
    }
}

 class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse currentHouse;

public Carpenter() {
    }
    public Carpenter(int cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

    // Getters and Setters
    public int getCid() { return cid; }
    public void setCid(int cid) { this.cid = cid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public TimberedHouse getCurrentHouse() { return currentHouse; }
    public void setCurrentHouse(TimberedHouse currentHouse) { this.currentHouse = currentHouse; }
}

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

 class ConstructionManager {
    private List<TimberedHouse> houses = new ArrayList<>();
    private List<Carpenter> carpenters = new ArrayList<>();
    private int nextHouseId = 1;

    // Getters and Setters
public ConstructionManager() {
    }
    public List<TimberedHouse> getHouses() { return houses; }
    public void setHouses(List<TimberedHouse> houses) { this.houses = houses; }
    public List<Carpenter> getCarpenters() { return carpenters; }
    public void setCarpenters(List<Carpenter> carpenters) { this.carpenters = carpenters; }

    /**
     * Creates a new timbered house with validated material counts.
     * 
     * @param rooms Number of rooms
     * @param floors Number of floors
     * @param logs Initial logs (must be 5-10)
     * @param bricks Initial bricks (must be 200-400)
     * @param nails Initial nails (must be 1000-2000)
     * @return true if house is created; false if any material count is invalid
     */
    public boolean createTimberedHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10) return false;
        if (bricks < 200 || bricks > 400) return false;
        if (nails < 1000 || nails > 2000) return false;
        
        TimberedHouse house = new TimberedHouse(nextHouseId++, rooms, floors, logs, bricks, nails);
        houses.add(house);
        return true;
    }

    /**
     * Adds a carpenter to a house if not already assigned.
     * 
     * @param hid House ID
     * @param cid Carpenter ID
     * @return true if added; false if house/carpenter not found or carpenter is assigned elsewhere
     */
    public boolean addCarpenterToHouse(int hid, int cid) {
        TimberedHouse house = findHouseById(hid);
        Carpenter carpenter = findCarpenterById(cid);
        if (house == null || carpenter == null) return false;
        return house.addCarpenter(carpenter);
    }

    /**
     * Removes a carpenter from a house.
     * 
     * @param hid House ID
     * @param cid Carpenter ID
     * @return true if removed; false if house/carpenter not found or carpenter not assigned to the house
     */
    public boolean removeCarpenterFromHouse(int hid, int cid) {
        TimberedHouse house = findHouseById(hid);
        Carpenter carpenter = findCarpenterById(cid);
        if (house == null || carpenter == null) return false;
        return house.removeCarpenter(carpenter);
    }

    /**
     * Adjusts building materials for a house atomically.
     * 
     * @param hid House ID
     * @param logsDelta Change in logs
     * @param bricksDelta Change in bricks
     * @param nailsDelta Change in nails
     * @return true if adjustments are valid and applied; false otherwise
     */
    public boolean adjustBuildingMaterials(int hid, int logsDelta, int bricksDelta, int nailsDelta) {
        TimberedHouse house = findHouseById(hid);
        if (house == null) return false;
        return house.adjustBuildingMaterials(logsDelta, bricksDelta, nailsDelta);
    }

    /**
     * Calculates daily labor cost for a house.
     * 
     * @param hid House ID
     * @return Daily labor cost; 0.0 if house not found
     */
    public double calculateDailyLabourCost(int hid) {
        TimberedHouse house = findHouseById(hid);
        if (house == null) return 0.0;
        return house.calculateDailyLabourCost();
    }

    private TimberedHouse findHouseById(int hid) {
        return houses.stream()
            .filter(house -> house.getHid() == hid)
            .findFirst()
            .orElse(null);
    }

    private Carpenter findCarpenterById(int cid) {
        return carpenters.stream()
            .filter(carpenter -> carpenter.getCid() == cid)
            .findFirst()
            .orElse(null);
    }
}
/*=== COMPILE LOG ===
2025-07-01 18:52:14
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample1\src\FJC.java:128: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample1\src\FJC.java:129: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample1\src\FJC.java:130: 错误: 需要 class、interface、enum 或 record
import java.util.Optional;
^
3 个错误
=== END COMPILE LOG ===*/
