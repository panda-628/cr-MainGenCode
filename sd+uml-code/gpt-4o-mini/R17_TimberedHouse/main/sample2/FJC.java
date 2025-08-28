import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
    // Common properties or methods for building materials can be added here
}

/**
 * Class representing a log as a building material.
 */
class Log extends BuildingMaterial {
    // Log specific properties can be added here
}

/**
 * Class representing a brick as a building material.
 */
class Brick extends BuildingMaterial {
    // Brick specific properties can be added here
}

/**
 * Class representing a nail as a building material.
 */
class Nail extends BuildingMaterial {
    // Nail specific properties can be added here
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
     * Create a timbered house with the specified parameters.
     * @param hid The unique identifier for the house.
     * @param rooms The number of rooms in the house (5-10).
     * @param floors The number of floors in the house.
     * @param logCnt The number of logs (5-10).
     * @param brickCnt The number of bricks (200-400).
     * @param nailCnt The number of nails (1000-2000).
     * @return House object if all checks pass, otherwise null.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (rooms < 5 || rooms > 10 || logCnt < 5 || logCnt > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return null;
        }
        House house = new House(hid, rooms, floors);
        for (int i = 0; i < logCnt; i++) house.logs.add(new Log());
        for (int i = 0; i < brickCnt; i++) house.bricks.add(new Brick());
        for (int i = 0; i < nailCnt; i++) house.nails.add(new Nail());
        return house;
    }

    /**
     * Add a carpenter to the house if they are not already assigned elsewhere.
     * @param carpenter The carpenter to be added.
     * @return true if the carpenter is added successfully, otherwise false.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() == null) {
            carpenters.add(carpenter);
            carpenter.setAssignedHouse(this);
            return true;
        }
        return false;
    }

    /**
     * Remove a carpenter from the house based on their unique cid.
     * @param cid The unique identifier of the carpenter to be removed.
     * @return true if the carpenter was removed, otherwise false.
     */
    public boolean removeCarpenter(String cid) {
        Carpenter toRemove = null;
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                toRemove = carpenter;
                break;
            }
        }
        if (toRemove != null) {
            carpenters.remove(toRemove);
            toRemove.setAssignedHouse(null);
            return true;
        }
        return false;
    }

    /**
     * Add building material to the house.
     * @param material The material to be added.
     * @param delta The count to be added (positive) or removed (negative).
     * @return true if the operation is successful, otherwise false.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        int total = getMaterialCount(material) + delta;
        if (isValidMaterialCount(material, total)) {
            if (material instanceof Log) {
                for (int i = 0; i < delta; i++) logs.add(new Log());
            } else if (material instanceof Brick) {
                for (int i = 0; i < delta; i++) bricks.add(new Brick());
            } else if (material instanceof Nail) {
                for (int i = 0; i < delta; i++) nails.add(new Nail());
            }
            return true;
        }
        return false;
    }

    /**
     * Remove building material from the house.
     * @param material The material to be removed.
     * @param delta The count to be removed (must be positive).
     * @return true if the operation is successful, otherwise false.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        return addMaterial(material, -delta);
    }

    /**
     * Calculate the daily labour cost based on assigned carpenters.
     * @return The total daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0;
    }

    /**
     * Get the count of a specific material type.
     * @param material The type of material to count.
     * @return The count of the specified material type.
     */
    private int getMaterialCount(BuildingMaterial material) {
        if (material instanceof Log) {
            return logs.size();
        } else if (material instanceof Brick) {
            return bricks.size();
        } else if (material instanceof Nail) {
            return nails.size();
        }
        return 0;
    }

    /**
     * Validate the material count against predefined limits.
     * @param material The type of material to validate.
     * @param count The current count of that material.
     * @return true if valid, otherwise false.
     */
    private boolean isValidMaterialCount(BuildingMaterial material, int count) {
        if (material instanceof Log) {
            return count >= 5 && count <= 10;
        } else if (material instanceof Brick) {
            return count >= 200 && count <= 400;
        } else if (material instanceof Nail) {
            return count >= 1000 && count <= 2000;
        }
        return false;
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
        // Implementation for using the hammer (if needed)
    }

    public void useSaw(Saw saw) {
        // Implementation for using the saw (if needed)
    }

    public Hammer getHammer() {
        return new Hammer();
    }

    public Saw getSaw() {
        return new Saw();
    }
}

/**
 * Abstract class representing a tool.
 */
abstract class Tool {
    // Common properties or methods for tools can be added here
}

/**
 * Class representing a hammer tool.
 */
class Hammer extends Tool {
    // Hammer specific properties can be added here
}

/**
 * Class representing a saw tool.
 */
class Saw extends Tool {
    // Saw specific properties can be added here
}