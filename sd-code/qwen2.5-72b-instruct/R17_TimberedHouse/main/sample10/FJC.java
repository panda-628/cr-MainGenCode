import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// Abstract class for building materials
abstract class BuildingMaterial {
    protected int count;

public BuildingMaterial() {
    }
    public BuildingMaterial(int count) {
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}

// Concrete classes for specific building materials
class Log extends BuildingMaterial {
public Log() {
    }
    public Log(int count) {
        super(count);
    }
}

class Brick extends BuildingMaterial {
public Brick() {
    }
    public Brick(int count) {
        super(count);
    }
}

class Nail extends BuildingMaterial {
public Nail() {
    }
    public Nail(int count) {
        super(count);
    }
}

// Carpenter class
class Carpenter {
    private String cid;
    private String name;
    private BigDecimal hourlyWage;
    private TimberedHouse assignedHouse;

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

    public void setCid(String cid) {
        this.cid = cid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getHourlyWage() {
        return hourlyWage;
    }

    public void setHourlyWage(BigDecimal hourlyWage) {
        this.hourlyWage = hourlyWage;
    }

    public boolean isAssignedToHouse() {
        return assignedHouse != null;
    }

    public boolean assignToHouse(TimberedHouse house) {
        if (!isAssignedToHouse()) {
            assignedHouse = house;
            house.addCarpenter(this);
            return true;
        }
        return false;
    }

    public boolean unassignFromHouse() {
        if (isAssignedToHouse()) {
            assignedHouse.removeCarpenter(this);
            assignedHouse = null;
            return true;
        }
        return false;
    }
}

// TimberedHouse class
class TimberedHouse {
    private String hid;
    private int rooms;
    private int floors;
    private Log logs;
    private Brick bricks;
    private Nail nails;
    private List<Carpenter> carpenters;

public TimberedHouse() {
        this.carpenters = new ArrayList<>();
    }
    public TimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = new Log(logs);
        this.bricks = new Brick(bricks);
        this.nails = new Nail(nails);
        this.carpenters = new ArrayList<>();
    }

    public String getHid() {
        return hid;
    }

    public void setHid(String hid) {
        this.hid = hid;
    }

    public int getRooms() {
        return rooms;
    }

    public void setRooms(int rooms) {
        this.rooms = rooms;
    }

    public int getFloors() {
        return floors;
    }

    public void setFloors(int floors) {
        this.floors = floors;
    }

    public Log getLogs() {
        return logs;
    }

    public void setLogs(Log logs) {
        this.logs = logs;
    }

    public Brick getBricks() {
        return bricks;
    }

    public void setBricks(Brick bricks) {
        this.bricks = bricks;
    }

    public Nail getNails() {
        return nails;
    }

    public void setNails(Nail nails) {
        this.nails = nails;
    }

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    public void setCarpenters(List<Carpenter> carpenters) {
        this.carpenters = carpenters;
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
     * @return True if the carpenter is added successfully, otherwise false.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (!carpenter.isAssignedToHouse()) {
            carpenters.add(carpenter);
            carpenter.assignToHouse(this);
            return true;
        }
        return false;
    }

    /**
     * Remove a carpenter from the house.
     * @param carpenter The carpenter to remove.
     * @return True if the carpenter is removed successfully, otherwise false.
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        if (carpenters.contains(carpenter)) {
            carpenters.remove(carpenter);
            carpenter.unassignFromHouse();
            return true;
        }
        return false;
    }

    /**
     * Add building materials to the house.
     * @param logs Number of logs to add.
     * @param bricks Number of bricks to add.
     * @param nails Number of nails to add.
     * @return True if the materials are added successfully, otherwise false.
     */
    public boolean addBuildingMaterials(int logs, int bricks, int nails) {
        int newLogs = this.logs.getCount() + logs;
        int newBricks = this.bricks.getCount() + bricks;
        int newNails = this.nails.getCount() + nails;

        if (newLogs < 5 || newLogs > 10 || newBricks < 200 || newBricks > 400 || newNails < 1000 || newNails > 2000) {
            return false;
        }

        this.logs.setCount(newLogs);
        this.bricks.setCount(newBricks);
        this.nails.setCount(newNails);
        return true;
    }

    /**
     * Remove building materials from the house.
     * @param logs Number of logs to remove.
     * @param bricks Number of bricks to remove.
     * @param nails Number of nails to remove.
     * @return True if the materials are removed successfully, otherwise false.
     */
    public boolean removeBuildingMaterials(int logs, int bricks, int nails) {
        int newLogs = this.logs.getCount() - logs;
        int newBricks = this.bricks.getCount() - bricks;
        int newNails = this.nails.getCount() - nails;

        if (newLogs < 5 || newLogs > 10 || newBricks < 200 || newBricks > 400 || newNails < 1000 || newNails > 2000) {
            return false;
        }

        this.logs.setCount(newLogs);
        this.bricks.setCount(newBricks);
        this.nails.setCount(newNails);
        return true;
    }

    /**
     * Calculate the daily labor cost for the house.
     * @return The daily labor cost rounded to two decimal places.
     */
    public BigDecimal calculateDailyLabourCost() {
        BigDecimal totalWage = carpenters.stream()
                .map(Carpenter::getHourlyWage)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return totalWage.multiply(BigDecimal.valueOf(8)).setScale(2, BigDecimal.ROUND_HALF_UP);
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:08:58
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R17_TimberedHouse_sample10\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
=== END COMPILE LOG ===*/
