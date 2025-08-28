import java.util.ArrayList;
import java.util.List;

abstract class BuildingMaterial {
    // Abstract methods can be added here if needed
}

class Log extends BuildingMaterial {
    // Log-specific logic can be added here
}

class Brick extends BuildingMaterial {
    // Brick-specific logic can be added here
}

class Nail extends BuildingMaterial {
    // Nail-specific logic can be added here
}

class Tool {
    // Tool-specific logic can be added here
}

class Hammer extends Tool {
    // Hammer-specific logic can be added here
}

class Saw extends Tool {
    // Saw-specific logic can be added here
}

class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private Hammer hammer;
    private Saw saw;

    /**
     * Gets the unique identifier of the carpenter.
     * @return The cid of the carpenter.
     */
    public String getCid() {
        return cid;
    }

    /**
     * Gets the name of the carpenter.
     * @return The name of the carpenter.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the carpenter.
     * @param n The new name of the carpenter.
     */
    public void setName(String n) {
        name = n;
    }

    /**
     * Gets the hourly wage of the carpenter.
     * @return The hourly wage of the carpenter.
     */
    public double getHourlyWage() {
        return hourlyWage;
    }

    /**
     * Sets the hourly wage of the carpenter.
     * @param w The new hourly wage of the carpenter.
     */
    public void setHourlyWage(double w) {
        hourlyWage = w;
    }

    /**
     * Gets the house the carpenter is assigned to.
     * @return The assigned house.
     */
    public House getAssignedHouse() {
        return assignedHouse;
    }

    /**
     * Placeholder method to simulate using a hammer.
     * @param hammer The hammer used by the carpenter.
     */
    public void useHammer(Hammer hammer) {
        // Implementation can be added here
    }

    /**
     * Placeholder method to simulate using a saw.
     * @param saw The saw used by the carpenter.
     */
    public void useSaw(Saw saw) {
        // Implementation can be added here
    }

    /**
     * Gets the hammer used by the carpenter.
     * @return The hammer used by the carpenter.
     */
    public Hammer getHammer() {
        return hammer;
    }

    /**
     * Gets the saw used by the carpenter.
     * @return The saw used by the carpenter.
     */
    public Saw getSaw() {
        return saw;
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

    /**
     * Creates a new House with the specified parameters.
     * @param hid The unique identifier of the house.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logCnt The count of logs in the house.
     * @param brickCnt The count of bricks in the house.
     * @param nailCnt The count of nails in the house.
     * @return The created House object if valid, otherwise null.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        if (rooms < 5 || rooms > 10 || brickCnt < 200 || brickCnt > 400 || nailCnt < 1000 || nailCnt > 2000) {
            return null;
        }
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
     * @return true if the carpenter was added, otherwise false.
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
     * Removes a carpenter from the house by cid.
     * @param cid The unique identifier of the carpenter to remove.
     * @return true if the carpenter was removed, otherwise false.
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
     * Adds or removes materials (logs, bricks, nails) and validates the counts.
     * @param material The type of material to add/remove.
     * @param delta The change in quantity of the material.
     * @return true if the material was added/removed successfully, otherwise false.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (material instanceof Log) {
            List<Log> target = logs;
            if (logs.size() + delta < 5 || logs.size() + delta > 10) {
                return false;
            }
        } else if (material instanceof Brick) {
            List<Brick> target = bricks;
            if (bricks.size() + delta < 200 || bricks.size() + delta > 400) {
                return false;
            }
        } else if (material instanceof Nail) {
            List<Nail> target = nails;
            if (nails.size() + delta < 1000 || nails.size() + delta > 2000) {
                return false;
            }
        } else {
            return false;
        }

        if (delta > 0) {
            for (int i = 0; i < delta; i++) {
                target.add((BuildingMaterial) material);
            }
        } else {
            for (int i = 0; i < -delta; i++) {
                target.remove(material);
            }
        }
        return true;
    }

    /**
     * Removes materials and validates the counts.
     * @param material The type of material to remove.
     * @param delta The change in quantity of the material.
     * @return true if the material was removed successfully, otherwise false.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        return addMaterial(material, -delta);
    }

    /**
     * Calculates the daily labour cost based on the assigned carpenters' hourly wages.
     * @return The daily labour cost.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0;
    }

    // Getters and setters for private properties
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
}