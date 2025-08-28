/**
 * Represents a building material with a quantity.
 */
abstract class BuildingMaterial {
    private int quantity;

    public BuildingMaterial(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

/**
 * Represents a log building material.
 */
class Log extends BuildingMaterial {
    public Log(int quantity) {
        super(quantity);
    }
}

/**
 * Represents a brick building material.
 */
class Brick extends BuildingMaterial {
    public Brick(int quantity) {
        super(quantity);
    }
}

/**
 * Represents a nail building material.
 */
class Nail extends BuildingMaterial {
    public Nail(int quantity) {
        super(quantity);
    }
}

/**
 * Represents a tool.
 */
abstract class Tool {
    // Common methods for tools
}

/**
 * Represents a hammer tool.
 */
class Hammer extends Tool {
    // Hammer specific methods
}

/**
 * Represents a saw tool.
 */
class Saw extends Tool {
    // Saw specific methods
}

/**
 * Represents a carpenter with an assigned house and tools.
 */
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

/**
 * Represents a timbered house with building materials and carpenters.
 */
class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private List<Log> logs;
    private List<Brick> bricks;
    private List<Nail> nails;
    private List<Carpenter> carpenters;

    public House(String hid, int numberOfRooms, int numberOfFloors, List<Log> logs, List<Brick> bricks, List<Nail> nails) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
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
     * Creates a new timbered house with the given parameters.
     * @param hid House ID.
     * @param rooms Number of rooms.
     * @param floors Number of floors.
     * @param logCnt Count of logs.
     * @param brickCnt Count of bricks.
     * @param nailCnt Count of nails.
     * @return True if the house is created successfully, false otherwise.
     */
    public static boolean createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (rooms < 5 || rooms > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return false;
        }
        List<Log> logs = new ArrayList<>();
        for (int i = 0; i < logCnt; i++) {
            logs.add(new Log(1));
        }
        List<Brick> bricks = new ArrayList<>();
        for (int i = 0; i < brickCnt; i++) {
            bricks.add(new Brick(1));
        }
        List<Nail> nails = new ArrayList<>();
        for (int i = 0; i < nailCnt; i++) {
            nails.add(new Nail(1));
        }
        new House(hid, rooms, floors, logs, bricks, nails);
        return true;
    }

    /**
     * Adds a carpenter to the house if they are not already assigned.
     * @param carpenter The carpenter to add.
     * @return True if the carpenter is added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        for (Carpenter c : carpenters) {
            if (c.getCid().equals(carpenter.getCid())) {
                return false;
            }
        }
        carpenter.useHammer(new Hammer());
        carpenter.useSaw(new Saw());
        carpenter.setAssignedHouse(this);
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Removes a carpenter from the house using their cid.
     * @param cid The cid of the carpenter to remove.
     * @return True if the carpenter is removed successfully, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter c : carpenters) {
            if (c.getCid().equals(cid)) {
                c.getAssignedHouse().getCarpenters().remove(c);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds or removes materials (logs, bricks, nails) and validates the total counts.
     * @param material The material to add or remove.
     * @param delta The change in quantity (positive to add, negative to remove).
     * @return True if the material is added/removed successfully, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            int currentQuantity = 0;
            for (Log log : logs) {
                currentQuantity += log.getQuantity();
            }
            if (currentQuantity + delta < 5 || currentQuantity + delta > 10) {
                return false;
            }
            for (Log log : logs) {
                log.setQuantity(log.getQuantity() + delta);
                break;
            }
        } else if (material instanceof Brick) {
            int currentQuantity = 0;
            for (Brick brick : bricks) {
                currentQuantity += brick.getQuantity();
            }
            if (currentQuantity + delta < 200 || currentQuantity + delta > 400) {
                return false;
            }
            for (Brick brick : bricks) {
                brick.setQuantity(brick.getQuantity() + delta);
                break;
            }
        } else if (material instanceof Nail) {
            int currentQuantity = 0;
            for (Nail nail : nails) {
                currentQuantity += nail.getQuantity();
            }
            if (currentQuantity + delta < 1000 || currentQuantity + delta > 2000) {
                return false;
            }
            for (Nail nail : nails) {
                nail.setQuantity(nail.getQuantity() + delta);
                break;
            }
        }
        return true;
    }

    /**
     * Removes materials and validates the total counts.
     * @param material The material to remove.
     * @param delta The change in quantity (negative to remove).
     * @return True if the material is removed successfully, false otherwise.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        return addMaterial(material, -delta);
    }

    /**
     * Calculates the daily labour cost based on the carpenters' wages.
     * @return The daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalCost = 0;
        for (Carpenter carpenter : carpenters) {
            totalCost += carpenter.getHourlyWage() * 8;
        }
        return Math.round(totalCost * 100.0) / 100.0;
    }
}