import java.util.ArrayList;
import java.util.List;

 class TimberedHouse {
    private int hid;
    private int rooms;
    private int floors;
    private int logsCount;
    private int bricksCount;
    private int nailsCount;
    private List<Carpenter> carpenters;

    // Getter and setter methods for all private properties

    /**
     * Create a timbered house.
     * @param rooms The number of rooms in the house
     * @param floors The number of floors in the house
     * @param logsCount The count of logs for construction
     * @param bricksCount The count of bricks for construction
     * @param nailsCount The count of nails for construction
     * @return True if the house is successfully created, false otherwise
     */
public TimberedHouse() {
    }
    public boolean createTimberedHouse(int rooms, int floors, int logsCount, int bricksCount, int nailsCount) {
        // Validation checks for counts of logs, bricks, and nails
        if (logsCount >= 5 && logsCount <= 10 && bricksCount >= 200 && bricksCount <= 400 && nailsCount >= 1000 && nailsCount <= 2000) {
            this.rooms = rooms;
            this.floors = floors;
            this.logsCount = logsCount;
            this.bricksCount = bricksCount;
            this.nailsCount = nailsCount;
            return true;
        }
        return false;
    }

    /**
     * Add a carpenter to the house.
     * @param carpenter The carpenter to be added
     * @return True if the carpenter is successfully added, false otherwise
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (!carpenter.isAssigned()) {
            carpenters.add(carpenter);
            carpenter.setAssigned(true);
            return true;
        }
        return false;
    }

    /**
     * Remove a carpenter from the house.
     * @param carpenter The carpenter to be removed
     * @return True if the carpenter is successfully removed, false otherwise
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        if (carpenters.contains(carpenter)) {
            carpenters.remove(carpenter);
            carpenter.setAssigned(false);
            return true;
        }
        return false;
    }

    /**
     * Add building materials (logs, bricks, nails) for the house.
     * @param logs The count of logs to be added
     * @param bricks The count of bricks to be added
     * @param nails The count of nails to be added
     * @return True if the materials are successfully added, false otherwise
     */
    public boolean addBuildingMaterials(int logs, int bricks, int nails) {
        int newLogsCount = this.logsCount + logs;
        int newBricksCount = this.bricksCount + bricks;
        int newNailsCount = this.nailsCount + nails;

        if (newLogsCount >= 5 && newLogsCount <= 10 && newBricksCount >= 200 && newBricksCount <= 400 && newNailsCount >= 1000 && newNailsCount <= 2000) {
            this.logsCount = newLogsCount;
            this.bricksCount = newBricksCount;
            this.nailsCount = newNailsCount;
            return true;
        }
        return false;
    }

    /**
     * Remove building materials (logs, bricks, nails) for the house.
     * @param logs The count of logs to be removed
     * @param bricks The count of bricks to be removed
     * @param nails The count of nails to be removed
     * @return True if the materials are successfully removed, false otherwise
     */
    public boolean removeBuildingMaterials(int logs, int bricks, int nails) {
        int newLogsCount = this.logsCount - logs;
        int newBricksCount = this.bricksCount - bricks;
        int newNailsCount = this.nailsCount - nails;

        if (newLogsCount >= 5 && newLogsCount <= 10 && newBricksCount >= 200 && newBricksCount <= 400 && newNailsCount >= 1000 && newNailsCount <= 2000) {
            this.logsCount = newLogsCount;
            this.bricksCount = newBricksCount;
            this.nailsCount = newNailsCount;
            return true;
        }
        return false;
    }

    /**
     * Calculate the house's daily labour cost.
     * @return The daily labour cost for the house
     */
    public double calculateDailyLabourCost() {
        double totalCost = 0;
        for (Carpenter carpenter : carpenters) {
            totalCost += carpenter.getHourlyWage() * 8;
        }
        return Math.round(totalCost * 100.0) / 100.0;
    }
}

 class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;
    private boolean assigned;

    // Getter and setter methods for all private properties

    /**
     * Check if the carpenter is already assigned to a house.
     * @return True if the carpenter is assigned, false otherwise
     */
public Carpenter() {
    }
    public boolean isAssigned() {
        return assigned;
    }

    /**
     * Set the assigned status of the carpenter.
     * @param assigned The assigned status to be set
     */
    public void setAssigned(boolean assigned) {
        this.assigned = assigned;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:52:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R17_TimberedHouse_sample5\src\FJC.java:114: 错误: 找不到符号
            totalCost += carpenter.getHourlyWage() * 8;
                                  ^
  符号:   方法 getHourlyWage()
  位置: 类型为Carpenter的变量 carpenter
1 个错误
=== END COMPILE LOG ===*/
