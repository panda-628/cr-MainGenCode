import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
}

/**
 * Class representing a log used in a timbered house.
 */
class Log extends BuildingMaterial {
}

/**
 * Class representing a brick used in a timbered house.
 */
class Brick extends BuildingMaterial {
}

/**
 * Class representing a nail used in a timbered house.
 */
class Nail extends BuildingMaterial {
}

/**
 * Class representing a carpenter who works on a timbered house.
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
        this.assignedHouse = null; // Initially, not assigned to any house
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
     * Creates a new timbered house with specified parameters.
     * @param hid Unique identifier for the house.
     * @param rooms Number of rooms (must be valid).
     * @param floors Number of floors (must be valid).
     * @param logCnt Number of logs (must be between 5 and 10).
     * @param brickCnt Number of bricks (must be between 200 and 400).
     * @param nailCnt Number of nails (must be between 1000 and 2000).
     * @return A new House object if validation passes; null otherwise.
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
        return newHouse; // House created successfully
    }

    /**
     * Adds a carpenter to the house if they are not already assigned elsewhere.
     * @param carpenter The carpenter to be added.
     * @return True if the carpenter was added successfully; false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            return false; // Carpenter is already assigned to another house
        }
        carpenters.add(carpenter);
        carpenter.assignHouse(this);
        return true;
    }

    /**
     * Removes a carpenter from the house based on their unique cid.
     * @param cid The unique identifier of the carpenter to be removed.
     * @return True if the carpenter was removed; false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.removeHouse();
                return true; // Carpenter removed successfully
            }
        }
        return false; // Carpenter not found
    }

    /**
     * Adds a specified quantity of building materials to the house.
     * @param material The building material to be added.
     * @param delta The quantity to add (can be negative for removal).
     * @return True if the material was added successfully; false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            int newCount = logs.size() + delta;
            if (newCount < MIN_LOGS || newCount > MAX_LOGS) {
                return false; // Validation failed
            }
            for (int i = 0; i < delta; i++) {
                if (delta > 0) {
                    logs.add(new Log());
                } else {
                    logs.remove(logs.size() - 1); // Remove last log
                }
            }
        } else if (material instanceof Brick) {
            int newCount = bricks.size() + delta;
            if (newCount < MIN_BRICKS || newCount > MAX_BRICKS) {
                return false; // Validation failed
            }
            for (int i = 0; i < delta; i++) {
                if (delta > 0) {
                    bricks.add(new Brick());
                } else {
                    bricks.remove(bricks.size() - 1); // Remove last brick
                }
            }
        } else if (material instanceof Nail) {
            int newCount = nails.size() + delta;
            if (newCount < MIN_NAILS || newCount > MAX_NAILS) {
                return false; // Validation failed
            }
            for (int i = 0; i < delta; i++) {
                if (delta > 0) {
                    nails.add(new Nail());
                } else {
                    nails.remove(nails.size() - 1); // Remove last nail
                }
            }
        }
        return true; // Material added successfully
    }

    /**
     * Calculates the daily labor cost for the house based on assigned carpenters.
     * @return The total daily labor cost, rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0; // Daily cost for 8 hours
    }
}