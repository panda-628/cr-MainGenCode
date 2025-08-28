import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
    // Base class for building materials
}

/**
 * Class representing a log, which is a type of building material.
 */
class Log extends BuildingMaterial {
    // Log specific properties could be added here
}

/**
 * Class representing a brick, which is a type of building material.
 */
class Brick extends BuildingMaterial {
    // Brick specific properties could be added here
}

/**
 * Class representing a nail, which is a type of building material.
 */
class Nail extends BuildingMaterial {
    // Nail specific properties could be added here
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
     * Creates a new timbered house with validation.
     * @param hid Unique identifier for the house.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logCnt Number of logs.
     * @param brickCnt Number of bricks.
     * @param nailCnt Number of nails.
     * @return true if the house is created successfully; false if validation fails.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return null; // Validation failed
        }
        House newHouse = new House(hid, rooms, floors);
        for (int i = 0; i < logCnt; i++) newHouse.logs.add(new Log());
        for (int i = 0; i < brickCnt; i++) newHouse.bricks.add(new Brick());
        for (int i = 0; i < nailCnt; i++) newHouse.nails.add(new Nail());
        return newHouse; // House created successfully
    }

    /**
     * Adds a carpenter to the house.
     * @param carpenter The carpenter to be added.
     * @return true if the carpenter was added successfully; false if already assigned elsewhere.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            return false; // Carpenter is already assigned to another house
        }
        carpenters.add(carpenter);
        carpenter.setAssignedHouse(this);
        return true; // Carpenter added successfully
    }

    /**
     * Removes a carpenter from the house.
     * @param cid The unique identifier of the carpenter to be removed.
     * @return true if the carpenter was removed; false if not found.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.setAssignedHouse(null); // Clear the assigned house
                return true; // Carpenter removed successfully
            }
        }
        return false; // Carpenter not found
    }

    /**
     * Adds building materials to the house.
     * @param material The type of building material to be added.
     * @param delta The amount to add.
     * @return true if the materials were added successfully; false if resulting totals are invalid.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() + delta > 10) return false; // Exceeds max logs
            for (int i = 0; i < delta; i++) logs.add(new Log());
        } else if (material instanceof Brick) {
            if (bricks.size() + delta > 400) return false; // Exceeds max bricks
            for (int i = 0; i < delta; i++) bricks.add(new Brick());
        } else if (material instanceof Nail) {
            if (nails.size() + delta > 2000) return false; // Exceeds max nails
            for (int i = 0; i < delta; i++) nails.add(new Nail());
        }
        return true; // Materials added successfully
    }

    /**
     * Removes building materials from the house.
     * @param material The type of building material to be removed.
     * @param delta The amount to remove.
     * @return true if the materials were removed successfully; false if resulting totals are invalid.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() - delta < 5) return false; // Below min logs
            for (int i = 0; i < delta; i++) logs.remove(logs.size()-1);
        } else if (material instanceof Brick) {
            if (bricks.size() - delta < 200) return false; // Below min bricks
            for (int i = 0; i < delta; i++) bricks.remove(bricks.size()-1);
        } else if (material instanceof Nail) {
            if (nails.size() - delta < 1000) return false; // Below min nails
            for (int i = 0; i < delta; i++) nails.remove(nails.size()-1);
        }
        return true; // Materials removed successfully
    }

    /**
     * Calculates the daily labor cost for the assigned carpenters.
     * @return The total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalCost = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalCost += carpenter.getHourlyWage() * 8; // Assuming 8 hours a day
        }
        return Math.round(totalCost * 100.0) / 100.0; // Round to two decimal places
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

    public void setAssignedHouse(House house) {
        this.assignedHouse = house;
    }

    public void useHammer(Hammer hammer) {
        // Logic to use hammer
    }

    public void useSaw(Saw saw) {
        // Logic to use saw
    }

    public Hammer getHammer() {
        return new Hammer(); // Return a new Hammer object
    }

    public Saw getSaw() {
        return new Saw(); // Return a new Saw object
    }
}

/**
 * Abstract class representing a tool.
 */
abstract class Tool {
    // Base class for tools
}

/**
 * Class representing a hammer.
 */
class Hammer extends Tool {
    // Hammer specific properties could be added here
}

/**
 * Class representing a saw.
 */
class Saw extends Tool {
    // Saw specific properties could be added here
}