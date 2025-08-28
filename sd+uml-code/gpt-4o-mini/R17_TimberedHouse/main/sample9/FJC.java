import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
}

/**
 * Represents a log used in the construction of a timbered house.
 */
class Log extends BuildingMaterial {
}

/**
 * Represents a brick used in the construction of a timbered house.
 */
class Brick extends BuildingMaterial {
}

/**
 * Represents a nail used in the construction of a timbered house.
 */
class Nail extends BuildingMaterial {
}

/**
 * Represents a carpenter responsible for constructing a timbered house.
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

    public void unassignHouse() {
        this.assignedHouse = null;
    }
}

/**
 * Represents a timbered house constructed from building materials.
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

    public House(String hid, int numberOfRooms, int numberOfFloors, int logCount, int brickCount, int nailCount) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
        this.logs = new ArrayList<>(logCount);
        this.bricks = new ArrayList<>(brickCount);
        this.nails = new ArrayList<>(nailCount);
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
     * Creates a new timbered house if the parameters are valid.
     * @param hid The unique identifier for the house.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logCount The number of logs to be used in the house.
     * @param brickCount The number of bricks to be used in the house.
     * @param nailCount The number of nails to be used in the house.
     * @return A new House object if all parameters are valid; otherwise, null.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCount, int brickCount, int nailCount) {
        if (logCount < MIN_LOGS || logCount > MAX_LOGS ||
            brickCount < MIN_BRICKS || brickCount > MAX_BRICKS ||
            nailCount < MIN_NAILS || nailCount > MAX_NAILS) {
            return null;
        }
        return new House(hid, rooms, floors, logCount, brickCount, nailCount);
    }

    /**
     * Adds a carpenter to this house if they are not already assigned elsewhere.
     * @param carpenter The carpenter to be added.
     * @return true if the carpenter was added successfully; false otherwise.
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
     * Removes a carpenter from this house.
     * @param cid The unique identifier of the carpenter to be removed.
     * @return true if the carpenter was removed successfully; false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.unassignHouse();
                return true;
            }
        }
        return false; // Carpenter not found
    }

    /**
     * Adds building materials to the house after validating the new totals.
     * @param material The type of building material to add.
     * @param delta The number of materials to add.
     * @return true if the material was added successfully; false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() + delta > MAX_LOGS || logs.size() + delta < MIN_LOGS) {
                return false; // Invalid log count
            }
            for (int i = 0; i < delta; i++) {
                logs.add(new Log());
            }
        } else if (material instanceof Brick) {
            if (bricks.size() + delta > MAX_BRICKS || bricks.size() + delta < MIN_BRICKS) {
                return false; // Invalid brick count
            }
            for (int i = 0; i < delta; i++) {
                bricks.add(new Brick());
            }
        } else if (material instanceof Nail) {
            if (nails.size() + delta > MAX_NAILS || nails.size() + delta < MIN_NAILS) {
                return false; // Invalid nail count
            }
            for (int i = 0; i < delta; i++) {
                nails.add(new Nail());
            }
        }
        return true;
    }

    /**
     * Removes building materials from the house after validating the new totals.
     * @param material The type of building material to remove.
     * @param delta The number of materials to remove.
     * @return true if the material was removed successfully; false otherwise.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() - delta < MIN_LOGS) {
                return false; // Invalid log count
            }
            for (int i = 0; i < delta; i++) {
                if (!logs.isEmpty()) {
                    logs.remove(logs.size() - 1);
                }
            }
        } else if (material instanceof Brick) {
            if (bricks.size() - delta < MIN_BRICKS) {
                return false; // Invalid brick count
            }
            for (int i = 0; i < delta; i++) {
                if (!bricks.isEmpty()) {
                    bricks.remove(bricks.size() - 1);
                }
            }
        } else if (material instanceof Nail) {
            if (nails.size() - delta < MIN_NAILS) {
                return false; // Invalid nail count
            }
            for (int i = 0; i < delta; i++) {
                if (!nails.isEmpty()) {
                    nails.remove(nails.size() - 1);
                }
            }
        }
        return true;
    }

    /**
     * Calculates the daily labor cost for the house based on assigned carpenters' hourly wages.
     * @return The total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0; // Labor cost for 8 hours
    }
}