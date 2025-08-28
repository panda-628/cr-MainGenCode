import java.util.HashSet;
import java.util.Set;

 class House {
    private final int hid;
    private final int rooms;
    private final int floors;
    private final int logs;
    private final int bricks;
    private final int nails;
    private final Set<Integer> assignedCarpenters;

public House() {
        this.assignedCarpenters = new HashSet<>();
    }
    public House(int rooms, int floors, int logs, int bricks, int nails) {
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.assignedCarpenters = new HashSet<>();
        if (logs < 5 || logs > 10) {
            return false;
        }
        if (bricks < 200 || bricks > 400) {
            return false;
        }
        if (nails < 1000 || nails > 2000) {
            return false;
        }
        if (assignedCarpenters.isEmpty()) {
            return false;
        }
        return true;
    }

    public boolean addCarpenter(int cid) {
        if (assignedCarpenters.contains(cid)) {
            return false;
        }
        assignedCarpenters.add(cid);
        return true;
    }

    public boolean removeCarpenter(int cid) {
        if (!assignedCarpenters.contains(cid)) {
            return false;
        }
        assignedCarpenters.remove(cid);
        return true;
    }

    public boolean addLogs(int count) {
        int newLogs = logs + count;
        if (newLogs < 5 || newLogs > 10) {
            return false;
        }
        logs = newLogs;
        return true;
    }

    public boolean removeLogs(int count) {
        int newLogs = logs - count;
        if (newLogs < 5 || newLogs > 10) {
            return false;
        }
        logs = newLogs;
        return true;
    }

    public boolean addBricks(int count) {
        int newBricks = bricks + count;
        if (newBricks < 200 || newBricks > 400) {
            return false;
        }
        bricks = newBricks;
        return true;
    }

    public boolean removeBricks(int count) {
        int newBricks = bricks - count;
        if (newBricks < 200 || newBricks > 400) {
            return false;
        }
        bricks = newBricks;
        return true;
    }

    public boolean addNails(int count) {
        int newNails = nails + count;
        if (newNails < 1000 || newNails > 2000) {
            return false;
        }
        nails = newNails;
        return true;
    }

    public boolean removeNails(int count) {
        int newNails = nails - count;
        if (newNails < 1000 || newNails > 2000) {
            return false;
        }
        nails = newNails;
        return true;
    }

    public double calculateDailyLabourCost() {
        double total = 0;
        for (int cid : assignedCarpenters) {
            total += carpenters.get(carpenters.find(cid)).getHourlyWage;
        }
        total *= 8;
        return Math.round(total * 100.0) / 100.0;
    }
}

 class Carpenter {
    private final String name;
    private final int cid;
    private final double hourlyWage;

public Carpenter() {
    }
    public Carpenter(String name, int cid, double hourlyWage) {
        this.name = name;
        this.cid = cid;
        this.hourlyWage = hourlyWage;
    }

    public String getName() {
        return name;
    }

    public int getCid() {
        return cid;
    }

    public double getHourlyWage() {
        return hourlyWage;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:57:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample1\src\FJC.java:21: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample1\src\FJC.java:24: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample1\src\FJC.java:27: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample1\src\FJC.java:30: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample1\src\FJC.java:32: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample1\src\FJC.java:56: 错误: 无法为 final 变量 logs 分配值
        logs = newLogs;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample1\src\FJC.java:65: 错误: 无法为 final 变量 logs 分配值
        logs = newLogs;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample1\src\FJC.java:74: 错误: 无法为 final 变量 bricks 分配值
        bricks = newBricks;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample1\src\FJC.java:83: 错误: 无法为 final 变量 bricks 分配值
        bricks = newBricks;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample1\src\FJC.java:92: 错误: 无法为 final 变量 nails 分配值
        nails = newNails;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample1\src\FJC.java:101: 错误: 无法为 final 变量 nails 分配值
        nails = newNails;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample1\src\FJC.java:108: 错误: 找不到符号
            total += carpenters.get(carpenters.find(cid)).getHourlyWage;
                     ^
  符号:   变量 carpenters
  位置: 类 House
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample1\src\FJC.java:108: 错误: 找不到符号
            total += carpenters.get(carpenters.find(cid)).getHourlyWage;
                                    ^
  符号:   变量 carpenters
  位置: 类 House
13 个错误
=== END COMPILE LOG ===*/
