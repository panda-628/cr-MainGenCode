/**
 * Class representing a Timbered House.
 */
 class TimberedHouse {
    private int hid;
    private int rooms;
    private int floors;
    private int logsCount;
    private int bricksCount;
    private int nailsCount;
    private List<Carpenter> carpenters;

    // Getters and Setters for all private properties

    /**
     * Create a timbered house.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logsCount The count of logs for construction.
     * @param bricksCount The count of bricks for construction.
     * @param nailsCount The count of nails for construction.
     * @return True if the house is successfully created, false otherwise.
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
        } else {
            return false;
        }
    }

    /**
     * Add a carpenter to the house.
     * @param carpenter The carpenter to be added to the house.
     * @return True if the carpenter is successfully added, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (!carpenter.isAssigned()) {
            carpenters.add(carpenter);
            carpenter.setAssigned(true);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Remove a carpenter from the house.
     * @param carpenter The carpenter to be removed from the house.
     * @return True if the carpenter is successfully removed, false otherwise.
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        if (carpenters.contains(carpenter)) {
            carpenters.remove(carpenter);
            carpenter.setAssigned(false);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Add building materials (logs, bricks, nails) for the house.
     * @param logsCount The count of logs to be added.
     * @param bricksCount The count of bricks to be added.
     * @param nailsCount The count of nails to be added.
     * @return True if the building materials are successfully added, false otherwise.
     */
    public boolean addBuildingMaterials(int logsCount, int bricksCount, int nailsCount) {
        // Apply requested changes and validate the resulting totals
        int updatedLogsCount = this.logsCount + logsCount;
        int updatedBricksCount = this.bricksCount + bricksCount;
        int updatedNailsCount = this.nailsCount + nailsCount;
        if (updatedLogsCount >= 5 && updatedLogsCount <= 10 && updatedBricksCount >= 200 && updatedBricksCount <= 400
                && updatedNailsCount >= 1000 && updatedNailsCount <= 2000) {
            this.logsCount = updatedLogsCount;
            this.bricksCount = updatedBricksCount;
            this.nailsCount = updatedNailsCount;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Calculate the house's daily labour cost.
     * @return The daily labour cost for the house.
     */
    public double calculateDailyLabourCost() {
        double totalLabourCost = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalLabourCost += carpenter.getHourlyWage() * 8;
        }
        return Math.round(totalLabourCost * 100.0) / 100.0;
    }
}

/**
 * Class representing a Carpenter.
 */
 class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;
    private boolean assigned;

    // Getters and Setters for all private properties

    // Other methods as required
public Carpenter() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:52:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R17_TimberedHouse_sample3\src\FJC.java:11: 错误: 找不到符号
    private List<Carpenter> carpenters;
            ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R17_TimberedHouse_sample3\src\FJC.java:44: 错误: 找不到符号
        if (!carpenter.isAssigned()) {
                      ^
  符号:   方法 isAssigned()
  位置: 类型为Carpenter的变量 carpenter
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R17_TimberedHouse_sample3\src\FJC.java:46: 错误: 找不到符号
            carpenter.setAssigned(true);
                     ^
  符号:   方法 setAssigned(boolean)
  位置: 类型为Carpenter的变量 carpenter
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R17_TimberedHouse_sample3\src\FJC.java:61: 错误: 找不到符号
            carpenter.setAssigned(false);
                     ^
  符号:   方法 setAssigned(boolean)
  位置: 类型为Carpenter的变量 carpenter
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R17_TimberedHouse_sample3\src\FJC.java:98: 错误: 找不到符号
            totalLabourCost += carpenter.getHourlyWage() * 8;
                                        ^
  符号:   方法 getHourlyWage()
  位置: 类型为Carpenter的变量 carpenter
5 个错误
=== END COMPILE LOG ===*/
