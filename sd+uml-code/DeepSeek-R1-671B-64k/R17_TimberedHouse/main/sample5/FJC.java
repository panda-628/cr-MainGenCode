import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

abstract class BuildingMaterial {}

class Log extends BuildingMaterial {}

class Brick extends BuildingMaterial {}

class Nail extends BuildingMaterial {}

abstract class Tool {}

class Hammer extends Tool {}

class Saw extends Tool {}

class House {
    private final String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private final List<Log> logs = new ArrayList<>();
    private final List<Brick> bricks = new ArrayList<>();
    private final List<Nail> nails = new ArrayList<>();
    private final List<Carpenter> carpenters = new ArrayList<>();

    /**
     * Creates a new House instance with specified parameters.
     * Private constructor to enforce use of factory method.
     *
     * @param hid   Unique house ID
     * @param rooms Number of rooms
     * @param floors Number of floors
     */
    private House(String hid, int rooms, int floors) {
        this.hid = hid;
        this.numberOfRooms = rooms;
        this.numberOfFloors = floors;
    }

    /**
     * Factory method to create a new house with validated material counts.
     * 
     * @param hid       Unique house ID
     * @param rooms     Number of rooms
     * @param floors    Number of floors
     * @param logCnt    Initial log count (must be 5-10)
     * @param brickCnt  Initial brick count (must be 200-400)
     * @param nailCnt   Initial nail count (must be 1000-2000)
     * @return New House instance if valid, null otherwise
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (!isValidLogCount(logCnt) || !isValidBrickCount(brickCnt) || !isValidNailCount(nailCnt)) {
            return null;
        }
        House house = new House(hid, rooms, floors);
        house.addLogs(logCnt);
        house.addBricks(brickCnt);
        house.addNails(nailCnt);
        return house;
    }

    // Helper methods for initial material population
    private void addLogs(int count) {
        for (int i = 0; i < count; i++) {
            logs.add(new Log());
        }
    }

    private void addBricks(int count) {
        for (int i = 0; i < count; i++) {
            bricks.add(new Brick());
        }
    }

    private void addNails(int count) {
        for (int i = 0; i < count; i++) {
            nails.add(new Nail());
        }
    }

    // Material count validation helpers
    private static boolean isValidLogCount(int count) {
        return count >= 5 && count <= 10;
    }

    private static boolean isValidBrickCount(int count) {
        return count >= 200 && count <= 400;
    }

    private static boolean isValidNailCount(int count) {
        return count >= 1000 && count <= 2000;
    }

    /**
     * Adds a carpenter to this house if not already assigned elsewhere.
     * 
     * @param carpenter Carpenter to add
     * @return true if added, false if already assigned to another house
     */
    public boolean addCarpenter(Carpenter carpenter) {
        House currentHouse = carpenter.getAssignedHouse();
        if (currentHouse != null && currentHouse != this) {
            return false;
        }
        if (carpenters.contains(carpenter)) {
            return true;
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
        Iterator<Carpenter> it = carpenters.iterator();
        while (it.hasNext()) {
            Carpenter c = it.next();
            if (c.getCid().equals(cid)) {
                it.remove();
                c.setAssignedHouse(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds materials of specified type.
     * 
     * @param material Type indicator (Log/Brick/Nail)
     * @param delta    Number of items to add (must be positive)
     * @return true if added and within valid range, false otherwise
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (delta <= 0) return false;
        return updateMaterialCount(material, delta, true);
    }

    /**
     * Removes materials of specified type.
     * 
     * @param material Type indicator (Log/Brick/Nail)
     * @param delta    Number of items to remove (must be positive)
     * @return true if removed and within valid range, false otherwise
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (delta <= 0) return false;
        return updateMaterialCount(material, delta, false);
    }

    private boolean updateMaterialCount(BuildingMaterial material, int delta, boolean isAdd) {
        if (material instanceof Log) {
            int newCount = logs.size() + (isAdd ? delta : -delta);
            if (!isValidLogCount(newCount)) return false;
            updateList(logs, delta, isAdd);
            return true;
        } else if (material instanceof Brick) {
            int newCount = bricks.size() + (isAdd ? delta : -delta);
            if (!isValidBrickCount(newCount)) return false;
            updateList(bricks, delta, isAdd);
            return true;
        } else if (material instanceof Nail) {
            int newCount = nails.size() + (isAdd ? delta : -delta);
            if (!isValidNailCount(newCount)) return false;
            updateList(nails, delta, isAdd);
            return true;
        }
        return false;
    }

    private <T> void updateList(List<T> list, int delta, boolean isAdd) {
        if (isAdd) {
            for (int i = 0; i < delta; i++) {
                // Since materials are generic, we create appropriate instances
                if (list instanceof List<?> logList) {
                    logList.add((T) new Log());
                } else if (list instanceof List<?> brickList) {
                    brickList.add((T) new Brick());
                } else if (list instanceof List<?> nailList) {
                    nailList.add((T) new Nail());
                }
            }
        } else {
            int removeCount = Math.min(delta, list.size());
            for (int i = 0; i < removeCount; i++) {
                list.remove(0);
            }
        }
    }

    /**
     * Calculates daily labor cost for this house.
     * Sums hourly wages of all carpenters multiplied by 8 hours.
     * 
     * @return Daily labor cost rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        double totalHourlyWage = carpenters.stream()
                .mapToDouble(Carpenter::getHourlyWage)
                .sum();
        double dailyCost = totalHourlyWage * 8;
        return Math.round(dailyCost * 100.0) / 100.0;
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
        return new ArrayList<>(logs);
    }

    public List<Brick> getBricks() {
        return new ArrayList<>(bricks);
    }

    public List<Nail> getNails() {
        return new ArrayList<>(nails);
    }

    public List<Carpenter> getCarpenters() {
        return new ArrayList<>(carpenters);
    }
}

class Carpenter {
    private final String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private final Hammer hammer = new Hammer();
    private final Saw saw = new Saw();

    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

    // Tool usage methods (no-ops per requirements)
    public void useHammer(Hammer hammer) {}
    public void useSaw(Saw saw) {}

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

    public Hammer getHammer() {
        return hammer;
    }

    public Saw getSaw() {
        return saw;
    }
}