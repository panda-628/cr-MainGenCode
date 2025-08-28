import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
    // Properties and methods common to all building materials can be defined here
}

/**
 * Class representing a log, a type of building material.
 */
class Log extends BuildingMaterial {
    // Log-specific properties and methods can be defined here
}

/**
 * Class representing a brick, a type of building material.
 */
class Brick extends BuildingMaterial {
    // Brick-specific properties and methods can be defined here
}

/**
 * Class representing a nail, a type of building material.
 */
class Nail extends BuildingMaterial {
    // Nail-specific properties and methods can be defined here
}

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

    public void setNumberOfRooms(int r) {
        this.numberOfRooms = r;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public void setNumberOfFloors(int f) {
        this.numberOfFloors = f;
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
     * Creates a new timbered house if the provided materials are within valid ranges.
     * @param hid Unique identifier for the house
     * @param rooms Number of rooms
     * @param floors Number of floors
     * @param logCnt Number of logs (must be between 5 and 10)
     * @param brickCnt Number of bricks (must be between 200 and 400)
     * @param nailCnt Number of nails (must be between 1000 and 2000)
     * @return True if the house is created successfully, otherwise false
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return null; // Invalid counts
        }

        House house = new House(hid, rooms, floors);
        for (int i = 0; i < logCnt; i++) house.logs.add(new Log());
        for (int i = 0; i < brickCnt; i++) house.bricks.add(new Brick());
        for (int i = 0; i < nailCnt; i++) house.nails.add(new Nail());

        return house; // Successful creation
    }

    /**
     * Adds a carpenter to the house if not already assigned to another house.
     * @param carpenter The carpenter to be added
     * @return True if the carpenter is successfully added, otherwise false
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            return false; // Carpenter is already assigned elsewhere
        }
        carpenters.add(carpenter);
        carpenter.setAssignedHouse(this); // Set the back-reference
        return true;
    }

    /**
     * Removes a carpenter from the house by their identifier.
     * @param cid The unique identifier of the carpenter
     * @return True if the carpenter was removed, otherwise false
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.setAssignedHouse(null); // Clear the back-reference
                return true;
            }
        }
        return false; // Carpenter not found
    }

    /**
     * Adds building materials to the house if it stays within valid ranges.
     * @param material The type of material to add (log, brick, or nail)
     * @param delta The number of materials to add (positive) or remove (negative)
     * @return True if the operation is successful, otherwise false
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() + delta < 5 || logs.size() + delta > 10) {
                return false; // Invalid log count
            }
            for (int i = 0; i < delta; i++) {
                logs.add(new Log());
            }
        } else if (material instanceof Brick) {
            if (bricks.size() + delta < 200 || bricks.size() + delta > 400) {
                return false; // Invalid brick count
            }
            for (int i = 0; i < delta; i++) {
                bricks.add(new Brick());
            }
        } else if (material instanceof Nail) {
            if (nails.size() + delta < 1000 || nails.size() + delta > 2000) {
                return false; // Invalid nail count
            }
            for (int i = 0; i < delta; i++) {
                nails.add(new Nail());
            }
        }
        return true;
    }

    /**
     * Removes building materials from the house if it stays within valid ranges.
     * @param material The type of material to remove (log, brick, or nail)
     * @param delta The number of materials to remove (should be positive)
     * @return True if the operation is successful, otherwise false
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() - delta < 5) {
                return false; // Invalid log count
            }
            for (int i = 0; i < delta; i++) {
                logs.remove(logs.size() - 1); // Remove last log
            }
        } else if (material instanceof Brick) {
            if (bricks.size() - delta < 200) {
                return false; // Invalid brick count
            }
            for (int i = 0; i < delta; i++) {
                bricks.remove(bricks.size() - 1); // Remove last brick
            }
        } else if (material instanceof Nail) {
            if (nails.size() - delta < 1000) {
                return false; // Invalid nail count
            }
            for (int i = 0; i < delta; i++) {
                nails.remove(nails.size() - 1); // Remove last nail
            }
        }
        return true;
    }

    /**
     * Calculates the daily labor cost for the house based on assigned carpenters.
     * @return The total daily labor cost rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0; // Daily cost for 8 hours
    }
}

/**
 * Class representing a carpenter.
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

    public void setName(String n) {
        this.name = n;
    }

    public double getHourlyWage() {
        return hourlyWage;
    }

    public void setHourlyWage(double w) {
        this.hourlyWage = w;
    }

    public House getAssignedHouse() {
        return assignedHouse;
    }

    public void setAssignedHouse(House house) {
        this.assignedHouse = house;
    }

    public void useHammer(Hammer hammer) {
        // Logic for using hammer
    }

    public void useSaw(Saw saw) {
        // Logic for using saw
    }

    public Hammer getHammer() {
        return new Hammer(); // Assuming a new hammer is created for demo
    }

    public Saw getSaw() {
        return new Saw(); // Assuming a new saw is created for demo
    }
}

/**
 * Abstract class representing a tool.
 */
abstract class Tool {
    // Common properties and methods for tools can be defined here
}

/**
 * Class representing a hammer tool.
 */
class Hammer extends Tool {
    // Hammer-specific properties and methods can be defined here
}

/**
 * Class representing a saw tool.
 */
class Saw extends Tool {
    // Saw-specific properties and methods can be defined here
}