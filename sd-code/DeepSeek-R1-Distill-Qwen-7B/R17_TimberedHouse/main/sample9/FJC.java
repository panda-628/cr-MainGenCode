import java.util.ArrayList;
import java.util.List;

 class House {
    private int hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> assignedCarpenters;

public House() {
        this.assignedCarpenters = new ArrayList<>();
    }
    public House(int rooms, int floors, int logs, int bricks, int nails) {
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.assignedCarpenters = new ArrayList<>();
        if (!validateMaterialCounts()) {
            return;
        }
    }

    public static boolean createHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false;
        }
        House house = new House(rooms, floors, logs, bricks, nails);
        return true;
    }

    public boolean addCarpenter(Carpenter carpenter) {
        if (this.assignedCarpenters.contains(carpenter)) {
            return false;
        }
        this.assignedCarpenters.add(carpenter);
        return true;
    }

    public boolean removeCarpenter(Carpenter carpenter) {
        this.assignedCarpenters.remove(carpenter);
        return true;
    }

    public boolean addLogs(int count) {
        if (count <= 0) {
            return false;
        }
        this.logs += count;
        if (this.logs < 5 || this.logs > 10) {
            return false;
        }
        return true;
    }

    public boolean removeLogs(int count) {
        if (count <= 0 || count > this.logs) {
            return false;
        }
        this.logs -= count;
        if (this.logs < 5) {
            return false;
        }
        return true;
    }

    public boolean addBricks(int count) {
        if (count <= 0) {
            return false;
        }
        this.bricks += count;
        if (this.bricks < 200 || this.bricks > 400) {
            return false;
        }
        return true;
    }

    public boolean removeBricks(int count) {
        if (count <= 0 || count > this.bricks) {
            return false;
        }
        this.bricks -= count;
        if (this.bricks < 200) {
            return false;
        }
        return true;
    }

    public boolean addNails(int count) {
        if (count <= 0) {
            return false;
        }
        this.nails += count;
        if (this.nails < 1000 || this.nails > 2000) {
            return false;
        }
        return true;
    }

    public boolean removeNails(int count) {
        if (count <= 0 || count > this.nails) {
            return false;
        }
        this.nails -= count;
        if (this.nails < 1000) {
            return false;
        }
        return true;
    }

    public double dailyLabourCost() {
        double total = 0;
        for (Carpenter carpenter : this.assignedCarpenters) {
            total += carpenter.getHourlyWage();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    // Other necessary helper methods and constants would go here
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

    public boolean addToHouse(House house) {
        return house.addCarpenter(this);
    }

    public boolean removeFromHouse(House house) {
        return house.removeCarpenter(this);
    }

    // Other necessary helper methods and constants would go here
}

 class BuildingMaterials {
    private int logs;
    private int bricks;
    private int nails;

public BuildingMaterials() {
    }
    public BuildingMaterials(int logs, int bricks, int nails) {
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
    }

    public boolean addLog(int count) {
        if (count <= 0) {
            return false;
        }
        this.logs += count;
        if (this.logs < 5 || this.logs > 10) {
            return false;
        }
        return true;
    }

    public boolean addBrick(int count) {
        if (count <= 0) {
            return false;
        }
        this.bricks += count;
        if (this.bricks < 200 || this.bricks > 400) {
            return false;
        }
        return true;
    }

    public boolean addNail(int count) {
        if (count <= 0) {
            return false;
        }
        this.nails += count;
        if (this.nails < 1000 || this.nails > 2000) {
            return false;
        }
        return true;
    }

    public boolean removeLog(int count) {
        if (count <= 0 || count > this.logs) {
            return false;
        }
        this.logs -= count;
        if (this.logs < 5) {
            return false;
        }
        return true;
    }

    public boolean removeBrick(int count) {
        if (count <= 0 || count > this.bricks) {
            return false;
        }
        this.bricks -= count;
        if (this.bricks < 200) {
            return false;
        }
        return true;
    }

    public boolean removeNail(int count) {
        if (count <= 0 || count > this.nails) {
            return false;
        }
        this.nails -= count;
        if (this.nails < 1000) {
            return false;
        }
        return true;
    }

    // Other necessary helper methods and constants would go here
}
/*=== COMPILE LOG ===
2025-06-29 17:57:47
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample9\src\FJC.java:20: 错误: 找不到符号
        if (!validateMaterialCounts()) {
             ^
  符号:   方法 validateMaterialCounts()
  位置: 类 House
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample9\src\FJC.java:115: 错误: 找不到符号
            total += carpenter.getHourlyWage();
                              ^
  符号:   方法 getHourlyWage()
  位置: 类型为Carpenter的变量 carpenter
2 个错误
=== END COMPILE LOG ===*/
