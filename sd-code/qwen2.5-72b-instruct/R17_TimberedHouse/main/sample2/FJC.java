import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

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

    /**
     * Create a new timbered house.
     * @param rooms The number of rooms.
     * @param floors The number of floors.
     * @param logs The number of logs.
     * @param bricks The number of bricks.
     * @param nails The number of nails.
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
        if (carpenter.getAssignedHouse() != null) {
            return false;
        }
        carpenter.assignToHouse(this);
        carpenters.add(carpenter);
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
        carpenter.unassignFromHouse();
        carpenters.remove(carpenter);
        return true;
    }

    /**
     * Add or remove building materials for the house.
     * @param type The type of building material.
     * @param quantity The quantity to add or remove.
     * @return True if the operation is successful, otherwise false.
     */
    public boolean addBuildingMaterials(String type, int quantity) {
        switch (type) {
            case "logs":
                logs += quantity;
                if (logs < 5 || logs > 10) {
                    logs -= quantity;
                    return false;
                }
                break;
            case "bricks":
                bricks += quantity;
                if (bricks < 200 || bricks > 400) {
                    bricks -= quantity;
                    return false;
                }
                break;
            case "nails":
                nails += quantity;
                if (nails < 1000 || nails > 2000) {
                    nails -= quantity;
                    return false;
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
    public BigDecimal calculateDailyLabourCost() {
        BigDecimal totalWage = BigDecimal.ZERO;
        for (Carpenter carpenter : carpenters) {
            totalWage = totalWage.add(BigDecimal.valueOf(carpenter.getHourlyWage()));
        }
        return totalWage.multiply(BigDecimal.valueOf(8)).setScale(2, BigDecimal.ROUND_HALF_UP);
    }

    // Getters and Setters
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
}

 class Carpenter {
    private String cid;
    private String name;
    private int hourlyWage;
    private TimberedHouse assignedHouse;

public Carpenter() {
    }
    public Carpenter(String cid, String name, int hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

    /**
     * Assign the carpenter to a house.
     * @param house The house to assign to.
     */
    public void assignToHouse(TimberedHouse house) {
        this.assignedHouse = house;
    }

    /**
     * Unassign the carpenter from the current house.
     */
    public void unassignFromHouse() {
        this.assignedHouse = null;
    }

    /**
     * Get the assigned house.
     * @return The assigned house.
     */
    public TimberedHouse getAssignedHouse() {
        return assignedHouse;
    }

    // Getters and Setters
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

    public int getHourlyWage() {
        return hourlyWage;
    }

    public void setHourlyWage(int hourlyWage) {
        this.hourlyWage = hourlyWage;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:12:28
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R17_TimberedHouse_sample2\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
=== END COMPILE LOG ===*/
