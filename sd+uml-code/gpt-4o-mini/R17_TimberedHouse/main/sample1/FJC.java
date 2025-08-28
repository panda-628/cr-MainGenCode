import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
    // Common properties can be added here if needed
}

/**
 * Class representing a log used in the construction of a timbered house.
 */
class Log extends BuildingMaterial {
    // Log-specific properties can be added here
}

/**
 * Class representing a brick used in the construction of a timbered house.
 */
class Brick extends BuildingMaterial {
    // Brick-specific properties can be added here
}

/**
 * Class representing a nail used in the construction of a timbered house.
 */
class Nail extends BuildingMaterial {
    // Nail-specific properties can be added here
}

/**
 * Class representing a carpenter who works on timbered houses.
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

    private static final int MIN_LOGS = 5;
    private static final int MAX_LOGS = 10;
    private static final int MIN_BRICKS = 200;
    private static final int MAX_BRICKS = 400;
    private static final int MIN_NAILS = 1000;
    private static final int MAX_NAILS = 2000;

    private House(String hid, int numberOfRooms, int numberOfFloors) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
    }

    public static boolean validateMaterialCounts(int logCnt, int brickCnt, int nailCnt) {
        return logCnt >= MIN_LOGS && logCnt <= MAX_LOGS &&
               brickCnt >= MIN_BRICKS && brickCnt <= MAX_BRICKS &&
               nailCnt >= MIN_NAILS && nailCnt <= MAX_NAILS;
    }

    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (!validateMaterialCounts(logCnt, brickCnt, nailCnt)) {
            return null;
        }
        House house = new House(hid, rooms, floors);
        for (int i = 0; i < logCnt; i++) house.logs.add(new Log());
        for (int i = 0; i < brickCnt; i++) house.bricks.add(new Brick());
        for (int i = 0; i < nailCnt; i++) house.nails.add(new Nail());
        return house;
    }

    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() == null) {
            carpenters.add(carpenter);
            carpenter.assignHouse(this);
            return true;
        }
        return false;
    }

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

    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            int newCount = logs.size() + delta;
            if (newCount >= MIN_LOGS && newCount <= MAX_LOGS) {
                for (int i = 0; i < delta; i++) logs.add(new Log());
                return true;
            }
        } else if (material instanceof Brick) {
            int newCount = bricks.size() + delta;
            if (newCount >= MIN_BRICKS && newCount <= MAX_BRICKS) {
                for (int i = 0; i < delta; i++) bricks.add(new Brick());
                return true;
            }
        } else if (material instanceof Nail) {
            int newCount = nails.size() + delta;
            if (newCount >= MIN_NAILS && newCount <= MAX_NAILS) {
                for (int i = 0; i < delta; i++) nails.add(new Nail());
                return true;
            }
        }
        return false;
    }

    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() - delta >= MIN_LOGS) {
                for (int i = 0; i < delta; i++) logs.remove(logs.size() - 1);
                return true;
            }
        } else if (material instanceof Brick) {
            if (bricks.size() - delta >= MIN_BRICKS) {
                for (int i = 0; i < delta; i++) bricks.remove(bricks.size() - 1);
                return true;
            }
        } else if (material instanceof Nail) {
            if (nails.size() - delta >= MIN_NAILS) {
                for (int i = 0; i < delta; i++) nails.remove(nails.size() - 1);
                return true;
            }
        }
        return false;
    }

    public double calculateDailyLabourCost() {
        double totalCost = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalCost += carpenter.getHourlyWage();
        }
        return Math.round(totalCost * 8 * 100.0) / 100.0; // Daily cost for 8 hours
    }

    // Getters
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