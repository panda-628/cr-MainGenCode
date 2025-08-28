import java.util.ArrayList;
import java.util.List;

// Abstract class for building materials
abstract class BuildingMaterial {
    // No specific methods needed for this abstract class
}

// Concrete classes for building materials
class Log extends BuildingMaterial {
    // No specific methods needed for this class
}

class Brick extends BuildingMaterial {
    // No specific methods needed for this class
}

class Nail extends BuildingMaterial {
    // No specific methods needed for this class
}

// Abstract class for tools
abstract class Tool {
    // No specific methods needed for this abstract class
}

// Concrete classes for tools
class Hammer extends Tool {
    // No specific methods needed for this class
}

class Saw extends Tool {
    // No specific methods needed for this class
}

// Class for Carpenter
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

    public void setAssignedHouse(House assignedHouse) {
        this.assignedHouse = assignedHouse;
    }

    public void useHammer(Hammer hammer) {
        this.hammer = hammer;
    }

    public void useSaw(Saw saw) {
        this.saw = saw;
    }

    public Hammer getHammer() {
        return hammer;
    }

    public Saw getSaw() {
        return saw;
    }
}

// Class for House
class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private List<Log> logs;
    private List<Brick> bricks;
    private List<Nail> nails;
    private List<Carpenter> carpenters;

    public House(String hid, int numberOfRooms, int numberOfFloors, int logCnt, int brickCnt, int nailCnt) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
        this.logs = new ArrayList<>();
        this.bricks = new ArrayList<>();
        this.nails = new ArrayList<>();
        this.carpenters = new ArrayList<>();
        for (int i = 0; i < logCnt; i++) {
            logs.add(new Log());
        }
        for (int i = 0; i < brickCnt; i++) {
            bricks.add(new Brick());
        }
        for (int i = 0; i < nailCnt; i++) {
            nails.add(new Nail());
        }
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
     * Create a new timbered house.
     * @param hid The unique house ID.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logCnt The number of logs to be used in the house.
     * @param brickCnt The number of bricks to be used in the house.
     * @param nailCnt The number of nails to be used in the house.
     * @return A new House object if all checks pass, otherwise null.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return null;
        }
        return new House(hid, rooms, floors, logCnt, brickCnt, nailCnt);
    }

    /**
     * Add a carpenter to the house.
     * @param carpenter The carpenter to be added.
     * @return True if the carpenter was added successfully, otherwise false.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            return false;
        }
        carpenters.add(carpenter);
        carpenter.setAssignedHouse(this);
        return true;
    }

    /**
     * Remove a carpenter from the house.
     * @param cid The unique ID of the carpenter to be removed.
     * @return True if the carpenter was removed successfully, otherwise false.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.setAssignedHouse(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Add or remove building materials for the house.
     * @param material The type of building material to be added or removed.
     * @param delta The number of materials to be added (positive) or removed (negative).
     * @return True if the operation was successful, otherwise false.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            int newLogCount = logs.size() + delta;
            if (newLogCount < 5 || newLogCount > 10) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                logs.add(new Log());
            }
            return true;
        } else if (material instanceof Brick) {
            int newBrickCount = bricks.size() + delta;
            if (newBrickCount < 200 || newBrickCount > 400) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                bricks.add(new Brick());
            }
            return true;
        } else if (material instanceof Nail) {
            int newNailCount = nails.size() + delta;
            if (newNailCount < 1000 || newNailCount > 2000) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                nails.add(new Nail());
            }
            return true;
        }
        return false;
    }

    /**
     * Remove building materials from the house.
     * @param material The type of building material to be removed.
     * @param delta The number of materials to be removed.
     * @return True if the operation was successful, otherwise false.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            int newLogCount = logs.size() - delta;
            if (newLogCount < 5 || newLogCount > 10) {
                return false;
            }
            for (int i = 0; i < delta && !logs.isEmpty(); i++) {
                logs.remove(logs.size() - 1);
            }
            return true;
        } else if (material instanceof Brick) {
            int newBrickCount = bricks.size() - delta;
            if (newBrickCount < 200 || newBrickCount > 400) {
                return false;
            }
            for (int i = 0; i < delta && !bricks.isEmpty(); i++) {
                bricks.remove(bricks.size() - 1);
            }
            return true;
        } else if (material instanceof Nail) {
            int newNailCount = nails.size() - delta;
            if (newNailCount < 1000 || newNailCount > 2000) {
                return false;
            }
            for (int i = 0; i < delta && !nails.isEmpty(); i++) {
                nails.remove(nails.size() - 1);
            }
            return true;
        }
        return false;
    }

    /**
     * Calculate the daily labor cost for the house.
     * @return The total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0;
    }
}