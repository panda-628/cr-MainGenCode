import java.util.ArrayList;
import java.util.List;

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

// Concrete class for Log
class Log extends BuildingMaterial {
    public Log(String id) {
        super(id);
    }
}

// Concrete class for Brick
class Brick extends BuildingMaterial {
    public Brick(String id) {
        super(id);
    }
}

// Concrete class for Nail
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

// Concrete class for Hammer
class Hammer extends Tool {
    public Hammer(String id) {
        super(id);
    }
}

// Concrete class for Saw
class Saw extends Tool {
    public Saw(String id) {
        super(id);
    }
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
        this.hammer = new Hammer("H" + cid);
        this.saw = new Saw("S" + cid);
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
     * @param logCnt The number of logs to be used.
     * @param brickCnt The number of bricks to be used.
     * @param nailCnt The number of nails to be used.
     * @return A new House object if all checks pass; otherwise, null.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return null;
        }
        House house = new House(hid, rooms, floors);
        for (int i = 0; i < logCnt; i++) {
            house.logs.add(new Log("L" + i));
        }
        for (int i = 0; i < brickCnt; i++) {
            house.bricks.add(new Brick("B" + i));
        }
        for (int i = 0; i < nailCnt; i++) {
            house.nails.add(new Nail("N" + i));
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
        carpenter.setAssignedHouse(this);
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Remove a carpenter from the house.
     * @param cid The unique ID of the carpenter to be removed.
     * @return True if the carpenter was removed successfully; otherwise, false.
     */
    public boolean removeCarpenter(String cid) {
        Carpenter carpenterToRemove = null;
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenterToRemove = carpenter;
                break;
            }
        }
        if (carpenterToRemove != null) {
            carpenterToRemove.setAssignedHouse(null);
            carpenters.remove(carpenterToRemove);
            return true;
        }
        return false;
    }

    /**
     * Add or remove building materials from the house.
     * @param material The type of building material (Log, Brick, or Nail).
     * @param delta The number of materials to add (positive) or remove (negative).
     * @return True if the operation was successful and the resulting counts are within the allowed ranges; otherwise, false.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            int newLogCount = logs.size() + delta;
            if (newLogCount < 5 || newLogCount > 10) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                logs.add(new Log("L" + logs.size()));
            }
            for (int i = 0; i < -delta; i++) {
                logs.remove(logs.size() - 1);
            }
        } else if (material instanceof Brick) {
            int newBrickCount = bricks.size() + delta;
            if (newBrickCount < 200 || newBrickCount > 400) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                bricks.add(new Brick("B" + bricks.size()));
            }
            for (int i = 0; i < -delta; i++) {
                bricks.remove(bricks.size() - 1);
            }
        } else if (material instanceof Nail) {
            int newNailCount = nails.size() + delta;
            if (newNailCount < 1000 || newNailCount > 2000) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                nails.add(new Nail("N" + nails.size()));
            }
            for (int i = 0; i < -delta; i++) {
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