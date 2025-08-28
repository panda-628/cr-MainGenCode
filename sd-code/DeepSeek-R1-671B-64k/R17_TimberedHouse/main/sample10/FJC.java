import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

 class TimberedHouse {
    private String hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private Set<Carpenter> carpenters = new HashSet<>();
    
    // Material constraints
    public static final int MIN_LOGS = 5;
    public static final int MAX_LOGS = 10;
    public static final int MIN_BRICKS = 200;
    public static final int MAX_BRICKS = 400;
    public static final int MIN_NAILS = 1000;
    public static final int MAX_NAILS = 2000;

    /**
     * Constructs a TimberedHouse with validation for material counts.
     * 
     * @param hid Unique house ID
     * @param rooms Number of rooms
     * @param floors Number of floors
     * @param logs Initial log count (5-10)
     * @param bricks Initial brick count (200-400)
     * @param nails Initial nail count (1000-2000)
     * @throws IllegalArgumentException If material counts are invalid
     */
public TimberedHouse() {
    }
    public TimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (!validateMaterialCounts(logs, bricks, nails)) {
            throw new IllegalArgumentException("Invalid material counts");
        }
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
    }

    /**
     * Validates material counts against required ranges.
     * 
     * @param logs Log count to validate
     * @param bricks Brick count to validate
     * @param nails Nail count to validate
     * @return true if all materials are within valid ranges, false otherwise
     */
    public static boolean validateMaterialCounts(int logs, int bricks, int nails) {
        return (logs >= MIN_LOGS && logs <= MAX_LOGS) &&
               (bricks >= MIN_BRICKS && bricks <= MAX_BRICKS) &&
               (nails >= MIN_NAILS && nails <= MAX_NAILS);
    }

    // Getters and setters
    public String getHid() { return hid; }
    public void setHid(String hid) { this.hid = hid; }
    public int getRooms() { return rooms; }
    public void setRooms(int rooms) { this.rooms = rooms; }
    public int getFloors() { return floors; }
    public void setFloors(int floors) { this.floors = floors; }
    public int getLogs() { return logs; }
    public int getBricks() { return bricks; }
    public int getNails() { return nails; }
    public Set<Carpenter> getCarpenters() { return carpenters; }
    public void setCarpenters(Set<Carpenter> carpenters) { this.carpenters = carpenters; }

    /**
     * Adds logs after validating the new count.
     * 
     * @param amount Non-negative number of logs to add
     * @return true if update succeeded, false if validation failed
     */
    public boolean addLogs(int amount) {
        if (amount < 0) return false;
        return updateLogs(logs + amount);
    }

    /**
     * Removes logs after validating the new count.
     * 
     * @param amount Non-negative number of logs to remove
     * @return true if update succeeded, false if validation failed
     */
    public boolean removeLogs(int amount) {
        if (amount < 0) return false;
        return updateLogs(logs - amount);
    }

    private boolean updateLogs(int newValue) {
        if (newValue < MIN_LOGS || newValue > MAX_LOGS) return false;
        logs = newValue;
        return true;
    }

    // Similar methods for bricks and nails
    public boolean addBricks(int amount) {
        if (amount < 0) return false;
        return updateBricks(bricks + amount);
    }

    public boolean removeBricks(int amount) {
        if (amount < 0) return false;
        return updateBricks(bricks - amount);
    }

    private boolean updateBricks(int newValue) {
        if (newValue < MIN_BRICKS || newValue > MAX_BRICKS) return false;
        bricks = newValue;
        return true;
    }

    public boolean addNails(int amount) {
        if (amount < 0) return false;
        return updateNails(nails + amount);
    }

    public boolean removeNails(int amount) {
        if (amount < 0) return false;
        return updateNails(nails - amount);
    }

    private boolean updateNails(int newValue) {
        if (newValue < MIN_NAILS || newValue > MAX_NAILS) return false;
        nails = newValue;
        return true;
    }

    /**
     * Adds a carpenter to this house with bidirectional reference updates.
     * 
     * @param carpenter Carpenter to add
     * @return true if added successfully, false if carpenter already assigned
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getCurrentHouse() != null) return false;
        if (carpenters.add(carpenter)) {
            carpenter.setCurrentHouse(this);
            return true;
        }
        return false;
    }

    /**
     * Removes a carpenter from this house with bidirectional reference updates.
     * 
     * @param carpenter Carpenter to remove
     * @return true if removed successfully, false if carpenter not found
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        if (carpenters.remove(carpenter)) {
            carpenter.setCurrentHouse(null);
            return true;
        }
        return false;
    }

    /**
     * Calculates daily labour cost for all carpenters assigned to this house.
     * 
     * @return Daily labour cost rounded to two decimal places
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
    private String cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse currentHouse;

public Carpenter() {
    }
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

    // Getters and setters
    public String getCid() { return cid; }
    public void setCid(String cid) { this.cid = cid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public TimberedHouse getCurrentHouse() { return currentHouse; }
    
    /**
     * Sets the current house assignment with bidirectional reference updates.
     * 
     * @param house New house assignment (null for removal)
     */
    public void setCurrentHouse(TimberedHouse house) {
        if (this.currentHouse == house) return;
        
        if (this.currentHouse != null) {
            this.currentHouse.getCarpenters().remove(this);
        }
        
        this.currentHouse = house;
        
        if (house != null && !house.getCarpenters().contains(this)) {
            house.getCarpenters().add(this);
        }
    }
}

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

 class ConstructionManager {
    private Map<String, TimberedHouse> houses = new ConcurrentHashMap<>();
    private Map<String, Carpenter> carpenters = new ConcurrentHashMap<>();

    /**
     * Creates a new timbered house after validating material counts.
     * 
     * @param rooms Number of rooms
     * @param floors Number of floors
     * @param logs Initial log count
     * @param bricks Initial brick count
     * @param nails Initial nail count
     * @return true if house created successfully, false if validation failed
     */
public ConstructionManager() {
    }
    public boolean createTimberedHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (!TimberedHouse.validateMaterialCounts(logs, bricks, nails)) {
            return false;
        }
        String hid = UUID.randomUUID().toString();
        TimberedHouse house = new TimberedHouse(hid, rooms, floors, logs, bricks, nails);
        houses.put(hid, house);
        return true;
    }

    /**
     * Adds a carpenter to a house if not already assigned elsewhere.
     * 
     * @param cid Carpenter ID
     * @param hid House ID
     * @return true if added successfully, false if IDs invalid or assignment conflict
     */
    public boolean addCarpenterToHouse(String cid, String hid) {
        Carpenter carpenter = carpenters.get(cid);
        TimberedHouse house = houses.get(hid);
        if (carpenter == null || house == null) return false;
        return house.addCarpenter(carpenter);
    }

    /**
     * Removes a carpenter from their current house assignment.
     * 
     * @param cid Carpenter ID
     * @return true if removed successfully, false if ID invalid or not assigned
     */
    public boolean removeCarpenterFromHouse(String cid) {
        Carpenter carpenter = carpenters.get(cid);
        if (carpenter == null || carpenter.getCurrentHouse() == null) return false;
        return carpenter.getCurrentHouse().removeCarpenter(carpenter);
    }

    // Material update methods delegate to house implementations
    public boolean addLogsToHouse(String hid, int amount) {
        TimberedHouse house = houses.get(hid);
        return house != null && house.addLogs(amount);
    }

    public boolean removeLogsFromHouse(String hid, int amount) {
        TimberedHouse house = houses.get(hid);
        return house != null && house.removeLogs(amount);
    }

    // Similar methods for bricks and nails
    public boolean addBricksToHouse(String hid, int amount) {
        TimberedHouse house = houses.get(hid);
        return house != null && house.addBricks(amount);
    }

    public boolean removeBricksFromHouse(String hid, int amount) {
        TimberedHouse house = houses.get(hid);
        return house != null && house.removeBricks(amount);
    }

    public boolean addNailsToHouse(String hid, int amount) {
        TimberedHouse house = houses.get(hid);
        return house != null && house.addNails(amount);
    }

    public boolean removeNailsFromHouse(String hid, int amount) {
        TimberedHouse house = houses.get(hid);
        return house != null && house.removeNails(amount);
    }

    /**
     * Calculates daily labour cost for a specified house.
     * 
     * @param hid House ID
     * @return Daily labour cost, or -1.0 for invalid ID
     */
    public double calculateDailyLabourCost(String hid) {
        TimberedHouse house = houses.get(hid);
        return house != null ? house.calculateDailyLabourCost() : -1.0;
    }

    // Management methods
    public void addCarpenter(Carpenter carpenter) {
        carpenters.put(carpenter.getCid(), carpenter);
    }

    public void removeCarpenter(String cid) {
        carpenters.remove(cid);
    }

    public TimberedHouse getHouse(String hid) {
        return houses.get(hid);
    }
}
/*=== COMPILE LOG ===
2025-07-01 18:54:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample10\src\FJC.java:216: 错误: 需要 class、interface、enum 或 record
import java.util.UUID;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample10\src\FJC.java:217: 错误: 需要 class、interface、enum 或 record
import java.util.concurrent.ConcurrentHashMap;
^
2 个错误
=== END COMPILE LOG ===*/
