import java.util.*;

class TimberHouse {
    private final String cid;
    private final Map<String, Carpenter> cidToCarpenterMap;
    private final Set<String> assignedCarpenters;
    private final int rooms;
    private final int floors;
    private final int logs;
    private final int bricks;
    private final int nails;

public TimberHouse() {
    }
    public String getHid() {
        return cid;
    }

    public void setHid(String cid) {
        this.cid = cid;
    }

    public boolean createTimberHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false;
        }
        return true;
    }

    public boolean addLogs(int delta) {
        this.logs += delta;
        if (this.logs < 5 || this.logs > 10) {
            return false;
        }
        return true;
    }

    public boolean addBricks(int delta) {
        this.bricks += delta;
        if (this.bricks < 200 || this.bricks > 400) {
            return false;
        }
        return true;
    }

    public boolean addNails(int delta) {
        this.nails += delta;
        if (this.nails < 1000 || this.nails > 2000) {
            return false;
        }
        return true;
    }

    public double getDailyLabourCost() {
        double sum = 0.0;
        for (String cid : this cidToCarpenterMap.keySet()) {
            Carpenter carpenter = this.carpenterCidMap.get(cid);
            if (carpenter != null) {
                sum += carpenter.getHourlyWage();
            }
        }
        sum *= 8;
        sum = Math.round(sum * 100.0) / 100.0;
        return sum;
    }
}

class Carpenter {
    private final String cid;
    private final String name;
    private final double hourlyWage;
    private final Set<TimberHouse> assignedHouses;

public Carpenter() {
    }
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

    public Set<TimberHouse> getAssignedHouses() {
        return assignedHouses;
    }

    public boolean addCarpenterToHouse(TimberHouse house) {
        if (house.getCarpenterCidMap().contains(this.cid)) {
            return false;
        }
        house.getCarpenterCidMap().put(this.cid, this);
        return true;
    }

    public boolean removeCarpenterFromHouse(TimberHouse house) {
        if (!house.getCarpenterCidMap().contains(this.cid)) {
            return false;
        }
        house.getCarpenterCidMap().remove(this.cid);
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:58:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample6\src\FJC.java:54: 错误: 需要')'
        for (String cid : this cidToCarpenterMap.keySet()) {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample6\src\FJC.java:54: 错误: 需要';'
        for (String cid : this cidToCarpenterMap.keySet()) {
                                                         ^
2 个错误
=== END COMPILE LOG ===*/
