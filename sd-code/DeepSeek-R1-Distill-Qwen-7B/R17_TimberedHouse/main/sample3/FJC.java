import java.util.ArrayList;
import java.util.List;

 class House {
    private String hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;

public House() {
    }
    public House(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
    }

    public String getHid() {
        return hid;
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

    public boolean createHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (rooms < 5 || rooms > 10 || 
            floors < 1 || 
            logs < 5 || logs > 10 || 
            bricks < 200 || bricks > 400 || 
            nails < 1000 || nails > 2000) {
            return false;
        }
        return true;
    }

    public boolean addLogs(int amount) {
        int newLogs = logs + amount;
        if (newLogs < 5 || newLogs > 10) {
            return false;
        }
        logs = newLogs;
        return true;
    }

    public boolean removeLogs(int amount) {
        int newLogs = logs - amount;
        if (newLogs < 0) {
            return false;
        }
        logs = newLogs;
        return true;
    }

    public boolean addBricks(int amount) {
        int newBricks = bricks + amount;
        if (newBricks < 200 || newBricks > 400) {
            return false;
        }
        bricks = newBricks;
        return true;
    }

    public boolean removeBricks(int amount) {
        int newBricks = bricks - amount;
        if (newBricks < 0) {
            return false;
        }
        bricks = newBricks;
        return true;
    }

    public boolean addNails(int amount) {
        int newNails = nails + amount;
        if (newNails < 1000 || newNails > 2000) {
            return false;
        }
        nails = newNails;
        return true;
    }

    public boolean removeNails(int amount) {
        int newNails = nails - amount;
        if (newNails < 0) {
            return false;
        }
        nails = newNails;
        return true;
    }

    public double dailyLabourCost() {
        double total = 0;
        for (Carpenter c : assignedCarpenters) {
            total += c.getHourlyWage();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public List<Carpenter> getAssignedCarpenters() {
        return assignedCarpenters;
    }
}

class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;

public Carpenter() {
    }
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

    public String getCid() {
        return cid;
    }

    public String getName() {
        return name;
    }

    public double getHourlyWage() {
        return hourlyWage;
    }

    public boolean equals(String other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        return cid.equals(other.getCid()) && name.equals(other.getName()) && getHourlyWage().equals(other.getHourlyWage());
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHourlyWage(double wage) {
        this.hourlyWage = wage;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:58:06
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample3\src\FJC.java:112: 错误: 找不到符号
        for (Carpenter c : assignedCarpenters) {
                           ^
  符号:   变量 assignedCarpenters
  位置: 类 House
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample3\src\FJC.java:119: 错误: 找不到符号
        return assignedCarpenters;
               ^
  符号:   变量 assignedCarpenters
  位置: 类 House
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample3\src\FJC.java:147: 错误: 不可比较的类型: Carpenter和String
        if (this == other) return true;
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample3\src\FJC.java:148: 错误: 不可比较的类型: Class<CAP#1>和Class<CAP#2>
        if (other == null || getClass() != other.getClass()) return false;
                                        ^
  其中, CAP#1,CAP#2是新类型变量:
    CAP#1从? extends Carpenter的捕获扩展Carpenter
    CAP#2从? extends String的捕获扩展String
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample3\src\FJC.java:149: 错误: 找不到符号
        return cid.equals(other.getCid()) && name.equals(other.getName()) && getHourlyWage().equals(other.getHourlyWage());
                               ^
  符号:   方法 getCid()
  位置: 类型为String的变量 other
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample3\src\FJC.java:149: 错误: 找不到符号
        return cid.equals(other.getCid()) && name.equals(other.getName()) && getHourlyWage().equals(other.getHourlyWage());
                                                              ^
  符号:   方法 getName()
  位置: 类型为String的变量 other
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample3\src\FJC.java:149: 错误: 无法取消引用double
        return cid.equals(other.getCid()) && name.equals(other.getName()) && getHourlyWage().equals(other.getHourlyWage());
                                                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample3\src\FJC.java:149: 错误: 找不到符号
        return cid.equals(other.getCid()) && name.equals(other.getName()) && getHourlyWage().equals(other.getHourlyWage());
                                                                                                         ^
  符号:   方法 getHourlyWage()
  位置: 类型为String的变量 other
8 个错误
=== END COMPILE LOG ===*/
