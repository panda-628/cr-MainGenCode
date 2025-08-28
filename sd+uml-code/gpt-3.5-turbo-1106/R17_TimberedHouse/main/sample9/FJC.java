import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
    // Marker for building materials
}

/**
 * Class representing a Log which is a type of BuildingMaterial.
 */
class Log extends BuildingMaterial {
}

/**
 * Class representing a Brick which is a type of BuildingMaterial.
 */
class Brick extends BuildingMaterial {
}

/**
 * Class representing a Nail which is a type of BuildingMaterial.
 */
class Nail extends BuildingMaterial {
}

/**
 * Class representing a Carpenter who constructs houses.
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
        // Logic to use hammer
    }

    public void useSaw(Saw saw) {
        // Logic to use saw
    }
}

/**
 * Abstract class representing a Tool.
 */
abstract class Tool {
}

/**
 * Class representing a Hammer which is a type of Tool.
 */
class Hammer extends Tool {
}

/**
 * Class representing a Saw which is a type of Tool.
 */
class Saw extends Tool {
}

/**
 * Class representing a House made of various building materials and carpenters.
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
    private static final int MIN_BRICKS = 200;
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
     * Creates a new house if the given material counts are within the specified limits.
     * @param hid - The unique identifier for the house.
     * @param rooms - The number of rooms in the house.
     * @param floors - The number of floors in the house.
     * @param logCnt - The number of logs to be used.
     * @param brickCnt - The number of bricks to be used.
     * @param nailCnt - The number of nails to be used.
     * @return true if the house is created successfully, false otherwise.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < MIN_LOGS || logCnt > MAX_LOGS ||
            brickCnt < MIN_BRICKS || brickCnt > MAX_BRICKS ||
            nailCnt < MIN_NAILS || nailCnt > MAX_NAILS) {
            return null; // Invalid counts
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
        return house;
    }

    /**
     * Adds a carpenter to the house if not already assigned elsewhere.
     * @param carpenter - The carpenter to be added.
     * @return true if the carpenter is added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            return false; // Carpenter is already assigned to another house
        }
        carpenters.add(carpenter);
        carpenter.assignHouse(this); // Maintain back-reference
        return true;
    }

    /**
     * Removes a carpenter from the house based on their unique cid.
     * @param cid - The unique identifier of the carpenter to be removed.
     * @return true if the carpenter was removed, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.assignHouse(null); // Clear back-reference
                return true;
            }
        }
        return false; // Carpenter not found
    }

    /**
     * Adds a specified number of building materials to the house.
     * @param material - The building material to be added.
     * @param delta - The number of units to add.
     * @return true if the addition is successful and within limits, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() + delta > MAX_LOGS) return false;
            for (int i = 0; i < delta; i++) {
                logs.add(new Log());
            }
        } else if (material instanceof Brick) {
            if (bricks.size() + delta > MAX_BRICKS) return false;
            for (int i = 0; i < delta; i++) {
                bricks.add(new Brick());
            }
        } else if (material instanceof Nail) {
            if (nails.size() + delta > MAX_NAILS) return false;
            for (int i = 0; i < delta; i++) {
                nails.add(new Nail());
            }
        }
        return true;
    }

    /**
     * Removes a specified number of building materials from the house.
     * @param material - The building material to be removed.
     * @param delta - The number of units to remove.
     * @return true if the removal is successful and within limits, false otherwise.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() - delta < MIN_LOGS) return false;
            for (int i = 0; i < delta; i++) {
                logs.remove(logs.size() - 1); // Remove last log
            }
        } else if (material instanceof Brick) {
            if (bricks.size() - delta < MIN_BRICKS) return false;
            for (int i = 0; i < delta; i++) {
                bricks.remove(bricks.size() - 1); // Remove last brick
            }
        } else if (material instanceof Nail) {
            if (nails.size() - delta < MIN_NAILS) return false;
            for (int i = 0; i < delta; i++) {
                nails.remove(nails.size() - 1); // Remove last nail
            }
        }
        return true;
    }

    /**
     * Calculates the daily labor cost for the house based on the carpenters assigned.
     * @return The total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0; // 8 hours
    }
}