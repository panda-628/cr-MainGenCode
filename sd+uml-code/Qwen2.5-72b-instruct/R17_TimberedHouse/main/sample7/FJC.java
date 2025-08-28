import java.util.ArrayList;
import java.util.List;

// Abstract class for building materials
abstract class BuildingMaterial {
    private House house;

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }
}

// Concrete class for Log
class Log extends BuildingMaterial {
    // No additional properties needed
}

// Concrete class for Brick
class Brick extends BuildingMaterial {
    // No additional properties needed
}

// Concrete class for Nail
class Nail extends BuildingMaterial {
    // No additional properties needed
}

// Abstract class for tools
abstract class Tool {
    // No additional properties needed
}

// Concrete class for Hammer
class Hammer extends Tool {
    // No additional properties needed
}

// Concrete class for Saw
class Saw extends Tool {
    // No additional properties needed
}

// Class for Carpenter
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

    public void useHammer(Hammer hammer) {
        this.hammer = hammer;
    }

    public void useSaw(Saw saw) {
        this.saw = saw;
    }

    public Hammer getHammer() {
        return hammer;
    }

    public Saw getSaw() {
        return saw;
    }
}

// Class for House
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
     * @param hid The unique identifier of the house.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logCnt The number of logs to be used.
     * @param brickCnt The number of bricks to be used.
     * @param nailCnt The number of nails to be used.
     * @return True if the house is created successfully, otherwise false.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return null;
        }
        House house = new House(hid, rooms, floors);
        for (int i = 0; i < logCnt; i++) {
            Log log = new Log();
            log.setHouse(house);
            house.logs.add(log);
        }
        for (int i = 0; i < brickCnt; i++) {
            Brick brick = new Brick();
            brick.setHouse(house);
            house.bricks.add(brick);
        }
        for (int i = 0; i < nailCnt; i++) {
            Nail nail = new Nail();
            nail.setHouse(house);
            house.nails.add(nail);
        }
        return house;
    }

    /**
     * Add a carpenter to the house.
     * @param carpenter The carpenter to be added.
     * @return True if the carpenter is added successfully, otherwise false.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            return false;
        }
        carpenter.setAssignedHouse(this);
        this.carpenters.add(carpenter);
        return true;
    }

    /**
     * Remove a carpenter from the house.
     * @param cid The unique identifier of the carpenter to be removed.
     * @return True if the carpenter is removed successfully, otherwise false.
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
     * Add or remove building materials for the house.
     * @param material The type of building material to be added or removed.
     * @param delta The number of materials to add (positive) or remove (negative).
     * @return True if the operation is successful, otherwise false.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        List<BuildingMaterial> materials = null;
        int min, max;

        if (material instanceof Log) {
            materials = logs;
            min = 5;
            max = 10;
        } else if (material instanceof Brick) {
            materials = bricks;
            min = 200;
            max = 400;
        } else if (material instanceof Nail) {
            materials = nails;
            min = 1000;
            max = 2000;
        } else {
            return false;
        }

        int newCount = materials.size() + delta;
        if (newCount < min || newCount > max) {
            return false;
        }

        if (delta > 0) {
            for (int i = 0; i < delta; i++) {
                materials.add(material);
                material.setHouse(this);
            }
        } else {
            for (int i = 0; i < -delta; i++) {
                materials.remove(material);
                material.setHouse(null);
            }
        }

        return true;
    }

    /**
     * Remove building materials for the house.
     * @param material The type of building material to be removed.
     * @param delta The number of materials to remove.
     * @return True if the operation is successful, otherwise false.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        return addMaterial(material, -delta);
    }

    /**
     * Calculate the daily labour cost for the house.
     * @return The daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0;
    }
}