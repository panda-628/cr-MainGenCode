/**
 * Class representing a timbered house.
 */
 class TimberedHouse {
    private int hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters;

    // Getters and Setters
    // ...

    /**
     * Create a timbered house with the given parameters.
     * @param rooms The number of rooms in the house
     * @param floors The number of floors in the house
     * @param logs The number of logs needed for construction
     * @param bricks The number of mud bricks needed for construction
     * @param nails The number of nails needed for construction
     * @return True if the house is successfully created, false otherwise
     */
public TimberedHouse() {
    }
    public boolean createTimberedHouse(int rooms, int floors, int logs, int bricks, int nails) {
        // Validation checks for the ranges
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false;
        }
        // Create the new house
        // ...
        return true;
    }

    /**
     * Add a carpenter to the house.
     * @param cid The id of the carpenter to be added
     * @return True if the carpenter is successfully added, false otherwise
     */
    public boolean addCarpenter(int cid) {
        // Add the carpenter if not already assigned elsewhere
        // ...
        return true;
    }

    /**
     * Remove a carpenter from the house.
     * @param cid The id of the carpenter to be removed
     * @return True if the carpenter is successfully removed, false otherwise
     */
    public boolean removeCarpenter(int cid) {
        // Remove the specific carpenter
        // ...
        return true;
    }

    /**
     * Add or remove building materials for the house.
     * @param logsChange The change in the number of logs
     * @param bricksChange The change in the number of bricks
     * @param nailsChange The change in the number of nails
     * @return True if the changes are successfully applied, false otherwise
     */
    public boolean updateBuildingMaterials(int logsChange, int bricksChange, int nailsChange) {
        // Apply the requested change
        // Verify the resulting totals within the allowed ranges
        // ...
        return true;
    }

    /**
     * Calculate the daily labour cost for the house.
     * @return The daily labour cost rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        // Sum each assigned carpenter's hourly wage and multiply by eight hours
        // Return the result rounded to two decimal places
        // ...
        return 0.0;
    }
}

/**
 * Class representing a carpenter.
 */
 class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse assignedHouse;

    // Getters and Setters
    // ...

    // Other methods as required
public Carpenter() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:52:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R17_TimberedHouse_sample6\src\FJC.java:11: 错误: 找不到符号
    private List<Carpenter> carpenters;
            ^
  符号:   类 List
  位置: 类 TimberedHouse
1 个错误
=== END COMPILE LOG ===*/
