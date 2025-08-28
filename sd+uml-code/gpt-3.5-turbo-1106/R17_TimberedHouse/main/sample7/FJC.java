import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing building materials like logs, bricks, and nails.
 */
abstract class BuildingMaterial {
    // BuildingMaterial can have common properties if needed
}

/**
 * Class representing a log used in the construction of a house.
 */
class Log extends BuildingMaterial {}

/**
 * Class representing a brick used in the construction of a house.
 */
class Brick extends BuildingMaterial {}

/**
 * Class representing a nail used in the construction of a house.
 */
class Nail extends BuildingMaterial {}

/**
 * Class representing a carpenter working on a timbered house.
 */
class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private Hammer hammer;
    private Saw saw;

    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.hammer = new Hammer();
        this.saw = new Saw();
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

    public Hammer getHammer() {
        return hammer;
    }

    public Saw getSaw() {
        return saw;
    }
}

/**
 * Class representing a hammer tool.
 */
class Hammer extends Tool {}

/**
 * Class representing a saw tool.
 */
class Saw extends Tool {}

/**
 * Abstract class representing a generic tool.
 */
abstract class Tool {}

/**
 * Class representing a timbered house.
 */
class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private List<Log> logs = new ArrayList<>();
    private List<Brick> bricks = new ArrayList<>();
    private List<Nail> nails = new ArrayList<>();
    private List<Carpenter> carpenters = new ArrayList<>();

    // Constructor
    private House(String hid, int numberOfRooms, int numberOfFloors) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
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
     * Creates a new house based on provided parameters.
     *
     * @param hid The unique identifier for the house.
     * @param rooms The number of rooms in the house (5-10).
     * @param floors The number of floors in the house (valid range).
     * @param logCnt The number of logs (5-10).
     * @param brickCnt The number of bricks (200-400).
     * @param nailCnt The number of nails (1000-2000).
     * @return A new House instance if valid, null otherwise.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (rooms < 5 || rooms > 10 || logCnt < 5 || logCnt > 10 || 
            brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return null; // Validation failed
        }
        House house = new House(hid, rooms, floors);
        for (int i = 0; i < logCnt; i++) house.logs.add(new Log());
        for (int i = 0; i < brickCnt; i++) house.bricks.add(new Brick());
        for (int i = 0; i < nailCnt; i++) house.nails.add(new Nail());
        return house; // Successful creation
    }

    /**
     * Adds a carpenter to the house if they are not already assigned elsewhere.
     *
     * @param carpenter The carpenter to be added.
     * @return True if the carpenter was successfully added, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() == null) {
            carpenters.add(carpenter);
            carpenter.assignHouse(this);
            return true;
        }
        return false; // Carpenter is already assigned to another house
    }

    /**
     * Removes a carpenter from the house.
     *
     * @param cid The unique identifier of the carpenter to remove.
     * @return True if the carpenter was removed, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.assignHouse(null); // Clear the assignment
                return true;
            }
        }
        return false; // Carpenter not found
    }

    /**
     * Adds building materials to the house.
     *
     * @param material The type of building material to add.
     * @param delta The amount to add (positive value).
     * @return True if the addition is valid, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (delta <= 0) return false; // Only allow positive additions
        if (material instanceof Log) {
            if (logs.size() + delta <= 10) {
                for (int i = 0; i < delta; i++) logs.add(new Log());
                return true;
            }
        } else if (material instanceof Brick) {
            if (bricks.size() + delta <= 400) {
                for (int i = 0; i < delta; i++) bricks.add(new Brick());
                return true;
            }
        } else if (material instanceof Nail) {
            if (nails.size() + delta <= 2000) {
                for (int i = 0; i < delta; i++) nails.add(new Nail());
                return true;
            }
        }
        return false; // Invalid addition
    }

    /**
     * Removes building materials from the house.
     *
     * @param material The type of building material to remove.
     * @param delta The amount to remove (positive value).
     * @return True if the removal is valid, false otherwise.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (delta <= 0) return false; // Only allow positive removals
        if (material instanceof Log) {
            if (logs.size() - delta >= 5) {
                for (int i = 0; i < delta; i++) logs.remove(logs.size() - 1);
                return true;
            }
        } else if (material instanceof Brick) {
            if (bricks.size() - delta >= 200) {
                for (int i = 0; i < delta; i++) bricks.remove(bricks.size() - 1);
                return true;
            }
        } else if (material instanceof Nail) {
            if (nails.size() - delta >= 1000) {
                for (int i = 0; i < delta; i++) nails.remove(nails.size() - 1);
                return true;
            }
        }
        return false; // Invalid removal
    }

    /**
     * Calculates the daily labor cost for the carpenters assigned to the house.
     *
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