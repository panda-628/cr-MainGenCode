import java.util.ArrayList;
import java.util.List;

/**
 * Represents a building material that is part of a timbered house.
 */
public abstract class BuildingMaterial {
    private House house;

    /**
     * Constructs a BuildingMaterial associated with a house.
     * @param house The house this material belongs to
     */
    public BuildingMaterial(House house) {
        this.house = house;
    }

    /**
     * Gets the house this material belongs to.
     * @return The associated house
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house this material belongs to.
     * @param house The house to associate with this material
     */
    public void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Represents a log used in timbered house construction.
 */
 class Log extends BuildingMaterial {
    public Log(House house) {
        super(house);
    }
}

/**
 * Represents a mud brick used in timbered house construction.
 */
 class Brick extends BuildingMaterial {
    public Brick(House house) {
        super(house);
    }
}

/**
 * Represents a nail used in timbered house construction.
 */
 class Nail extends BuildingMaterial {
    public Nail(House house) {
        super(house);
    }
}

/**
 * Represents a tool used by carpenters.
 */
public abstract class Tool {}

/**
 * Represents a hammer used by carpenters.
 */
 class Hammer extends Tool {}

/**
 * Represents a saw used by carpenters.
 */
 class Saw extends Tool {}

/**
 * Represents a carpenter working on timbered houses.
 */
 class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private final Hammer hammer;
    private final Saw saw;

    /**
     * Constructs a carpenter with given ID, name, and hourly wage.
     * @param cid The unique carpenter ID
     * @param name The name of the carpenter
     * @param hourlyWage The hourly wage of the carpenter
     */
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

    public void setCid(String cid) {
        this.cid = cid;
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

    /**
     * Uses the carpenter's hammer (placeholder for functionality).
     * @param hammer The hammer to use
     */
    public void useHammer(Hammer hammer) {
        // Implementation would define hammer usage
    }

    /**
     * Uses the carpenter's saw (placeholder for functionality).
     * @param saw The saw to use
     */
    public void useSaw(Saw saw) {
        // Implementation would define saw usage
    }
}

/**
 * Represents a timbered house.
 */
 class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private final List<Log> logs;
    private final List<Brick> bricks;
    private final List<Nail> nails;
    private final List<Carpenter> carpenters;

    /**
     * Constructs a house with given ID, rooms, and floors.
     * @param hid The unique house ID
     * @param numberOfRooms The number of rooms
     * @param numberOfFloors The number of floors
     */
    public House(String hid, int numberOfRooms, int numberOfFloors) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
        this.logs = new ArrayList<>();
        this.bricks = new ArrayList<>();
        this.nails = new ArrayList<>();
        this.carpenters = new ArrayList<>();
    }

    // Getters and setters
    public String getHid() {
        return hid;
    }

    public void setHid(String hid) {
        this.hid = hid;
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

    /**
     * Creates a new house after validating material counts.
     * @param hid The unique house ID
     * @param rooms The number of rooms
     * @param floors The number of floors
     * @param logCnt The number of logs (must be 5-10)
     * @param brickCnt The number of bricks (must be 200-400)
     * @param nailCnt The number of nails (must be 1000-2000)
     * @return The created house if valid, null otherwise
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10) return null;
        if (brickCnt < 200 || brickCnt > 400) return null;
        if (nailCnt < 1000 || nailCnt > 2000) return null;

        House house = new House(hid, rooms, floors);
        for (int i = 0; i < logCnt; i++) {
            house.logs.add(new Log(house));
        }
        for (int i = 0; i < brickCnt; i++) {
            house.bricks.add(new Brick(house));
        }
        for (int i = 0; i < nailCnt; i++) {
            house.nails.add(new Nail(house));
        }
        return house;
    }

    /**
     * Adds a carpenter to this house if not assigned elsewhere.
     * @param carpenter The carpenter to add
     * @return true if added successfully, false otherwise
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) return false;
        carpenters.add(carpenter);
        carpenter.setAssignedHouse(this);
        return true;
    }

    /**
     * Removes a carpenter by their ID.
     * @param cid The ID of the carpenter to remove
     * @return true if removed successfully, false otherwise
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
     * Adds building materials of a specific type.
     * @param material A sample material indicating type (Log/Brick/Nail)
     * @param delta The number of materials to add
     * @return true if materials were added within valid range, false otherwise
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        return updateMaterialCount(material, delta, true);
    }

    /**
     * Removes building materials of a specific type.
     * @param material A sample material indicating type (Log/Brick/Nail)
     * @param delta The number of materials to remove
     * @return true if materials were removed within valid range, false otherwise
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        return updateMaterialCount(material, delta, false);
    }

    // Helper method for material updates
    private boolean updateMaterialCount(BuildingMaterial material, int delta, boolean isAdd) {
        if (material instanceof Log) {
            int newCount = logs.size() + (isAdd ? delta : -delta);
            if (newCount < 5 || newCount > 10) return false;
            updateMaterialList(logs, delta, isAdd, Log.class);
            return true;
        } else if (material instanceof Brick) {
            int newCount = bricks.size() + (isAdd ? delta : -delta);
            if (newCount < 200 || newCount > 400) return false;
            updateMaterialList(bricks, delta, isAdd, Brick.class);
            return true;
        } else if (material instanceof Nail) {
            int newCount = nails.size() + (isAdd ? delta : -delta);
            if (newCount < 1000 || newCount > 2000) return false;
            updateMaterialList(nails, delta, isAdd, Nail.class);
            return true;
        }
        return false;
    }

    // Updates material list with bidirectional relationship handling
    private <T extends BuildingMaterial> void updateMaterialList(List<T> list, int delta, boolean isAdd, Class<T> type) {
        if (isAdd) {
            for (int i = 0; i < delta; i++) {
                try {
                    T material = type.getDeclaredConstructor(House.class).newInstance(this);
                    list.add(material);
                } catch (Exception e) {
                    throw new RuntimeException("Error creating material", e);
                }
            }
        } else {
            for (int i = 0; i < delta && !list.isEmpty(); i++) {
                T material = list.remove(0);
                material.setHouse(null);
            }
        }
    }

    /**
     * Calculates the total daily labour cost for this house.
     * Sums hourly wages of all assigned carpenters multiplied by 8 hours.
     * @return Daily labour cost rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        double totalWage = carpenters.stream()
                                     .mapToDouble(Carpenter::getHourlyWage)
                                     .sum();
        double dailyCost = totalWage * 8;
        return Math.round(dailyCost * 100.0) / 100.0;
    }
}