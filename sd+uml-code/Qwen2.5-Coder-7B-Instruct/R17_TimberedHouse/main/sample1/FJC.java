import java.util.ArrayList;
import java.util.List;
import java.text.DecimalFormat;

// Abstract class for building materials
abstract class BuildingMaterial {
    private int count;

    public BuildingMaterial(int count) {
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public abstract String getType();
}

// Log class extending BuildingMaterial
class Log extends BuildingMaterial {
    public Log(int count) {
        super(count);
    }

    @Override
    public String getType() {
        return "Log";
    }
}

// Brick class extending BuildingMaterial
class Brick extends BuildingMaterial {
    public Brick(int count) {
        super(count);
    }

    @Override
    public String getType() {
        return "Brick";
    }
}

// Nail class extending BuildingMaterial
class Nail extends BuildingMaterial {
    public Nail(int count) {
        super(count);
    }

    @Override
    public String getType() {
        return "Nail";
    }
}

// Abstract class for tools
abstract class Tool {
}

// Hammer class extending Tool
class Hammer extends Tool {
}

// Saw class extending Tool
class Saw extends Tool {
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

        if (logCnt >= 5 && logCnt <= 10) {
            for (int i = 0; i < logCnt; i++) {
                logs.add(new Log(1));
            }
        }
        if (brickCnt >= 200 && brickCnt <= 400) {
            for (int i = 0; i < brickCnt; i++) {
                bricks.add(new Brick(1));
            }
        }
        if (nailCnt >= 1000 && nailCnt <= 2000) {
            for (int i = 0; i < nailCnt; i++) {
                nails.add(new Nail(1));
            }
        }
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
     * Create a timbered house.
     * @param hid Unique identifier for the house.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logCnt Count of logs required.
     * @param brickCnt Count of bricks required.
     * @param nailCnt Count of nails required.
     * @return True if the house is created successfully, false otherwise.
     */
    public static boolean createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        // Validate input values
        if (logCnt < 5 || logCnt > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return false;
        }
        // Create the house
        new House(hid, rooms, floors, logCnt, brickCnt, nailCnt);
        return true;
    }

    /**
     * Add a carpenter to a house.
     * @param carpenter The carpenter to add.
     * @return True if the carpenter is added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            // Carpenter is already assigned to another house
            return false;
        }
        carpenter.setAssignedHouse(this);
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Remove a carpenter from a house.
     * @param cid The CID of the carpenter to remove.
     * @return True if the carpenter is removed successfully, false otherwise.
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
     * Add/remove building materials (logs, bricks, nails) for a house.
     * @param material The type of material to add/remove.
     * @param delta The change in count (positive for addition, negative for removal).
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            if (logs.size() + delta >= 5 && logs.size() + delta <= 10) {
                logs.add(new Log(delta));
                return true;
            }
        } else if (material instanceof Brick) {
            if (bricks.size() + delta >= 200 && bricks.size() + delta <= 400) {
                bricks.add(new Brick(delta));
                return true;
            }
        } else if (material instanceof Nail) {
            if (nails.size() + delta >= 1000 && nails.size() + delta <= 2000) {
                nails.add(new Nail(delta));
                return true;
            }
        }
        return false;
    }

    /**
     * Calculate a house's daily labour cost.
     * @return The daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage() * 8;
        }
        DecimalFormat df = new DecimalFormat("#.00");
        return Double.parseDouble(df.format(totalWage));
    }
}