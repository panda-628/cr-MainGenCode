import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

abstract class BuildingMaterial {
}

class Log extends BuildingMaterial {
}

class Brick extends BuildingMaterial {
}

class Nail extends BuildingMaterial {
}

abstract class Tool {
}

class Hammer extends Tool {
}

class Saw extends Tool {
}

 class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private final List<Log> logs = new ArrayList<>();
    private final List<Brick> bricks = new ArrayList<>();
    private final List<Nail> nails = new ArrayList<>();
    private final List<Carpenter> carpenters = new ArrayList<>();

    /**
     * Creates a new House instance with specified building material counts.
     * Validates that log, brick, and nail counts are within required ranges.
     * 
     * @param hid Unique house identifier
     * @param rooms Number of rooms in the house
     * @param floors Number of floors in the house
     * @param logCnt Initial count of logs (must be 5-10)
     * @param brickCnt Initial count of bricks (must be 200-400)
     * @param nailCnt Initial count of nails (must be 1000-2000)
     * @return New House instance if validation passes, null otherwise
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10 || 
            brickCnt < 200 || brickCnt > 400 || 
            nailCnt < 1000 || nailCnt > 2000) {
            return null;
        }
        
        House house = new House();
        house.setHid(hid);
        house.setNumberOfRooms(rooms);
        house.setNumberOfFloors(floors);
        
        for (int i = 0; i < logCnt; i++) house.logs.add(new Log());
        for (int i = 0; i < brickCnt; i++) house.bricks.add(new Brick());
        for (int i = 0; i < nailCnt; i++) house.nails.add(new Nail());
        
        return house;
    }

    /**
     * Adds a carpenter to this house if they are not already assigned to another house.
     * Maintains bidirectional relationship between house and carpenter.
     * 
     * @param carpenter Carpenter to be added
     * @return true if carpenter was added successfully, false otherwise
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
     * Removes a carpenter from this house by their cid.
     * Maintains bidirectional relationship by unassigning the carpenter.
     * 
     * @param cid Unique identifier of the carpenter to remove
     * @return true if carpenter was found and removed, false otherwise
     */
    public boolean removeCarpenter(String cid) {
        Optional<Carpenter> carpenterOpt = carpenters.stream()
            .filter(c -> Objects.equals(c.getCid(), cid))
            .findFirst();
            
        if (carpenterOpt.isPresent()) {
            Carpenter carpenter = carpenterOpt.get();
            carpenters.remove(carpenter);
            carpenter.setAssignedHouse(null);
            return true;
        }
        return false;
    }

    /**
     * Adds the specified quantity of a building material type to the house.
     * Validates the new total quantity remains within allowed ranges.
     * 
     * @param materialType Type of material to add (determines which list to modify)
     * @param delta Number of materials to add
     * @return true if addition was successful and within valid range, false otherwise
     */
    public boolean addMaterial(Class<? extends BuildingMaterial> materialType, int delta) {
        return modifyMaterialCount(materialType, delta, true);
    }

    /**
     * Removes the specified quantity of a building material type from the house.
     * Validates the new total quantity remains within allowed ranges.
     * 
     * @param materialType Type of material to remove (determines which list to modify)
     * @param delta Number of materials to remove
     * @return true if removal was successful and within valid range, false otherwise
     */
    public boolean removeMaterial(Class<? extends BuildingMaterial> materialType, int delta) {
        return modifyMaterialCount(materialType, delta, false);
    }

    /**
     * Calculates the total daily labor cost for all carpenters working on this house.
     * Sums hourly wages, multiplies by 8 hours, and rounds to two decimal places.
     * 
     * @return Daily labor cost rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        double totalHourlyWage = carpenters.stream()
            .mapToDouble(Carpenter::getHourlyWage)
            .sum();
        double dailyCost = totalHourlyWage * 8;
        return Math.round(dailyCost * 100.0) / 100.0;
    }

    // Helper method for material modification
    private boolean modifyMaterialCount(Class<? extends BuildingMaterial> materialType, int delta, boolean isAdd) {
        List<?> materialList;
        int min, max;
        
        if (materialType == Log.class) {
            materialList = logs;
            min = 5;
            max = 10;
        } else if (materialType == Brick.class) {
            materialList = bricks;
            min = 200;
            max = 400;
        } else if (materialType == Nail.class) {
            materialList = nails;
            min = 1000;
            max = 2000;
        } else {
            return false;
        }
        
        int newCount = isAdd ? materialList.size() + delta : materialList.size() - delta;
        
        // Validate count remains in range
        if (newCount < min || newCount > max || (isAdd ? delta <= 0 : (delta <= 0 || materialList.size() < delta))) {
            return false;
        }
        
        // Modify the list
        if (isAdd) {
            for (int i = 0; i < delta; i++) {
                try {
                    materialList.add(materialType.getDeclaredConstructor().newInstance());
                } catch (Exception e) {
                    return false;
                }
            }
        } else {
            for (int i = 0; i < delta; i++) {
                materialList.remove(materialList.size() - 1);
            }
        }
        
        return true;
    }

    // Getters and setters
    public String getHid() { return hid; }
    public void setHid(String hid) { this.hid = hid; }
    public int getNumberOfRooms() { return numberOfRooms; }
    public void setNumberOfRooms(int numberOfRooms) { this.numberOfRooms = numberOfRooms; }
    public int getNumberOfFloors() { return numberOfFloors; }
    public void setNumberOfFloors(int numberOfFloors) { this.numberOfFloors = numberOfFloors; }
    public List<Log> getLogs() { return new ArrayList<>(logs); }
    public List<Brick> getBricks() { return new ArrayList<>(bricks); }
    public List<Nail> getNails() { return new ArrayList<>(nails); }
    public List<Carpenter> getCarpenters() { return new ArrayList<>(carpenters); }
}

class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private final Hammer hammer = new Hammer();
    private final Saw saw = new Saw();

    public void useHammer(Hammer hammer) {}
    public void useSaw(Saw saw) {}

    // Getters and setters
    public String getCid() { return cid; }
    public void setCid(String cid) { this.cid = cid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public House getAssignedHouse() { return assignedHouse; }
    public void setAssignedHouse(House house) { this.assignedHouse = house; }
    public Hammer getHammer() { return hammer; }
    public Saw getSaw() { return saw; }
}