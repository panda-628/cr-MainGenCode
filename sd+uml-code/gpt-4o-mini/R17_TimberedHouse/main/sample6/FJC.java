import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
    // Common properties for building materials can be defined here if needed.
}

/**
 * Represents a log as a building material.
 */
class Log extends BuildingMaterial {
}

/**
 * Represents a brick as a building material.
 */
class Brick extends BuildingMaterial {
}

/**
 * Represents a nail as a building material.
 */
class Nail extends BuildingMaterial {
}

/**
 * Represents a Carpenter who can work on a House.
 */
class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;

    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.assignedHouse = null; // Initially not assigned to any house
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

    public void removeHouse() {
        this.assignedHouse = null;
    }

    public Hammer getHammer() {
        return new Hammer(); // Each carpenter has one hammer
    }

    public Saw getSaw() {
        return new Saw(); // Each carpenter has one saw
    }
}

/**
 * Abstract class representing a tool.
 */
abstract class Tool {
}

/**
 * Represents a hammer tool.
 */
class Hammer extends Tool {
}

/**
 * Represents a saw tool.
 */
class Saw extends Tool {
}

/**
 * Represents a timbered house constructed of logs, bricks, and nails, 
 * along with assigned carpenters.
 */
class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private List<Log> logs;
    private List<Brick> bricks;
    private List<Nail> nails;
    private List<Carpenter> carpenters;

    private static final int MIN_LOGS = 5;
    private static final int MAX_LOGS = 10;
    private static final int MIN_BRICKS = 200;
    private static final int MAX_BRICKS = 400;
    private static final int MIN_NAILS = 1000;
    private static final int MAX_NAILS = 2000;

    public House(String hid, int numberOfRooms, int numberOfFloors, List<Log> logs, List<Brick> bricks, List<Nail> nails) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new ArrayList<>();
    }

    public String getHid() {
        return hid;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public void setNumberOfRooms(int rooms) {
        this.numberOfRooms = rooms;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public void setNumberOfFloors(int floors) {
        this.numberOfFloors = floors;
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
     * Creates a new house if the provided materials count is valid.
     * @param hid The unique identifier for the house.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logCnt The number of logs.
     * @param brickCnt The number of bricks.
     * @param nailCnt The number of nails.
     * @return true if the house was created successfully, false otherwise.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < MIN_LOGS || logCnt > MAX_LOGS || 
            brickCnt < MIN_BRICKS || brickCnt > MAX_BRICKS || 
            nailCnt < MIN_NAILS || nailCnt > MAX_NAILS) {
            return null;
        }

        List<Log> logs = new ArrayList<>();
        for (int i = 0; i < logCnt; i++) {
            logs.add(new Log());
        }

        List<Brick> bricks = new ArrayList<>();
        for (int i = 0; i < brickCnt; i++) {
            bricks.add(new Brick());
        }

        List<Nail> nails = new ArrayList<>();
        for (int i = 0; i < nailCnt; i++) {
            nails.add(new Nail());
        }

        return new House(hid, rooms, floors, logs, bricks, nails);
    }

    /**
     * Adds a carpenter to the house if they are not already assigned to another house.
     * @param carpenter The carpenter to add.
     * @return true if the carpenter was added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() == null) {
            carpenters.add(carpenter);
            carpenter.assignHouse(this);
            return true;
        }
        return false;
    }

    /**
     * Removes a carpenter from the house by their unique identifier.
     * @param cid The unique identifier of the carpenter.
     * @return true if the carpenter was removed, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.removeHouse();
                return true;
            }
        }
        return false;
    }

    /**
     * Adds building materials to the house and checks if the total counts are still valid.
     * @param material The type of material to add (Log, Brick, Nail).
     * @param delta The number of materials to add (can be negative to remove).
     * @return true if the operation was successful, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            int newLogCount = logs.size() + delta;
            if (newLogCount >= MIN_LOGS && newLogCount <= MAX_LOGS) {
                for (int i = 0; i < delta; i++) {
                    logs.add(new Log());
                }
                return true;
            }
        } else if (material instanceof Brick) {
            int newBrickCount = bricks.size() + delta;
            if (newBrickCount >= MIN_BRICKS && newBrickCount <= MAX_BRICKS) {
                for (int i = 0; i < delta; i++) {
                    bricks.add(new Brick());
                }
                return true;
            }
        } else if (material instanceof Nail) {
            int newNailCount = nails.size() + delta;
            if (newNailCount >= MIN_NAILS && newNailCount <= MAX_NAILS) {
                for (int i = 0; i < delta; i++) {
                    nails.add(new Nail());
                }
                return true;
            }
        }
        return false;
    }

    /**
     * Removes building materials from the house and checks if the total counts are still valid.
     * @param material The type of material to remove (Log, Brick, Nail).
     * @param delta The number of materials to remove (must be positive).
     * @return true if the operation was successful, false otherwise.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        return addMaterial(material, -delta); // Reuse addMaterial logic
    }

    /**
     * Calculates the daily labour cost based on the hourly wage of assigned carpenters.
     * @return The total daily labour cost.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0; // Daily cost for 8 hours
    }
}