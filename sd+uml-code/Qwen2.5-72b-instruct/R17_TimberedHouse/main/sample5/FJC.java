import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

// Abstract class for building materials
abstract class BuildingMaterial {
    private String id;

    public BuildingMaterial(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}

// Concrete class for logs
class Log extends BuildingMaterial {
    public Log(String id) {
        super(id);
    }
}

// Concrete class for bricks
class Brick extends BuildingMaterial {
    public Brick(String id) {
        super(id);
    }
}

// Concrete class for nails
class Nail extends BuildingMaterial {
    public Nail(String id) {
        super(id);
    }
}

// Abstract class for tools
abstract class Tool {
    private String id;

    public Tool(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}

// Concrete class for hammers
class Hammer extends Tool {
    public Hammer(String id) {
        super(id);
    }
}

// Concrete class for saws
class Saw extends Tool {
    public Saw(String id) {
        super(id);
    }
}

// Class for carpenters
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

    public void setHammer(Hammer hammer) {
        this.hammer = hammer;
    }

    public Saw getSaw() {
        return saw;
    }

    public void setSaw(Saw saw) {
        this.saw = saw;
    }

    public void useHammer(Hammer hammer) {
        this.hammer = hammer;
    }

    public void useSaw(Saw saw) {
        this.saw = saw;
    }
}

// Class for houses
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
     * Create a new timbered house.
     * @param hid The unique house ID.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logCnt The number of logs to be used in the house.
     * @param brickCnt The number of bricks to be used in the house.
     * @param nailCnt The number of nails to be used in the house.
     * @return The newly created house if all checks pass; otherwise, null.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return null;
        }
        House house = new House(hid, rooms, floors);
        for (int i = 0; i < logCnt; i++) {
            house.logs.add(new Log(hid + "-log-" + i));
        }
        for (int i = 0; i < brickCnt; i++) {
            house.bricks.add(new Brick(hid + "-brick-" + i));
        }
        for (int i = 0; i < nailCnt; i++) {
            house.nails.add(new Nail(hid + "-nail-" + i));
        }
        return house;
    }

    /**
     * Add a carpenter to the house.
     * @param carpenter The carpenter to be added.
     * @return True if the carpenter was added successfully; otherwise, false.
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
     * Remove a carpenter from the house by their cid.
     * @param cid The unique carpenter ID.
     * @return True if the carpenter was removed successfully; otherwise, false.
     */
    public boolean removeCarpenter(String cid) {
        Carpenter carpenterToRemove = null;
        for (Carpenter carpenter : carpenters) {
            if (Objects.equals(carpenter.getCid(), cid)) {
                carpenterToRemove = carpenter;
                break;
            }
        }
        if (carpenterToRemove == null) {
            return false;
        }
        carpenters.remove(carpenterToRemove);
        carpenterToRemove.setAssignedHouse(null);
        return true;
    }

    /**
     * Add a specified number of a building material to the house.
     * @param material The type of building material to add.
     * @param delta The number of materials to add.
     * @return True if the operation was successful; otherwise, false.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            int newLogCount = logs.size() + delta;
            if (newLogCount < 5 || newLogCount > 10) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                logs.add(new Log(hid + "-log-" + logs.size()));
            }
        } else if (material instanceof Brick) {
            int newBrickCount = bricks.size() + delta;
            if (newBrickCount < 200 || newBrickCount > 400) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                bricks.add(new Brick(hid + "-brick-" + bricks.size()));
            }
        } else if (material instanceof Nail) {
            int newNailCount = nails.size() + delta;
            if (newNailCount < 1000 || newNailCount > 2000) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                nails.add(new Nail(hid + "-nail-" + nails.size()));
            }
        } else {
            return false;
        }
        return true;
    }

    /**
     * Remove a specified number of a building material from the house.
     * @param material The type of building material to remove.
     * @param delta The number of materials to remove.
     * @return True if the operation was successful; otherwise, false.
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
        } else if (material instanceof Brick) {
            int newBrickCount = bricks.size() - delta;
            if (newBrickCount < 200 || newBrickCount > 400) {
                return false;
            }
            for (int i = 0; i < delta && !bricks.isEmpty(); i++) {
                bricks.remove(bricks.size() - 1);
            }
        } else if (material instanceof Nail) {
            int newNailCount = nails.size() - delta;
            if (newNailCount < 1000 || newNailCount > 2000) {
                return false;
            }
            for (int i = 0; i < delta && !nails.isEmpty(); i++) {
                nails.remove(nails.size() - 1);
            }
        } else {
            return false;
        }
        return true;
    }

    /**
     * Calculate the daily labour cost for the house.
     * @return The total daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0;
    }
}