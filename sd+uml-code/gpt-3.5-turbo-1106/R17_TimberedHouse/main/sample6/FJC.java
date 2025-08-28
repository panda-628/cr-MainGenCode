import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
    // Common properties for building materials can be added here if needed
}

/**
 * Represents a log as a type of building material.
 */
class Log extends BuildingMaterial {}

/**
 * Represents a brick as a type of building material.
 */
class Brick extends BuildingMaterial {}

/**
 * Represents a nail as a type of building material.
 */
class Nail extends BuildingMaterial {}

/**
 * Represents a carpenter who can work on a house.
 */
class Carpenter {
    private String cid; // Unique carpenter ID
    private String name; // Carpenter's name
    private double hourlyWage; // Carpenter's hourly wage
    private House assignedHouse; // House assigned to the carpenter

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

    public void setName(String name) {
        this.name = name;
    }

    public double getHourlyWage() {
        return hourlyWage;
    }

    public void setHourlyWage(double hourlyWage) {
        this.hourlyWage = hourlyWage;
    }

    public House getAssignedHouse() {
        return assignedHouse;
    }

    public void assignHouse(House house) {
        this.assignedHouse = house;
    }

    public void releaseHouse() {
        this.assignedHouse = null;
    }
}

/**
 * Represents a timbered house consisting of logs, bricks, nails, and carpenters.
 */
class House {
    private String hid; // Unique house ID
    private int numberOfRooms; // Number of rooms in the house
    private int numberOfFloors; // Number of floors in the house
    private List<Log> logs; // List of logs
    private List<Brick> bricks; // List of bricks
    private List<Nail> nails; // List of nails
    private List<Carpenter> carpenters; // List of carpenters

    private static final int MIN_LOGS = 5;
    private static final int MAX_LOGS = 10;
    private static final int MIN_BRICKS = 200;
    private static final int MAX_BRICKS = 400;
    private static final int MIN_NAILS = 1000;
    private static final int MAX_NAILS = 2000;

    public House(String hid, int numberOfRooms, int numberOfFloors) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
        this.logs = new ArrayList<>();
        this.bricks = new ArrayList<>();
        this.nails = new ArrayList<>();
        this.carpenters = new ArrayList<>();
    }

    public String getHid() {
        return hid;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public void setNumberOfRooms(int numberOfRooms) {
        this.numberOfRooms = numberOfRooms;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public void setNumberOfFloors(int numberOfFloors) {
        this.numberOfFloors = numberOfFloors;
    }

    public List<Log> getLogs() {
        return logs;
    }

    public List<Brick> getBricks() {
        return bricks;
    }

    public List<Nail> getNails() {
        return nails;
    }

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    /**
     * Creates a new house with specified parameters.
     * @param hid The unique ID of the house.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logCnt The number of logs to be used (5-10).
     * @param brickCnt The number of bricks to be used (200-400).
     * @param nailCnt The number of nails to be used (1000-2000).
     * @return The created House object if successful, null otherwise.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < MIN_LOGS || logCnt > MAX_LOGS || 
            brickCnt < MIN_BRICKS || brickCnt > MAX_BRICKS || 
            nailCnt < MIN_NAILS || nailCnt > MAX_NAILS) {
            return null; // Validation failed
        }
        
        House newHouse = new House(hid, rooms, floors);
        for (int i = 0; i < logCnt; i++) {
            newHouse.logs.add(new Log());
        }
        for (int i = 0; i < brickCnt; i++) {
            newHouse.bricks.add(new Brick());
        }
        for (int i = 0; i < nailCnt; i++) {
            newHouse.nails.add(new Nail());
        }
        return newHouse; // Successfully created house
    }

    /**
     * Adds a carpenter to this house.
     * @param carpenter The carpenter to add.
     * @return true if the carpenter was added successfully, false if already assigned elsewhere.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            return false; // Carpenter is already assigned to another house
        }
        carpenters.add(carpenter);
        carpenter.assignHouse(this); // Set back reference
        return true;
    }

    /**
     * Removes a carpenter from this house based on carpenter ID.
     * @param cid The unique ID of the carpenter to remove.
     * @return true if the carpenter was removed, false if not found.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.releaseHouse(); // Remove back reference
                return true; // Successfully removed
            }
        }
        return false; // Carpenter not found
    }

    /**
     * Adds building materials to the house.
     * @param material The material to add (Log, Brick, or Nail).
     * @param delta The number of materials to add (positive) or remove (negative).
     * @return true if the operation succeeded, false if it would violate the limits.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() + delta < MIN_LOGS || logs.size() + delta > MAX_LOGS) {
                return false; // Validation failed
            }
            for (int i = 0; i < delta; i++) {
                logs.add(new Log());
            }
        } else if (material instanceof Brick) {
            if (bricks.size() + delta < MIN_BRICKS || bricks.size() + delta > MAX_BRICKS) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                bricks.add(new Brick());
            }
        } else if (material instanceof Nail) {
            if (nails.size() + delta < MIN_NAILS || nails.size() + delta > MAX_NAILS) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                nails.add(new Nail());
            }
        }
        return true; // Successfully added materials
    }

    /**
     * Calculates the daily labor cost based on assigned carpenters.
     * @return The total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0; // Total cost for 8 hours
    }
}

/**
 * Abstract class representing a tool.
 */
abstract class Tool {}

/**
 * Represents a hammer as a type of tool.
 */
class Hammer extends Tool {}

/**
 * Represents a saw as a type of tool.
 */
class Saw extends Tool {}