import java.util.ArrayList;
import java.util.List;

abstract class BuildingMaterial {}

class Log extends BuildingMaterial {}

class Brick extends BuildingMaterial {}

class Nail extends BuildingMaterial {}

abstract class Tool {}

class Hammer extends Tool {}

class Saw extends Tool {}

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
     * Creates a new House instance after validating material counts.
     * @param hid Unique house identifier
     * @param rooms Number of rooms
     * @param floors Number of floors
     * @param logCnt Initial number of logs (must be 5-10)
     * @param brickCnt Initial number of bricks (must be 200-400)
     * @param nailCnt Initial number of nails (must be 1000-2000)
     * @return New House instance if valid, null otherwise
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return null;
        }
        House house = new House(hid, rooms, floors);
        for (int i = 0; i < logCnt; i++) {
            house.logs.add(new Log());
        }
        for (int i = 0; i < brickCnt; i++) {
            house.bricks.add(new Brick());
        }
        for (int i = 0; i < nailCnt; i++) {
            house.nails.add(new Nail());
        }
        return house;
    }

    /**
     * Adds a carpenter to this house if not already assigned elsewhere.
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
     * Removes a carpenter from this house by CID.
     * @param cid Carpenter's unique identifier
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
     * Adds building materials to this house with validation.
     * @param material Type of material (determines which list to update)
     * @param delta Number of items to add (must be positive)
     * @return true if successful and within range, false otherwise
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (delta <= 0) return false;
        
        if (material instanceof Log) {
            int newTotal = logs.size() + delta;
            if (newTotal > 10) return false;
            for (int i = 0; i < delta; i++) logs.add(new Log());
            return true;
        } else if (material instanceof Brick) {
            int newTotal = bricks.size() + delta;
            if (newTotal > 400) return false;
            for (int i = 0; i < delta; i++) bricks.add(new Brick());
            return true;
        } else if (material instanceof Nail) {
            int newTotal = nails.size() + delta;
            if (newTotal > 2000) return false;
            for (int i = 0; i < delta; i++) nails.add(new Nail());
            return true;
        }
        return false;
    }

    /**
     * Removes building materials from this house with validation.
     * @param material Type of material (determines which list to update)
     * @param delta Number of items to remove (must be positive)
     * @return true if successful and within range, false otherwise
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (delta <= 0) return false;
        
        if (material instanceof Log) {
            int newTotal = logs.size() - delta;
            if (newTotal < 5) return false;
            removeItems(logs, delta);
            return true;
        } else if (material instanceof Brick) {
            int newTotal = bricks.size() - delta;
            if (newTotal < 200) return false;
            removeItems(bricks, delta);
            return true;
        } else if (material instanceof Nail) {
            int newTotal = nails.size() - delta;
            if (newTotal < 1000) return false;
            removeItems(nails, delta);
            return true;
        }
        return false;
    }

    private void removeItems(List<?> list, int count) {
        for (int i = 0; i < count; i++) {
            if (!list.isEmpty()) list.remove(0);
        }
    }

    /**
     * Calculates the daily labor cost for this house.
     * Sums hourly wages of all carpenters multiplied by 8 hours.
     * @return Daily cost rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        double total = carpenters.stream()
                                 .mapToDouble(Carpenter::getHourlyWage)
                                 .sum() * 8;
        return Math.round(total * 100.0) / 100.0;
    }

    // Getters and Setters
    public String getHid() { return hid; }
    public int getNumberOfRooms() { return numberOfRooms; }
    public void setNumberOfRooms(int numberOfRooms) { this.numberOfRooms = numberOfRooms; }
    public int getNumberOfFloors() { return numberOfFloors; }
    public void setNumberOfFloors(int numberOfFloors) { this.numberOfFloors = numberOfFloors; }
    public List<Log> getLogs() { return logs; }
    public List<Brick> getBricks() { return bricks; }
    public List<Nail> getNails() { return nails; }
    public List<Carpenter> getCarpenters() { return carpenters; }
}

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

    public void useHammer(Hammer hammer) {} // Placeholder as per model
    public void useSaw(Saw saw) {} // Placeholder as per model

    // Getters and Setters
    public String getCid() { return cid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public House getAssignedHouse() { return assignedHouse; }
    public void setAssignedHouse(House assignedHouse) { this.assignedHouse = assignedHouse; }
    public Hammer getHammer() { return hammer; }
    public Saw getSaw() { return saw; }
}