import java.util.ArrayList;
import java.util.List;

/**
 * Represents an abstract building material which can be a Log, Brick, or Nail.
 */
abstract class BuildingMaterial {
}

/**
 * Represents a Log building material.
 */
class Log extends BuildingMaterial {
}

/**
 * Represents a Brick building material.
 */
class Brick extends BuildingMaterial {
}

/**
 * Represents a Nail building material.
 */
class Nail extends BuildingMaterial {
}

/**
 * Abstract tool class which can be a Hammer or Saw.
 */
abstract class Tool {
}

/**
 * Represents a Hammer tool.
 */
class Hammer extends Tool {
}

/**
 * Represents a Saw tool.
 */
class Saw extends Tool {
}

/**
 * Represents a Carpenter who can work on a House.
 */
class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private Hammer hammer;
    private Saw saw;

    /**
     * Constructs a Carpenter with the given parameters.
     * @param cid Unique carpenter identifier.
     * @param name Carpenter's name.
     * @param hourlyWage Carpenter's hourly wage.
     */
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.assignedHouse = null;
        this.hammer = new Hammer();
        this.saw = new Saw();
    }

    // Getters and Setters
    public String getCid() { return cid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public House getAssignedHouse() { return assignedHouse; }
    public void setAssignedHouse(House assignedHouse) { this.assignedHouse = assignedHouse; }
    public Hammer getHammer() { return hammer; }
    public Saw getSaw() { return saw; }
}

/**
 * Represents a Timbered House with building materials and assigned carpenters.
 */
class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private List<Log> logs;
    private List<Brick> bricks;
    private List<Nail> nails;
    private List<Carpenter> carpenters;

    /**
     * Private constructor to create a House instance. Use createHouse() instead.
     */
    private House(String hid, int numberOfRooms, int numberOfFloors, int logCnt, int brickCnt, int nailCnt) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
        this.logs = new ArrayList<>();
        this.bricks = new ArrayList<>();
        this.nails = new ArrayList<>();
        this.carpenters = new ArrayList<>();
        
        // Initialize materials
        for (int i = 0; i < logCnt; i++) this.logs.add(new Log());
        for (int i = 0; i < brickCnt; i++) this.bricks.add(new Brick());
        for (int i = 0; i < nailCnt; i++) this.nails.add(new Nail());
    }

    /**
     * Factory method to create a new House instance if validation passes.
     * @param hid Unique house identifier.
     * @param rooms Number of rooms (1 or more).
     * @param floors Number of floors (1 or more).
     * @param logCnt Number of logs (5-10).
     * @param brickCnt Number of bricks (200-400).
     * @param nailCnt Number of nails (1000-2000).
     * @return The created House instance or null if validation fails.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10) return null;
        if (brickCnt < 200 || brickCnt > 400) return null;
        if (nailCnt < 1000 || nailCnt > 2000) return null;
        if (rooms < 1 || floors < 1) return null;
        
        return new House(hid, rooms, floors, logCnt, brickCnt, nailCnt);
    }

    // Getters and Setters
    public String getHid() { return hid; }
    public int getNumberOfRooms() { return numberOfRooms; }
    public void setNumberOfRooms(int numberOfRooms) { this.numberOfRooms = numberOfRooms; }
    public int getNumberOfFloors() { return numberOfFloors; }
    public void setNumberOfFloors(int numberOfFloors) { this.numberOfFloors = numberOfFloors; }
    public List<Log> getLogs() { return logs; }
    public List<Brick> getBricks() { return bricks; }
    public List<Nail> getNails() { return nails; }
    public List<Carpenter> getCarpenters() { return carpenters; }

    /**
     * Adds a carpenter to this house if they are not already assigned elsewhere.
     * @param carpenter The carpenter to add.
     * @return true if successfully added, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) return false;
        if (carpenter == null) return false;
        
        this.carpenters.add(carpenter);
        carpenter.setAssignedHouse(this);
        return true;
    }

    /**
     * Removes a carpenter from this house by their cid.
     * @param cid The carpenter's unique identifier.
     * @return true if removed successfully, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : this.carpenters) {
            if (carpenter.getCid().equals(cid)) {
                this.carpenters.remove(carpenter);
                carpenter.setAssignedHouse(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a specified number of building materials to this house.
     * @param material The type of material to add.
     * @param delta The number of items to add.
     * @return true if addition is successful, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (delta <= 0) return false;

        if (material instanceof Log) {
            int currentLogs = this.logs.size();
            int newCount = currentLogs + delta;
            if (newCount > 10) return false;
            for (int i = 0; i < delta; i++) this.logs.add(new Log());
        } else if (material instanceof Brick) {
            int currentBricks = this.bricks.size();
            int newCount = currentBricks + delta;
            if (newCount > 400) return false;
            for (int i = 0; i < delta; i++) this.bricks.add(new Brick());
        } else if (material instanceof Nail) {
            int currentNails = this.nails.size();
            int newCount = currentNails + delta;
            if (newCount > 2000) return false;
            for (int i = 0; i < delta; i++) this.nails.add(new Nail());
        } else {
            return false;
        }
        return true;
    }

    /**
     * Removes a specified number of building materials from this house.
     * @param material The type of material to remove.
     * @param delta The number of items to remove.
     * @return true if removal is successful, false otherwise.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (delta <= 0) return false;

        if (material instanceof Log) {
            int currentLogs = this.logs.size();
            int newCount = currentLogs - delta;
            if (newCount < 5) return false;
            for (int i = 0; i < delta; i++) this.logs.remove(this.logs.size() - 1);
        } else if (material instanceof Brick) {
            int currentBricks = this.bricks.size();
            int newCount = currentBricks - delta;
            if (newCount < 200) return false;
            for (int i = 0; i < delta; i++) this.bricks.remove(this.bricks.size() - 1);
        } else if (material instanceof Nail) {
            int currentNails = this.nails.size();
            int newCount = currentNails - delta;
            if (newCount < 1000) return false;
            for (int i = 0; i < delta; i++) this.nails.remove(this.nails.size() - 1);
        } else {
            return false;
        }
        return true;
    }

    /**
     * Calculates the daily labour cost for this house.
     * @return The total daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalHourlyCost = 0;
        for (Carpenter carpenter : this.carpenters) {
            totalHourlyCost += carpenter.getHourlyWage();
        }
        return Math.round(totalHourlyCost * 8 * 100.0) / 100.0;
    }
}