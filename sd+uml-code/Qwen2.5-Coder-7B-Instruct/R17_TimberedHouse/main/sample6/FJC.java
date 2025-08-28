import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

abstract class BuildingMaterial {
    private String type;

    public BuildingMaterial(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

class Log extends BuildingMaterial {
    public Log() {
        super("Log");
    }
}

class Brick extends BuildingMaterial {
    public Brick() {
        super("Brick");
    }
}

class Nail extends BuildingMaterial {
    public Nail() {
        super("Nail");
    }
}

abstract class Tool {
    private String name;

    public Tool(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class Hammer extends Tool {
    public Hammer() {
        super("Hammer");
    }
}

class Saw extends Tool {
    public Saw() {
        super("Saw");
    }
}

class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private Tool hammer;
    private Tool saw;

    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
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

    public Tool getHammer() {
        return hammer;
    }

    public Tool getSaw() {
        return saw;
    }

    public void useHammer(Hammer hammer) {
        this.hammer = hammer;
    }

    public void useSaw(Saw saw) {
        this.saw = saw;
    }
}

class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private List<Log> logs;
    private List<Brick> bricks;
    private List<Nail> nails;
    private List<Carpenter> carpenters;

    public House(String hid, int numberOfRooms, int numberOfFloors) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
        this.logs = new ArrayList<>();
        this.bricks = new ArrayList<>();
        this.nails = new ArrayList<>();
        this.carpenters = new ArrayList<>();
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

    /**
     * Create a timbered house.
     * @param hid Unique identifier for the house.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logCnt Count of logs for the house.
     * @param brickCnt Count of bricks for the house.
     * @param nailCnt Count of nails for the house.
     * @return True if the house is created successfully, false otherwise.
     */
    public static boolean createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (rooms < 5 || rooms > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return false;
        }
        new House(hid, rooms, floors);
        return true;
    }

    /**
     * Add a carpenter to a house.
     * @param carpenter The carpenter to add.
     * @return True if the carpenter is added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            return false;
        }
        carpenter.setAssignedHouse(this);
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Remove a carpenter from a house.
     * @param cid The unique identifier of the carpenter to remove.
     * @return True if the carpenter is removed successfully, false otherwise.
     */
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

    /**
     * Add/remove building materials (logs, bricks, nails) for a house.
     * @param material The type of material to add/remove.
     * @param delta The amount to add/remove.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        switch (material.getType()) {
            case "Log":
                if (logs.size() + delta < 5 || logs.size() + delta > 10) {
                    return false;
                }
                if (delta > 0) {
                    for (int i = 0; i < delta; i++) {
                        logs.add(new Log());
                    }
                } else {
                    for (int i = 0; i < -delta; i++) {
                        logs.remove(logs.size() - 1);
                    }
                }
                return true;
            case "Brick":
                if (bricks.size() + delta < 200 || bricks.size() + delta > 400) {
                    return false;
                }
                if (delta > 0) {
                    for (int i = 0; i < delta; i++) {
                        bricks.add(new Brick());
                    }
                } else {
                    for (int i = 0; i < -delta; i++) {
                        bricks.remove(bricks.size() - 1);
                    }
                }
                return true;
            case "Nail":
                if (nails.size() + delta < 1000 || nails.size() + delta > 2000) {
                    return false;
                }
                if (delta > 0) {
                    for (int i = 0; i < delta; i++) {
                        nails.add(new Nail());
                    }
                } else {
                    for (int i = 0; i < -delta; i++) {
                        nails.remove(nails.size() - 1);
                    }
                }
                return true;
            default:
                return false;
        }
    }

    /**
     * Calculate a house's daily labour cost.
     * @return The daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return BigDecimal.valueOf(totalWage * 8).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
    }
}