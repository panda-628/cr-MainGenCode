/**
 * Represents a timbered house with various construction materials and carpenters.
 */
 class TimberedHouse {
    private int hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters;

    /**
     * Creates a new timbered house with the specified attributes.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logs The number of logs in the house.
     * @param bricks The number of bricks in the house.
     * @param nails The number of nails in the house.
     * @return true if the house is created successfully, false otherwise.
     */
public TimberedHouse() {
    }
    public boolean createHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (logs >= 5 && logs <= 10 && bricks >= 200 && bricks <= 400 && nails >= 1000 && nails <= 2000) {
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
     * Adds a carpenter to the house if they are not already assigned to another house.
     * @param carpenter The carpenter to add.
     * @return true if the carpenter is added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getCid() == 0 || carpenters.stream().noneMatch(c -> c.getCid() == carpenter.getCid())) {
            carpenters.add(carpenter);
            return true;
        }
        return false;
    }

    /**
     * Removes a carpenter from the house.
     * @param carpenter The carpenter to remove.
     * @return true if the carpenter is removed successfully, false otherwise.
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        return carpenters.removeIf(c -> c.getCid() == carpenter.getCid());
    }

    /**
     * Adds materials to the house and validates the new counts.
     * @param materialType The type of material to add (logs, bricks, nails).
     * @param count The number of materials to add.
     * @return true if the materials are added successfully, false otherwise.
     */
    public boolean addMaterial(String materialType, int count) {
        switch (materialType) {
            case "logs":
                if (logs + count <= 10) {
                    logs += count;
                    return true;
                }
                break;
            case "bricks":
                if (bricks + count <= 400) {
                    bricks += count;
                    return true;
                }
                break;
            case "nails":
                if (nails + count <= 2000) {
                    nails += count;
                    return true;
                }
                break;
        }
        return false;
    }

    /**
     * Removes materials from the house and validates the new counts.
     * @param materialType The type of material to remove (logs, bricks, nails).
     * @param count The number of materials to remove.
     * @return true if the materials are removed successfully, false otherwise.
     */
    public boolean removeMaterial(String materialType, int count) {
        switch (materialType) {
            case "logs":
                if (logs - count >= 5) {
                    logs -= count;
                    return true;
                }
                break;
            case "bricks":
                if (bricks - count >= 200) {
                    bricks -= count;
                    return true;
                }
                break;
            case "nails":
                if (nails - count >= 1000) {
                    nails -= count;
                    return true;
                }
                break;
        }
        return false;
    }

    /**
     * Calculates the daily labour cost by summing the hourly wages of all assigned carpenters.
     * @return The daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        return carpenters.stream()
                .mapToDouble(Carpenter::getHourlyWage)
                .sum() * 8;
    }

    // Getters and setters for private fields
    public int getHid() {
        return hid;
    }

    public void setHid(int hid) {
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
 * Represents a carpenter with attributes like cid, name, and hourly wage.
 */
 class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;
    private Tool hammer;
    private Tool saw;

    /**
     * Creates a new carpenter with the specified attributes.
     * @param cid The unique identifier of the carpenter.
     * @param name The name of the carpenter.
     * @param hourlyWage The hourly wage of the carpenter.
     */
public Carpenter() {
        this.hammer = new Tool("hammer");
        this.saw = new Tool("saw");
    }
    public Carpenter(int cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.hammer = new Tool("hammer");
        this.saw = new Tool("saw");
    }

    // Getters and setters for private fields
    public int getCid() {
        return cid;
    }

    public void setCid(int cid) {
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

    public Tool getHammer() {
        return hammer;
    }

    public void setHammer(Tool hammer) {
        this.hammer = hammer;
    }

    public Tool getSaw() {
        return saw;
    }

    public void setSaw(Tool saw) {
        this.saw = saw;
    }
}

/**
 * Represents a tool with attributes like type.
 */
 class Tool {
    private String type;

    /**
     * Creates a new tool with the specified type.
     * @param type The type of the tool.
     */
public Tool() {
    }
    public Tool(String type) {
        this.type = type;
    }

    // Getter and setter for private field
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:45:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample8\src\FJC.java:11: 错误: 找不到符号
    private List<Carpenter> carpenters;
            ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample8\src\FJC.java:176: 错误: 找不到符号
    public List<Carpenter> getCarpenters() {
           ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample8\src\FJC.java:180: 错误: 找不到符号
    public void setCarpenters(List<Carpenter> carpenters) {
                              ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample8\src\FJC.java:29: 错误: 找不到符号
            this.carpenters = new ArrayList<>();
                                  ^
  符号:   类 ArrayList
  位置: 类 TimberedHouse
4 个错误
=== END COMPILE LOG ===*/
