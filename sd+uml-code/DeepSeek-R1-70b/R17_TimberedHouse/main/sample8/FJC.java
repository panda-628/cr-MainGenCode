/**
 * Represents a building material which can be a Log, Brick, or Nail.
 */
abstract class BuildingMaterial {
}

/**
 * Represents a log used in constructing a timbered house.
 */
class Log extends BuildingMaterial {
}

/**
 * Represents a brick used in constructing a timbered house.
 */
class Brick extends BuildingMaterial {
}

/**
 * Represents a nail used in constructing a timbered house.
 */
class Nail extends BuildingMaterial {
}

/**
 * Represents a tool used by carpenters.
 */
abstract class Tool {
}

/**
 * Represents a hammer used by carpenters.
 */
class Hammer extends Tool {
}

/**
 * Represents a saw used by carpenters.
 */
class Saw extends Tool {
}

/**
 * Represents a carpenter who can work on a timbered house.
 */
class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private Hammer hammer;
    private Saw saw;

    /**
     * Constructs a Carpenter with the specified parameters.
     * @param cid The unique carpenter ID.
     * @param name The carpenter's name.
     * @param hourlyWage The hourly wage of the carpenter.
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
     * @return The hammer used by the carpenter.
     */
    public Hammer getHammer() {
        return hammer;
    }

    /**
     * Gets the saw tool.
     * @return The saw used by the carpenter.
     */
    public Saw getSaw() {
        return saw;
    }
}

/**
 * Represents a timbered house with specific characteristics and components.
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
     * Constructs a House using the static createHouse method.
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

    /**
     * Creates a new House if the material counts are within the valid ranges.
     * @param hid The unique house ID.
     * @param rooms The number of rooms.
     * @param floors The number of floors.
     * @param logCnt The number of logs (must be 5-10).
     * @param brickCnt The number of bricks (must be 200-400).
     * @param nailCnt The number of nails (must be 1000-2000).
     * @return A new House instance if valid, otherwise null.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (logCnt < 5 || logCnt > 10) {
            return null;
        }
        if (brickCnt < 200 || brickCnt > 400) {
            return null;
        }
        if (nailCnt < 1000 || nailCnt > 2000) {
            return null;
        }
        return new House(hid, rooms, floors, logCnt, brickCnt, nailCnt);
    }

    // Getters and Setters
    public String getHid() { return hid; }
    public int getNumberOfRooms() { return numberOfRooms; }
    public void setNumberOfRooms(int numberOfRooms) { this.numberOfRooms = numberOfRooms; }
    public int getNumberOfFloors() { return numberOfFloors; }
    public void setNumberOfFloors(int numberOfFloors) { this.numberOfFloors = numberOfFloors; }
    public List<Log> getLogs() { return logs; }
    public List<Brick> getBricks() { return bricks; }
    public List<Nail> getNails() { return nails; }
    public List<Carpenter> getCarpenters() { return carpenters; }

    /**
     * Adds a carpenter to this house if they are not already assigned elsewhere.
     * @param carpenter The carpenter to add.
     * @return true if successfully added, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() == null) {
            this.carpenters.add(carpenter);
            carpenter.setAssignedHouse(this);
            return true;
        }
        return false;
    }

    /**
     * Removes a carpenter from this house by their CID.
     * @param cid The carpenter's ID to remove.
     * @return true if removed, false otherwise.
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
     * @param material The type of material to add.
     * @param delta The number of items to add.
     * @return true if successfully added, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        int currentCount = 0;
        List<?> currentList = null;

        if (material instanceof Log) {
            currentCount = logs.size();
            currentList = logs;
        } else if (material instanceof Brick) {
            currentCount = bricks.size();
            currentList = bricks;
        } else if (material instanceof Nail) {
            currentCount = nails.size();
            currentList = nails;
        } else {
            return false;
        }

        int newCount = currentCount + delta;
        int min = 0;
        int max = 0;

        if (material instanceof Log) {
            min = 5;
            max = 10;
        } else if (material instanceof Brick) {
            min = 200;
            max = 400;
        } else if (material instanceof Nail) {
            min = 1000;
            max = 2000;
        }

        if (newCount < min || newCount > max) {
            return false;
        }

        for (int i = 0; i < delta; i++) {
            if (material instanceof Log) {
                logs.add(new Log());
            } else if (material instanceof Brick) {
                bricks.add(new Brick());
            } else if (material instanceof Nail) {
                nails.add(new Nail());
            }
        }
        return true;
    }

    /**
     * Removes a specified number of building materials from this house.
     * @param material The type of material to remove.
     * @param delta The number of items to remove.
     * @return true if successfully removed, false otherwise.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        int currentCount = 0;
        List<?> currentList = null;

        if (material instanceof Log) {
            currentCount = logs.size();
            currentList = logs;
        } else if (material instanceof Brick) {
            currentCount = bricks.size();
            currentList = bricks;
        } else if (material instanceof Nail) {
            currentCount = nails.size();
            currentList = nails;
        } else {
            return false;
        }

        int newCount = currentCount - delta;
        int min = 0;
        int max = 0;

        if (material instanceof Log) {
            min = 5;
            max = 10;
        } else if (material instanceof Brick) {
            min = 200;
            max = 400;
        } else if (material instanceof Nail) {
            min = 1000;
            max = 2000;
        }

        if (newCount < min || newCount > max) {
            return false;
        }

        for (int i = 0; i < delta; i++) {
            currentList.remove(currentList.size() - 1);
        }
        return true;
    }

    /**
     * Calculates the daily labour cost for this house.
     * @return The total daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalHourlyWage = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalHourlyWage += carpenter.getHourlyWage();
        }
        return Math.round(totalHourlyWage * 8 * 100.0) / 100.0;
    }
}