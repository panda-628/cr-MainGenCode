 class House {
    private static int nextHid = 1;
    private int hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters;

public House() {
        this.hid = nextHid++;
        this.carpenters = new ArrayList<>();
    }
    private House(int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = nextHid++;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new ArrayList<>();
    }

    /**
     * Creates a new timbered house with the specified parameters.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logs The number of logs (must be between 5 and 10).
     * @param bricks The number of bricks (must be between 200 and 400).
     * @param nails The number of nails (must be between 1000 and 2000).
     * @return A new House instance if the parameters are valid; otherwise, null.
     */
    public static House createTimberedHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10) return null;
        if (bricks < 200 || bricks > 400) return null;
        if (nails < 1000 || nails > 2000) return null;
        return new House(rooms, floors, logs, bricks, nails);
    }

    /**
     * Adds a carpenter to this house if they are not already assigned to another house.
     * @param carpenter The carpenter to add.
     * @return true if the carpenter was successfully added; false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getCurrentHouse() != null) {
            return false;
        }
        this.carpenters.add(carpenter);
        carpenter.setCurrentHouse(this);
        return true;
    }

    /**
     * Removes a carpenter from this house by their CID.
     * @param cid The CID of the carpenter to remove.
     * @return true if the carpenter was successfully removed; false otherwise.
     */
    public boolean removeCarpenter(int cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid() == cid) {
                carpenters.remove(carpenter);
                carpenter.setCurrentHouse(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a specified number of logs to this house, if within the allowed range.
     * @param num The number of logs to add.
     * @return true if the addition was successful; false otherwise.
     */
    public boolean addLogs(int num) {
        int newTotal = this.logs + num;
        if (newTotal < 5 || newTotal > 10) {
            return false;
        }
        this.logs += num;
        return true;
    }

    /**
     * Removes a specified number of logs from this house, if within the allowed range.
     * @param num The number of logs to remove.
     * @return true if the removal was successful; false otherwise.
     */
    public boolean removeLogs(int num) {
        int newTotal = this.logs - num;
        if (newTotal < 5 || newTotal > 10) {
            return false;
        }
        this.logs -= num;
        return true;
    }

    /**
     * Adds a specified number of bricks to this house, if within the allowed range.
     * @param num The number of bricks to add.
     * @return true if the addition was successful; false otherwise.
     */
    public boolean addBricks(int num) {
        int newTotal = this.bricks + num;
        if (newTotal < 200 || newTotal > 400) {
            return false;
        }
        this.bricks += num;
        return true;
    }

    /**
     * Removes a specified number of bricks from this house, if within the allowed range.
     * @param num The number of bricks to remove.
     * @return true if the removal was successful; false otherwise.
     */
    public boolean removeBricks(int num) {
        int newTotal = this.bricks - num;
        if (newTotal < 200 || newTotal > 400) {
            return false;
        }
        this.bricks -= num;
        return true;
    }

    /**
     * Adds a specified number of nails to this house, if within the allowed range.
     * @param num The number of nails to add.
     * @return true if the addition was successful; false otherwise.
     */
    public boolean addNails(int num) {
        int newTotal = this.nails + num;
        if (newTotal < 1000 || newTotal > 2000) {
            return false;
        }
        this.nails += num;
        return true;
    }

    /**
     * Removes a specified number of nails from this house, if within the allowed range.
     * @param num The number of nails to remove.
     * @return true if the removal was successful; false otherwise.
     */
    public boolean removeNails(int num) {
        int newTotal = this.nails - num;
        if (newTotal < 1000 || newTotal > 2000) {
            return false;
        }
        this.nails -= num;
        return true;
    }

    /**
     * Calculates the daily labour cost for this house.
     * @return The total daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double total = 0.0;
        for (Carpenter carpenter : carpenters) {
            total += carpenter.getHourlyWage();
        }
        total *= 8.0;
        return Math.round(total * 100.0) / 100.0;
    }

    // Getters and Setters
    public int getHid() { return hid; }
    public int getRooms() { return rooms; }
    public void setRooms(int rooms) { this.rooms = rooms; }
    public int getFloors() { return floors; }
    public void setFloors(int floors) { this.floors = floors; }
    public int getLogs() { return logs; }
    public void setLogs(int logs) { this.logs = logs; }
    public int getBricks() { return bricks; }
    public void setBricks(int bricks) { this.bricks = bricks; }
    public int getNails() { return nails; }
    public void setNails(int nails) { this.nails = nails; }
    public List<Carpenter> getCarpenters() { return carpenters; }
    public void setCarpenters(List<Carpenter> carpenters) { this.carpenters = carpenters; }
}

 class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;
    private House currentHouse;

public Carpenter() {
        this.currentHouse = null;
    }
    public Carpenter(int cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.currentHouse = null;
    }

    // Getters and Setters
    public int getCid() { return cid; }
    public void setCid(int cid) { this.cid = cid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public House getCurrentHouse() { return currentHouse; }
    public void setCurrentHouse(House currentHouse) { this.currentHouse = currentHouse; }
}
/*=== COMPILE LOG ===
2025-06-29 21:22:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R17_TimberedHouse_sample4\src\FJC.java:9: 错误: 找不到符号
    private List<Carpenter> carpenters;
            ^
  符号:   类 List
  位置: 类 House
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R17_TimberedHouse_sample4\src\FJC.java:176: 错误: 找不到符号
    public List<Carpenter> getCarpenters() { return carpenters; }
           ^
  符号:   类 List
  位置: 类 House
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R17_TimberedHouse_sample4\src\FJC.java:177: 错误: 找不到符号
    public void setCarpenters(List<Carpenter> carpenters) { this.carpenters = carpenters; }
                              ^
  符号:   类 List
  位置: 类 House
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R17_TimberedHouse_sample4\src\FJC.java:18: 错误: 找不到符号
        this.carpenters = new ArrayList<>();
                              ^
  符号:   类 ArrayList
  位置: 类 House
4 个错误
=== END COMPILE LOG ===*/
