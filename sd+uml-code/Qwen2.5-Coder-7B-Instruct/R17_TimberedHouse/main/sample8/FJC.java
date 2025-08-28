import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Represents a building material used in a timbered house.
 */
abstract class BuildingMaterial {
}

/**
 * Represents a log used in a timbered house.
 */
class Log extends BuildingMaterial {
}

/**
 * Represents a brick used in a timbered house.
 */
class Brick extends BuildingMaterial {
}

/**
 * Represents a nail used in a timbered house.
 */
class Nail extends BuildingMaterial {
}

/**
 * Represents a tool used by carpenters.
 */
abstract class Tool {
}

/**
 * Represents a hammer used by carpenters.
 */
class Hammer extends Tool {
}

/**
 * Represents a saw used by carpenters.
 */
class Saw extends Tool {
}

/**
 * Represents a carpenter.
 */
class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private Tool hammer;
    private Tool saw;

    /**
     * Creates a new carpenter.
     * @param cid The unique identifier of the carpenter.
     * @param name The name of the carpenter.
     * @param hourlyWage The hourly wage of the carpenter.
     */
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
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
     * Assigns a hammer to the carpenter.
     * @param hammer The hammer to assign.
     */
    public void useHammer(Hammer hammer) {
        this.hammer = hammer;
    }

    /**
     * Assigns a saw to the carpenter.
     * @param saw The saw to assign.
     */
    public void useSaw(Saw saw) {
        this.saw = saw;
    }

    /**
     * Gets the assigned hammer of the carpenter.
     * @return The assigned hammer of the carpenter.
     */
    public Tool getHammer() {
        return hammer;
    }

    /**
     * Gets the assigned saw of the carpenter.
     * @return The assigned saw of the carpenter.
     */
    public Tool getSaw() {
        return saw;
    }
}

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
     * @param logCnt The number of logs in the house.
     * @param brickCnt The number of bricks in the house.
     * @param nailCnt The number of nails in the house.
     * @return The new timbered house if all checks pass, null otherwise.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (rooms < 5 || rooms > 10) return null;
        if (brickCnt < 200 || brickCnt > 400) return null;
        if (nailCnt < 1000 || nailCnt > 2000) return null;

        House house = new House(hid, rooms, floors);
        house.addMaterial(new Log(), logCnt);
        house.addMaterial(new Brick(), brickCnt);
        house.addMaterial(new Nail(), nailCnt);
        return house;
    }

    /**
     * Initializes a new timbered house.
     * @param hid The unique identifier of the house.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     */
    private House(String hid, int rooms, int floors) {
        this.hid = hid;
        this.numberOfRooms = rooms;
        this.numberOfFloors = floors;
        this.logs = new ArrayList<>();
        this.bricks = new ArrayList<>();
        this.nails = new ArrayList<>();
        this.carpenters = new ArrayList<>();
    }

    /**
     * Gets the unique identifier of the house.
     * @return The unique identifier of the house.
     */
    public String getHid() {
        return hid;
    }

    /**
     * Gets the number of rooms in the house.
     * @return The number of rooms in the house.
     */
    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    /**
     * Sets the number of rooms in the house.
     * @param rooms The number of rooms in the house.
     */
    public void setNumberOfRooms(int rooms) {
        this.numberOfRooms = rooms;
    }

    /**
     * Gets the number of floors in the house.
     * @return The number of floors in the house.
     */
    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    /**
     * Sets the number of floors in the house.
     * @param floors The number of floors in the house.
     */
    public void setNumberOfFloors(int floors) {
        this.numberOfFloors = floors;
    }

    /**
     * Gets the list of logs in the house.
     * @return The list of logs in the house.
     */
    public List<Log> getLogs() {
        return logs;
    }

    /**
     * Gets the list of bricks in the house.
     * @return The list of bricks in the house.
     */
    public List<Brick> getBricks() {
        return bricks;
    }

    /**
     * Gets the list of nails in the house.
     * @return The list of nails in the house.
     */
    public List<Nail> getNails() {
        return nails;
    }

    /**
     * Gets the list of carpenters working on the house.
     * @return The list of carpenters working on the house.
     */
    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    /**
     * Adds a carpenter to the house if not already assigned.
     * @param carpenter The carpenter to add.
     * @return true if the carpenter was added, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) return false;
        carpenter.setAssignedHouse(this);
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Removes a carpenter from the house.
     * @param cid The unique identifier of the carpenter to remove.
     * @return true if the carpenter was removed, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenter.setAssignedHouse(null);
                carpenters.remove(carpenter);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds or removes building materials from the house.
     * @param material The type of material to add/remove.
     * @param delta The amount to add (positive) or remove (negative).
     * @return true if the operation was successful, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() + delta < 5 || logs.size() + delta > 10) return false;
            for (int i = 0; i < Math.abs(delta); i++) {
                if (delta > 0) logs.add((Log) material);
                else logs.remove((Log) material);
            }
        } else if (material instanceof Brick) {
            if (bricks.size() + delta < 200 || bricks.size() + delta > 400) return false;
            for (int i = 0; i < Math.abs(delta); i++) {
                if (delta > 0) bricks.add((Brick) material);
                else bricks.remove((Brick) material);
            }
        } else if (material instanceof Nail) {
            if (nails.size() + delta < 1000 || nails.size() + delta > 2000) return false;
            for (int i = 0; i < Math.abs(delta); i++) {
                if (delta > 0) nails.add((Nail) material);
                else nails.remove((Nail) material);
            }
        }
        return true;
    }

    /**
     * Calculates the daily labour cost of the house.
     * @return The daily labour cost of the house rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = carpenters.stream()
                .mapToDouble(carpenter -> carpenter.getHourlyWage() * 8)
                .sum();
        return BigDecimal.valueOf(totalWage).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}