import java.util.ArrayList;
import java.util.List;

 class TimberedHouseManager {
    private List<TimberedHouse> houses = new ArrayList<>();
    private List<Carpenter> carpenters = new ArrayList<>();

    /**
     * Create a new timbered house after validating material counts and hid uniqueness.
     * 
     * @param hid Unique house identifier.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logs Count of logs (must be 5-10).
     * @param bricks Count of bricks (must be 200-400).
     * @param nails Count of nails (must be 1000-2000).
     * @return true if house is created successfully; false if validation fails or hid is duplicate.
     */
public TimberedHouseManager() {
    }
    public boolean createTimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        // Validate material ranges
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false;
        }
        // Ensure hid is unique
        if (houses.stream().anyMatch(house -> house.getHid().equals(hid))) {
            return false;
        }
        TimberedHouse house = new TimberedHouse();
        house.setHid(hid);
        house.setRooms(rooms);
        house.setFloors(floors);
        house.setLogs(logs);
        house.setBricks(bricks);
        house.setNails(nails);
        houses.add(house);
        return true;
    }

    /**
     * Add a carpenter to a house if they are not already assigned elsewhere.
     * 
     * @param cid Carpenter ID.
     * @param hid House ID.
     * @return true if carpenter is added; false if carpenter/house not found or carpenter is already assigned.
     */
    public boolean addCarpenterToHouse(String cid, String hid) {
        Carpenter carpenter = findCarpenterByCid(cid);
        TimberedHouse house = findHouseByHid(hid);
        if (carpenter == null || house == null || carpenter.getAssignedHouse() != null) {
            return false;
        }
        return house.addCarpenter(carpenter);
    }

    /**
     * Remove a carpenter from their assigned house by cid.
     * 
     * @param cid Carpenter ID.
     * @return true if carpenter is removed; false if carpenter not found or not assigned.
     */
    public boolean removeCarpenterFromHouse(String cid) {
        Carpenter carpenter = findCarpenterByCid(cid);
        if (carpenter == null || carpenter.getAssignedHouse() == null) {
            return false;
        }
        TimberedHouse house = carpenter.getAssignedHouse();
        return house.removeCarpenter(cid);
    }

    /**
     * Add logs to a house and validate the new count.
     * 
     * @param hid House ID.
     * @param count Number of logs to add.
     * @return true if logs are added and new count is valid (5-10); false otherwise.
     */
    public boolean addLogsToHouse(String hid, int count) {
        TimberedHouse house = findHouseByHid(hid);
        return house != null && house.addLogs(count);
    }

    /**
     * Remove logs from a house and validate the new count.
     * 
     * @param hid House ID.
     * @param count Number of logs to remove.
     * @return true if logs are removed and new count is valid (5-10); false otherwise.
     */
    public boolean removeLogsFromHouse(String hid, int count) {
        TimberedHouse house = findHouseByHid(hid);
        return house != null && house.removeLogs(count);
    }

    /**
     * Add bricks to a house and validate the new count.
     * 
     * @param hid House ID.
     * @param count Number of bricks to add.
     * @return true if bricks are added and new count is valid (200-400); false otherwise.
     */
    public boolean addBricksToHouse(String hid, int count) {
        TimberedHouse house = findHouseByHid(hid);
        return house != null && house.addBricks(count);
    }

    /**
     * Remove bricks from a house and validate the new count.
     * 
     * @param hid House ID.
     * @param count Number of bricks to remove.
     * @return true if bricks are removed and new count is valid (200-400); false otherwise.
     */
    public boolean removeBricksFromHouse(String hid, int count) {
        TimberedHouse house = findHouseByHid(hid);
        return house != null && house.removeBricks(count);
    }

    /**
     * Add nails to a house and validate the new count.
     * 
     * @param hid House ID.
     * @param count Number of nails to add.
     * @return true if nails are added and new count is valid (1000-2000); false otherwise.
     */
    public boolean addNailsToHouse(String hid, int count) {
        TimberedHouse house = findHouseByHid(hid);
        return house != null && house.addNails(count);
    }

    /**
     * Remove nails from a house and validate the new count.
     * 
     * @param hid House ID.
     * @param count Number of nails to remove.
     * @return true if nails are removed and new count is valid (1000-2000); false otherwise.
     */
    public boolean removeNailsFromHouse(String hid, int count) {
        TimberedHouse house = findHouseByHid(hid);
        return house != null && house.removeNails(count);
    }

    /**
     * Calculate daily labour cost for a house (sum of carpenters' wages × 8 hours).
     * 
     * @param hid House ID.
     * @return Daily labour cost rounded to two decimals; 0.0 if house not found.
     */
    public double calculateDailyLabourCostForHouse(String hid) {
        TimberedHouse house = findHouseByHid(hid);
        return house != null ? house.calculateDailyLabourCost() : 0.0;
    }

    // Helper: Find carpenter by cid
    private Carpenter findCarpenterByCid(String cid) {
        for (Carpenter c : carpenters) {
            if (c.getCid().equals(cid)) {
                return c;
            }
        }
        return null;
    }

    // Helper: Find house by hid
    private TimberedHouse findHouseByHid(String hid) {
        for (TimberedHouse h : houses) {
            if (h.getHid().equals(hid)) {
                return h;
            }
        }
        return null;
    }

    // Add carpenter to the system (for initialization/testing)
    public void addCarpenter(Carpenter carpenter) {
        carpenters.add(carpenter);
    }
}

