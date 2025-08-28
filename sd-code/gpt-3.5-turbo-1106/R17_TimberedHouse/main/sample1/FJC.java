import java.util.ArrayList;
import java.util.List;

/**
 * Class to represent a Timbered House.
 */
 class TimberedHouse {
    private int hid;
    private int rooms;
    private int floors;
    private int logsCount;
    private int bricksCount;
    private int nailsCount;
    private List<Carpenter> carpenters;

    // Getters and Setters
    // ...

    /**
     * Create a timbered house.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logsCount The count of logs for construction.
     * @param bricksCount The count of mud bricks for construction.
     * @param nailsCount The count of nails for construction.
     * @return True if the house is successfully created, false otherwise.
     */
public TimberedHouse() {
    }
    public boolean createTimberedHouse(int rooms, int floors, int logsCount, int bricksCount, int nailsCount) {
        // Validation checks for counts
        if (logsCount >= 5 && logsCount <= 10 && bricksCount >= 200 && bricksCount <= 400 && nailsCount >= 1000 && nailsCount <= 2000) {
            this.rooms = rooms;
            this.floors = floors;
            this.logsCount = logsCount;
            this.bricksCount = bricksCount;
            this.nailsCount = nailsCount;
            this.carpenters = new ArrayList<>();
            return true;
        }
        return false;
    }

    /**
     * Add a carpenter to the house.
     * @param carpenter The carpenter to be added.
     * @return True if the carpenter is successfully added, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (!carpenters.contains(carpenter)) {
            carpenters.add(carpenter);
            return true;
        }
        return false;
    }

    /**
     * Remove a carpenter from the house.
     * @param carpenter The carpenter to be removed.
     * @return True if the carpenter is successfully removed, false otherwise.
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        return carpenters.remove(carpenter);
    }

    /**
     * Add building materials (logs, bricks, nails) for the house.
     * @param logs The count of logs to add.
     * @param bricks The count of bricks to add.
     * @param nails The count of nails to add.
     * @return True if the materials are successfully added, false otherwise.
     */
    public boolean addBuildingMaterials(int logs, int bricks, int nails) {
        // Validation checks for total counts
        if (logsCount + logs >= 5 && logsCount + logs <= 10 && bricksCount + bricks >= 200 && bricksCount + bricks <= 400
                && nailsCount + nails >= 1000 && nailsCount + nails <= 2000) {
            logsCount += logs;
            bricksCount += bricks;
            nailsCount += nails;
            return true;
        }
        return false;
    }

    /**
     * Remove building materials (logs, bricks, nails) for the house.
     * @param logs The count of logs to remove.
     * @param bricks The count of bricks to remove.
     * @param nails The count of nails to remove.
     * @return True if the materials are successfully removed, false otherwise.
     */
    public boolean removeBuildingMaterials(int logs, int bricks, int nails) {
        // Validation checks for total counts
        if (logsCount - logs >= 5 && logsCount - logs <= 10 && bricksCount - bricks >= 200 && bricksCount - bricks <= 400
                && nailsCount - nails >= 1000 && nailsCount - nails <= 2000) {
            logsCount -= logs;
            bricksCount -= bricks;
            nailsCount -= nails;
            return true;
        }
        return false;
    }

    /**
     * Calculate the house's daily labour cost.
     * @return The daily labour cost for the house, rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalCost = 0;
        for (Carpenter carpenter : carpenters) {
            totalCost += carpenter.getHourlyWage() * 8; // Assuming 8 hours of work per day
        }
        return Math.round(totalCost * 100.0) / 100.0; // Rounding to two decimal places
    }
}

/**
 * Class to represent a Carpenter.
 */
 class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse assignedHouse;

    // Getters and Setters
    // ...

    /**
     * Assign a house to the carpenter.
     * @param house The house to be assigned.
     */
public Carpenter() {
    }
    public void assignHouse(TimberedHouse house) {
        this.assignedHouse = house;
    }

    /**
     * Get the assigned house of the carpenter.
     * @return The assigned house of the carpenter.
     */
    public TimberedHouse getAssignedHouse() {
        return assignedHouse;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:52:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R17_TimberedHouse_sample1\src\FJC.java:109: 错误: 找不到符号
            totalCost += carpenter.getHourlyWage() * 8; // Assuming 8 hours of work per day
                                  ^
  符号:   方法 getHourlyWage()
  位置: 类型为Carpenter的变量 carpenter
1 个错误
=== END COMPILE LOG ===*/
