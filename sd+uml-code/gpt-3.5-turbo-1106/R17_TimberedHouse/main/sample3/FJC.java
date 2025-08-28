import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
    // This class can be extended by specific building materials like Log, Brick, and Nail.
}

/**
 * Class representing a log.
 */
class Log extends BuildingMaterial {
    // Log specific properties can be added here if needed.
}

/**
 * Class representing a brick.
 */
class Brick extends BuildingMaterial {
    // Brick specific properties can be added here if needed.
}

/**
 * Class representing a nail.
 */
class Nail extends BuildingMaterial {
    // Nail specific properties can be added here if needed.
}

/**
 * Class representing a carpenter who can work on a house.
 */
class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private Hammer hammer;
    private Saw saw;

    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.hammer = new Hammer();
        this.saw = new Saw();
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

    public Hammer getHammer() {
        return hammer;
    }

    public Saw getSaw() {
        return saw;
    }
}

/**
 * Abstract class representing a tool.
 */
abstract class Tool {
    // This class can be extended by specific tools like Hammer and Saw.
}

/**
 * Class representing a hammer.
 */
class Hammer extends Tool {
    // Hammer specific properties can be added here if needed.
}

/**
 * Class representing a saw.
 */
class Saw extends Tool {
    // Saw specific properties can be added here if needed.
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
     * Creates a timbered house if the material counts are within the specified limits.
     * @param hid Unique identifier for the house.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logCnt Number of logs.
     * @param brickCnt Number of bricks.
     * @param nailCnt Number of nails.
     * @return True if the house is created successfully, otherwise false.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return null;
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
        return newHouse;
    }

    /**
     * Adds a carpenter to the house if they are not already assigned to another house.
     * @param carpenter The carpenter to be added.
     * @return True if the carpenter was added successfully, otherwise false.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() == null) {
            carpenters.add(carpenter);
            carpenter.assignToHouse(this);
            return true;
        }
        return false;
    }

    /**
     * Removes a carpenter from the house by their unique identifier.
     * @param cid The unique identifier of the carpenter to be removed.
     * @return True if the carpenter was removed successfully, otherwise false.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.assignToHouse(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds building materials (logs, bricks, nails) to the house.
     * @param material The type of material to add.
     * @param delta The number of materials to add (positive) or remove (negative).
     * @return True if the update was successful, otherwise false.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            int newCount = logs.size() + delta;
            if (newCount >= 5 && newCount <= 10) {
                if (delta > 0) {
                    for (int i = 0; i < delta; i++) {
                        logs.add(new Log());
                    }
                } else {
                    for (int i = 0; i < Math.abs(delta); i++) {
                        if (!logs.isEmpty()) {
                            logs.remove(logs.size() - 1);
                        }
                    }
                }
                return true;
            }
        } else if (material instanceof Brick) {
            int newCount = bricks.size() + delta;
            if (newCount >= 200 && newCount <= 400) {
                if (delta > 0) {
                    for (int i = 0; i < delta; i++) {
                        bricks.add(new Brick());
                    }
                } else {
                    for (int i = 0; i < Math.abs(delta); i++) {
                        if (!bricks.isEmpty()) {
                            bricks.remove(bricks.size() - 1);
                        }
                    }
                }
                return true;
            }
        } else if (material instanceof Nail) {
            int newCount = nails.size() + delta;
            if (newCount >= 1000 && newCount <= 2000) {
                if (delta > 0) {
                    for (int i = 0; i < delta; i++) {
                        nails.add(new Nail());
                    }
                } else {
                    for (int i = 0; i < Math.abs(delta); i++) {
                        if (!nails.isEmpty()) {
                            nails.remove(nails.size() - 1);
                        }
                    }
                }
                return true;
            }
        }
        return false;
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
        return Math.round(totalWage * 8 * 100.0) / 100.0; // Multiply by 8 hours and round to 2 decimal places
    }
}