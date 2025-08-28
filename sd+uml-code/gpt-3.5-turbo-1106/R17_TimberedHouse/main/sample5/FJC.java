import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
}

/**
 * Class representing a log.
 */
class Log extends BuildingMaterial {
}

/**
 * Class representing a brick.
 */
class Brick extends BuildingMaterial {
}

/**
 * Class representing a nail.
 */
class Nail extends BuildingMaterial {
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

    public void assignToHouse(House house) {
        this.assignedHouse = house;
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
     * Creates a new timbered house if the material constraints are satisfied.
     * @param hid The unique identifier for the house.
     * @param rooms The number of rooms in the house (5-10).
     * @param floors The number of floors in the house (at least 1).
     * @param logCnt The number of logs (5-10).
     * @param brickCnt The number of bricks (200-400).
     * @param nailCnt The number of nails (1000-2000).
     * @return true if the house is created successfully; false otherwise.
     */
    public static boolean createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (rooms < 5 || rooms > 10 || floors < 1 || logCnt < 5 || logCnt > 10 || 
            brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return false;
        }
        House house = new House(hid, rooms, floors);
        // Further logic to store the house can be implemented as needed.
        return true;
    }

    /**
     * Adds a carpenter to the house if they are not already assigned elsewhere.
     * @param carpenter The carpenter to be added.
     * @return true if the carpenter is added successfully; false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            return false; // Carpenter is already assigned to another house.
        }
        carpenters.add(carpenter);
        carpenter.assignToHouse(this);
        return true;
    }

    /**
     * Removes a carpenter from the house.
     * @param cid The unique identifier of the carpenter to be removed.
     * @return true if the carpenter was removed; false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.assignToHouse(null); // Clear the assigned house reference.
                return true;
            }
        }
        return false;
    }

    /**
     * Adds building materials to the house.
     * @param material The material to be added (Log, Brick, Nail).
     * @param delta The number of materials to add.
     * @return true if the materials are added successfully; false if the constraints are violated.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() + delta > 10) return false;
            for (int i = 0; i < delta; i++) {
                logs.add(new Log());
            }
        } else if (material instanceof Brick) {
            if (bricks.size() + delta > 400) return false;
            for (int i = 0; i < delta; i++) {
                bricks.add(new Brick());
            }
        } else if (material instanceof Nail) {
            if (nails.size() + delta > 2000) return false;
            for (int i = 0; i < delta; i++) {
                nails.add(new Nail());
            }
        }
        return true;
    }

    /**
     * Removes building materials from the house.
     * @param material The material to be removed (Log, Brick, Nail).
     * @param delta The number of materials to remove.
     * @return true if the materials are removed successfully; false if the constraints are violated.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() - delta < 5) return false;
            for (int i = 0; i < delta; i++) {
                if (!logs.isEmpty()) {
                    logs.remove(logs.size() - 1);
                }
            }
        } else if (material instanceof Brick) {
            if (bricks.size() - delta < 200) return false;
            for (int i = 0; i < delta; i++) {
                if (!bricks.isEmpty()) {
                    bricks.remove(bricks.size() - 1);
                }
            }
        } else if (material instanceof Nail) {
            if (nails.size() - delta < 1000) return false;
            for (int i = 0; i < delta; i++) {
                if (!nails.isEmpty()) {
                    nails.remove(nails.size() - 1);
                }
            }
        }
        return true;
    }

    /**
     * Calculates the daily labor cost for the house based on the carpenters assigned.
     * @return The total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalCost = 0;
        for (Carpenter carpenter : carpenters) {
            totalCost += carpenter.getHourlyWage();
        }
        return Math.round(totalCost * 8 * 100.0) / 100.0; // 8 hours
    }
}

/**
 * Abstract class representing a tool.
 */
abstract class Tool {
}

/**
 * Class representing a hammer.
 */
class Hammer extends Tool {
}

/**
 * Class representing a saw.
 */
class Saw extends Tool {
}