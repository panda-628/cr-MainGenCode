import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
}

/**
 * Class representing a log used in construction.
 */
class Log extends BuildingMaterial {
}

/**
 * Class representing a brick used in construction.
 */
class Brick extends BuildingMaterial {
}

/**
 * Class representing a nail used in construction.
 */
class Nail extends BuildingMaterial {
}

/**
 * Class representing a carpenter who constructs houses.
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

    public void setAssignedHouse(House assignedHouse) {
        this.assignedHouse = assignedHouse;
    }

    public void useHammer(Hammer hammer) {
        // Logic for using hammer
    }

    public void useSaw(Saw saw) {
        // Logic for using saw
    }

    public Hammer getHammer() {
        return new Hammer(); // Assuming a new Hammer is created
    }

    public Saw getSaw() {
        return new Saw(); // Assuming a new Saw is created
    }
}

/**
 * Abstract class representing a tool.
 */
abstract class Tool {
}

/**
 * Class representing a hammer tool.
 */
class Hammer extends Tool {
}

/**
 * Class representing a saw tool.
 */
class Saw extends Tool {
}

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
     * Create a new timbered house with specified parameters.
     * @param hid Unique identifier for the house.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logCnt Number of logs to use.
     * @param brickCnt Number of bricks to use.
     * @param nailCnt Number of nails to use.
     * @return The newly created House if the parameters are valid; otherwise, null.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < MIN_LOGS || logCnt > MAX_LOGS || 
            brickCnt < MIN_BRICKS || brickCnt > MAX_BRICKS || 
            nailCnt < MIN_NAILS || nailCnt > MAX_NAILS) {
            return null;
        }
        House house = new House(hid, rooms, floors);
        for (int i = 0; i < logCnt; i++) house.logs.add(new Log());
        for (int i = 0; i < brickCnt; i++) house.bricks.add(new Brick());
        for (int i = 0; i < nailCnt; i++) house.nails.add(new Nail());
        return house;
    }

    /**
     * Add a carpenter to the house.
     * @param carpenter The carpenter to be added.
     * @return true if the carpenter was added successfully; false otherwise.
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
     * Remove a carpenter from the house.
     * @param cid The unique ID of the carpenter to remove.
     * @return true if the carpenter was removed; false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.setAssignedHouse(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Add a specified number of building materials to the house.
     * @param material The type of material to add (Log, Brick, Nail).
     * @param delta The number of materials to add (can be negative to remove).
     * @return true if the operation was successful; false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            int newLogCount = this.logs.size() + delta;
            if (newLogCount >= MIN_LOGS && newLogCount <= MAX_LOGS) {
                for (int i = 0; i < delta; i++) {
                    if (delta > 0) this.logs.add(new Log());
                    else if (delta < 0 && !this.logs.isEmpty()) this.logs.remove(this.logs.size() - 1);
                }
                return true;
            }
        } else if (material instanceof Brick) {
            int newBrickCount = this.bricks.size() + delta;
            if (newBrickCount >= MIN_BRICKS && newBrickCount <= MAX_BRICKS) {
                for (int i = 0; i < delta; i++) {
                    if (delta > 0) this.bricks.add(new Brick());
                    else if (delta < 0 && !this.bricks.isEmpty()) this.bricks.remove(this.bricks.size() - 1);
                }
                return true;
            }
        } else if (material instanceof Nail) {
            int newNailCount = this.nails.size() + delta;
            if (newNailCount >= MIN_NAILS && newNailCount <= MAX_NAILS) {
                for (int i = 0; i < delta; i++) {
                    if (delta > 0) this.nails.add(new Nail());
                    else if (delta < 0 && !this.nails.isEmpty()) this.nails.remove(this.nails.size() - 1);
                }
                return true;
            }
        }
        return false; // Invalid operation
    }

    /**
     * Calculate the daily labor cost for all carpenters assigned to the house.
     * @return The total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0; // 8-hour work day
    }
}