import java.util.ArrayList;
import java.util.List;

/**
 * Represents a timbered house with building materials and assigned carpenters.
 */
 class House {
    private int hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters = new ArrayList<>();

public House() {
    }
    public House(int hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
    }

    // Getters and setters
    public int getHid() { return hid; }
    public void setHid(int hid) { this.hid = hid; }
    public int getRooms() { return rooms; }
    public void setRooms(int rooms) { this.rooms = rooms; }
    public int getFloors() { return floors; }
    public void setFloors(int floors) { this.floors = floors; }
    public int getLogs() { return logs; }
    public int getBricks() { return bricks; }
    public int getNails() { return nails; }
    public List<Carpenter> getCarpenters() { return carpenters; }
    public void setCarpenters(List<Carpenter> carpenters) { this.carpenters = carpenters; }

    /**
     * Adjust the number of logs by the given delta.
     * Validates that the new count is within the allowed range [5,10].
     * 
     * @param delta the change in logs count
     * @return true if the adjustment was within the valid range and was applied, false otherwise
     */
    public boolean adjustLogs(int delta) {
        int newLogs = logs + delta;
        if (newLogs >= 5 && newLogs <= 10) {
            logs = newLogs;
            return true;
        }
        return false;
    }

    /**
     * Adjust the number of bricks by the given delta.
     * Validates that the new count is within the allowed range [200,400].
     * 
     * @param delta the change in bricks count
     * @return true if the adjustment was within the valid range and was applied, false otherwise
     */
    public boolean adjustBricks(int delta) {
        int newBricks = bricks + delta;
        if (newBricks >= 200 && newBricks <= 400) {
            bricks = newBricks;
            return true;
        }
        return false;
    }

    /**
     * Adjust the number of nails by the given delta.
     * Validates that the new count is within the allowed range [1000,2000].
     * 
     * @param delta the change in nails count
     * @return true if the adjustment was within the valid range and was applied, false otherwise
     */
    public boolean adjustNails(int delta) {
        int newNails = nails + delta;
        if (newNails >= 1000 && newNails <= 2000) {
            nails = newNails;
            return true;
        }
        return false;
    }

    /**
     * Add a carpenter to this house.
     * The carpenter must not be currently assigned to any house.
     * 
     * @param carpenter the carpenter to add
     * @return true if the carpenter was added, false if the carpenter is already assigned to another house
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getCurrentHouse() != null) {
            return false;
        }
        carpenter.setCurrentHouse(this);
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Remove a carpenter from this house.
     * 
     * @param carpenter the carpenter to remove
     * @return true if the carpenter was removed, false if the carpenter was not found in this house
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        if (carpenters.remove(carpenter)) {
            carpenter.setCurrentHouse(null);
            return true;
        }
        return false;
    }
}

/**
 * Represents a carpenter with tools and current assignment.
 */
 class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;
    private House currentHouse;

public Carpenter() {
    }
    public Carpenter(int cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

    // Getters and setters
    public int getCid() { return cid; }
    public void setCid(int cid) { this.cid = cid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public House getCurrentHouse() { return currentHouse; }
    public void setCurrentHouse(House currentHouse) { this.currentHouse = currentHouse; }
}

import java.util.ArrayList;
import java.util.List;

/**
 * Manages timbered houses and carpenters with system operations.
 */
 class TimberedHouseSystem {
    private List<House> houses = new ArrayList<>();
    private List<Carpenter> carpenters = new ArrayList<>();
    private int nextHid = 1;
    private int nextCid = 1;

    /**
     * Create a timbered house with the given parameters.
     * Validates the ranges for logs (5-10), bricks (200-400), nails (1000-2000).
     * 
     * @param rooms the number of rooms
     * @param floors the number of floors
     * @param logs the number of logs
     * @param bricks the number of bricks
     * @param nails the number of nails
     * @return true if the house was created, false if the validation fails
     */
public TimberedHouseSystem() {
    }
    public boolean createHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10) return false;
        if (bricks < 200 || bricks > 400) return false;
        if (nails < 1000 || nails > 2000) return false;
        
        House house = new House(nextHid++, rooms, floors, logs, bricks, nails);
        houses.add(house);
        return true;
    }

    /**
     * Add a carpenter to a house by their IDs.
     * Validates that the carpenter is not already assigned to another house.
     * 
     * @param hid the house ID to add the carpenter to
     * @param cid the carpenter ID to be added
     * @return true if successful, false if house/carpenter not found or carpenter is already assigned
     */
    public boolean addCarpenterToHouse(int hid, int cid) {
        House house = findHouseById(hid);
        Carpenter carpenter = findCarpenterById(cid);
        
        if (house == null || carpenter == null) return false;
        return house.addCarpenter(carpenter);
    }

    /**
     * Remove a carpenter from their current house.
     * 
     * @param cid the carpenter ID to be removed
     * @return true if successful, false if carpenter not found or not assigned to any house
     */
    public boolean removeCarpenter(int cid) {
        Carpenter carpenter = findCarpenterById(cid);
        if (carpenter == null || carpenter.getCurrentHouse() == null) {
            return false;
        }
        
        House house = carpenter.getCurrentHouse();
        return house.removeCarpenter(carpenter);
    }

    /**
     * Adjust logs for a house with validation.
     * 
     * @param hid the house ID
     * @param delta change in logs count (positive to add, negative to remove)
     * @return true if successful, false if house not found or new count invalid
     */
    public boolean adjustLogs(int hid, int delta) {
        House house = findHouseById(hid);
        return house != null && house.adjustLogs(delta);
    }

    /**
     * Adjust bricks for a house with validation.
     * 
     * @param hid the house ID
     * @param delta change in bricks count (positive to add, negative to remove)
     * @return true if successful, false if house not found or new count invalid
     */
    public boolean adjustBricks(int hid, int delta) {
        House house = findHouseById(hid);
        return house != null && house.adjustBricks(delta);
    }

    /**
     * Adjust nails for a house with validation.
     * 
     * @param hid the house ID
     * @param delta change in nails count (positive to add, negative to remove)
     * @return true if successful, false if house not found or new count invalid
     */
    public boolean adjustNails(int hid, int delta) {
        House house = findHouseById(hid);
        return house != null && house.adjustNails(delta);
    }

    /**
     * Calculate daily labour cost for a house.
     * Sums hourly wages of all carpenters multiplied by 8 hours.
     * 
     * @param hid the house ID
     * @return daily cost rounded to two decimals, 0.0 if house not found
     */
    public double calculateDailyLabourCost(int hid) {
        House house = findHouseById(hid);
        if (house == null) return 0.0;
        
        double total = house.getCarpenters().stream()
                .mapToDouble(Carpenter::getHourlyWage)
                .sum() * 8;
        
        return Math.round(total * 100.0) / 100.0;
    }

    // Helper methods
    private House findHouseById(int hid) {
        for (House house : houses) {
            if (house.getHid() == hid) {
                return house;
            }
        }
        return null;
    }

    private Carpenter findCarpenterById(int cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid() == cid) {
                return carpenter;
            }
        }
        return null;
    }

    // Additional methods for system management
    public int addCarpenter(String name, double hourlyWage) {
        Carpenter carpenter = new Carpenter(nextCid++, name, hourlyWage);
        carpenters.add(carpenter);
        return carpenter.getCid();
    }
}
/*=== COMPILE LOG ===
2025-07-01 18:52:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample6\src\FJC.java:143: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample6\src\FJC.java:144: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
2 个错误
=== END COMPILE LOG ===*/
