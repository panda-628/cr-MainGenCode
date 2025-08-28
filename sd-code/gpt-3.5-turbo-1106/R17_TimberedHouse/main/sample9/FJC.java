/**
 * The TimberedHouse class represents a timbered house with specific building materials and carpenters.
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
     * Create a timbered house with the specified parameters.
     * @param rooms The number of rooms in the house
     * @param floors The number of floors in the house
     * @param logsCount The count of logs for the house
     * @param bricksCount The count of bricks for the house
     * @param nailsCount The count of nails for the house
     * @return True if the house is successfully created, false otherwise
     */
public TimberedHouse() {
    }
    public boolean createTimberedHouse(int rooms, int floors, int logsCount, int bricksCount, int nailsCount) {
        // Validation checks for building materials ranges
        if (logsCount >= 5 && logsCount <= 10 && bricksCount >= 200 && bricksCount <= 400
                && nailsCount >= 1000 && nailsCount <= 2000) {
            // Create the new house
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
     * @param carpenter The carpenter to be added
     * @return True if the carpenter is successfully added, false otherwise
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
     * @param carpenter The carpenter to be removed
     * @return True if the carpenter is successfully removed, false otherwise
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        if (carpenters.remove(carpenter)) {
            carpenter.setAssigned(false);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Add or remove building materials (logs, bricks, nails) for the house.
     * @param logsChange The change in logs count
     * @param bricksChange The change in bricks count
     * @param nailsChange The change in nails count
     * @return True if the update is successful and within allowed ranges, false otherwise
     */
    public boolean updateBuildingMaterials(int logsChange, int bricksChange, int nailsChange) {
        int newLogsCount = logsCount + logsChange;
        int newBricksCount = bricksCount + bricksChange;
        int newNailsCount = nailsCount + nailsChange;

        // Validation check for allowed ranges
        if (newLogsCount >= 5 && newLogsCount <= 10 && newBricksCount >= 200 && newBricksCount <= 400
                && newNailsCount >= 1000 && newNailsCount <= 2000) {
            logsCount = newLogsCount;
            bricksCount = newBricksCount;
            nailsCount = newNailsCount;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Calculate the house's daily labor cost.
     * @return The daily labor cost for the house
     */
    public double calculateDailyLabourCost() {
        double totalCost = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalCost += carpenter.getHourlyWage() * 8; // 8 hours of work
        }
        return Math.round(totalCost * 100.0) / 100.0; // Round to two decimal places
    }
}

/**
 * The Carpenter class represents a carpenter with specific details.
 */
 class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;
    private boolean assigned;

    // Getters and Setters for all private properties

    /**
     * Check if the carpenter is currently assigned to a house.
     * @return True if the carpenter is assigned, false otherwise
     */
public Carpenter() {
    }
    public boolean isAssigned() {
        return assigned;
    }

    /**
     * Set the assigned status of the carpenter.
     * @param assigned The assigned status to set
     */
    public void setAssigned(boolean assigned) {
        this.assigned = assigned;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:52:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R17_TimberedHouse_sample9\src\FJC.java:11: 错误: 找不到符号
    private List<Carpenter> carpenters;
            ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R17_TimberedHouse_sample9\src\FJC.java:100: 错误: 找不到符号
            totalCost += carpenter.getHourlyWage() * 8; // 8 hours of work
                                  ^
  符号:   方法 getHourlyWage()
  位置: 类型为Carpenter的变量 carpenter
2 个错误
=== END COMPILE LOG ===*/
