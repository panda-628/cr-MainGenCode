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
    }

    public void unassignFromHouse() {
        this.currentHouse = null;
    }
}

class TimberedHouse {
    private String hid;
    private int rooms;
    private int floors;
    private List<Carpenter> carpenters;
    private Log logs;
    private Brick bricks;
    private Nail nails;

public TimberedHouse() {
        this.carpenters = new ArrayList<>();
    }
    public TimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.carpenters = new ArrayList<>();
        this.logs = new Log(logs);
        this.bricks = new Brick(bricks);
        this.nails = new Nail(nails);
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

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    public Log getLogs() {
        return logs;
    }

    public Brick getBricks() {
        return bricks;
    }

    public Nail getNails() {
        return nails;
    }

    /**
     * Create a timbered house.
     * @param hid Unique house ID.
     * @param rooms Number of rooms.
     * @param floors Number of floors.
     * @param logs Number of logs.
     * @param bricks Number of bricks.
     * @param nails Number of nails.
     * @return True if the house is created successfully, false otherwise.
     */
    public static boolean createHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false;
        }
        new TimberedHouse(hid, rooms, floors, logs, bricks, nails);
        return true;
    }

    /**
     * Add a carpenter to the house.
     * @param carpenter The carpenter to add.
     * @return True if the carpenter is added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getCurrentHouse() != null) {
            return false;
        }
        carpenter.assignToHouse(this);
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Remove a carpenter from the house.
     * @param cid The carpenter's unique ID.
     * @return True if the carpenter is removed successfully, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        Carpenter carpenterToRemove = null;
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenterToRemove = carpenter;
                break;
            }
        }
        if (carpenterToRemove == null) {
            return false;
        }
        carpenterToRemove.unassignFromHouse();
        carpenters.remove(carpenterToRemove);
        return true;
    }

    /**
     * Add building materials to the house.
     * @param logs Number of logs to add.
     * @param bricks Number of bricks to add.
     * @param nails Number of nails to add.
     * @return True if the materials are added successfully, false otherwise.
     */
    public boolean addBuildingMaterials(int logs, int bricks, int nails) {
        this.logs.setCount(this.logs.getCount() + logs);
        this.bricks.setCount(this.bricks.getCount() + bricks);
        this.nails.setCount(this.nails.getCount() + nails);
        return validateMaterials();
    }

    /**
     * Remove building materials from the house.
     * @param logs Number of logs to remove.
     * @param bricks Number of bricks to remove.
     * @param nails Number of nails to remove.
     * @return True if the materials are removed successfully, false otherwise.
     */
    public boolean removeBuildingMaterials(int logs, int bricks, int nails) {
        this.logs.setCount(this.logs.getCount() - logs);
        this.bricks.setCount(this.bricks.getCount() - bricks);
        this.nails.setCount(this.nails.getCount() - nails);
        return validateMaterials();
    }

    /**
     * Validate the number of building materials.
     * @return True if the materials are within the allowed ranges, false otherwise.
     */
    private boolean validateMaterials() {
        return this.logs.getCount() >= 5 && this.logs.getCount() <= 10 &&
               this.bricks.getCount() >= 200 && this.bricks.getCount() <= 400 &&
               this.nails.getCount() >= 1000 && this.nails.getCount() <= 2000;
    }

    /**
     * Calculate the daily labour cost for the house.
     * @return The daily labour cost rounded to two decimal places.
     */
    public BigDecimal calculateDailyLabourCost() {
        BigDecimal totalWage = BigDecimal.ZERO;
        for (Carpenter carpenter : carpenters) {
            totalWage = totalWage.add(carpenter.getHourlyWage());
        }
        return totalWage.multiply(BigDecimal.valueOf(8)).setScale(2, BigDecimal.ROUND_HALF_UP);
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:07:53
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R17_TimberedHouse_sample5\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
=== END COMPILE LOG ===*/
