import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

abstract class BuildingMaterial {}

class Log extends BuildingMaterial {}

class Brick extends BuildingMaterial {}

class Nail extends BuildingMaterial {}

abstract class Tool {}

class Hammer extends Tool {}

class Saw extends Tool {}

class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private final Hammer hammer;
    private final Saw saw;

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

    public void setAssignedHouse(House house) {
        this.assignedHouse = house;
    }

    public Hammer getHammer() {
        return hammer;
    }

    public Saw getSaw() {
        return saw;
    }

    public void useHammer(Hammer hammer) {
        // Implementation for using a hammer
    }

    public void useSaw(Saw saw) {
        // Implementation for using a saw
    }
}

 class House {
    private final String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private final List<Log> logs = new ArrayList<>();
    private final List<Brick> bricks = new ArrayList<>();
    private final List<Nail> nails = new ArrayList<>();
    private final List<Carpenter> carpenters = new ArrayList<>();

    private House(String hid, int numberOfRooms, int numberOfFloors) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
    }

    /**
     * Creates a new timbered house with specified parameters after validating material counts.
     * 
     * @param hid Unique house identifier
     * @param rooms Number of rooms in the house
     * @param floors Number of floors in the house
     * @param logCnt Number of logs (must be 5-10)
     * @param brickCnt Number of bricks (must be 200-400)
     * @param nailCnt Number of nails (must be 1000-2000)
     * @return New House object if valid; otherwise null
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return null;
        }
        House house = new House(hid, rooms, floors);
        for (int i = 0; i < logCnt; i++) {
            house.logs.add(new Log());
        }
        for (int i = 0; i < brickCnt; i++) {
            house.bricks.add(new Brick());
        }
        for (int i = 0; i < nailCnt; i++) {
            house.nails.add(new Nail());
        }
        return house;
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
        return new ArrayList<>(logs);
    }

    public void setLogs(List<Log> logs) {
        if (logs.size() >= 5 && logs.size() <= 10) {
            this.logs.clear();
            this.logs.addAll(logs);
        } else {
            throw new IllegalArgumentException("Log count must be between 5 and 10");
        }
    }

    public List<Brick> getBricks() {
        return new ArrayList<>(bricks);
    }

    public void setBricks(List<Brick> bricks) {
        if (bricks.size() >= 200 && bricks.size() <= 400) {
            this.bricks.clear();
            this.bricks.addAll(bricks);
        } else {
            throw new IllegalArgumentException("Brick count must be between 200 and 400");
        }
    }

    public List<Nail> getNails() {
        return new ArrayList<>(nails);
    }

    public void setNails(List<Nail> nails) {
        if (nails.size() >= 1000 && nails.size() <= 2000) {
            this.nails.clear();
            this.nails.addAll(nails);
        } else {
            throw new IllegalArgumentException("Nail count must be between 1000 and 2000");
        }
    }

    public List<Carpenter> getCarpenters() {
        return new ArrayList<>(carpenters);
    }

    public void setCarpenters(List<Carpenter> carpenters) {
        this.carpenters.clear();
        this.carpenters.addAll(carpenters);
        for (Carpenter c : carpenters) {
            c.setAssignedHouse(this);
        }
    }

    /**
     * Adds a carpenter to this house if not already assigned to another house.
     * 
     * @param carpenter Carpenter to be added
     * @return true if added successfully, false if already assigned elsewhere
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter == null || carpenter.getAssignedHouse() != null) {
            return false;
        }
        carpenters.add(carpenter);
        carpenter.setAssignedHouse(this);
        return true;
    }

    /**
     * Removes a carpenter from this house by their ID.
     * 
     * @param cid Carpenter's unique identifier
     * @return true if removed successfully, false if not found
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenters.remove(carpenter);
                carpenter.setAssignedHouse(null);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds building materials of a specific type to the house.
     * 
     * @param material Material type instance (determines which list to modify)
     * @param delta Number of materials to add (must be positive)
     * @return true if operation succeeds within constraints, false otherwise
     * @throws IllegalArgumentException if delta is not positive
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (delta <= 0) throw new IllegalArgumentException("Delta must be positive");
        return modifyMaterialCount(material, delta, true);
    }

    /**
     * Removes building materials of a specific type from the house.
     * 
     * @param material Material type instance (determines which list to modify)
     * @param delta Number of materials to remove (must be positive)
     * @return true if operation succeeds within constraints, false otherwise
     * @throws IllegalArgumentException if delta is not positive
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (delta <= 0) throw new IllegalArgumentException("Delta must be positive");
        return modifyMaterialCount(material, delta, false);
    }

    private boolean modifyMaterialCount(BuildingMaterial material, int delta, boolean isAdd) {
        List<? extends BuildingMaterial> list;
        int min, max;
        
        if (material instanceof Log) {
            list = logs;
            min = 5; max = 10;
        } else if (material instanceof Brick) {
            list = bricks;
            min = 200; max = 400;
        } else if (material instanceof Nail) {
            list = nails;
            min = 1000; max = 2000;
        } else {
            return false;
        }

        int newCount = list.size() + (isAdd ? delta : -delta);
        if (newCount < min || newCount > max) return false;

        if (isAdd) {
            for (int i = 0; i < delta; i++) {
                if (material instanceof Log) logs.add(new Log());
                else if (material instanceof Brick) bricks.add(new Brick());
                else if (material instanceof Nail) nails.add(new Nail());
            }
        } else {
            if (delta > list.size()) return false;
            for (int i = 0; i < delta; i++) {
                list.remove(list.size() - 1);
            }
        }
        return true;
    }

    /**
     * Calculates daily labor cost for all carpenters working on this house.
     * 
     * @return Total daily labor cost rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        double total = carpenters.stream()
            .mapToDouble(Carpenter::getHourlyWage)
            .sum() * 8;
        return Math.round(total * 100.0) / 100.0;
    }
}