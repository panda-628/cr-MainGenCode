/**
 * Represents a building material with a unique type.
 */
abstract class BuildingMaterial {
    // Common properties and methods for all building materials
}

/**
 * Represents a log, a type of building material.
 */
class Log extends BuildingMaterial {
    // Properties and methods specific to logs
}

/**
 * Represents a brick, a type of building material.
 */
class Brick extends BuildingMaterial {
    // Properties and methods specific to bricks
}

/**
 * Represents a nail, a type of building material.
 */
class Nail extends BuildingMaterial {
    // Properties and methods specific to nails
}

/**
 * Represents a carpenter who works on houses.
 */
class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private Hammer hammer;
    private Saw saw;

    /**
     * Gets the carpenter's unique identifier.
     * @return The carpenter's CID.
     */
    public String getCid() {
        return cid;
    }

    /**
     * Gets the carpenter's name.
     * @return The carpenter's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the carpenter's name.
     * @param n The new name for the carpenter.
     */
    public void setName(String n) {
        name = n;
    }

    /**
     * Gets the carpenter's hourly wage.
     * @return The carpenter's hourly wage.
     */
    public double getHourlyWage() {
        return hourlyWage;
    }

    /**
     * Sets the carpenter's hourly wage.
     * @param w The new hourly wage for the carpenter.
     */
    public void setHourlyWage(double w) {
        hourlyWage = w;
    }

    /**
     * Gets the house the carpenter is currently assigned to.
     * @return The house the carpenter is assigned to, or null if not assigned.
     */
    public House getAssignedHouse() {
        return assignedHouse;
    }

    /**
     * Assigns the carpenter to a specific house.
     * @param house The house to assign the carpenter to.
     */
    public void assignHouse(House house) {
        assignedHouse = house;
    }

    /**
     * Unassigns the carpenter from any house.
     */
    public void unassignHouse() {
        assignedHouse = null;
    }

    /**
     * Gets the carpenter's hammer.
     * @return The carpenter's hammer.
     */
    public Hammer getHammer() {
        return hammer;
    }

    /**
     * Sets the carpenter's hammer.
     * @param hammer The new hammer for the carpenter.
     */
    public void setHammer(Hammer hammer) {
        this.hammer = hammer;
    }

    /**
     * Gets the carpenter's saw.
     * @return The carpenter's saw.
     */
    public Saw getSaw() {
        return saw;
    }

    /**
     * Sets the carpenter's saw.
     * @param saw The new saw for the carpenter.
     */
    public void setSaw(Saw saw) {
        this.saw = saw;
    }
}

/**
 * Represents a tool used by carpenters.
 */
abstract class Tool {
    // Common properties and methods for all tools
}

/**
 * Represents a hammer, a type of tool.
 */
class Hammer extends Tool {
    // Properties and methods specific to hammers
}

/**
 * Represents a saw, a type of tool.
 */
class Saw extends Tool {
    // Properties and methods specific to saws
}

/**
 * Represents a timbered house with specific components and carpenters.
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
     * Creates a new timbered house with the specified parameters.
     * @param hid The unique identifier for the house.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logCnt The count of logs in the house.
     * @param brickCnt The count of bricks in the house.
     * @param nailCnt The count of nails in the house.
     * @return The newly created house, or null if the parameters are invalid.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (rooms < 5 || rooms > 10) return null;
        if (brickCnt < 200 || brickCnt > 400) return null;
        if (nailCnt < 1000 || nailCnt > 2000) return null;
        House house = new House();
        house.hid = hid;
        house.numberOfRooms = rooms;
        house.numberOfFloors = floors;
        house.logs = new ArrayList<>(logCnt);
        house.bricks = new ArrayList<>(brickCnt);
        house.nails = new ArrayList<>(nailCnt);
        house.carpenters = new ArrayList<>();
        return house;
    }

    /**
     * Adds a carpenter to the house if they are not already assigned.
     * @param carpenter The carpenter to add.
     * @return true if the carpenter was added, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() == null) {
            carpenter.assignHouse(this);
            carpenters.add(carpenter);
            return true;
        }
        return false;
    }

    /**
     * Removes a carpenter from the house by CID.
     * @param cid The unique identifier of the carpenter to remove.
     * @return true if the carpenter was removed, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenter.unassignHouse();
                carpenters.remove(carpenter);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds or removes a specified count of a building material from the house.
     * @param material The type of building material to add/remove.
     * @param delta The count of materials to add (positive) or remove (negative).
     * @return true if the operation was successful, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            int currentCount = logs.size();
            if (currentCount + delta < 5 || currentCount + delta > 10) return false;
            if (delta > 0) logs.add((Log) material);
            else if (delta < 0 && currentCount + delta >= 0) logs.remove((Log) material);
        } else if (material instanceof Brick) {
            int currentCount = bricks.size();
            if (currentCount + delta < 200 || currentCount + delta > 400) return false;
            if (delta > 0) bricks.add((Brick) material);
            else if (delta < 0 && currentCount + delta >= 0) bricks.remove((Brick) material);
        } else if (material instanceof Nail) {
            int currentCount = nails.size();
            if (currentCount + delta < 1000 || currentCount + delta > 2000) return false;
            if (delta > 0) nails.add((Nail) material);
            else if (delta < 0 && currentCount + delta >= 0) nails.remove((Nail) material);
        }
        return true;
    }

    /**
     * Calculates the daily labour cost of the house based on assigned carpenters' hourly wages.
     * @return The daily labour cost, rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0;
    }

    /**
     * Gets the unique identifier of the house.
     * @return The house's HID.
     */
    public String getHid() {
        return hid;
    }

    /**
     * Gets the number of rooms in the house.
     * @return The number of rooms.
     */
    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    /**
     * Sets the number of rooms in the house.
     * @param r The new number of rooms.
     */
    public void setNumberOfRooms(int r) {
        numberOfRooms = r;
    }

    /**
     * Gets the number of floors in the house.
     * @return The number of floors.
     */
    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    /**
     * Sets the number of floors in the house.
     * @param f The new number of floors.
     */
    public void setNumberOfFloors(int f) {
        numberOfFloors = f;
    }

    /**
     * Gets the list of logs in the house.
     * @return The list of logs.
     */
    public List<Log> getLogs() {
        return logs;
    }

    /**
     * Gets the list of bricks in the house.
     * @return The list of bricks.
     */
    public List<Brick> getBricks() {
        return bricks;
    }

    /**
     * Gets the list of nails in the house.
     * @return The list of nails.
     */
    public List<Nail> getNails() {
        return nails;
    }

    /**
     * Gets the list of carpenters assigned to the house.
     * @return The list of carpenters.
     */
    public List<Carpenter> getCarpenters() {
        return carpenters;
    }
}