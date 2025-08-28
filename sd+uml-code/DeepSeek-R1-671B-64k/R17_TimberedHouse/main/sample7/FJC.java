import java.util.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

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
    private final Hammer hammer;
    private final Saw saw;

    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.hammer = new Hammer();
        this.saw = new Saw();
    }

    // Getters and Setters
    public String getCid() { return cid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public House getAssignedHouse() { return assignedHouse; }
    public void setAssignedHouse(House house) { this.assignedHouse = house; }
    public Hammer getHammer() { return hammer; }
    public Saw getSaw() { return saw; }
    
    // Placeholder methods as per model
    public void useHammer(Hammer hammer) {}
    public void useSaw(Saw saw) {}
}

class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private final List<Log> logs = new ArrayList<>();
    private final List<Brick> bricks = new ArrayList<>();
    private final List<Nail> nails = new ArrayList<>();
    private final List<Carpenter> carpenters = new ArrayList<>();

    public House(String hid, int numberOfRooms, int numberOfFloors) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
    }

    // Getters and Setters
    public String getHid() { return hid; }
    public int getNumberOfRooms() { return numberOfRooms; }
    public void setNumberOfRooms(int numberOfRooms) { this.numberOfRooms = numberOfRooms; }
    public int getNumberOfFloors() { return numberOfFloors; }
    public void setNumberOfFloors(int numberOfFloors) { this.numberOfFloors = numberOfFloors; }
    public List<Log> getLogs() { return Collections.unmodifiableList(logs); }
    public List<Brick> getBricks() { return Collections.unmodifiableList(bricks); }
    public List<Nail> getNails() { return Collections.unmodifiableList(nails); }
    public List<Carpenter> getCarpenters() { return Collections.unmodifiableList(carpenters); }

    /**
     * Creates a new House after validating building material counts.
     * 
     * @param hid Unique house identifier
     * @param rooms Number of rooms
     * @param floors Number of floors
     * @param logCnt Count of logs (5-10)
     * @param brickCnt Count of bricks (200-400)
     * @param nailCnt Count of nails (1000-2000)
     * @return New House instance if valid; otherwise null
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10 || 
            brickCnt < 200 || brickCnt > 400 || 
            nailCnt < 1000 || nailCnt > 2000) {
            return null;
        }
        House house = new House(hid, rooms, floors);
        house.addLogs(logCnt);
        house.addBricks(brickCnt);
        house.addNails(nailCnt);
        return house;
    }

    /**
     * Adds a carpenter to this house if not assigned elsewhere.
     * 
     * @param carpenter Carpenter to add
     * @return true if added; false if already assigned to another house
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter == null) return false;
        if (carpenter.getAssignedHouse() != null && carpenter.getAssignedHouse() != this) {
            return false;
        }
        if (carpenters.contains(carpenter)) {
            return false;
        }
        carpenters.add(carpenter);
        carpenter.setAssignedHouse(this);
        return true;
    }

    /**
     * Removes a carpenter by their ID.
     * 
     * @param cid Carpenter ID to remove
     * @return true if removed; false if not found
     */
    public boolean removeCarpenter(String cid) {
        Iterator<Carpenter> iterator = carpenters.iterator();
        while (iterator.hasNext()) {
            Carpenter c = iterator.next();
            if (c.getCid().equals(cid)) {
                iterator.remove();
                c.setAssignedHouse(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds logs to the house after validating new count.
     * 
     * @param count Number of logs to add
     * @return true if added; false if exceeds max (10)
     */
    public boolean addLogs(int count) {
        int newTotal = logs.size() + count;
        if (count <= 0 || newTotal < 5 || newTotal > 10) return false;
        for (int i = 0; i < count; i++) logs.add(new Log());
        return true;
    }

    /**
     * Removes logs from the house after validating new count.
     * 
     * @param count Number of logs to remove
     * @return true if removed; false if below min (5) or invalid count
     */
    public boolean removeLogs(int count) {
        int newTotal = logs.size() - count;
        if (count <= 0 || newTotal < 5 || newTotal > 10 || count > logs.size()) return false;
        for (int i = 0; i < count; i++) logs.remove(logs.size() - 1);
        return true;
    }

    // Similar implementations for bricks and nails
    public boolean addBricks(int count) {
        int newTotal = bricks.size() + count;
        if (count <= 0 || newTotal < 200 || newTotal > 400) return false;
        for (int i = 0; i < count; i++) bricks.add(new Brick());
        return true;
    }

    public boolean removeBricks(int count) {
        int newTotal = bricks.size() - count;
        if (count <= 0 || newTotal < 200 || newTotal > 400 || count > bricks.size()) return false;
        for (int i = 0; i < count; i++) bricks.remove(bricks.size() - 1);
        return true;
    }

    public boolean addNails(int count) {
        int newTotal = nails.size() + count;
        if (count <= 0 || newTotal < 1000 || newTotal > 2000) return false;
        for (int i = 0; i < count; i++) nails.add(new Nail());
        return true;
    }

    public boolean removeNails(int count) {
        int newTotal = nails.size() - count;
        if (count <= 0 || newTotal < 1000 || newTotal > 2000 || count > nails.size()) return false;
        for (int i = 0; i < count; i++) nails.remove(nails.size() - 1);
        return true;
    }

    /**
     * Calculates daily labour cost based on carpenters' wages.
     * 
     * @return Daily cost rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        double total = carpenters.stream()
                                 .mapToDouble(c -> c.getHourlyWage() * 8)
                                 .sum();
        return BigDecimal.valueOf(total).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}