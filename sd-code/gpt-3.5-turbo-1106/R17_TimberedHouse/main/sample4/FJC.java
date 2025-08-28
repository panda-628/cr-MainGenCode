/**
 * Class to represent a Timbered House
 */
 class TimberedHouse {
    private int hid;
    private int rooms;
    private int floors;
    private int logsCount;
    private int bricksCount;
    private int nailsCount;
    private List<Carpenter> carpenters;

    // Getters and setters
    // ...

    /**
     * Create a timbered house
     * @param rooms The number of rooms
     * @param floors The number of floors
     * @param logsCount The count of logs
     * @param bricksCount The count of bricks
     * @param nailsCount The count of nails
     * @return true if the house is successfully created, false otherwise
     */
public TimberedHouse() {
    }
    public boolean createTimberedHouse(int rooms, int floors, int logsCount, int bricksCount, int nailsCount) {
        // Validation checks for ranges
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
     * Add carpenter to a house
     * @param carpenter The carpenter to be added
     * @return true if the carpenter is successfully added, false otherwise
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
     * Remove a carpenter from a house
     * @param carpenter The carpenter to be removed
     * @return true if the carpenter is successfully removed, false otherwise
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
     * Add building materials (logs, bricks, nails) for a house
     * @param logsCountToAdd The count of logs to add
     * @param bricksCountToAdd The count of bricks to add
     * @param nailsCountToAdd The count of nails to add
     * @return true if the materials are successfully added, false otherwise
     */
    public boolean addBuildingMaterials(int logsCountToAdd, int bricksCountToAdd, int nailsCountToAdd) {
        int newLogsCount = this.logsCount + logsCountToAdd;
        int newBricksCount = this.bricksCount + bricksCountToAdd;
        int newNailsCount = this.nailsCount + nailsCountToAdd;

        // Validation checks for ranges
        if (newLogsCount >= 5 && newLogsCount <= 10 && newBricksCount >= 200 && newBricksCount <= 400 && newNailsCount >= 1000 && newNailsCount <= 2000) {
            this.logsCount = newLogsCount;
            this.bricksCount = newBricksCount;
            this.nailsCount = newNailsCount;
            return true;
        }
        return false;
    }

    /**
     * Calculate a house's daily labour cost
     * @return The daily labour cost of the house
     */
    public double calculateDailyLabourCost() {
        double totalCost = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalCost += carpenter.getHourlyWage() * 8; // Assuming 8 hours of work per day
        }
        return Math.round(totalCost * 100.0) / 100.0; // Rounded to two decimal places
    }
}

/**
 * Class to represent a Carpenter
 */
 class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;
    private boolean isAssigned;

    // Getters and setters
    // ...

    /**
     * Set whether the carpenter is assigned to a house
     * @param assigned true if assigned, false otherwise
     */
public Carpenter() {
    }
    public void setAssigned(boolean assigned) {
        isAssigned = assigned;
    }

    /**
     * Check if the carpenter is assigned to a house
     * @return true if assigned, false otherwise
     */
    public boolean isAssigned() {
        return isAssigned;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:52:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R17_TimberedHouse_sample4\src\FJC.java:11: 错误: 找不到符号
    private List<Carpenter> carpenters;
            ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R17_TimberedHouse_sample4\src\FJC.java:95: 错误: 找不到符号
            totalCost += carpenter.getHourlyWage() * 8; // Assuming 8 hours of work per day
                                  ^
  符号:   方法 getHourlyWage()
  位置: 类型为Carpenter的变量 carpenter
2 个错误
=== END COMPILE LOG ===*/
