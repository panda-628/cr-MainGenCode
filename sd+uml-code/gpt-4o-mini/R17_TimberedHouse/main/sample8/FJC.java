import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
    // Common properties and methods for building materials can be added here
}

/**
 * Class representing a Log, extending BuildingMaterial.
 */
class Log extends BuildingMaterial {}

/**
 * Class representing a Brick, extending BuildingMaterial.
 */
class Brick extends BuildingMaterial {}

/**
 * Class representing a Nail, extending BuildingMaterial.
 */
class Nail extends BuildingMaterial {}

/**
 * Class representing a Carpenter.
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
 * Abstract class representing a tool.
 */
abstract class Tool {}

/**
 * Class representing a Hammer, extending Tool.
 */
class Hammer extends Tool {}

/**
 * Class representing a Saw, extending Tool.
 */
class Saw extends Tool {}

/**
 * Class representing a House.
 */
class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private List<Log> logs;
    private List<Brick> bricks;
    private List<Nail> nails;
    private List<Carpenter> carpenters;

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
     * @param logCnt Number of logs for the house.
     * @param brickCnt Number of bricks for the house.
     * @param nailCnt Number of nails for the house.
     * @return true if the house is created successfully, false otherwise.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return null; // Invalid parameters
        }
        House house = new House(hid, rooms, floors);
        for (int i = 0; i < logCnt; i++) house.logs.add(new Log());
        for (int i = 0; i < brickCnt; i++) house.bricks.add(new Brick());
        for (int i = 0; i < nailCnt; i++) house.nails.add(new Nail());
        return house;
    }

    /**
     * Adds a carpenter to the house if they are not already assigned elsewhere.
     * @param carpenter The carpenter to be added.
     * @return true if the carpenter is added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() == null) {
            carpenters.add(carpenter);
            carpenter.assignHouse(this);
            return true;
        }
        return false; // Carpenter is already assigned to another house
    }

    /**
     * Removes a carpenter from the house based on their unique ID.
     * @param cid The unique ID of the carpenter to be removed.
     * @return true if the carpenter was removed, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.assignHouse(null); // Remove house reference
                return true;
            }
        }
        return false; // Carpenter not found
    }

    /**
     * Adds a specified amount of building materials to the house.
     * @param material The type of material to add (Log, Brick, or Nail).
     * @param delta The quantity of materials to add.
     * @return true if the materials are added successfully and remain within limits, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() + delta <= 10) {
                for (int i = 0; i < delta; i++) logs.add(new Log());
                return true;
            }
        } else if (material instanceof Brick) {
            if (bricks.size() + delta <= 400) {
                for (int i = 0; i < delta; i++) bricks.add(new Brick());
                return true;
            }
        } else if (material instanceof Nail) {
            if (nails.size() + delta <= 2000) {
                for (int i = 0; i < delta; i++) nails.add(new Nail());
                return true;
            }
        }
        return false; // Exceeds limits
    }

    /**
     * Removes a specified amount of building materials from the house.
     * @param material The type of material to remove (Log, Brick, or Nail).
     * @param delta The quantity of materials to remove.
     * @return true if the materials are removed successfully and remain within limits, false otherwise.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() - delta >= 5) {
                for (int i = 0; i < delta; i++) logs.remove(logs.size() - 1);
                return true;
            }
        } else if (material instanceof Brick) {
            if (bricks.size() - delta >= 200) {
                for (int i = 0; i < delta; i++) bricks.remove(bricks.size() - 1);
                return true;
            }
        } else if (material instanceof Nail) {
            if (nails.size() - delta >= 1000) {
                for (int i = 0; i < delta; i++) nails.remove(nails.size() - 1);
                return true;
            }
        }
        return false; // Exceeds limits
    }

    /**
     * Calculates the total daily labor cost based on assigned carpenters.
     * @return Total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalCost = 0;
        for (Carpenter carpenter : carpenters) {
            totalCost += carpenter.getHourlyWage();
        }
        return Math.round(totalCost * 8 * 100.0) / 100.0; // Assuming 8 hours of work
    }
}