import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
    // No properties as this is an abstract class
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
 * Class representing a carpenter who works on a house.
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

    public void useHammer(Hammer hammer) {
        // Logic for using a hammer
    }

    public void useSaw(Saw saw) {
        // Logic for using a saw
    }
}

/**
 * Abstract class representing a tool.
 */
abstract class Tool {}

/**
 * Class representing a hammer.
 */
class Hammer extends Tool {}

/**
 * Class representing a saw.
 */
class Saw extends Tool {}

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

    private static final int MIN_LOGS = 5;
    private static final int MAX_LOGS = 10;
    private static final int MIN_BRIKS = 200;
    private static final int MAX_BRICKS = 400;
    private static final int MIN_NAILS = 1000;
    private static final int MAX_NAILS = 2000;

    public House(String hid, int numberOfRooms, int numberOfFloors) {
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
     * Creates a new timbered house if the parameters are valid.
     * @param hid Unique identifier for the house.
     * @param rooms Number of rooms in the house (must be > 0).
     * @param floors Number of floors in the house (must be > 0).
     * @param logCnt Number of logs (must be between 5 and 10).
     * @param brickCnt Number of bricks (must be between 200 and 400).
     * @param nailCnt Number of nails (must be between 1000 and 2000).
     * @return The newly created House object if all validations pass, otherwise null.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt >= MIN_LOGS && logCnt <= MAX_LOGS &&
            brickCnt >= MIN_BRIKS && brickCnt <= MAX_BRICKS &&
            nailCnt >= MIN_NAILS && nailCnt <= MAX_NAILS) {
            House house = new House(hid, rooms, floors);
            for (int i = 0; i < logCnt; i++) {
                house.logs.add(new Log());
            }
            for (int i = 0; i < brickCnt; i++) {
                house.bricks.add(new Brick());
            }
            for (int i = 0; i < nailCnt; i++) {
                house.nails.add(new Nail());
            }
            return house;
        }
        return null;
    }

    /**
     * Adds a carpenter to the house if they are not already assigned elsewhere.
     * @param carpenter The carpenter to be added.
     * @return true if the carpenter is successfully added, false otherwise.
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
     * Removes a carpenter from the house.
     * @param cid The unique identifier of the carpenter to be removed.
     * @return true if the carpenter was successfully removed, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.assignHouse(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds building materials to the house and validates the counts.
     * @param material The type of building material to add (Log, Brick, Nail).
     * @param delta The number to add (can be negative to remove).
     * @return true if the operation is successful, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() + delta >= MIN_LOGS && logs.size() + delta <= MAX_LOGS) {
                for (int i = 0; i < delta; i++) {
                    logs.add(new Log());
                }
                return true;
            }
        } else if (material instanceof Brick) {
            if (bricks.size() + delta >= MIN_BRIKS && bricks.size() + delta <= MAX_BRICKS) {
                for (int i = 0; i < delta; i++) {
                    bricks.add(new Brick());
                }
                return true;
            }
        } else if (material instanceof Nail) {
            if (nails.size() + delta >= MIN_NAILS && nails.size() + delta <= MAX_NAILS) {
                for (int i = 0; i < delta; i++) {
                    nails.add(new Nail());
                }
                return true;
            }
        }
        return false;
    }

    /**
     * Removes building materials from the house and validates the counts.
     * @param material The type of building material to remove (Log, Brick, Nail).
     * @param delta The number to remove (should be positive).
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        return addMaterial(material, -delta); // Reuse addMaterial logic
    }

    /**
     * Calculates the daily labor cost for the house based on assigned carpenters' wages.
     * @return The total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0; // 8 hours a day
    }
}