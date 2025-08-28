/**
 * Represents a timbered house.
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
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logs Number of logs in the house.
     * @param bricks Number of bricks in the house.
     * @param nails Number of nails in the house.
     * @return true if the house is created successfully, false otherwise.
     */
public TimberedHouse() {
    }
    public boolean createTimberedHouse(int rooms, int floors, int logs, int bricks, int nails) {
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
     * Adds a carpenter to the house.
     * @param carpenter The carpenter to add.
     * @return true if the carpenter is added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (!carpenters.contains(carpenter)) {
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
        return carpenters.remove(carpenter);
    }

    /**
     * Adds materials to the house.
     * @param log The log to add.
     * @param brick The brick to add.
     * @param nail The nail to add.
     * @return true if the materials are added successfully, false otherwise.
     */
    public boolean addMaterials(Log log, Brick brick, Nail nail) {
        if (logs + log.getQuantity() <= 10 && bricks + brick.getQuantity() <= 400 && nails + nail.getQuantity() <= 2000) {
            logs += log.getQuantity();
            bricks += brick.getQuantity();
            nails += nail.getQuantity();
            return true;
        }
        return false;
    }

    /**
     * Removes materials from the house.
     * @param log The log to remove.
     * @param brick The brick to remove.
     * @param nail The nail to remove.
     * @return true if the materials are removed successfully, false otherwise.
     */
    public boolean removeMaterials(Log log, Brick brick, Nail nail) {
        if (logs >= log.getQuantity() && bricks >= brick.getQuantity() && nails >= nail.getQuantity()) {
            logs -= log.getQuantity();
            bricks -= brick.getQuantity();
            nails -= nail.getQuantity();
            return true;
        }
        return false;
    }

    /**
     * Calculates the daily labour cost.
     * @return The daily labour cost.
     */
    public double calculateDailyLabourCost() {
        double totalWage = carpenters.stream().mapToDouble(carpenter -> carpenter.getHourlyWage() * 8).sum();
        return Math.round(totalWage * 100.0) / 100.0;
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
 * Represents a carpenter.
 */
 class Carpenter {
    private String cid;
    private String name;
    private int hourlyWage;
    private Tool tool;

    /**
     * Adds a tool to the carpenter.
     * @param tool The tool to add.
     */
public Carpenter() {
    }
    public void addTool(Tool tool) {
        this.tool = tool;
    }

    /**
     * Removes a tool from the carpenter.
     * @param tool The tool to remove.
     */
    public void removeTool(Tool tool) {
        if (this.tool != null && this.tool.equals(tool)) {
            this.tool = null;
        }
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

    public int getHourlyWage() {
        return hourlyWage;
    }

    public void setHourlyWage(int hourlyWage) {
        this.hourlyWage = hourlyWage;
    }

    public Tool getTool() {
        return tool;
    }

    public void setTool(Tool tool) {
        this.tool = tool;
    }
}

/**
 * Represents a tool.
 */
 class Tool {
    private Hammer hammer;
    private Saw saw;

    // Getters and Setters
public Tool() {
    }
    public Hammer getHammer() {
        return hammer;
    }

    public void setHammer(Hammer hammer) {
        this.hammer = hammer;
    }

    public Saw getSaw() {
        return saw;
    }

    public void setSaw(Saw saw) {
        this.saw = saw;
    }
}

/**
 * Represents a hammer.
 */
 class Hammer {
    // Additional properties and methods can be added if needed
public Hammer() {
    }
}

/**
 * Represents a saw.
 */
 class Saw {
    // Additional properties and methods can be added if needed
public Saw() {
    }
}

/**
 * Represents a log.
 */
 class Log {
    private int quantity;

public Log() {
    }
    public Log(int quantity) {
        this.quantity = quantity;
    }

    // Getters and Setters
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

/**
 * Represents a brick.
 */
 class Brick {
    private int quantity;

public Brick() {
    }
    public Brick(int quantity) {
        this.quantity = quantity;
    }

    // Getters and Setters
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

/**
 * Represents a nail.
 */
 class Nail {
    private int quantity;

public Nail() {
    }
    public Nail(int quantity) {
        this.quantity = quantity;
    }

    // Getters and Setters
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:45:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample4\src\FJC.java:11: 错误: 找不到符号
    private List<Carpenter> carpenters;
            ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample4\src\FJC.java:149: 错误: 找不到符号
    public List<Carpenter> getCarpenters() {
           ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample4\src\FJC.java:153: 错误: 找不到符号
    public void setCarpenters(List<Carpenter> carpenters) {
                              ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample4\src\FJC.java:29: 错误: 找不到符号
            this.carpenters = new ArrayList<>();
                                  ^
  符号:   类 ArrayList
  位置: 类 TimberedHouse
4 个错误
=== END COMPILE LOG ===*/
