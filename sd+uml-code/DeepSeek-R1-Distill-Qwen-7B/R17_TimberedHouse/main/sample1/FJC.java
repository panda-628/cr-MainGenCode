import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

 interface BuildingMaterial {
    // No abstract methods; interfaces are only for method declarations
}

public abstract class Tool {
    public abstract void doSomething();
    public abstract void doSomethingElse();
}

 class Hammer extends Tool {
    public void doSomething() { // e.g., using a hammer
        // Implementation specific to hammer
    }
    public void doSomethingElse() { // e.g., driving a nail
        // Implementation specific to hammer
    }
}

 class Saw extends Tool {
    public void doSomething() { // e.g., using a saw
        // Implementation specific to saw
    }
    public void doSomethingElse() { // e.g., cutting wood
        // Implementation specific to saw
    }
}

 class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;

    public String getCid() { return cid; }
    public String getName() { return name; }
    public double getHourlyWage() { return hourlyWage; }
    public House getAssignedHouse() { return assignedHouse; }

    public void setCid(String cid) { this.cid = cid; }
    public void setName(String name) { this.name = name; }
    public void setHourlyWage(double wage) { this.hourlyWage = wage; }
    public void setAssignedHouse(House assignedHouse) { this.assignedHouse = assignedHouse; }
}

 class Log extends BuildingMaterial {
    private final String log;

    public Log(String log) {
        this.log = log;
    }

    public String getLog() { return log; }
    public String toString() { return "Log"; }
}

 class Brick extends BuildingMaterial {
    private final String brick;

    public Brick(String brick) {
        this.brick = brick;
    }

    public String getBrick() { return brick; }
    public String toString() { return "Brick"; }
}

 class Nail extends BuildingMaterial {
    private final String nail;

    public Nail(String nail) {
        this.nail = nail;
    }

    public String getNail() { return nail; }
    public String toString() { return "Nail"; }
}

 class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private List<Log> logs;
    private List<Brick> bricks;
    private List<Nail> nails;
    private List<Carpenter> carpenters;

    public House(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        this.hid = hid;
        this.numberOfRooms = rooms;
        this.numberOfFloors = floors;
        this.logs = new ArrayList<>(Collections.nCopies(logCnt, Log::new));
        this.bricks = new ArrayList<>(Collections.nCopies(brickCnt, Brick::new));
        this.nails = new ArrayList<>(Collections.nCopies(nailCnt, Nail::new));
        this.carpenters = Collections.emptyList();
    }

    public String getHid() { return hid; }
    public int getNumberOfRooms() { return numberOfRooms; }
    public int getNumberOfFloors() { return numberOfFloors; }
    public List<Log> getLogs() { return logs; }
    public List<Brick> getBricks() { return bricks; }
    public List<Nail> getNails() { return nails; }
    public List<Carpenter> getCarpenters() { return carpenters; }

    public void setHid(String hid) { this.hid = hid; }
    public void setNumberOfRooms(int rooms) { this.numberOfRooms = rooms; }
    public void setNumberOfFloors(int floors) { this.numberOfFloors = floors; }
    public void setLogs(List<Log> logs) { this.logs = logs; }
    public void setBricks(List<Brick> bricks) { this.bricks = bricks; }
    public void setNails(List<Nail> nails) { this.nails = nails; }
    public void setCarpenters(List<Carpenter> carpenters) { this.carpenters = carpenters; }
}

public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
    if (rooms < 5 || rooms > 10 || floors < 200 || floors > 400 || logCnt < 5 || logCnt > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
        return false;
    }
    return new House(hid, rooms, floors, Collections.nCopies(logCnt, Log::new),
                     Collections.nCopies(brickCnt, Brick::new),
                     Collections.nCopies(nailCnt, Nail::new),
                     Collections.emptyList());
}

public boolean addCarpenter(Carpenter carpenter) {
    for (Carpenter existing : this.getCarpenters()) {
        if (existing.getCid().equals(carpenter.getCid())) {
            return false;
        }
    }
    this.getCarpenters().add(carpenter);
    return true;
}

public boolean removeCarpenter(String cid) {
    for (Carpenter existing : this.getCarpenters()) {
        if (existing.getCid().equals(cid)) {
            this.getCarpenters().remove(existing);
            return true;
        }
    }
    return false;
}

public boolean addMaterial(BuildingMaterial material, int delta) {
    if (material instanceof Log) {
        List<Log> logs = this.logs;
        if (delta > 0) {
            logs.add(new Log());
        } else if (delta < 0) {
            logs.remove((Log) material);
        }
        int newLogsCount = logs.size();
        if (newLogsCount < 5 || newLogsCount > 10) {
            return false;
        }
        return true;
    } else if (material instanceof Brick) {
        List<Brick> bricks = this.bricks;
        if (delta > 0) {
            bricks.add(new Brick());
        } else if (delta < 0) {
            bricks.remove((Brick) material);
        }
        int newBrickCount = bricks.size();
        if (newBrickCount < 200 || newBrickCount > 400) {
            return false;
        }
        return true;
    } else if (material instanceof Nail) {
        List<Nail> nails = this.nails;
        if (delta > 0) {
            nails.add(new Nail());
        } else if (delta < 0) {
            nails.remove((Nail) material);
        }
        int newNailCount = nails.size();
        if (newNailCount < 1000 || newNailCount > 2000) {
            return false;
        }
        return true;
    }
    return false;
}

public boolean removeMaterial(BuildingMaterial material, int delta) {
    if (material instanceof Log) {
        List<Log> logs = this.logs;
        if (delta < 0) {
            logs.remove((Log) material);
            int newLogsCount = logs.size();
            if (newLogsCount < 5 || newLogsCount > 10) {
                return false;
            }
            return true;
        } else {
            logs.add(new Log());
            int newLogsCount = logs.size();
            if (newLogsCount < 5 || newLogsCount > 10) {
                return false;
            }
            return true;
        }
    } else if (material instanceof Brick) {
        List<Brick> bricks = this.bricks;
        if (delta < 0) {
            bricks.remove((Brick) material);
            int newBrickCount = bricks.size();
            if (newBrickCount < 200 || newBrickCount > 400) {
                return false;
            }
            return true;
        } else {
            bricks.add(new Brick());
            int newBrickCount = bricks.size();
            if (newBrickCount < 200 || newBrickCount > 400) {
                return false;
            }
            return true;
        }
    } else if (material instanceof Nail) {
        List<Nail> nails = this.nails;
        if (delta < 0) {
            nails.remove((Nail) material);
            int newNailCount = nails.size();
            if (newNailCount < 1000 || newNailCount > 2000) {
                return false;
            }
            return true;
        } else {
            nails.add(new Nail());
            int newNailCount = nails.size();
            if (newNailCount < 1000 || newNailCount > 2000) {
                return false;
            }
            return true;
        }
    } else {
        return false;
    }
}

public double calculateDailyLabourCost() {
    double total = 0.0;
    for (Carpenter carpenter : this.getCarpenters()) {
        total += carpenter.getHourlyWage();
    }
    return Math.round(total * 100.0) / 100.0;
}