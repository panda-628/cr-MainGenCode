import java.util.HashSet;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;

 class House {
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private Set<Integer> assignedCarpenters;
    private Map<Integer, Double> hourlyWages;

public House() {
        this.assignedCarpenters = new HashSet<>();
        this.hourlyWages = new HashMap<>();
    }
    public House(int rooms, int floors, int logs, int bricks, int nails) {
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.assignedCarpenters = new HashSet<>();
        this.hourlyWages = new HashMap<>();
        // Validate logs, bricks, nails
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return null;
        }
    }

    public static House createHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return null;
        }
        return new House();
    }

    public boolean addLogs(int amount) {
        this.logs += amount;
        if (5 <= this.logs && this.logs <= 10) {
            return true;
        } else {
            return false;
        }
    }

    public boolean addBricks(int amount) {
        this.bricks += amount;
        if (200 <= this.bricks && this.bricks <= 400) {
            return true;
        } else {
            return false;
        }
    }

    public boolean addNails(int amount) {
        this.nails += amount;
        if (1000 <= this.nails && this.nails <= 2000) {
            return true;
        } else {
            return false;
        }
    }

    public boolean addCarpenter(int cid, double hourlyWage) {
        if (!hourlyWages.containsKey(cid)) {
            hourlyWages.put(cid, hourlyWage);
            assignedCarpenters.add(cid);
            return true;
        } else {
            return false;
        }
    }

    public boolean removeCarpenter(int cid) {
        if (assignedCarpenters.contains(cid)) {
            assignedCarpenters.remove(cid);
            if (hourlyWages.containsKey(cid)) {
                hourlyWages.remove(cid);
            }
            return true;
        } else {
            return false;
        }
    }

    public double calculateDailyLabourCost() {
        double total = 0;
        for (Double wage : hourlyWages.values()) {
            total += wage;
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public int getRooms() {
        return rooms;
    }

    public int getFloors() {
        return floors;
    }

    public int getLogs() {
        return logs;
    }

    public int getBricks() {
        return bricks;
    }

    public int getNails() {
        return nails;
    }

    public Set<Integer> getAssignedCarpenters() {
        return assignedCarpenters;
    }

    public Map<Integer, Double> getHourlyWages() {
        return hourlyWages;
    }
}

 class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;

public Carpenter() {
    }
    public Carpenter(int cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

    public boolean isCarpenterAvailable() {
        return !getAssignedCarpenters().contains(cid);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:58:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample7\src\FJC.java:25: 错误: 不兼容的类型: 意外的返回值
            return null;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample7\src\FJC.java:33: 错误: 无法将类 House中的构造器 House应用到给定类型;
        return new House();
               ^
  需要: int,int,int,int,int
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample7\src\FJC.java:134: 错误: 找不到符号
        return !getAssignedCarpenters().contains(cid);
                ^
  符号:   方法 getAssignedCarpenters()
  位置: 类 Carpenter
3 个错误
=== END COMPILE LOG ===*/
