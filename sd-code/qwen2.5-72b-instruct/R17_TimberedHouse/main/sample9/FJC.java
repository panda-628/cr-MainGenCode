import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

class Tool {
    private String type;

public Tool() {
    }
    public Tool(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

class Carpenter {
    private int cid;
    private String name;
    private BigDecimal hourlyWage;
    private TimberedHouse currentHouse;
    private List<Tool> tools;

public Carpenter() {
        this.tools = new ArrayList<>();
    }
    public Carpenter(int cid, String name, BigDecimal hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.tools = new ArrayList<>();
        this.tools.add(new Tool("hammer"));
        this.tools.add(new Tool("saw"));
    }

    public int getCid() {
        return cid;
    }

    public void setCid(int cid) {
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

    public TimberedHouse getCurrentHouse() {
        return currentHouse;
    }

    public void setCurrentHouse(TimberedHouse currentHouse) {
        this.currentHouse = currentHouse;
    }

    public List<Tool> getTools() {
        return tools;
    }

    public void setTools(List<Tool> tools) {
        this.tools = tools;
    }
}

class TimberedHouse {
    private int hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters;

public TimberedHouse() {
        this.carpenters = new ArrayList<>();
    }
    public TimberedHouse(int hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new ArrayList<>();
    }

    public int getHid() {
        return hid;
    }

    public void setHid(int hid) {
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

    public int getLogs() {
        return logs;
    }

    public void setLogs(int logs) {
        this.logs = logs;
    }

    public int getBricks() {
        return bricks;
    }

    public void setBricks(int bricks) {
        this.bricks = bricks;
    }

    public int getNails() {
        return nails;
    }

    public void setNails(int nails) {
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
     * @param hid The unique house ID.
     * @param rooms The number of rooms.
     * @param floors The number of floors.
     * @param logs The number of logs.
     * @param bricks The number of bricks.
     * @param nails The number of nails.
     * @return True if the house is created successfully, otherwise false.
     */
    public static boolean createTimberedHouse(int hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false;
        }
        new TimberedHouse(hid, rooms, floors, logs, bricks, nails);
        return true;
    }

    /**
     * Add a carpenter to a house.
     * @param carpenter The carpenter to add.
     * @return True if the carpenter is added successfully, otherwise false.
     */
    public boolean addCarpenterToHouse(Carpenter carpenter) {
        if (carpenter.getCurrentHouse() != null) {
            return false;
        }
        carpenters.add(carpenter);
        carpenter.setCurrentHouse(this);
        return true;
    }

    /**
     * Remove a carpenter from a house.
     * @param cid The carpenter's ID to remove.
     * @return True if the carpenter is removed successfully, otherwise false.
     */
    public boolean removeCarpenterFromHouse(int cid) {
        Carpenter carpenterToRemove = null;
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid() == cid) {
                carpenterToRemove = carpenter;
                break;
            }
        }
        if (carpenterToRemove == null) {
            return false;
        }
        carpenters.remove(carpenterToRemove);
        carpenterToRemove.setCurrentHouse(null);
        return true;
    }

    /**
     * Add or remove building materials for a house.
     * @param logsChange The change in the number of logs.
     * @param bricksChange The change in the number of bricks.
     * @param nailsChange The change in the number of nails.
     * @return True if the materials are updated successfully, otherwise false.
     */
    public boolean addBuildingMaterials(int logsChange, int bricksChange, int nailsChange) {
        int newLogs = logs + logsChange;
        int newBricks = bricks + bricksChange;
        int newNails = nails + nailsChange;

        if (newLogs < 5 || newLogs > 10 || newBricks < 200 || newBricks > 400 || newNails < 1000 || newNails > 2000) {
            return false;
        }

        logs = newLogs;
        bricks = newBricks;
        nails = newNails;
        return true;
    }

    /**
     * Calculate the daily labour cost for a house.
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
2025-06-29 12:10:14
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R17_TimberedHouse_sample9\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
=== END COMPILE LOG ===*/
