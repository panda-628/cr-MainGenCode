import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
    // No specific properties or methods defined for the base class
}

/**
 * Class representing a log as a building material.
 */
class Log extends BuildingMaterial {
    // Log-specific properties can be added here if needed
}

/**
 * Class representing a brick as a building material.
 */
class Brick extends BuildingMaterial {
    // Brick-specific properties can be added here if needed
}

/**
 * Class representing a nail as a building material.
 */
class Nail extends BuildingMaterial {
    // Nail-specific properties can be added here if needed
}

/**
 * Class representing a carpenter.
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

    public void setAssignedHouse(House assignedHouse) {
        this.assignedHouse = assignedHouse;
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
     * Creates a timbered house if the materials count is within the allowed range.
     * @param hid Unique identifier for the house.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logCnt Number of logs in the house.
     * @param brickCnt Number of bricks in the house.
     * @param nailCnt Number of nails in the house.
     * @return True if the house is created successfully, false otherwise.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < MIN_LOGS || logCnt > MAX_LOGS || 
            brickCnt < MIN_BRICKS || brickCnt > MAX_BRICKS || 
            nailCnt < MIN_NAILS || nailCnt > MAX_NAILS) {
            return null; // Validation failed
        }
        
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
        return house; // House created successfully
    }

    /**
     * Adds a carpenter to the house if they are not assigned to another house.
     * @param carpenter The carpenter to add to the house.
     * @return True if the carpenter was added, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            return false; // Carpenter is already assigned
        }
        carpenters.add(carpenter);
        carpenter.setAssignedHouse(this);
        return true; // Carpenter added successfully
    }

    /**
     * Removes a carpenter from the house by their cid.
     * @param cid The cid of the carpenter to remove.
     * @return True if the carpenter was removed, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.setAssignedHouse(null);
                return true; // Carpenter removed successfully
            }
        }
        return false; // Carpenter not found
    }

    /**
     * Adds materials to the house if the total count remains within the allowed range.
     * @param material The material to add (Log, Brick, or Nail).
     * @param delta The number of materials to add (can be negative to remove).
     * @return True if the materials were added successfully, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        int newCount = 0;
        if (material instanceof Log) {
            newCount = logs.size() + delta;
            if (newCount < MIN_LOGS || newCount > MAX_LOGS) {
                return false; // Out of range after addition
            }
            if (delta > 0) {
                for (int i = 0; i < delta; i++) {
                    logs.add(new Log());
                }
            } else {
                for (int i = 0; i < -delta; i++) {
                    if (!logs.isEmpty()) {
                        logs.remove(logs.size() - 1);
                    }
                }
            }
        } else if (material instanceof Brick) {
            newCount = bricks.size() + delta;
            if (newCount < MIN_BRICKS || newCount > MAX_BRICKS) {
                return false; // Out of range after addition
            }
            if (delta > 0) {
                for (int i = 0; i < delta; i++) {
                    bricks.add(new Brick());
                }
            } else {
                for (int i = 0; i < -delta; i++) {
                    if (!bricks.isEmpty()) {
                        bricks.remove(bricks.size() - 1);
                    }
                }
            }
        } else if (material instanceof Nail) {
            newCount = nails.size() + delta;
            if (newCount < MIN_NAILS || newCount > MAX_NAILS) {
                return false; // Out of range after addition
            }
            if (delta > 0) {
                for (int i = 0; i < delta; i++) {
                    nails.add(new Nail());
                }
            } else {
                for (int i = 0; i < -delta; i++) {
                    if (!nails.isEmpty()) {
                        nails.remove(nails.size() - 1);
                    }
                }
            }
        }
        return true; // Materials added successfully
    }

    /**
     * Calculates the daily labor cost for carpenters assigned to this house.
     * @return The total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0; // Daily cost for 8 hours
    }
}