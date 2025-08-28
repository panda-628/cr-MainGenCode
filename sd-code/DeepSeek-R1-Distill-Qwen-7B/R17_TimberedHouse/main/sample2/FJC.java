import java.util.HashSet;
import java.util.Set;

 class House {
    private final String hid;
    private final int rooms;
    private final int floors;
    private final int logs;
    private final int bricks;
    private final int nails;
    private final Set<Carpenter> assignedCarpenters;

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

    public String getHid() { return hid; }
    public void setHid(String hid) { this.hid = hid; }
    public String getRooms() { return rooms; }
    public void setRooms(int rooms) { this.rooms = rooms; }
    public String getFloors() { return floors; }
    public void setFloors(int floors) { this.floors = floors; }
    public String getLogs() { return logs; }
    public void setLogs(int logs) { this.logs = logs; }
    public String getBricks() { return bricks; }
    public void setBricks(int bricks) { this.bricks = bricks; }
    public String getNails() { return nails; }
    public void setNails(int nails) { this.nails = nails; }
    public Set<Carpenter> getAssignedCarpenters() { return assignedCarpenters; }

    public boolean createTimberHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (rooms < 1 || rooms > 10) return false;
        if (floors < 1 || floors > 10) return false;
        if (logs < 5 || logs > 10) return false;
        if (bricks < 200 || bricks > 400) return false;
        if (nails < 1000 || nails > 2000) return false;
        return true;
    }

    public boolean addCarpenterToHouse(Carpenter carpenter) {
        if (assignedCarpenters.contains(carpenter)) {
            return false;
        }
        assignedCarpenters.add(carpenter);
        return true;
    }

    public boolean removeCarpenterFromHouse(Carpenter carpenter) {
        return assignedCarpenters.remove(carpenter);
    }

    public boolean addRemoveBuildingMaterials(int newLogs, int newBricks, int newNails) {
        if (newLogs < 5 || newLogs > 10 || newBricks < 200 || newBricks > 400 || newNails < 1000 || newNails > 2000) {
            return false;
        }
        logs = newLogs;
        bricks = newBricks;
        nails = newNails;
        return true;
    }

    public double calculateDailyLabourCost() {
        double total = 0;
        for (Carpenter carpenter : assignedCarpenters) {
            total += carpenter.getHourlyWage();
        }
        total *= 8;
        return Math.round(total * 100.0) / 100.0;
    }
}

 class Carpenter {
    private final String cid;
    private final String name;
    private final double hourlyWage;

public Carpenter() {
    }
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Carpenter)) return false;
        return cid.equals(((Carpenter) obj).cid) &&
               name.equals(((Carpenter) obj).name) &&
               hourlyWage.equals(((Carpenter) obj).hourlyWage);
    }

    @Override
    public int hashCode() {
        return cid.hashCode() ^ name.hashCode() ^ (int) (hourlyWage * 1000);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:57:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample2\src\FJC.java:24: 错误: 无法为 final 变量 hid 分配值
    public void setHid(String hid) { this.hid = hid; }
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample2\src\FJC.java:25: 错误: 不兼容的类型: int无法转换为String
    public String getRooms() { return rooms; }
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample2\src\FJC.java:26: 错误: 无法为 final 变量 rooms 分配值
    public void setRooms(int rooms) { this.rooms = rooms; }
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample2\src\FJC.java:27: 错误: 不兼容的类型: int无法转换为String
    public String getFloors() { return floors; }
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample2\src\FJC.java:28: 错误: 无法为 final 变量 floors 分配值
    public void setFloors(int floors) { this.floors = floors; }
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample2\src\FJC.java:29: 错误: 不兼容的类型: int无法转换为String
    public String getLogs() { return logs; }
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample2\src\FJC.java:30: 错误: 无法为 final 变量 logs 分配值
    public void setLogs(int logs) { this.logs = logs; }
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample2\src\FJC.java:31: 错误: 不兼容的类型: int无法转换为String
    public String getBricks() { return bricks; }
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample2\src\FJC.java:32: 错误: 无法为 final 变量 bricks 分配值
    public void setBricks(int bricks) { this.bricks = bricks; }
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample2\src\FJC.java:33: 错误: 不兼容的类型: int无法转换为String
    public String getNails() { return nails; }
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample2\src\FJC.java:34: 错误: 无法为 final 变量 nails 分配值
    public void setNails(int nails) { this.nails = nails; }
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample2\src\FJC.java:62: 错误: 无法为 final 变量 logs 分配值
        logs = newLogs;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample2\src\FJC.java:63: 错误: 无法为 final 变量 bricks 分配值
        bricks = newBricks;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample2\src\FJC.java:64: 错误: 无法为 final 变量 nails 分配值
        nails = newNails;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample2\src\FJC.java:71: 错误: 找不到符号
            total += carpenter.getHourlyWage();
                              ^
  符号:   方法 getHourlyWage()
  位置: 类型为Carpenter的变量 carpenter
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample2\src\FJC.java:95: 错误: 无法取消引用double
               hourlyWage.equals(((Carpenter) obj).hourlyWage);
                         ^
16 个错误
=== END COMPILE LOG ===*/
