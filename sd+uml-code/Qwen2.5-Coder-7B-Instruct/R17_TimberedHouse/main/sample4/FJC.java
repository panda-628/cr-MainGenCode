/**
 * Represents a building material.
 */
abstract class BuildingMaterial {
    /**
     * Returns the string representation of the building material.
     * @return String representation of the building material.
     */
    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
}

/**
 * Represents a log, a type of building material.
 */
class Log extends BuildingMaterial {
    // No additional properties or methods
}

/**
 * Represents a brick, a type of building material.
 */
class Brick extends BuildingMaterial {
    // No additional properties or methods
}

/**
 * Represents a nail, a type of building material.
 */
class Nail extends BuildingMaterial {
    // No additional properties or methods
}

/**
 * Represents a tool used by a carpenter.
 */
abstract class Tool {
    /**
     * Returns the string representation of the tool.
     * @return String representation of the tool.
     */
    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
}

/**
 * Represents a hammer, a type of tool.
 */
class Hammer extends Tool {
    // No additional properties or methods
}

/**
 * Represents a saw, a type of tool.
 */
class Saw extends Tool {
    // No additional properties or methods
}

/**
 * Represents a carpenter.
 */
class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private Hammer hammer;
    private Saw saw;

    /**
     * Gets the carpenter's ID.
     * @return The carpenter's ID.
     */
    public String getCid() {
        return cid;
    }

    /**
     * Sets the carpenter's ID.
     * @param cid The carpenter's ID.
     */
    public void setCid(String cid) {
        this.cid = cid;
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
     * @param name The carpenter's name.
     */
    public void setName(String name) {
        this.name = name;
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
     * @param hourlyWage The carpenter's hourly wage.
     */
    public void setHourlyWage(double hourlyWage) {
        this.hourlyWage = hourlyWage;
    }

    /**
     * Gets the carpenter's assigned house.
     * @return The carpenter's assigned house.
     */
    public House getAssignedHouse() {
        return assignedHouse;
    }

    /**
     * Uses a hammer.
     * @param hammer The hammer to use.
     */
    public void useHammer(Hammer hammer) {
        this.hammer = hammer;
    }

    /**
     * Uses a saw.
     * @param saw The saw to use.
     */
    public void useSaw(Saw saw) {
        this.saw = saw;
    }

    /**
     * Gets the carpenter's hammer.
     * @return The carpenter's hammer.
     */
    public Hammer getHammer() {
        return hammer;
    }

    /**
     * Gets the carpenter's saw.
     * @return The carpenter's saw.
     */
    public Saw getSaw() {
        return saw;
    }

    /**
     * Returns the string representation of the carpenter.
     * @return String representation of the carpenter.
     */
    @Override
    public String toString() {
        return "Carpenter{" +
                "cid='" + cid + '\'' +
                ", name='" + name + '\'' +
                ", hourlyWage=" + hourlyWage +
                ", assignedHouse=" + assignedHouse +
                ", hammer=" + hammer +
                ", saw=" + saw +
                '}';
    }
}

/**
 * Represents a timbered house.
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
     * Creates a new house with the given parameters.
     * @param hid The house ID.
     * @param rooms The number of rooms.
     * @param floors The number of floors.
     * @param logCnt The count of logs.
     * @param brickCnt The count of bricks.
     * @param nailCnt The count of nails.
     * @return The created house or null if the parameters are invalid.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (rooms >= 5 && rooms <= 10 && brickCnt >= 200 && brickCnt <= 400 && nailCnt >= 1000 && nailCnt <= 2000) {
            House house = new House();
            house.hid = hid;
            house.numberOfRooms = rooms;
            house.numberOfFloors = floors;
            house.logs = new ArrayList<>(Collections.nCopies(logCnt, new Log()));
            house.bricks = new ArrayList<>(Collections.nCopies(brickCnt, new Brick()));
            house.nails = new ArrayList<>(Collections.nCopies(nailCnt, new Nail()));
            house.carpenters = new ArrayList<>();
            return house;
        } else {
            return null;
        }
    }

    /**
     * Adds a carpenter to the house if they are not already assigned.
     * @param carpenter The carpenter to add.
     * @return true if the carpenter was added, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() == null) {
            carpenter.setAssignedHouse(this);
            carpenters.add(carpenter);
            return true;
        }
        return false;
    }

    /**
     * Removes a carpenter from the house.
     * @param cid The carpenter's ID to remove.
     * @return true if the carpenter was removed, false otherwise.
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
     * Adds or removes a given quantity of a building material.
     * @param material The building material to update.
     * @param delta The quantity to add or remove.
     * @return true if the update was successful, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        switch (material) {
            case Log log:
                if (logs.size() + delta >= 5 && logs.size() + delta <= 10) {
                    logs.addAll(Collections.nCopies(delta, new Log()));
                    return true;
                }
                break;
            case Brick brick:
                if (bricks.size() + delta >= 200 && bricks.size() + delta <= 400) {
                    bricks.addAll(Collections.nCopies(delta, new Brick()));
                    return true;
                }
                break;
            case Nail nail:
                if (nails.size() + delta >= 1000 && nails.size() + delta <= 2000) {
                    nails.addAll(Collections.nCopies(delta, new Nail()));
                    return true;
                }
                break;
        }
        return false;
    }

    /**
     * Removes or adds a given quantity of a building material.
     * @param material The building material to update.
     * @param delta The quantity to add or remove.
     * @return true if the update was successful, false otherwise.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        switch (material) {
            case Log log:
                if (logs.size() - delta >= 5 && logs.size() - delta <= 10) {
                    logs.removeIf(log -> true);
                    return true;
                }
                break;
            case Brick brick:
                if (bricks.size() - delta >= 200 && bricks.size() - delta <= 400) {
                    bricks.removeIf(brick -> true);
                    return true;
                }
                break;
            case Nail nail:
                if (nails.size() - delta >= 1000 && nails.size() - delta <= 2000) {
                    nails.removeIf(nail -> true);
                    return true;
                }
                break;
        }
        return false;
    }

    /**
     * Calculates the daily labour cost of the house.
     * @return The daily labour cost of the house.
     */
    public double calculateDailyLabourCost() {
        return carpenters.stream()
                .mapToDouble(carpenter -> carpenter.getHourlyWage() * 8)
                .sum();
    }

    /**
     * Gets the house ID.
     * @return The house ID.
     */
    public String getHid() {
        return hid;
    }

    /**
     * Gets the number of rooms.
     * @return The number of rooms.
     */
    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    /**
     * Sets the number of rooms.
     * @param rooms The number of rooms.
     */
    public void setNumberOfRooms(int rooms) {
        this.numberOfRooms = rooms;
    }

    /**
     * Gets the number of floors.
     * @return The number of floors.
     */
    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    /**
     * Sets the number of floors.
     * @param floors The number of floors.
     */
    public void setNumberOfFloors(int floors) {
        this.numberOfFloors = floors;
    }

    /**
     * Gets the list of logs.
     * @return The list of logs.
     */
    public List<Log> getLogs() {
        return logs;
    }

    /**
     * Gets the list of bricks.
     * @return The list of bricks.
     */
    public List<Brick> getBricks() {
        return bricks;
    }

    /**
     * Gets the list of nails.
     * @return The list of nails.
     */
    public List<Nail> getNails() {
        return nails;
    }

    /**
     * Gets the list of carpenters.
     * @return The list of carpenters.
     */
    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    /**
     * Returns the string representation of the house.
     * @return String representation of the house.
     */
    @Override
    public String toString() {
        return "House{" +
                "hid='" + hid + '\'' +
                ", numberOfRooms=" + numberOfRooms +
                ", numberOfFloors=" + numberOfFloors +
                ", logs=" + logs +
                ", bricks=" + bricks +
                ", nails=" + nails +
                ", carpenters=" + carpenters +
                '}';
    }
}