class TimberedHouse {
    private String hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters = new ArrayList<>();

    // Getters and Setters
public TimberedHouse() {
    }
    public String getHid() { return hid; }
    public void setHid(String hid) { this.hid = hid; }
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
     * Add a carpenter to this house and update their assignment.
     * 
     * @param carpenter Carpenter to add.
     * @return true if added; false if carpenter is already assigned (here or elsewhere).
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter == null || carpenter.getAssignedHouse() != null) {
            return false;
        }
        carpenters.add(carpenter);
        carpenter.setAssignedHouse(this);
        return true;
    }

    /**
     * Remove a carpenter from this house by cid.
     * 
     * @param cid Carpenter ID.
     * @return true if removed; false if not found.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter c : carpenters) {
            if (c.getCid().equals(cid)) {
                carpenters.remove(c);
                c.setAssignedHouse(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Add logs and validate the new count.
     * 
     * @param count Number of logs to add.
     * @return true if new count is valid (5-10); false otherwise.
     */
    public boolean addLogs(int count) {
        int newLogs = logs + count;
        if (newLogs < 5 || newLogs > 10) {
            return false;
        }
        logs = newLogs;
        return true;
    }

    /**
     * Remove logs and validate the new count.
     * 
     * @param count Number of logs to remove.
     * @return true if new count is valid (5-10); false otherwise.
     */
    public boolean removeLogs(int count) {
        int newLogs = logs - count;
        if (newLogs < 5 || newLogs > 10) {
            return false;
        }
        logs = newLogs;
        return true;
    }

    /**
     * Add bricks and validate the new count.
     * 
     * @param count Number of bricks to add.
     * @return true if new count is valid (200-400); false otherwise.
     */
    public boolean addBricks(int count) {
        int newBricks = bricks + count;
        if (newBricks < 200 || newBricks > 400) {
            return false;
        }
        bricks = newBricks;
        return true;
    }

    /**
     * Remove bricks and validate the new count.
     * 
     * @param count Number of bricks to remove.
     * @return true if new count is valid (200-400); false otherwise.
     */
    public boolean removeBricks(int count) {
        int newBricks = bricks - count;
        if (newBricks < 200 || newBricks > 400) {
            return false;
        }
        bricks = newBricks;
        return true;
    }

    /**
     * Add nails and validate the new count.
     * 
     * @param count Number of nails to add.
     * @return true if new count is valid (1000-2000); false otherwise.
     */
    public boolean addNails(int count) {
        int newNails = nails + count;
        if (newNails < 1000 || newNails > 2000) {
            return false;
        }
        nails = newNails;
        return true;
    }

    /**
     * Remove nails and validate the new count.
     * 
     * @param count Number of nails to remove.
     * @return true if new count is valid (1000-2000); false otherwise.
     */
    public boolean removeNails(int count) {
        int newNails = nails - count;
        if (newNails < 1000 || newNails > 2000) {
            return false;
        }
        nails = newNails;
        return true;
    }

    /**
     * Calculate daily labour cost (sum of carpenters' wages × 8 hours).
     * 
     * @return Daily cost rounded to two decimals.
     */
    public double calculateDailyLabourCost() {
        double totalWages = carpenters.stream()
            .mapToDouble(Carpenter::getHourlyWage)
            .sum();
        double dailyCost = totalWages * 8;
        return Math.round(dailyCost * 100.0) / 100.0;
    }
}

class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse assignedHouse;

    // Getters and Setters
public Carpenter() {
    }
    public String getCid() { return cid; }
    public void setCid(String cid) { this.cid = cid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public TimberedHouse getAssignedHouse() { return assignedHouse; }
    public void setAssignedHouse(TimberedHouse assignedHouse) { this.assignedHouse = assignedHouse; }
}
/*=== COMPILE LOG ===
2025-07-01 19:20:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
