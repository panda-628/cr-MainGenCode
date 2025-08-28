import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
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
 * Represents a carpenter who constructs timbered houses.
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

    public void assignToHouse(House house) {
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
 * Represents a timbered house constructed using various building materials and carpenters.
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
     * Creates a new timbered house if the provided parameters are valid.
     * @param hid Unique identifier for the house.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logCnt Number of logs required.
     * @param brickCnt Number of bricks required.
     * @param nailCnt Number of nails required.
     * @return True if the house is created successfully, otherwise false.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < MIN_LOGS || logCnt > MAX_LOGS || brickCnt < MIN_BRICKS || brickCnt > MAX_BRICKS ||
            nailCnt < MIN_NAILS || nailCnt > MAX_NAILS || rooms <= 0 || floors <= 0) {
            return null; // Invalid parameters
        }
        return new House(hid, rooms, floors);
    }

    /**
     * Adds a carpenter to the house if they are not assigned to another house.
     * @param carpenter The carpenter to add.
     * @return True if the carpenter was added successfully, otherwise false.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            return false; // Carpenter is already assigned to another house
        }
        carpenters.add(carpenter);
        carpenter.assignToHouse(this);
        return true;
    }

    /**
     * Removes a carpenter from the house by their unique identifier.
     * @param cid Unique identifier of the carpenter.
     * @return True if the carpenter was removed, otherwise false.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.assignToHouse(null);
                return true;
            }
        }
        return false; // Carpenter not found
    }

    /**
     * Adds building materials to the house and validates the new totals.
     * @param material The building material to add.
     * @param delta The number of materials to add.
     * @return True if the materials were added successfully, otherwise false.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() + delta > MAX_LOGS || logs.size() + delta < MIN_LOGS) {
                return false; // Invalid log count
            }
            for (int i = 0; i < delta; i++) logs.add(new Log());
        } else if (material instanceof Brick) {
            if (bricks.size() + delta > MAX_BRICKS || bricks.size() + delta < MIN_BRICKS) {
                return false; // Invalid brick count
            }
            for (int i = 0; i < delta; i++) bricks.add(new Brick());
        } else if (material instanceof Nail) {
            if (nails.size() + delta > MAX_NAILS || nails.size() + delta < MIN_NAILS) {
                return false; // Invalid nail count
            }
            for (int i = 0; i < delta; i++) nails.add(new Nail());
        }
        return true;
    }

    /**
     * Removes building materials from the house and validates the new totals.
     * @param material The building material to remove.
     * @param delta The number of materials to remove.
     * @return True if the materials were removed successfully, otherwise false.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() - delta < MIN_LOGS) {
                return false; // Invalid log count
            }
            for (int i = 0; i < delta; i++) logs.remove(logs.size() - 1);
        } else if (material instanceof Brick) {
            if (bricks.size() - delta < MIN_BRICKS) {
                return false; // Invalid brick count
            }
            for (int i = 0; i < delta; i++) bricks.remove(bricks.size() - 1);
        } else if (material instanceof Nail) {
            if (nails.size() - delta < MIN_NAILS) {
                return false; // Invalid nail count
            }
            for (int i = 0; i < delta; i++) nails.remove(nails.size() - 1);
        }
        return true;
    }

    /**
     * Calculates the daily labor cost for the house based on assigned carpenters.
     * @return The total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalCost = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalCost += carpenter.getHourlyWage() * 8; // Assuming 8 working hours
        }
        return Math.round(totalCost * 100.0) / 100.0; // Round to two decimal places
    }
}