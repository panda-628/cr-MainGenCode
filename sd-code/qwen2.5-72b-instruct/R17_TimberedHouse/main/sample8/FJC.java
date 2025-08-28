import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// Abstract class for building materials
abstract class BuildingMaterial {
    protected String type;
    protected int count;

public BuildingMaterial() {
    }
    public BuildingMaterial(String type, int count) {
        this.type = type;
        this.count = count;
    }

    public String getType() {
        return type;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}

// Concrete classes for logs, bricks, and nails
class Log extends BuildingMaterial {
public Log() {
    }
    public Log(int count) {
        super("log", count);
    }
}

class Brick extends BuildingMaterial {
public Brick() {
    }
    public Brick(int count) {
        super("brick", count);
    }
}

class Nail extends BuildingMaterial {
public Nail() {
    }
    public Nail(int count) {
        super("nail", count);
    }
}

// Carpenter class
class Carpenter {
    private String cid;
    private String name;
    private BigDecimal hourlyWage;
    private TimberedHouse currentHouse;

public Carpenter() {
    }
    public Carpenter(String cid, String name, BigDecimal hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

    public String getCid() {
        return cid;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getHourlyWage() {
        return hourlyWage;
    }

    public TimberedHouse getCurrentHouse() {
        return currentHouse;
    }

    public void assignToHouse(TimberedHouse house) {
        if (this.currentHouse != null) {
            throw new IllegalStateException("Carpenter is already assigned to another house.");
        }
        this.currentHouse = house;
        house.addCarpenter(this);
    }

    public void removeFromHouse() {
        if (this.currentHouse == null) {
            throw new IllegalStateException("Carpenter is not assigned to any house.");
        }
        this.currentHouse.removeCarpenter(this);
        this.currentHouse = null;
    }
}

// TimberedHouse class
class TimberedHouse {
    private String hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters;

public TimberedHouse() {
        this.carpenters = new ArrayList<>();
    }
    public TimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new ArrayList<>();
    }

    public String getHid() {
        return hid;
    }

    public int getRooms() {
        return rooms;
    }

    public int getFloors() {
        return floors;
    }

    public int getLogs() {
        return logs;
    }

    public int getBricks() {
        return bricks;
    }

    public int getNails() {
        return nails;
    }

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    /**
     * Create a new timbered house.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logs Number of logs required.
     * @param bricks Number of bricks required.
     * @param nails Number of nails required.
     * @return True if the house is created successfully, otherwise false.
     */
    public static boolean createHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false;
        }
        TimberedHouse house = new TimberedHouse(generateHid(), rooms, floors, logs, bricks, nails);
        // Assuming there is a way to store the house, e.g., in a database or a list
        return true;
    }

    /**
     * Add a carpenter to the house.
     * @param carpenter The carpenter to add.
     * @return True if the carpenter is added successfully, otherwise false.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getCurrentHouse() != null) {
            return false;
        }
        carpenters.add(carpenter);
        carpenter.assignToHouse(this);
        return true;
    }

    /**
     * Remove a carpenter from the house.
     * @param carpenter The carpenter to remove.
     * @return True if the carpenter is removed successfully, otherwise false.
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        if (!carpenters.contains(carpenter)) {
            return false;
        }
        carpenters.remove(carpenter);
        carpenter.removeFromHouse();
        return true;
    }

    /**
     * Add logs to the house.
     * @param logs Number of logs to add.
     * @return True if the logs are added successfully, otherwise false.
     */
    public boolean addLogs(int logs) {
        this.logs += logs;
        return validateLogs();
    }

    /**
     * Remove logs from the house.
     * @param logs Number of logs to remove.
     * @return True if the logs are removed successfully, otherwise false.
     */
    public boolean removeLogs(int logs) {
        this.logs -= logs;
        return validateLogs();
    }

    /**
     * Add bricks to the house.
     * @param bricks Number of bricks to add.
     * @return True if the bricks are added successfully, otherwise false.
     */
    public boolean addBricks(int bricks) {
        this.bricks += bricks;
        return validateBricks();
    }

    /**
     * Remove bricks from the house.
     * @param bricks Number of bricks to remove.
     * @return True if the bricks are removed successfully, otherwise false.
     */
    public boolean removeBricks(int bricks) {
        this.bricks -= bricks;
        return validateBricks();
    }

    /**
     * Add nails to the house.
     * @param nails Number of nails to add.
     * @return True if the nails are added successfully, otherwise false.
     */
    public boolean addNails(int nails) {
        this.nails += nails;
        return validateNails();
    }

    /**
     * Remove nails from the house.
     * @param nails Number of nails to remove.
     * @return True if the nails are removed successfully, otherwise false.
     */
    public boolean removeNails(int nails) {
        this.nails -= nails;
        return validateNails();
    }

    /**
     * Validate the number of logs.
     * @return True if the number of logs is valid, otherwise false.
     */
    private boolean validateLogs() {
        return logs >= 5 && logs <= 10;
    }

    /**
     * Validate the number of bricks.
     * @return True if the number of bricks is valid, otherwise false.
     */
    private boolean validateBricks() {
        return bricks >= 200 && bricks <= 400;
    }

    /**
     * Validate the number of nails.
     * @return True if the number of nails is valid, otherwise false.
     */
    private boolean validateNails() {
        return nails >= 1000 && nails <= 2000;
    }

    /**
     * Calculate the daily labour cost for the house.
     * @return The daily labour cost rounded to two decimal places.
     */
    public BigDecimal calculateDailyLabourCost() {
        BigDecimal totalWage = carpenters.stream()
                .map(Carpenter::getHourlyWage)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return totalWage.multiply(BigDecimal.valueOf(8)).setScale(2, BigDecimal.ROUND_HALF_UP);
    }

    private static String generateHid() {
        // Generate a unique house ID
        return "HID" + System.currentTimeMillis();
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:06:32
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R17_TimberedHouse_sample8\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
=== END COMPILE LOG ===*/
