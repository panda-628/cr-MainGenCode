import java.util.ArrayList;
import java.util.List;

// Abstract class for building materials
abstract class BuildingMaterial {
    private final String type;

    public BuildingMaterial(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}

// Log subclass
class Log extends BuildingMaterial {
    public Log() {
        super("log");
    }
}

// Brick subclass
class Brick extends BuildingMaterial {
    public Brick() {
        super("brick");
    }
}

// Nail subclass
class Nail extends BuildingMaterial {
    public Nail() {
        super("nail");
    }
}

// Tool abstract class
abstract class Tool {
    private final String type;

    public Tool(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}

// Hammer subclass
class Hammer extends Tool {
    public Hammer() {
        super("hammer");
    }
}

// Saw subclass
class Saw extends Tool {
    public Saw() {
        super("saw");
    }
}

// Carpenter class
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

    public Hammer getHammer() {
        return hammer;
    }

    public Saw getSaw() {
        return saw;
    }
}

// House class
class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private List<Log> logs;
    private List<Brick> bricks;
    private List<Nail> nails;
    private List<Carpenter> carpenters;

    public House(String hid, int numberOfRooms, int numberOfFloors, int logCnt, int brickCnt, int nailCnt) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
        this.logs = new ArrayList<>();
        this.bricks = new ArrayList<>();
        this.nails = new ArrayList<>();
        this.carpenters = new ArrayList<>();
        addMaterial(new Log(), logCnt);
        addMaterial(new Brick(), brickCnt);
        addMaterial(new Nail(), nailCnt);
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
     * Create a new house with validated parameters.
     * @param hid Unique identifier for the house.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logCnt Number of logs in the house.
     * @param brickCnt Number of bricks in the house.
     * @param nailCnt Number of nails in the house.
     * @return True if house is successfully created, false otherwise.
     */
    public static boolean createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (rooms < 5 || rooms > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return false;
        }
        new House(hid, rooms, floors, logCnt, brickCnt, nailCnt);
        return true;
    }

    /**
     * Add a carpenter to the house if not already assigned elsewhere.
     * @param carpenter The carpenter to add.
     * @return True if carpenter is successfully added, false otherwise.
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
     * @param cid The unique identifier of the carpenter to remove.
     * @return True if carpenter is successfully removed, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenter.setAssignedHouse(null);
                carpenters.remove(carpenter);
                return true;
            }
        }
        return false;
    }

    /**
     * Add or remove materials from the house.
     * @param material The type of material (Log, Brick, Nail).
     * @param delta The quantity to add (positive) or remove (negative).
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        int newCount;
        switch (material.getType()) {
            case "log":
                newCount = getLogs().size() + delta;
                if (newCount < 5 || newCount > 10) {
                    return false;
                }
                while (delta > 0) {
                    logs.add(new Log());
                    delta--;
                }
                while (delta < 0) {
                    logs.remove(logs.size() - 1);
                    delta++;
                }
                break;
            case "brick":
                newCount = getBricks().size() + delta;
                if (newCount < 200 || newCount > 400) {
                    return false;
                }
                while (delta > 0) {
                    bricks.add(new Brick());
                    delta--;
                }
                while (delta < 0) {
                    bricks.remove(bricks.size() - 1);
                    delta++;
                }
                break;
            case "nail":
                newCount = getNails().size() + delta;
                if (newCount < 1000 || newCount > 2000) {
                    return false;
                }
                while (delta > 0) {
                    nails.add(new Nail());
                    delta--;
                }
                while (delta < 0) {
                    nails.remove(nails.size() - 1);
                    delta++;
                }
                break;
            default:
                return false;
        }
        return true;
    }

    /**
     * Calculate the daily labour cost for the house.
     * @return The daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage() * 8;
        }
        return Math.round(totalWage * 100.0) / 100.0;
    }
}