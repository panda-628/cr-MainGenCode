import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class BuildingMaterial {}

 class Log extends BuildingMaterial {}

 class Brick extends BuildingMaterial {}

 class Nail extends BuildingMaterial {}

public abstract class Tool {}

 class Hammer extends Tool {}

 class Saw extends Tool {}

 class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private final List<Log> logs = new ArrayList<>();
    private final List<Brick> bricks = new ArrayList<>();
    private final List<Nail> nails = new ArrayList<>();
    private final List<Carpenter> carpenters = new ArrayList<>();

    /**
     * Creates a new House instance after validating material counts.
     * @param hid Unique house ID
     * @param rooms Number of rooms
     * @param floors Number of floors
     * @param logCnt Number of logs (5-10)
     * @param brickCnt Number of bricks (200-400)
     * @param nailCnt Number of nails (1000-2000)
     * @return New House instance if valid, null otherwise
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10) return null;
        if (brickCnt < 200 || brickCnt > 400) return null;
        if (nailCnt < 1000 || nailCnt > 2000) return null;

        House house = new House();
        house.hid = hid;
        house.numberOfRooms = rooms;
        house.numberOfFloors = floors;

        for (int i = 0; i < logCnt; i++) house.logs.add(new Log());
        for (int i = 0; i < brickCnt; i++) house.bricks.add(new Brick());
        for (int i = 0; i < nailCnt; i++) house.nails.add(new Nail());

        return house;
    }

    public String getHid() { return hid; }
    public void setHid(String hid) { this.hid = hid; }
    public int getNumberOfRooms() { return numberOfRooms; }
    public void setNumberOfRooms(int numberOfRooms) { this.numberOfRooms = numberOfRooms; }
    public int getNumberOfFloors() { return numberOfFloors; }
    public void setNumberOfFloors(int numberOfFloors) { this.numberOfFloors = numberOfFloors; }
    public List<Log> getLogs() { return Collections.unmodifiableList(logs); }
    public List<Brick> getBricks() { return Collections.unmodifiableList(bricks); }
    public List<Nail> getNails() { return Collections.unmodifiableList(nails); }
    public List<Carpenter> getCarpenters() { return Collections.unmodifiableList(carpenters); }

    /**
     * Adds a carpenter to this house if available.
     * @param carpenter Carpenter to add
     * @return true if added, false if already assigned elsewhere
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter == null) return false;
        if (carpenters.contains(carpenter)) return false;
        if (carpenter.getAssignedHouse() != null && carpenter.getAssignedHouse() != this) return false;
        
        carpenters.add(carpenter);
        carpenter.setAssignedHouse(this);
        return true;
    }

    /**
     * Removes a carpenter by ID.
     * @param cid Carpenter ID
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
     * Adds materials of specified type.
     * @param materialType Prototype material (Log/Brick/Nail)
     * @param delta Quantity to add
     * @return true if added, false if invalid type or quantity
     */
    public boolean addMaterial(BuildingMaterial materialType, int delta) {
        return modifyMaterial(materialType, delta, true);
    }

    /**
     * Removes materials of specified type.
     * @param materialType Prototype material (Log/Brick/Nail)
     * @param delta Quantity to remove
     * @return true if removed, false if invalid type or quantity
     */
    public boolean removeMaterial(BuildingMaterial materialType, int delta) {
        return modifyMaterial(materialType, delta, false);
    }

    private boolean modifyMaterial(BuildingMaterial materialType, int delta, boolean isAdd) {
        if (delta <= 0) return false;
        
        if (materialType instanceof Log) {
            int newCount = logs.size() + (isAdd ? delta : -delta);
            if (newCount < 5 || newCount > 10) return false;
            modifyList(logs, delta, isAdd);
            return true;
        } else if (materialType instanceof Brick) {
            int newCount = bricks.size() + (isAdd ? delta : -delta);
            if (newCount < 200 || newCount > 400) return false;
            modifyList(bricks, delta, isAdd);
            return true;
        } else if (materialType instanceof Nail) {
            int newCount = nails.size() + (isAdd ? delta : -delta);
            if (newCount < 1000 || newCount > 2000) return false;
            modifyList(nails, delta, isAdd);
            return true;
        }
        return false;
    }

    private <T> void modifyList(List<T> list, int delta, boolean isAdd) {
        if (isAdd) {
            for (int i = 0; i < delta; i++) {
                try {
                    list.add((T) list.getClass().getComponentType().newInstance());
                } catch (Exception e) { /* Shouldn't happen for simple types */ }
            }
        } else {
            int size = list.size();
            for (int i = 0; i < delta; i++) {
                if (size - i - 1 >= 0) {
                    list.remove(size - i - 1);
                }
            }
        }
    }

    /**
     * Calculates daily labor cost for all carpenters.
     * @return Daily cost (sum of hourly wages * 8 hours) rounded to 2 decimals
     */
    public double calculateDailyLabourCost() {
        double total = carpenters.stream()
                .mapToDouble(Carpenter::getHourlyWage)
                .sum() * 8;
        return Math.round(total * 100) / 100.0;
    }
}

 class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private final Hammer hammer = new Hammer();
    private final Saw saw = new Saw();

    public Carpenter() {}

    public String getCid() { return cid; }
    public void setCid(String cid) { this.cid = cid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public House getAssignedHouse() { return assignedHouse; }
    public void setAssignedHouse(House assignedHouse) { this.assignedHouse = assignedHouse; }
    public Hammer getHammer() { return hammer; }
    public Saw getSaw() { return saw; }

    public void useHammer(Hammer hammer) {
        // Implementation not required for current features
    }

    public void useSaw(Saw saw) {
        // Implementation not required for current features
    }
}