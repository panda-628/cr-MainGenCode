import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

 class TimberedHouse {
    private int hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters = new ArrayList<>();

    public TimberedHouse() {}

    public TimberedHouse(int hid, int rooms, int floors, int logs, int bricks, int nails) {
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
    public void setLogs(int logs) { this.logs = logs; }
    public int getBricks() { return bricks; }
    public void setBricks(int bricks) { this.bricks = bricks; }
    public int getNails() { return nails; }
    public void setNails(int nails) { this.nails = nails; }
    public List<Carpenter> getCarpenters() { return carpenters; }
    public void setCarpenters(List<Carpenter> carpenters) { this.carpenters = carpenters; }

    /**
     * Update logs count with validation.
     * @param delta Change in logs count (positive to add, negative to remove)
     * @return true if update is within valid range (5-10), false otherwise
     */
    public boolean updateLogs(int delta) {
        int newLogs = logs + delta;
        if (newLogs < 5 || newLogs > 10) return false;
        logs = newLogs;
        return true;
    }

    /**
     * Update bricks count with validation.
     * @param delta Change in bricks count (positive to add, negative to remove)
     * @return true if update is within valid range (200-400), false otherwise
     */
    public boolean updateBricks(int delta) {
        int newBricks = bricks + delta;
        if (newBricks < 200 || newBricks > 400) return false;
        bricks = newBricks;
        return true;
    }

    /**
     * Update nails count with validation.
     * @param delta Change in nails count (positive to add, negative to remove)
     * @return true if update is within valid range (1000-2000), false otherwise
     */
    public boolean updateNails(int delta) {
        int newNails = nails + delta;
        if (newNails < 1000 || newNails > 2000) return false;
        nails = newNails;
        return true;
    }

    /**
     * Calculate daily labour cost for this house.
     * Sums hourly wages of all assigned carpenters multiplied by 8 hours.
     * @return Daily labour cost rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        double totalHourlyWage = carpenters.stream().mapToDouble(Carpenter::getHourlyWage).sum();
        double dailyCost = totalHourlyWage * 8;
        return Math.round(dailyCost * 100.0) / 100.0;
    }
}

 class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse house;

    public Carpenter() {}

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
    public TimberedHouse getHouse() { return house; }
    public void setHouse(TimberedHouse house) { this.house = house; }
}

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

 class TimberedHouseManager {
    private List<TimberedHouse> houses = new ArrayList<>();
    private List<Carpenter> carpenters = new ArrayList<>();

    /**
     * Create a timbered house with validation.
     * @param hid Unique house ID
     * @param rooms Number of rooms
     * @param floors Number of floors
     * @param logs Log count (5-10)
     * @param bricks Brick count (200-400)
     * @param nails Nail count (1000-2000)
     * @return true if house created successfully, false if validation fails or hid exists
     */
public TimberedHouseManager() {
    }
    public boolean createHouse(int hid, int rooms, int floors, int logs, int bricks, int nails) {
        // Validate counts
        if (logs < 5 || logs > 10) return false;
        if (bricks < 200 || bricks > 400) return false;
        if (nails < 1000 || nails > 2000) return false;
        
        // Check unique hid
        if (houses.stream().anyMatch(h -> h.getHid() == hid)) return false;
        
        houses.add(new TimberedHouse(hid, rooms, floors, logs, bricks, nails));
        return true;
    }

    /**
     * Add carpenter to a house if not already assigned.
     * @param hid House ID
     * @param cid Carpenter ID
     * @return true if carpenter added, false if IDs invalid or carpenter busy
     */
    public boolean addCarpenterToHouse(int hid, int cid) {
        TimberedHouse house = findHouse(hid).orElse(null);
        Carpenter carpenter = findCarpenter(cid).orElse(null);
        
        if (house == null || carpenter == null) return false;
        if (carpenter.getHouse() != null) return false;
        
        house.getCarpenters().add(carpenter);
        carpenter.setHouse(house);
        return true;
    }

    /**
     * Remove carpenter from a house.
     * @param hid House ID
     * @param cid Carpenter ID
     * @return true if carpenter removed, false if IDs invalid or not assigned
     */
    public boolean removeCarpenterFromHouse(int hid, int cid) {
        TimberedHouse house = findHouse(hid).orElse(null);
        Carpenter carpenter = findCarpenter(cid).orElse(null);
        
        if (house == null || carpenter == null) return false;
        if (carpenter.getHouse() != house) return false;
        
        boolean removed = house.getCarpenters().remove(carpenter);
        if (removed) carpenter.setHouse(null);
        return removed;
    }

    /**
     * Update logs for a house with validation.
     * @param hid House ID
     * @param delta Change in logs (positive to add, negative to remove)
     * @return true if update valid, false otherwise
     */
    public boolean updateLogs(int hid, int delta) {
        return findHouse(hid)
            .map(house -> house.updateLogs(delta))
            .orElse(false);
    }

    /**
     * Update bricks for a house with validation.
     * @param hid House ID
     * @param delta Change in bricks (positive to add, negative to remove)
     * @return true if update valid, false otherwise
     */
    public boolean updateBricks(int hid, int delta) {
        return findHouse(hid)
            .map(house -> house.updateBricks(delta))
            .orElse(false);
    }

    /**
     * Update nails for a house with validation.
     * @param hid House ID
     * @param delta Change in nails (positive to add, negative to remove)
     * @return true if update valid, false otherwise
     */
    public boolean updateNails(int hid, int delta) {
        return findHouse(hid)
            .map(house -> house.updateNails(delta))
            .orElse(false);
    }

    /**
     * Calculate daily labour cost for a house.
     * @param hid House ID
     * @return Daily cost rounded to two decimals, or 0.0 for invalid ID
     */
    public double calculateDailyLabourCost(int hid) {
        return findHouse(hid)
            .map(TimberedHouse::calculateDailyLabourCost)
            .orElse(0.0);
    }

    // Helper methods
    private Optional<TimberedHouse> findHouse(int hid) {
        return houses.stream().filter(h -> h.getHid() == hid).findFirst();
    }

    private Optional<Carpenter> findCarpenter(int cid) {
        return carpenters.stream().filter(c -> c.getCid() == cid).findFirst();
    }

    // Getters and setters for collections
    public List<TimberedHouse> getHouses() { return houses; }
    public void setHouses(List<TimberedHouse> houses) { this.houses = houses; }
    public List<Carpenter> getCarpenters() { return carpenters; }
    public void setCarpenters(List<Carpenter> carpenters) { this.carpenters = carpenters; }
}
/*=== COMPILE LOG ===
2025-07-01 18:53:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample2\src\FJC.java:114: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample2\src\FJC.java:115: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R17_TimberedHouse_sample2\src\FJC.java:116: 错误: 需要 class、interface、enum 或 record
import java.util.Optional;
^
3 个错误
=== END COMPILE LOG ===*/
