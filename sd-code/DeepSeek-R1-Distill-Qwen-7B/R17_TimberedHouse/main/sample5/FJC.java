import java.util.HashSet;
import java.util.Set;

 class House {
    private String hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private Set<HouseCarpenter> assignedCarpenters;

public House() {
        this.assignedCarpenters = new HashSet<>();
    }
    public House(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.assignedCarpenters = new HashSet<>();
    }

    /**
     * Adds logs to the house.
     * @param newLogs the new number of logs
     * @return true if the logs were added successfully
     * @throws IllegalArgumentException if newLogs is not between 5 and 10
     */
    public boolean addLogs(int newLogs) {
        if (newLogs < 5 || newLogs > 10) {
            throw new IllegalArgumentException("Logs must be between 5 and 10");
        }
        this.logs = newLogs;
        return true;
    }

    /**
     * Adds bricks to the house.
     * @param newBricks the new number of bricks
     * @return true if the bricks were added successfully
     * @throws IllegalArgumentException if newBricks is not between 200 and 400
     */
    public boolean addBricks(int newBricks) {
        if (newBricks < 200 || newBricks > 400) {
            throw new IllegalArgumentException("Bricks must be between 200 and 400");
        }
        this.bricks = newBricks;
        return true;
    }

    /**
     * Adds nails to the house.
     * @param newNails the new number of nails
     * @return true if the nails were added successfully
     * @throws IllegalArgumentException if newNails is not between 1000 and 2000
     */
    public boolean addNails(int newNails) {
        if (newNails < 1000 || newNails > 2000) {
            throw new IllegalArgumentException("Nails must be between 1000 and 2000");
        }
        this.nails = newNails;
        return true;
    }

    /**
     * Removes logs from the house.
     * @param newLogs the new number of logs
     * @return true if the logs were removed successfully
     * @throws IllegalArgumentException if newLogs is not between 5 and 10
     */
    public boolean removeLogs(int newLogs) {
        if (newLogs < 5 || newLogs > 10) {
            throw new IllegalArgumentException("Logs must be between 5 and 10");
        }
        this.logs = newLogs;
        return true;
    }

    /**
     * Removes bricks from the house.
     * @param newBricks the new number of bricks
     * @return true if the bricks were removed successfully
     * @throws IllegalArgumentException if newBricks is not between 200 and 400
     */
    public boolean removeBricks(int newBricks) {
        if (newBricks < 200 || newBricks > 400) {
            throw new IllegalArgumentException("Bricks must be between 200 and 400");
        }
        this.bricks = newBricks;
        return true;
    }

    /**
     * Removes nails from the house.
     * @param newNails the new number of nails
     * @return true if the nails were removed successfully
     * @throws IllegalArgumentException if newNails is not between 1000 and 2000
     */
    public boolean removeNails(int newNails) {
        if (newNails < 1000 || newNails > 2000) {
            throw new IllegalArgumentException("Nails must be between 1000 and 2000");
        }
        this.nails = newNails;
        return true;
    }

    /**
     * Adds a carpenter to the house.
     * @param house the house to add the carpenter to
     * @param cid the carpenter's unique identifier
     * @return true if the carpenter was added successfully
     */
    public boolean addCarpenter(House house, int cid) {
        HouseCarpenter hc = new HouseCarpenter(house, cid, house.getLogs());
        if (house.getAssignedCarpenters().add(hc)) {
            if (house.getAssignedCarpenters().add(hc)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Removes a carpenter from the house.
     * @param house the house from which to remove the carpenter
     * @param cid the carpenter's unique identifier
     * @return true if the carpenter was removed successfully
     */
    public boolean removeCarpenter(House house, int cid) {
        for (HouseCarpenter hc : house.getAssignedCarpenters()) {
            if (hc.getCid() == cid) {
                house.getAssignedCarpenters().remove(hc);
                if (house.getAssignedCarpenters().contains(hc)) {
                    house.getAssignedCarpenters().remove(hc);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Calculates the daily labour cost for the house.
     * @return the calculated daily labour cost rounded to two decimal places
     */
    public double calculateLabourCost() {
        double total = 0.0;
        for (HouseCarpenter hc : assignedCarpenters) {
            total += hc.getHourlyWage();
        }
        total *= 8.0;
        return Math.round(total * 100.0) / 100.0;
    }
}

class HouseCarpenter {
    private House house;
    private int cid;
    private double hourlyWage;

public HouseCarpenter() {
    }
    public HouseCarpenter(House house, int cid, double hourlyWage) {
        this.house = house;
        this.cid = cid;
        this.hourlyWage = hourlyWage;
    }

    public House getHouse() {
        return house;
    }

    public int getCid() {
        return cid;
    }

    public double getHourlyWage() {
        return hourlyWage;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:58:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample5\src\FJC.java:114: 错误: 找不到符号
        HouseCarpenter hc = new HouseCarpenter(house, cid, house.getLogs());
                                                                ^
  符号:   方法 getLogs()
  位置: 类型为House的变量 house
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample5\src\FJC.java:115: 错误: 找不到符号
        if (house.getAssignedCarpenters().add(hc)) {
                 ^
  符号:   方法 getAssignedCarpenters()
  位置: 类型为House的变量 house
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample5\src\FJC.java:116: 错误: 找不到符号
            if (house.getAssignedCarpenters().add(hc)) {
                     ^
  符号:   方法 getAssignedCarpenters()
  位置: 类型为House的变量 house
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample5\src\FJC.java:130: 错误: 找不到符号
        for (HouseCarpenter hc : house.getAssignedCarpenters()) {
                                      ^
  符号:   方法 getAssignedCarpenters()
  位置: 类型为House的变量 house
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample5\src\FJC.java:132: 错误: 找不到符号
                house.getAssignedCarpenters().remove(hc);
                     ^
  符号:   方法 getAssignedCarpenters()
  位置: 类型为House的变量 house
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample5\src\FJC.java:133: 错误: 找不到符号
                if (house.getAssignedCarpenters().contains(hc)) {
                         ^
  符号:   方法 getAssignedCarpenters()
  位置: 类型为House的变量 house
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample5\src\FJC.java:134: 错误: 找不到符号
                    house.getAssignedCarpenters().remove(hc);
                         ^
  符号:   方法 getAssignedCarpenters()
  位置: 类型为House的变量 house
7 个错误
=== END COMPILE LOG ===*/
