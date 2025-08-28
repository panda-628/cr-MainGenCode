import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {}

/**
 * Class representing a log, a type of building material.
 */
class Log extends BuildingMaterial {}

/**
 * Class representing a brick, a type of building material.
 */
class Brick extends BuildingMaterial {}

/**
 * Class representing a nail, a type of building material.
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
        this.assignedHouse = null;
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
        return new Hammer();
    }

    public Saw getSaw() {
        return new Saw();
    }
}

/**
 * Abstract class representing a tool.
 */
abstract class Tool {}

/**
 * Class representing a hammer tool.
 */
class Hammer extends Tool {}

/**
 * Class representing a saw tool.
 */
class Saw extends Tool {}

/**
 * Class representing a timbered house.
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
     * Create a timbered house with the specified parameters.
     * @param hid Unique identifier for the house
     * @param rooms Number of rooms in the house
     * @param floors Number of floors in the house
     * @param logCnt Number of logs in the house
     * @param brickCnt Number of bricks in the house
     * @param nailCnt Number of nails in the house
     * @return True if the house was created successfully, false otherwise
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt >= MIN_LOGS && logCnt <= MAX_LOGS &&
            brickCnt >= MIN_BRICKS && brickCnt <= MAX_BRICKS &&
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
     * Adds a carpenter to the house if they are not already assigned to another house.
     * @param carpenter The carpenter to add
     * @return True if the carpenter was added, false otherwise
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
     * Removes a carpenter from the house by their unique ID.
     * @param cid Unique identifier of the carpenter
     * @return True if the carpenter was removed, false otherwise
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
     * Adds building materials to the house, ensuring limits are maintained.
     * @param material The type of material to add (Log, Brick, or Nail)
     * @param delta The number of materials to add (can be negative to remove)
     * @return True if the addition was successful, false otherwise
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
            if (bricks.size() + delta >= MIN_BRICKS && bricks.size() + delta <= MAX_BRICKS) {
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
     * Removes building materials from the house, ensuring limits are maintained.
     * @param material The type of material to remove (Log, Brick, or Nail)
     * @param delta The number of materials to remove (must be positive)
     * @return True if the removal was successful, false otherwise
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        return addMaterial(material, -delta);
    }

    /**
     * Calculates the total daily labor cost for the house based on carpenters' hourly wages.
     * @return The total daily labor cost rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        double totalCost = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalCost += carpenter.getHourlyWage();
        }
        return Math.round(totalCost * 8 * 100.0) / 100.0; // 8 hours of work
    }
}