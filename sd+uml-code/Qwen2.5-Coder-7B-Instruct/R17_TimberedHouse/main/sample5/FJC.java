import java.util.ArrayList;
import java.util.List;

/**
 * Represents a timbered house.
 */
 class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private List<Log> logs;
    private List<Brick> bricks;
    private List<Nail> nails;
    private List<Carpenter> carpenters;

    /**
     * Creates a new timbered house.
     * @param hid The unique identifier of the house.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logCnt The count of logs in the house.
     * @param brickCnt The count of bricks in the house.
     * @param nailCnt The count of nails in the house.
     * @return true if house creation is successful, false otherwise.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (rooms < 5 || rooms > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return null;
        }
        House house = new House();
        house.hid = hid;
        house.numberOfRooms = rooms;
        house.numberOfFloors = floors;
        house.logs = new ArrayList<>();
        house.bricks = new ArrayList<>();
        house.nails = new ArrayList<>();
        house.carpenters = new ArrayList<>();
        return house;
    }

    /**
     * Adds a carpenter to the house.
     * @param carpenter The carpenter to add.
     * @return true if the carpenter is added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null || carpenters.contains(carpenter)) {
            return false;
        }
        carpenter.setAssignedHouse(this);
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Removes a carpenter from the house.
     * @param cid The unique identifier of the carpenter to remove.
     * @return true if the carpenter is removed successfully, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        Carpenter carpenter = null;
        for (Carpenter c : carpenters) {
            if (c.getCid().equals(cid)) {
                carpenter = c;
                break;
            }
        }
        if (carpenter == null || carpenter.getAssignedHouse() != this) {
            return false;
        }
        carpenter.setAssignedHouse(null);
        carpenters.remove(carpenter);
        return true;
    }

    /**
     * Adds or removes building materials from the house.
     * @param material The type of material to add or remove.
     * @param delta The number of materials to add (positive) or remove (negative).
     * @return true if the material count is updated successfully, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() + delta < 5 || logs.size() + delta > 10) {
                return false;
            }
            while (delta > 0) {
                logs.add(new Log());
                delta--;
            }
            while (delta < 0) {
                logs.remove(logs.size() - 1);
                delta++;
            }
        } else if (material instanceof Brick) {
            if (bricks.size() + delta < 200 || bricks.size() + delta > 400) {
                return false;
            }
            while (delta > 0) {
                bricks.add(new Brick());
                delta--;
            }
            while (delta < 0) {
                bricks.remove(bricks.size() - 1);
                delta++;
            }
        } else if (material instanceof Nail) {
            if (nails.size() + delta < 1000 || nails.size() + delta > 2000) {
                return false;
            }
            while (delta > 0) {
                nails.add(new Nail());
                delta--;
            }
            while (delta < 0) {
                nails.remove(nails.size() - 1);
                delta++;
            }
        }
        return true;
    }

    /**
     * Calculates the daily labour cost for the house.
     * @return The daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage() * 8;
        }
        return Math.round(totalWage * 100.0) / 100.0;
    }

    // Getters and Setters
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
}

/**
 * Represents a building material.
 */
abstract class BuildingMaterial {
}

/**
 * Represents a log.
 */
class Log extends BuildingMaterial {
}

/**
 * Represents a brick.
 */
class Brick extends BuildingMaterial {
}

/**
 * Represents a nail.
 */
class Nail extends BuildingMaterial {
}

/**
 * Represents a carpenter.
 */
 class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private Hammer hammer;
    private Saw saw;

    /**
     * Constructs a carpenter.
     * @param cid The unique identifier of the carpenter.
     * @param name The name of the carpenter.
     * @param hourlyWage The hourly wage of the carpenter.
     */
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.hammer = new Hammer();
        this.saw = new Saw();
    }

    /**
     * Gets the unique identifier of the carpenter.
     * @return The unique identifier of the carpenter.
     */
    public String getCid() {
        return cid;
    }

    /**
     * Gets the name of the carpenter.
     * @return The name of the carpenter.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the carpenter.
     * @param name The name of the carpenter.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the hourly wage of the carpenter.
     * @return The hourly wage of the carpenter.
     */
    public double getHourlyWage() {
        return hourlyWage;
    }

    /**
     * Sets the hourly wage of the carpenter.
     * @param hourlyWage The hourly wage of the carpenter.
     */
    public void setHourlyWage(double hourlyWage) {
        this.hourlyWage = hourlyWage;
    }

    /**
     * Gets the assigned house of the carpenter.
     * @return The assigned house of the carpenter.
     */
    public House getAssignedHouse() {
        return assignedHouse;
    }

    /**
     * Sets the assigned house of the carpenter.
     * @param assignedHouse The assigned house of the carpenter.
     */
    public void setAssignedHouse(House assignedHouse) {
        this.assignedHouse = assignedHouse;
    }

    /**
     * Uses a hammer.
     * @param hammer The hammer to use.
     */
    public void useHammer(Hammer hammer) {
    }

    /**
     * Uses a saw.
     * @param saw The saw to use.
     */
    public void useSaw(Saw saw) {
    }

    /**
     * Gets the hammer used by the carpenter.
     * @return The hammer used by the carpenter.
     */
    public Hammer getHammer() {
        return hammer;
    }

    /**
     * Gets the saw used by the carpenter.
     * @return The saw used by the carpenter.
     */
    public Saw getSaw() {
        return saw;
    }
}

/**
 * Represents a tool.
 */
abstract class Tool {
}

/**
 * Represents a hammer.
 */
class Hammer extends Tool {
}

/**
 * Represents a saw.
 */
class Saw extends Tool {
}