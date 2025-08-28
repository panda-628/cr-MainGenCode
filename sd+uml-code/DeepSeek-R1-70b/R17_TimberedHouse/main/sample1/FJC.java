// BuildingMaterial.java
abstract class BuildingMaterial {
}

// Log.java
class Log extends BuildingMaterial {
}

// Brick.java
class Brick extends BuildingMaterial {
}

// Nail.java
class Nail extends BuildingMaterial {
}

// Tool.java
abstract class Tool {
}

// Hammer.java
class Hammer extends Tool {
}

// Saw.java
class Saw extends Tool {
}

// Carpenter.java
class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private Hammer hammer;
    private Saw saw;

    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.assignedHouse = null;
        this.hammer = new Hammer();
        this.saw = new Saw();
    }

    public String getCid() {
        return cid;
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

    public House getAssignedHouse() {
        return assignedHouse;
    }

    public void setAssignedHouse(House assignedHouse) {
        this.assignedHouse = assignedHouse;
    }

    public Hammer getHammer() {
        return hammer;
    }

    public Saw getSaw() {
        return saw;
    }

    public void useHammer(Hammer hammer) {
        // Method implementation
    }

    public void useSaw(Saw saw) {
        // Method implementation
    }
}

// House.java
import java.util.ArrayList;
import java.util.List;

class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private List<Log> logs;
    private List<Brick> bricks;
    private List<Nail> nails;
    private List<Carpenter> carpenters;

    public House(String hid, int numberOfRooms, int numberOfFloors, int logCnt, int brickCnt, int nailCnt) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
        this.logs = new ArrayList<>();
        this.bricks = new ArrayList<>();
        this.nails = new ArrayList<>();
        this.carpenters = new ArrayList<>();

        // Initialize materials
        for (int i = 0; i < logCnt; i++) {
            this.logs.add(new Log());
        }
        for (int i = 0; i < brickCnt; i++) {
            this.bricks.add(new Brick());
        }
        for (int i = 0; i < nailCnt; i++) {
            this.nails.add(new Nail());
        }
    }

    public String getHid() {
        return hid;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public void setNumberOfRooms(int numberOfRooms) {
        this.numberOfRooms = numberOfRooms;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public void setNumberOfFloors(int numberOfFloors) {
        this.numberOfFloors = numberOfFloors;
    }

    public List<Log> getLogs() {
        return logs;
    }

    public List<Brick> getBricks() {
        return bricks;
    }

    public List<Nail> getNails() {
        return nails;
    }

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return null;
        }
        return new House(hid, rooms, floors, logCnt, brickCnt, nailCnt);
    }

    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() == null) {
            carpenter.setAssignedHouse(this);
            this.carpenters.add(carpenter);
            return true;
        }
        return false;
    }

    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenter.setAssignedHouse(null);
                carpenters.remove(carpenter);
                return true;
            }
        }
        return false;
    }

    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            int current = logs.size();
            int newCount = current + delta;
            if (newCount < 5 || newCount > 10) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                logs.add(new Log());
            }
            return true;
        } else if (material instanceof Brick) {
            int current = bricks.size();
            int newCount = current + delta;
            if (newCount < 200 || newCount > 400) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                bricks.add(new Brick());
            }
            return true;
        } else if (material instanceof Nail) {
            int current = nails.size();
            int newCount = current + delta;
            if (newCount < 1000 || newCount > 2000) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                nails.add(new Nail());
            }
            return true;
        }
        return false;
    }

    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            int current = logs.size();
            int newCount = current - delta;
            if (newCount < 5) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                logs.remove(logs.size() - 1);
            }
            return true;
        } else if (material instanceof Brick) {
            int current = bricks.size();
            int newCount = current - delta;
            if (newCount < 200) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                bricks.remove(bricks.size() - 1);
            }
            return true;
        } else if (material instanceof Nail) {
            int current = nails.size();
            int newCount = current - delta;
            if (newCount < 1000) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                nails.remove(nails.size() - 1);
            }
            return true;
        }
        return false;
    }

    public double calculateDailyLabourCost() {
        double total = 0.0;
        for (Carpenter carpenter : carpenters) {
            total += carpenter.getHourlyWage();
        }
        return Math.round(total * 8 * 100.0) / 100.0;
    }
}