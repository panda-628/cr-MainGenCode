import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
    // No fields needed for the abstract class
}

/**
 * Class representing a log, which is a type of building material.
 */
class Log extends BuildingMaterial {
    // Log-specific attributes can be added here
}

/**
 * Class representing a brick, which is a type of building material.
 */
class Brick extends BuildingMaterial {
    // Brick-specific attributes can be added here
}

/**
 * Class representing a nail, which is a type of building material.
 */
class Nail extends BuildingMaterial {
    // Nail-specific attributes can be added here
}

/**
 * Class representing a carpenter who constructs timbered houses.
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

    public void unassignHouse() {
        this.assignedHouse = null;
    }
}

/**
 * Class representing a timbered house with various building materials and carpenters.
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

    private House(String hid, int rooms, int floors) {
        this.hid = hid;
        this.numberOfRooms = rooms;
        this.numberOfFloors = floors;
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
     * Creates a new house with specified parameters if they meet the requirements.
     * @param hid The unique ID of the house.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logCount The number of logs in the house.
     * @param brickCount The number of bricks in the house.
     * @param nailCount The number of nails in the house.
     * @return The created house if valid, null otherwise.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCount, int brickCount, int nailCount) {
        if (rooms < 0 || floors < 0 || logCount < MIN_LOGS || logCount > MAX_LOGS ||
            brickCount < MIN_BRICKS || brickCount > MAX_BRICKS ||
            nailCount < MIN_NAILS || nailCount > MAX_NAILS) {
            return null;
        }
        House house = new House(hid, rooms, floors);
        house.addMaterial(new Log(), logCount);
        house.addMaterial(new Brick(), brickCount);
        house.addMaterial(new Nail(), nailCount);
        return house;
    }

    /**
     * Adds a carpenter to the house if they are not already assigned elsewhere.
     * @param carpenter The carpenter to be added.
     * @return True if the carpenter was added successfully, false otherwise.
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
     * Removes a carpenter from the house by their ID.
     * @param cid The ID of the carpenter to be removed.
     * @return True if the carpenter was removed successfully, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.unassignHouse();
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a specified amount of building materials to the house.
     * @param material The material to be added.
     * @param delta The amount to add (positive) or remove (negative).
     * @return True if the addition was successful and within limits, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() + delta <= MAX_LOGS && logs.size() + delta >= MIN_LOGS) {
                for (int i = 0; i < delta; i++) {
                    logs.add(new Log());
                }
                return true;
            }
        } else if (material instanceof Brick) {
            if (bricks.size() + delta <= MAX_BRICKS && bricks.size() + delta >= MIN_BRICKS) {
                for (int i = 0; i < delta; i++) {
                    bricks.add(new Brick());
                }
                return true;
            }
        } else if (material instanceof Nail) {
            if (nails.size() + delta <= MAX_NAILS && nails.size() + delta >= MIN_NAILS) {
                for (int i = 0; i < delta; i++) {
                    nails.add(new Nail());
                }
                return true;
            }
        }
        return false;
    }

    /**
     * Removes a specified amount of building materials from the house.
     * @param material The material to be removed.
     * @param delta The amount to remove (positive).
     * @return True if the removal was successful and within limits, false otherwise.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() - delta >= MIN_LOGS) {
                for (int i = 0; i < delta; i++) {
                    logs.remove(logs.size() - 1); // Remove last log
                }
                return true;
            }
        } else if (material instanceof Brick) {
            if (bricks.size() - delta >= MIN_BRICKS) {
                for (int i = 0; i < delta; i++) {
                    bricks.remove(bricks.size() - 1); // Remove last brick
                }
                return true;
            }
        } else if (material instanceof Nail) {
            if (nails.size() - delta >= MIN_NAILS) {
                for (int i = 0; i < delta; i++) {
                    nails.remove(nails.size() - 1); // Remove last nail
                }
                return true;
            }
        }
        return false;
    }

    /**
     * Calculates the daily labor cost of the house based on the hourly wage of carpenters.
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

/**
 * Abstract class representing a tool.
 */
abstract class Tool {
    // No fields needed for the abstract class
}

/**
 * Class representing a hammer, which is a type of tool.
 */
class Hammer extends Tool {
    // Hammer-specific attributes can be added here
}

/**
 * Class representing a saw, which is a type of tool.
 */
class Saw extends Tool {
    // Saw-specific attributes can be added here
}