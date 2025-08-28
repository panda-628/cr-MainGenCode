package com.example; // Replace with appropriate package

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a timbered house with specific material counts and assigned carpenters.
 */
 class TimberHouse {
    private final int hid;
    private final int rooms;
    private final int floors;
    private final int logs;
    private final int bricks;
    private final int nails;
    private final List<Integer> assignedCarpenters;

    /**
     * Constructs a new timber house.
     */
public TimberHouse() {
        this.assignedCarpenters = new ArrayList<>();
    }
    public TimberHouse(int rooms, int floors, int logs, int bricks, int nails) {
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.assignedCarpenters = new ArrayList<>();
    }

    /**
     * Adds a carpenter to the house.
     */
    public boolean addCarpenterToHouse(int cid) {
        for (int c : assignedCarpenters) {
            if (c == cid) {
                return false;
            }
        }
        assignedCarpenters.add(cid);
        return true;
    }

    /**
     * Removes a carpenter from the house.
     */
    public boolean removeCarpenterFromHouse(int cid) {
        if (assignedCarpenters.remove(cid) != null) {
            return true;
        }
        return false;
    }

    /**
     * Adds building material to the house.
     */
    public boolean addLogs(int quantity) {
        try {
            logs += quantity;
            if (logs < 5 || logs > 10) {
                return false;
            }
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * Removes building material from the house.
     */
    public boolean removeLogs(int quantity) {
        try {
            logs -= quantity;
            if (logs < 5) {
                return false;
            }
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * Adds building material to the house.
     */
    public boolean addBricks(int quantity) {
        try {
            bricks += quantity;
            if (bricks < 200 || bricks > 400) {
                return false;
            }
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * Removes building material from the house.
     */
    public boolean removeBricks(int quantity) {
        try {
            bricks -= quantity;
            if (bricks < 200) {
                return false;
            }
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * Adds building material to the house.
     */
    public boolean addNails(int quantity) {
        try {
            nails += quantity;
            if (nails < 1000 || nails > 2000) {
                return false;
            }
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * Removes building material from the house.
     */
    public boolean removeNails(int quantity) {
        try {
            nails -= quantity;
            if (nails < 1000) {
                return false;
            }
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * Retrieves the daily labor cost of the house.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0;
        for (int cid : assignedCarpenters) {
            totalWage += Carpenters.getHourlyWage(cid);
        }
        return Math.round(totalWage * 8.0) / 10.0;
    }

    /**
     * Retrieves the hid of the house.
     */
    public int getHid() {
        return hid;
    }

    /**
     * Sets the hid of the house.
     */
    public void setHid(int hid) {
        this.hid = hid;
    }

    /**
     * Retrieves the number of rooms in the house.
     */
    public int getRooms() {
        return rooms;
    }

    /**
     * Sets the number of rooms in the house.
     */
    public void setRooms(int rooms) {
        this.rooms = rooms;
    }

    /**
     * Retrieves the number of floors in the house.
     */
    public int getFloors() {
        return floors;
    }

    /**
     * Sets the number of floors in the house.
     */
    public void setFloors(int floors) {
        this.floors = floors;
    }

    /**
     * Retrieves the number of logs in the house.
     */
    public int getLogs() {
        return logs;
    }

    /**
     * Sets the number of logs in the house.
     */
    public void setLogs(int logs) {
        this.logs = logs;
    }

    /**
     * Retrieves the number of bricks in the house.
     */
    public int getBricks() {
        return bricks;
    }

    /**
     * Sets the number of bricks in the house.
     */
    public void setBricks(int bricks) {
        this.bricks = bricks;
    }

    /**
     * Retrieves the number of nails in the house.
     */
    public int getNails() {
        return nails;
    }

    /**
     * Sets the number of nails in the house.
     */
    public void setNails(int nails) {
        this.nails = nails;
    }

    /**
     * Retrieves the assigned carpenters in the house.
     */
    public List<Integer> getAssignedCarpenters() {
        return assignedCarpenters;
    }

    /**
     * Sets the assigned carpenters in the house.
     */
    public void setAssignedCarpenters(List<Integer> assignedCarpenters) {
        this.assignedCarpenters = assignedCarpenters;
    }
}

/**
 * Represents a carpenter with a unique cid, name, and hourly wage.
 */
 class Carpenters {
    private final int cid;
    private final String name;
    private final double hourlyWage;

    /**
     * Constructs a carpenter with the given cid, name, and hourly wage.
     */
public Carpenters() {
    }
    public Carpenters(int cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

    /**
     * Retrieves the cid of the carpenter.
     */
    public int getCid() {
        return cid;
    }

    /**
     * Sets the cid of the carpenter.
     */
    public void setCid(int cid) {
        this.cid = cid;
    }

    /**
     * Retrieves the name of the carpenter.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the carpenter.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the hourly wage of the carpenter.
     */
    public double getHourlyWage() {
        return hourlyWage;
    }

    /**
     * Sets the hourly wage of the carpenter.
     */
    public void setHourlyWage(double hourlyWage) {
        this.hourlyWage = hourlyWage;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:57:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample8\src\FJC.java:58: 错误: 无法为 final 变量 logs 分配值
            logs += quantity;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample8\src\FJC.java:73: 错误: 无法为 final 变量 logs 分配值
            logs -= quantity;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample8\src\FJC.java:88: 错误: 无法为 final 变量 bricks 分配值
            bricks += quantity;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample8\src\FJC.java:103: 错误: 无法为 final 变量 bricks 分配值
            bricks -= quantity;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample8\src\FJC.java:118: 错误: 无法为 final 变量 nails 分配值
            nails += quantity;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample8\src\FJC.java:133: 错误: 无法为 final 变量 nails 分配值
            nails -= quantity;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample8\src\FJC.java:149: 错误: 无法将类 Carpenters中的方法 getHourlyWage应用到给定类型;
            totalWage += Carpenters.getHourlyWage(cid);
                                   ^
  需要: 没有参数
  找到:    int
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample8\src\FJC.java:165: 错误: 无法为 final 变量 hid 分配值
        this.hid = hid;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample8\src\FJC.java:179: 错误: 无法为 final 变量 rooms 分配值
        this.rooms = rooms;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample8\src\FJC.java:193: 错误: 无法为 final 变量 floors 分配值
        this.floors = floors;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample8\src\FJC.java:207: 错误: 无法为 final 变量 logs 分配值
        this.logs = logs;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample8\src\FJC.java:221: 错误: 无法为 final 变量 bricks 分配值
        this.bricks = bricks;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample8\src\FJC.java:235: 错误: 无法为 final 变量 nails 分配值
        this.nails = nails;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample8\src\FJC.java:249: 错误: 无法为 final 变量 assignedCarpenters 分配值
        this.assignedCarpenters = assignedCarpenters;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample8\src\FJC.java:281: 错误: 无法为 final 变量 cid 分配值
        this.cid = cid;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample8\src\FJC.java:295: 错误: 无法为 final 变量 name 分配值
        this.name = name;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample8\src\FJC.java:309: 错误: 无法为 final 变量 hourlyWage 分配值
        this.hourlyWage = hourlyWage;
            ^
17 个错误
=== END COMPILE LOG ===*/
