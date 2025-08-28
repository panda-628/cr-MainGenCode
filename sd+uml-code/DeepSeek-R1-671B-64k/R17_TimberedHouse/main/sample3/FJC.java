import java.util.ArrayList;
import java.util.List;

abstract class BuildingMaterial {}

class Log extends BuildingMaterial {}

class Brick extends BuildingMaterial {}

class Nail extends BuildingMaterial {}

abstract class Tool {}

class Hammer extends Tool {}

class Saw extends Tool {}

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

    // Getters and setters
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

    /**
     * Creates a new House with specified parameters after validating material counts.
     * Validates logs (5-10), bricks (200-400), and nails (1000-2000) ranges.
     *
     * @param hid Unique house identifier
     * @param rooms Number of rooms
     * @param floors Number of floors
     * @param logCnt Initial log count
     * @param brickCnt Initial brick count
     * @param nailCnt Initial nail count
     * @return New House instance if valid, null otherwise
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return null;
        }
        House house = new House(hid, rooms, floors);
        for (int i = 0; i < logCnt; i++) house.logs.add(new Log());
        for (int i = 0; i < brickCnt; i++) house.bricks.add(new Brick());
        for (int i = 0; i < nailCnt; i++) house.nails.add(new Nail());
        return house;
    }

    /**
     * Adds a carpenter to this house if not already assigned elsewhere.
     *
     * @param carpenter Carpenter to add
     * @return true if added successfully, false otherwise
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
     * Removes a carpenter by CID.
     *
     * @param cid Carpenter ID to remove
     * @return true if removed, false if not found
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter c : carpenters) {
            if (c.getCid().equals(cid)) {
                carpenters.remove(c);
                c.setAssignedHouse(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds materials of specified type and quantity after validating range.
     *
     * @param material Sample material (Log/Brick/Nail) for type
     * @param delta Quantity to add (positive)
     * @return true if within range after add, false otherwise
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() + delta > 10) return false;
            for (int i = 0; i < delta; i++) logs.add(new Log());
            return true;
        } else if (material instanceof Brick) {
            if (bricks.size() + delta > 400) return false;
            for (int i = 0; i < delta; i++) bricks.add(new Brick());
            return true;
        } else if (material instanceof Nail) {
            if (nails.size() + delta > 2000) return false;
            for (int i = 0; i < delta; i++) nails.add(new Nail());
            return true;
        }
        return false;
    }

    /**
     * Removes materials of specified type and quantity after validating range.
     *
     * @param material Sample material (Log/Brick/Nail) for type
     * @param delta Quantity to remove (positive)
     * @return true if within range after remove, false otherwise
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() - delta < 5) return false;
            for (int i = 0; i < delta; i++) logs.remove(0);
            return true;
        } else if (material instanceof Brick) {
            if (bricks.size() - delta < 200) return false;
            for (int i = 0; i < delta; i++) bricks.remove(0);
            return true;
        } else if (material instanceof Nail) {
            if (nails.size() - delta < 1000) return false;
            for (int i = 0; i < delta; i++) nails.remove(0);
            return true;
        }
        return false;
    }

    /**
     * Calculates daily labour cost (sum of carpenters' wages * 8 hours).
     *
     * @return Daily cost rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        double total = carpenters.stream()
                                 .mapToDouble(Carpenter::getHourlyWage)
                                 .sum() * 8;
        return Math.round(total * 100.0) / 100.0;
    }

    // Getters and setters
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