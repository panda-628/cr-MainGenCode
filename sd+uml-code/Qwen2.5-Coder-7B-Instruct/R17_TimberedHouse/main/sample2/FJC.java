import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

abstract class BuildingMaterial {}

class Log extends BuildingMaterial {}

class Brick extends BuildingMaterial {}

class Nail extends BuildingMaterial {}

class Tool {}

class Hammer extends Tool {}

class Saw extends Tool {}

abstract class Worker {
    private String id;
    private String name;
    private double hourlyWage;
    private Worker assignedProject;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public Worker getAssignedProject() {
        return assignedProject;
    }

    public void setAssignedProject(Worker assignedProject) {
        this.assignedProject = assignedProject;
    }

    public Tool useHammer(Hammer hammer) {
        return hammer;
    }

    public Tool useSaw(Saw saw) {
        return saw;
    }

    public Hammer getHammer() {
        return (Hammer) useHammer(new Hammer());
    }

    public Saw getSaw() {
        return (Saw) useSaw(new Saw());
    }
}

class Carpenter extends Worker {
    private Tool hammer;
    private Tool saw;

    public Tool getHammer() {
        return hammer;
    }

    public void setHammer(Tool hammer) {
        this.hammer = hammer;
    }

    public Tool getSaw() {
        return saw;
    }

    public void setSaw(Tool saw) {
        this.saw = saw;
    }
}

class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private List<BuildingMaterial> logs = new ArrayList<>();
    private List<BuildingMaterial> bricks = new ArrayList<>();
    private List<BuildingMaterial> nails = new ArrayList<>();
    private List<Carpenter> carpenters = new ArrayList<>();

    public String getHid() {
        return hid;
    }

    public void setHid(String hid) {
        this.hid = hid;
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

    public List<BuildingMaterial> getLogs() {
        return logs;
    }

    public List<BuildingMaterial> getBricks() {
        return bricks;
    }

    public List<BuildingMaterial> getNails() {
        return nails;
    }

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    /**
     * Identify available houses by their hid.
     * @param hid The house ID to search for.
     * @return The house if found; otherwise, null.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (rooms < 5 || rooms > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return null;
        }
        House house = new House();
        house.setHid(hid);
        house.setNumberOfRooms(rooms);
        house.setNumberOfFloors(floors);
        for (int i = 0; i < logCnt; i++) {
            house.getLogs().add(new Log());
        }
        for (int i = 0; i < brickCnt; i++) {
            house.getBricks().add(new Brick());
        }
        for (int i = 0; i < nailCnt; i++) {
            house.getNails().add(new Nail());
        }
        return house;
    }

    /**
     * Adds a carpenter to the house if they are not already assigned.
     * @param carpenter The carpenter to add.
     * @return True if the carpenter was added; otherwise, false.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter == null || carpenter.getAssignedProject() != null || carpenters.contains(carpenter)) {
            return false;
        }
        carpenter.setAssignedProject(this);
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Removes a carpenter from the house using their cid.
     * @param cid The carpenter ID to remove.
     * @return True if the carpenter was removed; otherwise, false.
     */
    public boolean removeCarpenter(String cid) {
        Carpenter carpenterToRemove = null;
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getId().equals(cid)) {
                carpenterToRemove = carpenter;
                break;
            }
        }
        if (carpenterToRemove == null) {
            return false;
        }
        carpenterToRemove.setAssignedProject(null);
        carpenters.remove(carpenterToRemove);
        return true;
    }

    /**
     * Adds or removes building materials for a house.
     * @param material The type of material to add or remove.
     * @param delta The change in quantity (positive to add, negative to remove).
     * @return True if the operation was successful; otherwise, false.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        List<BuildingMaterial> list = null;
        if (material instanceof Log) {
            list = logs;
        } else if (material instanceof Brick) {
            list = bricks;
        } else if (material instanceof Nail) {
            list = nails;
        } else {
            return false;
        }
        int currentCount = list.size();
        int newCount = currentCount + delta;
        if (newCount < 0 || newCount > (material instanceof Log ? 10 : (material instanceof Brick ? 400 : 2000))) {
            return false;
        }
        if (delta > 0) {
            for (int i = 0; i < delta; i++) {
                list.add(material);
            }
        } else {
            for (int i = 0; i < -delta; i++) {
                list.remove(material);
            }
        }
        return true;
    }

    /**
     * Calculates the daily labour cost for the house.
     * @return The daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return BigDecimal.valueOf(totalWage * 8).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}