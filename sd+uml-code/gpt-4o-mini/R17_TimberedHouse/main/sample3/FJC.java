import java.util.ArrayList;
import java.util.List;

/**
 * Represents a general building material.
 */
abstract class BuildingMaterial {
    // No properties needed in this abstract class
}

/**
 * Represents a log used in the construction of timbered houses.
 */
class Log extends BuildingMaterial {
    // Log specific properties can be added here
}

/**
 * Represents a brick used in the construction of timbered houses.
 */
class Brick extends BuildingMaterial {
    // Brick specific properties can be added here
}

/**
 * Represents a nail used in the construction of timbered houses.
 */
class Nail extends BuildingMaterial {
    // Nail specific properties can be added here
}

/**
 * Represents a timbered house.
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
     * Constructor for House.
     */
    private House(String hid, int numberOfRooms, int numberOfFloors) {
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
     * Creates a new house if the material counts are valid.
     * @param hid The unique identifier for the house.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logCnt The number of logs.
     * @param brickCnt The number of bricks.
     * @param nailCnt The number of nails.
     * @return True if the house is created successfully, false otherwise.
     */
    public static boolean createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return false;
        }
        House newHouse = new House(hid, rooms, floors);
        // Add logs, bricks, and nails to the house
        for (int i = 0; i < logCnt; i++) newHouse.logs.add(new Log());
        for (int i = 0; i < brickCnt; i++) newHouse.bricks.add(new Brick());
        for (int i = 0; i < nailCnt; i++) newHouse.nails.add(new Nail());
        return true; // In a real scenario, the house would be added to a collection
    }

    /**
     * Adds a carpenter to the house if not already assigned elsewhere.
     * @param carpenter The carpenter to be added.
     * @return True if the carpenter was added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            return false; // Carpenter is already assigned to another house
        }
        carpenters.add(carpenter);
        carpenter.setAssignedHouse(this);
        return true;
    }

    /**
     * Removes a carpenter from the house.
     * @param cid The unique identifier of the carpenter to be removed.
     * @return True if the carpenter was removed successfully, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.setAssignedHouse(null); // Clear the assigned house
                return true;
            }
        }
        return false; // Carpenter not found
    }

    /**
     * Adds a building material to the house.
     * @param material The material to be added.
     * @param delta The number of materials to add (positive) or remove (negative).
     * @return True if the material was added successfully, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() + delta > 10 || logs.size() + delta < 5) {
                return false; // Invalid log count
            }
            for (int i = 0; i < delta; i++) {
                logs.add(new Log());
            }
        } else if (material instanceof Brick) {
            if (bricks.size() + delta > 400 || bricks.size() + delta < 200) {
                return false; // Invalid brick count
            }
            for (int i = 0; i < delta; i++) {
                bricks.add(new Brick());
            }
        } else if (material instanceof Nail) {
            if (nails.size() + delta > 2000 || nails.size() + delta < 1000) {
                return false; // Invalid nail count
            }
            for (int i = 0; i < delta; i++) {
                nails.add(new Nail());
            }
        }
        return true;
    }

    /**
     * Calculates the daily labor cost based on the assigned carpenters' hourly wages.
     * @return The total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0; // 8 hours of work
    }
}

/**
 * Represents a carpenter who works on houses.
 */
class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;

    /**
     * Constructor for Carpenter.
     */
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

    public void setAssignedHouse(House assignedHouse) {
        this.assignedHouse = assignedHouse;
    }

    public void useHammer(Hammer hammer) {
        // Logic for using the hammer
    }

    public void useSaw(Saw saw) {
        // Logic for using the saw
    }

    public Hammer getHammer() {
        return new Hammer(); // Placeholder for actual hammer management
    }

    public Saw getSaw() {
        return new Saw(); // Placeholder for actual saw management
    }
}

/**
 * Represents a general tool.
 */
abstract class Tool {
    // No properties needed in this abstract class
}

/**
 * Represents a hammer tool.
 */
class Hammer extends Tool {
    // Hammer specific properties can be added here
}

/**
 * Represents a saw tool.
 */
class Saw extends Tool {
    // Saw specific properties can be added here
}