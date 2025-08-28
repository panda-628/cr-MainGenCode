package com.example.softwareengineeringexam;

import java.util.*;

/**
 * Represents a house built with specific materials and having a certain number of rooms and floors.
 */
 class House {
    private final String hid;
    private final int numberOfRooms;
    private final int numberOfFloors;
    private List<Log> logs;
    private List<Brick> bricks;
    private List<Nail> nails;
    private List<Carpenter> carpenters;

    /**
     * Constructs a house with given attributes.
     * @param hid the unique identifier of the house
     * @param rooms the number of rooms
     * @param floors the number of floors
     * @param logs the list of logs
     * @param bricks the list of bricks
     * @param nails the list of nails
     */
    public House(String hid, int rooms, int floors, List<Log> logs, List<Brick> bricks, List<Nail> nails) {
        this.hid = hid;
        this.numberOfRooms = rooms;
        this.numberOfFloors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new ArrayList<>();
    }

    /**
     * Retrieves the unique identifier of the house.
     * @return the hid string
     */
    public String getHid() {
        return hid;
    }

    /**
     * Sets the unique identifier of the house.
     * @param hid the new hid string
     */
    public void setHid(String hid) {
        this.hid = hid;
    }

    /**
     * Retrieves the number of rooms in the house.
     * @return the number of rooms
     */
    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    /**
     * Sets the number of rooms in the house.
     * @param rooms the new number of rooms
     */
    public void setNumberOfRooms(int rooms) {
        this.numberOfRooms = rooms;
    }

    /**
     * Retrieves the number of floors in the house.
     * @return the number of floors
     */
    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    /**
     * Sets the number of floors in the house.
     * @param floors the new number of floors
     */
    public void setNumberOfFloors(int floors) {
        this.numberOfFloors = floors;
    }

    /**
     * Retrieves the list of logs in the house.
     * @return the list of logs
     */
    public List<Log> getLogs() {
        return logs;
    }

    /**
     * Sets the list of logs in the house.
     * @param logs the new list of logs
     */
    public void setLogs(List<Log> logs) {
        this.logs = logs;
    }

    /**
     * Retrieves the list of bricks in the house.
     * @return the list of bricks
     */
    public List<Brick> getBricks() {
        return bricks;
    }

    /**
     * Sets the list of bricks in the house.
     * @param bricks the new list of bricks
     */
    public void setBricks(List<Brick> bricks) {
        this.bricks = bricks;
    }

    /**
     * Retrieves the list of nails in the house.
     * @return the list of nails
     */
    public List<Nail> getNails() {
        return nails;
    }

    /**
     * Sets the list of nails in the house.
     * @param nails the new list of nails
     */
    public void setNails(List<Nail> nails) {
        this.nails = nails;
    }

    /**
     * Retrieves the list of carpenters assigned to the house.
     * @return the list of carpenters
     */
    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    /**
     * Adds a new carpenter to the house.
     * @param carpenter the carpenter to add
     * @return true if added successfully, false otherwise
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getCid() != null && 
            (carpenter.getCid().containsValue(carpenter.getCid().iterator().next())) == false) {
            return false;
        }
        carpenter.setAssignedHouse(this);
        this.carpenters.add(carpenter);
        return true;
    }

    /**
     * Removes a carpenter from the house.
     * @param cid the carpenter's cid to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : this.carpenters) {
            if (carpenter.getCid().containsValue(cid)) {
                carpenter.setAssignedHouse(null);
                this.carpenters.remove(carpenter);
                return true;
            }
        }
        return false;
    }

    /**
     * Validates and adds new building materials to the house.
     * @param material the material to add
     * @param delta the change in quantity (positive for add, negative for remove)
     * @return true if added successfully, false otherwise
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        switch (material.getClass().getImmediateSuperclass().getName().toLowerCase()) {
            case "log":
                return addLogs(delta);
            case "brick":
                return addBricks(delta);
            case "nail":
                return addNails(delta);
            default:
                return false;
        }
    }

    /**
     * Adds logs to the house.
     * @param delta the change in number of logs
     * @return true if added successfully, false otherwise
     */
    private boolean addLogs(int delta) {
        if (delta < 0) {
            return false;
        }
        int newLogsCount = logs.size() + delta;
        if (newLogsCount < 5 || newLogsCount > 10) {
            return false;
        }
        for (int i = 0; i < delta; i++) {
            logs.add(new Log());
        }
        return true;
    }

    /**
     * Adds bricks to the house.
     * @param delta the change in number of bricks
     * @return true if added successfully, false otherwise
     */
    private boolean addBricks(int delta) {
        if (delta < 0) {
            return false;
        }
        int newBricksCount = bricks.size() + delta;
        if (newBricksCount < 200 || newBricksCount > 400) {
            return false;
        }
        for (int i = 0; i < delta; i++) {
            bricks.add(new Brick());
        }
        return true;
    }

    /**
     * Adds nails to the house.
     * @param delta the change in number of nails
     * @return true if added successfully, false otherwise
     */
    private boolean addNails(int delta) {
        if (delta < 0) {
            return false;
        }
        int newNailsCount = nails.size() + delta;
        if (newNailsCount < 1000 || newNailsCount > 2000) {
            return false;
        }
        for (int i = 0; i < delta; i++) {
            nails.add(new Nail());
        }
        return true;
    }

    /**
     * Removes materials from the house.
     * @param material the material to remove
     * @param delta the negative change in quantity
     * @return true if removed successfully, false otherwise
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        switch (material.getClass().getImmediateSuperclass().getName().toLowerCase()) {
            case "log":
                return removeLogs(delta);
            case "brick":
                return removeBricks(delta);
            case "nail":
                return removeNails(delta);
            default:
                return false;
        }
    }

    /**
     * Removes logs from the house.
     * @param delta the negative change in number of logs
     * @return true if removed successfully, false otherwise
     */
    private boolean removeLogs(int delta) {
        if (delta < 0) {
            return false;
        }
        int currentLogs = logs.size();
        if (currentLogs < 5 || currentLogs > 10) {
            return false;
        }
        for (int i = 0; i < Math.abs(delta); i++) {
            logs.remove(logs.size() - 1);
        }
        return true;
    }

    /**
     * Removes bricks from the house.
     * @param delta the negative change in number of bricks
     * @return true if removed successfully, false otherwise
     */
    private boolean removeBricks(int delta) {
        if (delta < 0) {
            return false;
        }
        int currentBricks = bricks.size();
        if (currentBricks < 200 || currentBricks > 400) {
            return false;
        }
        for (int i = 0; i < Math.abs(delta); i++) {
            bricks.remove(bricks.size() - 1);
        }
        return true;
    }

    /**
     * Removes nails from the house.
     * @param delta the negative change in number of nails
     * @return true if removed successfully, false otherwise
     */
    private boolean removeNails(int delta) {
        if (delta < 0) {
            return false;
        }
        int currentNails = nails.size();
        if (currentNails < 1000 || currentNails > 2000) {
            return false;
        }
        for (int i = 0; i < Math.abs(delta); i++) {
            nails.remove(nails.size() - 1);
        }
        return true;
    }

    /**
     * Calculates the daily labor cost of the house.
     * @return the daily labor cost rounded to two decimal places
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0.0;
        for (Carpenter carpenter : this.carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 100.0) / 100.0;
    }

    /**
     * Creates a new house with given parameters.
     * @param hid the unique identifier of the house
     * @param rooms the number of rooms
     * @param floors the number of floors
     * @param logCount the number of logs
     * @param brickCount the number of bricks
     * @param nailCount the number of nails
     * @return the created house
     */
    public static House createHouse(String hid, int rooms, int floors, int logCount, int brickCount, int nailCount) {
        return new House(hid, rooms, floors, 
                         new ArrayList<>(Collections.nCopies(logCount, Log::new)),
                         new ArrayList<>(Collections.nCopies(brickCount, Brick::new)),
                         new ArrayList<>(Collections.nCopies(nailCount, Nail::new)));
    }
}

