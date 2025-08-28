/**
 * Class representing a Timbered House
 */
 class TimberedHouse {
    private int hid;
    private int rooms;
    private int floors;
    private int logsCount;
    private int bricksCount;
    private int nailsCount;
    private List<Carpenter> carpenters;

    // Getters and Setters for all properties

    /**
     * Create a timbered house
     * @param rooms Number of rooms
     * @param floors Number of floors
     * @param logsCount Count of logs
     * @param bricksCount Count of bricks
     * @param nailsCount Count of nails
     * @return True if the house is created successfully, otherwise false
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
        } else {
            return false;
        }
    }

    /**
     * Add carpenter to a house
     * @param carpenter The carpenter to be added
     * @return True if the carpenter is added successfully, otherwise false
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
     * Remove a carpenter from a house
     * @param carpenter The carpenter to be removed
     * @return True if the carpenter is removed successfully, otherwise false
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
     * Add building materials (logs, bricks, nails) for a house
     * @param addedLogs Count of logs to be added
     * @param addedBricks Count of bricks to be added
     * @param addedNails Count of nails to be added
     * @return True if the materials are added successfully, otherwise false
     */
    public boolean addBuildingMaterials(int addedLogs, int addedBricks, int addedNails) {
        int totalLogs = this.logsCount + addedLogs;
        int totalBricks = this.bricksCount + addedBricks;
        int totalNails = this.nailsCount + addedNails;
        if (totalLogs >= 5 && totalLogs <= 10 && totalBricks >= 200 && totalBricks <= 400 && totalNails >= 1000 && totalNails <= 2000) {
            this.logsCount = totalLogs;
            this.bricksCount = totalBricks;
            this.nailsCount = totalNails;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Remove building materials (logs, bricks, nails) for a house
     * @param removedLogs Count of logs to be removed
     * @param removedBricks Count of bricks to be removed
     * @param removedNails Count of nails to be removed
     * @return True if the materials are removed successfully, otherwise false
     */
    public boolean removeBuildingMaterials(int removedLogs, int removedBricks, int removedNails) {
        int totalLogs = this.logsCount - removedLogs;
        int totalBricks = this.bricksCount - removedBricks;
        int totalNails = this.nailsCount - removedNails;
        if (totalLogs >= 5 && totalLogs <= 10 && totalBricks >= 200 && totalBricks <= 400 && totalNails >= 1000 && totalNails <= 2000) {
            this.logsCount = totalLogs;
            this.bricksCount = totalBricks;
            this.nailsCount = totalNails;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Calculate a house's daily labour cost
     * @return The daily labour cost for the house
     */
    public double calculateDailyLabourCost() {
        double totalCost = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalCost += carpenter.getHourlyWage() * 8;
        }
        return Math.round(totalCost * 100.0) / 100.0;
    }
}

/**
 * Class representing a Carpenter
 */
 class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;
    private boolean assigned;

    // Getters and Setters for all properties

    /**
     * Check if the carpenter is already assigned to a house
     * @return True if the carpenter is assigned, otherwise false
     */
public Carpenter() {
    }
    public boolean isAssigned() {
        return assigned;
    }

    /**
     * Set the assigned status of the carpenter
     * @param assigned True if the carpenter is assigned, otherwise false
     */
    public void setAssigned(boolean assigned) {
        this.assigned = assigned;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:52:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R17_TimberedHouse_sample8\src\FJC.java:11: 错误: 找不到符号
    private List<Carpenter> carpenters;
            ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R17_TimberedHouse_sample8\src\FJC.java:117: 错误: 找不到符号
            totalCost += carpenter.getHourlyWage() * 8;
                                  ^
  符号:   方法 getHourlyWage()
  位置: 类型为Carpenter的变量 carpenter
2 个错误
=== END COMPILE LOG ===*/
