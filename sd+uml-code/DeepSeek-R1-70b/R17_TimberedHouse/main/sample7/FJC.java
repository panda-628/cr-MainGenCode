package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a building material.
 */
abstract class BuildingMaterial {
}

/**
 * Class representing a Log building material.
 */
class Log extends BuildingMaterial {
}

/**
 * Class representing a Brick building material.
 */
class Brick extends BuildingMaterial {
}

/**
 * Class representing a Nail building material.
 */
class Nail extends BuildingMaterial {
}

/**
 * Abstract class representing a Tool.
 */
abstract class Tool {
}

/**
 * Class representing a Hammer tool.
 */
class Hammer extends Tool {
}

/**
 * Class representing a Saw tool.
 */
class Saw extends Tool {
}

/**
 * Class representing a Carpenter with their details and tools.
 */
class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private House assignedHouse;
    private Hammer hammer;
    private Saw saw;

    /**
     * Constructor for Carpenter.
     * @param cid Unique identifier for the carpenter.
     * @param name Name of the carpenter.
     * @param hourlyWage Hourly wage of the carpenter.
     */
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.hammer = new Hammer();
        this.saw = new Saw();
    }

    // Getters and Setters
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

    public Hammer getHammer() {
        return hammer;
    }

    public Saw getSaw() {
        return saw;
    }

    /**
     * Method to use the hammer tool.
     */
    public void useHammer(Hammer hammer) {
        // Using the hammer for work
    }

    /**
     * Method to use the saw tool.
     */
    public void useSaw(Saw saw) {
        // Using the saw for work
    }
}

/**
 * Class representing a House with its properties and methods.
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
     * Constructor for House.
     * @param hid Unique identifier for the house.
     * @param numberOfRooms Number of rooms in the house.
     * @param numberOfFloors Number of floors in the house.
     */
    private House(String hid, int numberOfRooms, int numberOfFloors) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
        this.logs = new ArrayList<>();
        this.bricks = new ArrayList<>();
        this.nails = new ArrayList<>();
        this.carpenters = new ArrayList<>();
    }

    /**
     * Static factory method to create a new House instance.
     * @param hid Unique identifier for the house.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logCnt Number of logs (must be between 5 and 10).
     * @param brickCnt Number of bricks (must be between 200 and 400).
     * @param nailCnt Number of nails (must be between 1000 and 2000).
     * @return A new House instance if all validations pass, otherwise null.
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

    // Getters and Setters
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
     * Method to add a carpenter to the house.
     * @param carpenter The carpenter to be added.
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
     * Method to remove a carpenter from the house using their cid.
     * @param cid The cid of the carpenter to be removed.
     * @return true if successfully removed, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                carpenter.setAssignedHouse(null);
                this.carpenters.remove(carpenter);
                return true;
            }
        }
        return false;
    }

    /**
     * Method to add a certain number of building materials.
     * @param material The type of material to add.
     * @param delta The number of items to add.
     * @return true if addition is successful, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        int currentCount = 0;
        List<? extends BuildingMaterial> materialList = null;

        if (material instanceof Log) {
            currentCount = logs.size();
            materialList = logs;
        } else if (material instanceof Brick) {
            currentCount = bricks.size();
            materialList = bricks;
        } else if (material instanceof Nail) {
            currentCount = nails.size();
            materialList = nails;
        }

        int newCount = currentCount + delta;
        if (material instanceof Log && (newCount < 5 || newCount > 10)) {
            return false;
        }
        if (material instanceof Brick && (newCount < 200 || newCount > 400)) {
            return false;
        }
        if (material instanceof Nail && (newCount < 1000 || newCount > 2000)) {
            return false;
        }

        for (int i = 0; i < delta; i++) {
            if (material instanceof Log) {
                materialList.add(new Log());
            } else if (material instanceof Brick) {
                materialList.add(new Brick());
            } else if (material instanceof Nail) {
                materialList.add(new Nail());
            }
        }
        return true;
    }

    /**
     * Method to remove a certain number of building materials.
     * @param material The type of material to remove.
     * @param delta The number of items to remove.
     * @return true if removal is successful, false otherwise.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        int currentCount = 0;
        List<? extends BuildingMaterial> materialList = null;

        if (material instanceof Log) {
            currentCount = logs.size();
            materialList = logs;
        } else if (material instanceof Brick) {
            currentCount = bricks.size();
            materialList = bricks;
        } else if (material instanceof Nail) {
            currentCount = nails.size();
            materialList = nails;
        }

        int newCount = currentCount - delta;
        if (newCount < 0) {
            return false;
        }
        if (material instanceof Log && newCount < 5) {
            return false;
        }
        if (material instanceof Brick && newCount < 200) {
            return false;
        }
        if (material instanceof Nail && newCount < 1000) {
            return false;
        }

        for (int i = 0; i < delta; i++) {
            if (!materialList.isEmpty()) {
                materialList.remove(materialList.size() - 1);
            } else {
                return false;
            }
        }
        return true;
    }

    /**
     * Method to calculate the daily labour cost for the house.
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