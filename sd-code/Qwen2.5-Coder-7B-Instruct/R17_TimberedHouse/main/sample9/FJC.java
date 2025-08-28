/**
 * Represents a Timbered House with logs, bricks, nails, and carpenters.
 */
 class TimberedHouse {
    private String hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters;

    /**
     * Creates a new timbered house.
     * @param hid Unique identifier for the house.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logs Number of logs required.
     * @param bricks Number of bricks required.
     * @param nails Number of nails required.
     * @return true if the house was created, false otherwise.
     */
public TimberedHouse() {
    }
    public boolean createTimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (logs >= 5 && logs <= 10 && bricks >= 200 && bricks <= 400 && nails >= 1000 && nails <= 2000) {
            this.hid = hid;
            this.rooms = rooms;
            this.floors = floors;
            this.logs = logs;
            this.bricks = bricks;
            this.nails = nails;
            this.carpenters = new ArrayList<>();
            return true;
        }
        return false;
    }

    /**
     * Adds a carpenter to the house.
     * @param carpenter The carpenter to add.
     * @return true if the carpenter was added, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter == null || carpenters.contains(carpenter)) {
            return false;
        }
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Removes a carpenter from the house.
     * @param carpenter The carpenter to remove.
     * @return true if the carpenter was removed, false otherwise.
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        return carpenters.remove(carpenter);
    }

    /**
     * Adds or removes building materials for the house.
     * @param type The type of material to adjust (logs, bricks, nails).
     * @param amount The amount to add (positive) or remove (negative).
     * @return true if the adjustment was successful, false otherwise.
     */
    public boolean adjustMaterials(String type, int amount) {
        switch (type) {
            case "logs":
                if (logs + amount >= 5 && logs + amount <= 10) {
                    logs += amount;
                    return true;
                }
                break;
            case "bricks":
                if (bricks + amount >= 200 && bricks + amount <= 400) {
                    bricks += amount;
                    return true;
                }
                break;
            case "nails":
                if (nails + amount >= 1000 && nails + amount <= 2000) {
                    nails += amount;
                    return true;
                }
                break;
        }
        return false;
    }

    /**
     * Calculates the daily labour cost for the house.
     * @return The daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = carpenters.stream().mapToDouble(Carpenter::getHourlyWage).sum();
        return Math.round(totalWage * 8 * 100.0) / 100.0;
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

/**
 * Represents a Carpenter who works on timbered houses.
 */
 class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse currentHouse;

    /**
     * Creates a new carpenter.
     * @param cid Unique identifier for the carpenter.
     * @param name Name of the carpenter.
     * @param hourlyWage Hourly wage of the carpenter.
     */
public Carpenter() {
        this.currentHouse = null;
    }
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.currentHouse = null;
    }

    /**
     * Assigns the carpenter to a house.
     * @param house The house to assign the carpenter to.
     * @return true if the carpenter was assigned, false otherwise.
     */
    public boolean assignToHouse(TimberedHouse house) {
        if (house == null || currentHouse != null || house.getCarpenters().contains(this)) {
            return false;
        }
        this.currentHouse = house;
        house.addCarpenter(this);
        return true;
    }

    /**
     * Removes the carpenter from a house.
     * @param house The house to remove the carpenter from.
     * @return true if the carpenter was removed, false otherwise.
     */
    public boolean removeFromHouse(TimberedHouse house) {
        if (house == null || currentHouse == null || !house.getCarpenters().contains(this)) {
            return false;
        }
        this.currentHouse = null;
        house.removeCarpenter(this);
        return true;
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

    public double getHourlyWage() {
        return hourlyWage;
    }

    public void setHourlyWage(double hourlyWage) {
        this.hourlyWage = hourlyWage;
    }

    public TimberedHouse getCurrentHouse() {
        return currentHouse;
    }

    public void setCurrentHouse(TimberedHouse currentHouse) {
        this.currentHouse = currentHouse;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:45:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample9\src\FJC.java:11: 错误: 找不到符号
    private List<Carpenter> carpenters;
            ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample9\src\FJC.java:147: 错误: 找不到符号
    public List<Carpenter> getCarpenters() {
           ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample9\src\FJC.java:151: 错误: 找不到符号
    public void setCarpenters(List<Carpenter> carpenters) {
                              ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample9\src\FJC.java:31: 错误: 找不到符号
            this.carpenters = new ArrayList<>();
                                  ^
  符号:   类 ArrayList
  位置: 类 TimberedHouse
4 个错误
=== END COMPILE LOG ===*/
