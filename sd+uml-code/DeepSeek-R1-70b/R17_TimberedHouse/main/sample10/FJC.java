/**
 * This class represents an abstract building material which can be a Log, Brick, or Nail.
 */
abstract class BuildingMaterial {
    // Abstract class; no implementation needed beyond constructors
}

/**
 * Represents a Log building material.
 */
class Log extends BuildingMaterial {
    // No additional fields or methods beyond what's in BuildingMaterial
}

/**
 * Represents a Brick building material.
 */
class Brick extends BuildingMaterial {
    // No additional fields or methods beyond what's in BuildingMaterial
}

/**
 * Represents a Nail building material.
 */
class Nail extends BuildingMaterial {
    // No additional fields or methods beyond what's in BuildingMaterial
}

/**
 * Abstract class representing a Tool used by carpenters.
 */
abstract class Tool {
    // Abstract class; no implementation needed beyond constructors
}

/**
 * Represents a Hammer tool.
 */
class Hammer extends Tool {
    // No additional fields or methods beyond what's in Tool
}

/**
 * Represents a Saw tool.
 */
class Saw extends Tool {
    // No additional fields or methods beyond what's in Tool
}

/**
 * Represents a Carpenter who can work on a House.
 */
class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private Hammer hammer;
    private Saw saw;

    /**
     * Constructs a Carpenter with the given parameters.
     * @param cid Unique identifier for the carpenter
     * @param name Name of the carpenter
     * @param hourlyWage Hourly wage of the carpenter
     */
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.assignedHouse = null;
        this.hammer = new Hammer();
        this.saw = new Saw();
    }

    // Getters and Setters
    public String getCid() { return cid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public House getAssignedHouse() { return assignedHouse; }
    public void setAssignedHouse(House assignedHouse) { this.assignedHouse = assignedHouse; }

    /**
     * Uses the hammer tool.
     */
    public void useHammer(Hammer hammer) {
        this.hammer = hammer;
    }

    /**
     * Uses the saw tool.
     */
    public void useSaw(Saw saw) {
        this.saw = saw;
    }

    /**
     * Gets the hammer tool.
     * @return The hammer used by this carpenter
     */
    public Hammer getHammer() {
        return hammer;
    }

    /**
     * Gets the saw tool.
     * @return The saw used by this carpenter
     */
    public Saw getSaw() {
        return saw;
    }
}

/**
 * Represents a Timbered House with various components and carpenters.
 */
class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private List<Log> logs;
    private List<Brick> bricks;
    private List<Nail> nails;
    private List<Carpenter> carpenters;

    /**
     * Private constructor to create a House instance. Use createHouse() factory method instead.
     */
    private House(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        this.hid = hid;
        this.numberOfRooms = rooms;
        this.numberOfFloors = floors;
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

    // Getters
    public String getHid() { return hid; }
    public int getNumberOfRooms() { return numberOfRooms; }
    public int getNumberOfFloors() { return numberOfFloors; }
    public List<Log> getLogs() { return logs; }
    public List<Brick> getBricks() { return bricks; }
    public List<Nail> getNails() { return nails; }
    public List<Carpenter> getCarpenters() { return carpenters; }

    // Setters
    public void setNumberOfRooms(int rooms) { this.numberOfRooms = rooms; }
    public void setNumberOfFloors(int floors) { this.numberOfFloors = floors; }

    /**
     * Factory method to create a new House instance.
     * @param hid Unique identifier for the house
     * @param rooms Number of rooms in the house
     * @param floors Number of floors in the house
     * @param logCnt Number of logs (must be between 5 and 10)
     * @param brickCnt Number of bricks (must be between 200 and 400)
     * @param nailCnt Number of nails (must be between 1000 and 2000)
     * @return A new House instance if validation passes, otherwise null
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10) return null;
        if (brickCnt < 200 || brickCnt > 400) return null;
        if (nailCnt < 1000 || nailCnt > 2000) return null;
        
        return new House(hid, rooms, floors, logCnt, brickCnt, nailCnt);
    }

    /**
     * Adds a carpenter to this house if they are not already assigned to another house.
     * @param carpenter The carpenter to add
     * @return true if successfully added, false otherwise
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            return false;
        }
        this.carpenters.add(carpenter);
        carpenter.setAssignedHouse(this);
        return true;
    }

    /**
     * Removes a carpenter from this house by their cid.
     * @param cid The carpenter's unique identifier
     * @return true if successfully removed, false otherwise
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
     * Adds a specified number of building materials to this house.
     * @param material The type of material to add
     * @param delta The number of materials to add
     * @return true if successful, false if it would exceed the allowed range
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            int current = this.logs.size();
            if (current + delta > 10) return false;
            for (int i = 0; i < delta; i++) {
                this.logs.add(new Log());
            }
            return true;
        } else if (material instanceof Brick) {
            int current = this.bricks.size();
            if (current + delta > 400) return false;
            for (int i = 0; i < delta; i++) {
                this.bricks.add(new Brick());
            }
            return true;
        } else if (material instanceof Nail) {
            int current = this.nails.size();
            if (current + delta > 2000) return false;
            for (int i = 0; i < delta; i++) {
                this.nails.add(new Nail());
            }
            return true;
        }
        return false;
    }

    /**
     * Removes a specified number of building materials from this house.
     * @param material The type of material to remove
     * @param delta The number of materials to remove
     * @return true if successful, false if it would go below the minimum allowed
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            int current = this.logs.size();
            if (current - delta < 5) return false;
            for (int i = 0; i < delta; i++) {
                this.logs.remove(this.logs.size() - 1);
            }
            return true;
        } else if (material instanceof Brick) {
            int current = this.bricks.size();
            if (current - delta < 200) return false;
            for (int i = 0; i < delta; i++) {
                this.bricks.remove(this.bricks.size() - 1);
            }
            return true;
        } else if (material instanceof Nail) {
            int current = this.nails.size();
            if (current - delta < 1000) return false;
            for (int i = 0; i < delta; i++) {
                this.nails.remove(this.nails.size() - 1);
            }
            return true;
        }
        return false;
    }

    /**
     * Calculates the daily labor cost for this house.
     * @return The total daily labor cost rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        double totalHourly = 0;
        for (Carpenter carpenter : carpenters) {
            totalHourly += carpenter.getHourlyWage();
        }
        return Math.round(totalHourly * 8 * 100.0) / 100.0;
    }
}