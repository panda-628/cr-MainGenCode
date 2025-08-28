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

    // Constructor
public TimberedHouse() {
        this.carpenters = new ArrayList<>();
    }
    public TimberedHouse(int hid, int rooms, int floors, int logsCount, int bricksCount, int nailsCount) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logsCount = logsCount;
        this.bricksCount = bricksCount;
        this.nailsCount = nailsCount;
        this.carpenters = new ArrayList<>();
    }

    // Getter and Setter methods for all properties

    /**
     * Create a timbered house.
     * @param rooms Number of rooms in the house
     * @param floors Number of floors in the house
     * @param logsCount Number of logs needed for the house
     * @param bricksCount Number of bricks needed for the house
     * @param nailsCount Number of nails needed for the house
     * @return True if the house is created successfully, otherwise false
     */
    public boolean createTimberedHouse(int rooms, int floors, int logsCount, int bricksCount, int nailsCount) {
        // Validate the ranges of building materials
        if (logsCount >= 5 && logsCount <= 10 && bricksCount >= 200 && bricksCount <= 400 &&
                nailsCount >= 1000 && nailsCount <= 2000) {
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
     * @return True if the carpenter is added successfully, otherwise false
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (!carpenters.contains(carpenter)) {
            carpenters.add(carpenter);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Remove a carpenter from the house.
     * @param carpenter The carpenter to be removed
     * @return True if the carpenter is removed successfully, otherwise false
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        if (carpenters.contains(carpenter)) {
            carpenters.remove(carpenter);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Add building materials (logs, bricks, nails) to the house.
     * @param logsCount Number of logs to be added
     * @param bricksCount Number of bricks to be added
     * @param nailsCount Number of nails to be added
     * @return True if the materials are added successfully, otherwise false
     */
    public boolean addBuildingMaterials(int logsCount, int bricksCount, int nailsCount) {
        // Update the counts and validate the ranges
        int updatedLogsCount = this.logsCount + logsCount;
        int updatedBricksCount = this.bricksCount + bricksCount;
        int updatedNailsCount = this.nailsCount + nailsCount;

        if (updatedLogsCount >= 5 && updatedLogsCount <= 10 && updatedBricksCount >= 200 && updatedBricksCount <= 400 &&
                updatedNailsCount >= 1000 && updatedNailsCount <= 2000) {
            this.logsCount = updatedLogsCount;
            this.bricksCount = updatedBricksCount;
            this.nailsCount = updatedNailsCount;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Remove building materials (logs, bricks, nails) from the house.
     * @param logsCount Number of logs to be removed
     * @param bricksCount Number of bricks to be removed
     * @param nailsCount Number of nails to be removed
     * @return True if the materials are removed successfully, otherwise false
     */
    public boolean removeBuildingMaterials(int logsCount, int bricksCount, int nailsCount) {
        // Update the counts and validate the ranges
        int updatedLogsCount = this.logsCount - logsCount;
        int updatedBricksCount = this.bricksCount - bricksCount;
        int updatedNailsCount = this.nailsCount - nailsCount;

        if (updatedLogsCount >= 5 && updatedLogsCount <= 10 && updatedBricksCount >= 200 && updatedBricksCount <= 400 &&
                updatedNailsCount >= 1000 && updatedNailsCount <= 2000) {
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
     * @return The daily labour cost for the house, rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        double totalCost = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalCost += carpenter.getHourlyWage() * 8; // Assuming 8 hours of work per day
        }
        return Math.round(totalCost * 100.0) / 100.0; // Round to two decimal places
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

    // Constructor
public Carpenter() {
    }
    public Carpenter(int cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

    // Getter and Setter methods for all properties

    /**
     * Assign the carpenter to a house.
     * @param house The house to be assigned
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
}
/*=== COMPILE LOG ===
2025-06-29 15:52:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R17_TimberedHouse_sample7\src\FJC.java:11: 错误: 找不到符号
    private List<Carpenter> carpenters;
            ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R17_TimberedHouse_sample7\src\FJC.java:21: 错误: 找不到符号
        this.carpenters = new ArrayList<>();
                              ^
  符号:   类 ArrayList
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R17_TimberedHouse_sample7\src\FJC.java:133: 错误: 找不到符号
            totalCost += carpenter.getHourlyWage() * 8; // Assuming 8 hours of work per day
                                  ^
  符号:   方法 getHourlyWage()
  位置: 类型为Carpenter的变量 carpenter
3 个错误
=== END COMPILE LOG ===*/
