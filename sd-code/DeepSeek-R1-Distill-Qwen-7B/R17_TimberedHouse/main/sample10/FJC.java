import java.util.ArrayList;
import java.util.List;

 class House {
    private final int hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> assignedCarpenters;

public House() {
        this.assignedCarpenters = new ArrayList<>();
    }
    public House(int hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.assignedCarpenters = new ArrayList<>();
    }

    public int getHid() { return hid; }
    public int getRooms() { return rooms; }
    public int getFloors() { return floors; }
    public int getLogs() { return logs; }
    public int getBricks() { return bricks; }
    public int getNails() { return nails; }
    public List<Carpenter> getAssignedCarpenters() { return assignedCarpenters; }
    public void setHid(int hid) { this.hid = hid; }
    public void setRooms(int rooms) { this.rooms = rooms; }
    public void setFloors(int floors) { this.floors = floors; }
    public void setLogs(int logs) { this.logs = logs; }
    public void setBricks(int bricks) { this.bricks = bricks; }
    public void setNails(int nails) { this.nails = nails; }
    public void setAssignedCarpenters(List<Carpenter> assignedCarpenters) { this.assignedCarpenters = assignedCarpenters; }
}

 class Carpenter {
    private final int cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;

public Carpenter() {
        this.assignedHouse = null;
    }
    public Carpenter(int cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.assignedHouse = null;
    }

    public int getCid() { return cid; }
    public String getName() { return name; }
    public double getHourlyWage() { return hourlyWage; }
    public House getAssignedHouse() { return assignedHouse; }
    public void setCid(int cid) { this.cid = cid; }
    public void setName(String name) { this.name = name; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public void setAssignedHouse(House assignedHouse) { this.assignedHouse = assignedHouse; }
}

 class System {
    private List<House> houses = new ArrayList<>();
    private List<Carpenter> carpenters = new ArrayList<>();

public System() {
    }
    public boolean createTimberHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false;
        }
        House house = new House(hid: 0, rooms, floors, logs, bricks, nails);
        house.setAssignedCarpenters(new ArrayList<>());
        houses.add(house);
        return true;
    }

    public boolean addCarpenter(Carpenter carpenter) {
        for (House house : houses) {
            if (!house.getAssignedCarpenters().contains(carpenter)) {
                house.getAssignedCarpenters().add(carpenter);
                return true;
            }
        }
        return false;
    }

    public boolean removeCarpenter(House house, Carpenter carpenter) {
        if (!house.getAssignedCarpenters().contains(carpenter)) {
            return false;
        }
        house.getAssignedCarpenters().remove(carpenter);
        return true;
    }

    public boolean addBuildingMaterial(House house, String materialType, int count) {
        switch (materialType) {
            case "logs":
                house.setLogs(house.getLogs() + count);
                break;
            case "bricks":
                house.setBricks(house.getBricks() + count);
                break;
            case "nails":
                house.setNails(house.getNails() + count);
                break;
            default:
                return false;
        }
        if (!isValidLogs(house.getLogs())) {
            return false;
        }
        if (!isValidBricks(house.getBricks())) {
            return false;
        }
        if (!isValidNails(house.getNails())) {
            return false;
        }
        return true;
    }

    public boolean removeBuildingMaterial(House house, String materialType, int count) {
        switch (materialType) {
            case "logs":
                house.setLogs(house.getLogs() - count);
                break;
            case "bricks":
                house.setBricks(house.getBricks() - count);
                break;
            case "nails":
                house.setNails(house.getNails() - count);
                break;
            default:
                return false;
        }
        if (!isValidLogs(house.getLogs())) {
            return false;
        }
        if (!isValidBricks(house.getBricks())) {
            return false;
        }
        if (!isValidNails(house.getNails())) {
            return false;
        }
        return true;
    }

    private boolean isValidLogs(int logs) {
        return logs >= 5 && logs <= 10;
    }

    private boolean isValidBricks(int bricks) {
        return bricks >= 200 && bricks <= 400;
    }

    private boolean isValidNails(int nails) {
        return nails >= 1000 && nails <= 2000;
    }

    public double calculateDailyLabourCost(House house) {
        double totalWage = 0;
        for (Carpenter carpenter : house.getAssignedCarpenters()) {
            totalWage += carpenter.getHourlyWage();
        }
        totalWage *= 8;
        return Math.round(totalWage * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:58:30
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample10\src\FJC.java:70: 错误: 需要')'或','
        House house = new House(hid: 0, rooms, floors, logs, bricks, nails);
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample10\src\FJC.java:70: 错误: 不是语句
        House house = new House(hid: 0, rooms, floors, logs, bricks, nails);
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample10\src\FJC.java:70: 错误: 需要';'
        House house = new House(hid: 0, rooms, floors, logs, bricks, nails);
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample10\src\FJC.java:70: 错误: 不是语句
        House house = new House(hid: 0, rooms, floors, logs, bricks, nails);
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample10\src\FJC.java:70: 错误: 需要';'
        House house = new House(hid: 0, rooms, floors, logs, bricks, nails);
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample10\src\FJC.java:70: 错误: 不是语句
        House house = new House(hid: 0, rooms, floors, logs, bricks, nails);
                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample10\src\FJC.java:70: 错误: 需要';'
        House house = new House(hid: 0, rooms, floors, logs, bricks, nails);
                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample10\src\FJC.java:70: 错误: 不是语句
        House house = new House(hid: 0, rooms, floors, logs, bricks, nails);
                                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample10\src\FJC.java:70: 错误: 需要';'
        House house = new House(hid: 0, rooms, floors, logs, bricks, nails);
                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample10\src\FJC.java:70: 错误: 不是语句
        House house = new House(hid: 0, rooms, floors, logs, bricks, nails);
                                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample10\src\FJC.java:70: 错误: 需要';'
        House house = new House(hid: 0, rooms, floors, logs, bricks, nails);
                                                                          ^
11 个错误
=== END COMPILE LOG ===*/