package com.example.softwareengineeringexam;

import java.util.List;

/**
 * Represents a carpenter with their hourly wage and assigned house.
 */
 class Carpenter {
    private final String cid;
    private final String name;
    private double hourlyWage;
    private House assignedHouse;

    /**
     * Constructs a carpenter with given attributes.
     * @param cid the carpenter's cid
     * @param name the carpenter's name
     * @param hourlyWage the carpenter's hourly wage
     * @param assignedHouse the house the carpenter is assigned to
     */
    public Carpenter(String cid, String name, double hourlyWage, House assignedHouse) {
        this(cid, name, hourlyWage, assignedHouse);
    }

    /**
     * Retrieves the carpenter's cid.
     * @return the cid string
     */
    public String getCid() {
        return cid;
    }

    /**
     * Sets the carpenter's cid.
     * @param cid the new cid string
     */
    public void setCid(String cid) {
        this.cid = cid;
    }

    /**
     * Retrieves the carpenter's name.
     * @return the name string
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the carpenter's name.
     * @param name the new name string
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the carpenter's hourly wage.
     * @return the hourly wage
     */
    public double getHourlyWage() {
        return hourlyWage;
    }

    /**
     * Sets the carpenter's hourly wage.
     * @param wage the new hourly wage
     */
    public void setHourlyWage(double wage) {
        this.hourlyWage = wage;
    }

    /**
     * Retrieves the assigned house.
     * @return the assigned house
     */
    public House getAssignedHouse() {
        return assignedHouse;
    }

    /**
     * Sets the assigned house.
     * @param house the new house
     */
    public void setAssignedHouse(House house) {
        assignedHouse = house;
    }
}

package com.example.softwareengineeringexam;

import java.util.List;

/**
 * Represents a building material.
 */
public abstract class Tool {
    public abstract getToolName();
}

/**
 * A hammer used by a carpenter.
 */
 class Hammer extends Tool {
    public Hammer() {
        super();
    }
}

/**
 * A saw used by a carpenter.
 */
 class Saw extends Tool {
    public Saw() {
        super();
    }
}

 class Carpenter extends ... {
    private final List<Tool> tools;

    public void useHammer(Hammer hammer) {
        tools.add(hammer);
    }

    public void useSaw(Saw saw) {
        tools.add(saw);
    }

    public Hammer getHammer() {
        return tools.get(0);
    }

    public Saw getSaw() {
        return tools.get(1);
    }
}