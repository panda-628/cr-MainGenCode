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
    private List<Log> logs = new ArrayList<>();
    private List<Brick> bricks = new ArrayList<>();
    private List<Nail> nails = new ArrayList<>();
    private List<Carpenter> carpenters = new ArrayList<>();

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
     * Creates a new timbered house after validating material counts.
     * @param hid Unique house identifier
     * @param rooms Number of rooms
     * @param floors Number of floors
     * @param logCnt Initial log count (must be 5-10)
     * @param brickCnt Initial brick count (must be 200-400)
     * @param nailCnt Initial nail count (must be 1000-2000)
     * @return New House instance if valid, null otherwise
     */
    public static House createHouse(String hid, int rooms, int floors, 
                                   int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10 || 
            brickCnt < 200 || brickCnt > 400 || 
            nailCnt < 1000 || nailCnt > 2000) {
            return null;
        }
        
        House house = new House();
        house.hid = hid;
        house.numberOfRooms = rooms;
        house.numberOfFloors = floors;
        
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
        if (carpenter == null || carpenter.getAssignedHouse() != null) {
            return false;
        }
        carpenters.add(carpenter);
        carpenter.setAssignedHouse(this);
        return true;
    }

    /**
     * Removes a carpenter from this house by ID.
     * @param cid Carpenter ID to remove
     * @return true if found and removed, false otherwise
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
     * Adds building materials of specified type.
     * @param material Type indicator (determines which material to add)
     * @param delta Number of materials to add (must be positive)
     * @return true if addition was successful, false otherwise
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        return updateMaterialCount(material, delta, true);
    }

    /**
     * Removes building materials of specified type.
     * @param material Type indicator (determines which material to remove)
     * @param delta Number of materials to remove (must be positive)
     * @return true if removal was successful, false otherwise
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        return updateMaterialCount(material, delta, false);
    }

    // Helper method for material updates
    private boolean updateMaterialCount(BuildingMaterial material, int delta, boolean isAdd) {
        if (delta <= 0) return false;
        
        int currentLogs = logs.size();
        int currentBricks = bricks.size();
        int currentNails = nails.size();
        
        if (material instanceof Log) {
            int newCount = isAdd ? currentLogs + delta : currentLogs - delta;
            if (isAdd || newCount >= 5) {
                currentLogs = newCount;
            } else {
                return false;
            }
        } 
        else if (material instanceof Brick) {
            int newCount = isAdd ? currentBricks + delta : currentBricks - delta;
            if (isAdd || newCount >= 200) {
                currentBricks = newCount;
            } else {
                return false;
            }
        } 
        else if (material instanceof Nail) {
            int newCount = isAdd ? currentNails + delta : currentNails - delta;
            if (isAdd || newCount >= 1000) {
                currentNails = newCount;
            } else {
                return false;
            }
        }
        
        // Validate all material constraints
        if (currentLogs < 5 || currentLogs > 10 ||
            currentBricks < 200 || currentBricks > 400 ||
            currentNails < 1000 || currentNails > 2000) {
            return false;
        }
        
        // Update actual collections
        if (material instanceof Log) {
            updateMaterialList(logs, delta, isAdd, Log.class);
        } 
        else if (material instanceof Brick) {
            updateMaterialList(bricks, delta, isAdd, Brick.class);
        } 
        else if (material instanceof Nail) {
            updateMaterialList(nails, delta, isAdd, Nail.class);
        }
        
        return true;
    }

    // Helper to update material lists
    private <T extends BuildingMaterial> void updateMaterialList(
        List<T> list, int delta, boolean isAdd, Class<T> cls) {
        if (isAdd) {
            for (int i = 0; i < delta; i++) {
                try {
                    list.add(cls.getDeclaredConstructor().newInstance());
                } catch (Exception e) {
                    // Shouldn't happen for these simple classes
                }
            }
        } else {
            for (int i = 0; i < delta && !list.isEmpty(); i++) {
                list.remove(0);
            }
        }
    }

    /**
     * Calculates daily labor cost by summing carpenters' wages.
     * @return Daily labor cost rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        double totalWages = 0.0;
        for (Carpenter c : carpenters) {
            totalWages += c.getHourlyWage();
        }
        double dailyCost = totalWages * 8;
        return Math.round(dailyCost * 100.0) / 100.0;
    }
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