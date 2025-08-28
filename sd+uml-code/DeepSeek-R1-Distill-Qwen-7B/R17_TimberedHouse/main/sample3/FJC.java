package com.example.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house with specific materials and a list of assigned carpenters.
 */
 class House {
    private final String hid;
    private final int numberOfRooms;
    private final int numberOfFloors;
    private final List<Log> logs;
    private final List<Brick> bricks;
    private final List<Nail> nails;
    private final List<Carpenter> carpenters;

    /**
     * Constructs a house with given properties.
     */
    public House(String hid, int numberOfRooms, int numberOfFloors, List<Log> logs, List<Brick> bricks, List<Nail> nails, List<Carpenter> carpenters) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = carpenters;
    }

    /**
     * Retrieves the house's unique identifier.
     */
    public String getHid() {
        return hid;
    }

    /**
     * Sets the house's unique identifier.
     */
    public void setHid(String newHid) {
        hid = newHid;
    }

    /**
     * Retrieves the number of rooms in the house.
     */
    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    /**
     * Sets the number of rooms in the house.
     */
    public void setNumberOfRooms(int newRooms) {
        numberOfRooms = newRooms;
    }

    /**
     * Retrieves the number of floors in the house.
     */
    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    /**
     * Sets the number of floors in the house.
     */
    public void setNumberOfFloors(int newFloors) {
        numberOfFloors = newFloors;
    }

    /**
     * Retrieves the list of logs.
     */
    public List<Log> getLogs() {
        return logs;
    }

    /**
     * Sets the list of logs.
     */
    public void setLogs(List<Log> logs) {
        this.logs = logs;
    }

    /**
     * Retrieves the list of bricks.
     */
    public List<Brick> getBricks() {
        return bricks;
    }

    /**
     * Sets the list of bricks.
     */
    public void setBricks(List<Brick> bricks) {
        this.bricks = bricks;
    }

    /**
     * Retrieves the list of nails.
     */
    public List<Nail> getNails() {
        return nails;
    }

    /**
     * Sets the list of nails.
     */
    public void setNails(List<Nail> nails) {
        this.nails = nails;
    }

    /**
     * Retrieves the list of assigned carpenters.
     */
    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    /**
     * Sets the list of assigned carpenters.
     */
    public void setCarpenters(List<Carpenter> carpenters) {
        this.carpenters = carpenters;
    }

    /**
     * Creates a new house with given specifications.
     */
    public static House createHouse(String hid, int rooms, int floors, int logCount, int brickCount, int nailCount) {
        if (logCount < 5 || logCount > 10 || brickCount < 200 || brickCount > 400 || nailCount < 1000 || nailCount > 2000) {
            return null;
        }
        List<Log> logs = new ArrayList<>();
        for (int i = 0; i < logCount; i++) {
            logs.add(new Log());
        }
        List<Brick> bricks = new ArrayList<>();
        for (int i = 0; i < brickCount; i++) {
            bricks.add(new Brick());
        }
        List<Nail> nails = new ArrayList<>();
        for (int i = 0; i < nailCount; i++) {
            nails.add(new Nail());
        }
        List<Carpenter> carpenters = new ArrayList<>();
        return new House(hid, rooms, floors, logs, bricks, nails, carpenters);
    }

    /**
     * Adds a carpenter to the house.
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
     * Removes a carpenter from the house.
     */
    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : this.carpenters) {
            if (carpenter.getCid().equals(cid)) {
                this.carpenters.remove(carpenter);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds building materials to the house.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (delta <= 0) {
            return false;
        }
        if (material instanceof Log) {
            List<Log> logs = this.logs;
            if (logs.getLogs().size() + delta > 10) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                logs.add(new Log());
            }
        } else if (material instanceof Brick) {
            List<Brick> bricks = this.bricks;
            if (bricks.getBricks().size() + delta > 400) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                bricks.add(new Brick());
            }
        } else if (material instanceof Nail) {
            List<Nail> nails = this.nails;
            if (nails.getNails().size() + delta > 2000) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                nails.add(new Nail());
            }
        }
        return true;
    }

    /**
     * Removes building materials from the house.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (delta <= 0) {
            return false;
        }
        if (material instanceof Log) {
            List<Log> logs = this.logs;
            if (logs.getLogs().size() - delta < 5) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                logs.remove((Log) logs.remove(logs.size() - 1));
            }
        } else if (material instanceof Brick) {
            List<Brick> bricks = this.bricks;
            if (bricks.getBricks().size() - delta < 200) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                bricks.remove((Brick) bricks.remove(bricks.size() - 1));
            }
        } else if (material instanceof Nail) {
            List<Nail> nails = this.nails;
            if (nails.getNails().size() - delta < 1000) {
                return false;
            }
            for (int i = 0; i < delta; i++) {
                nails.remove((Nail) nails.remove(nails.size() - 1));
            }
        }
        return true;
    }

    /**
     * Calculates the daily labor cost of the house.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0.0;
        for (Carpenter carpenter : this.carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 100.0) / 100.0;
    }
}

/**
 * Represents a carpenter with their unique identifier, name, hourly wage, and assigned house.
 */
 class Carpenter {
    private final String cid;
    private final String name;
    private final double hourlyWage;
    private final House assignedHouse;

    /**
     * Constructs a carpenter with given properties.
     */
    public Carpenter(String cid, String name, double hourlyWage, House assignedHouse) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.assignedHouse = assignedHouse;
    }

    /**
     * Retrieves the carpenter's unique identifier.
     */
    public String getCid() {
        return cid;
    }

    /**
     * Sets the carpenter's unique identifier.
     */
    public void setCid(String newCid) {
        cid = newCid;
    }

    /**
     * Retrieves the carpenter's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the carpenter's name.
     */
    public void setName(String newName) {
        name = newName;
    }

    /**
     * Retrieves the carpenter's hourly wage.
     */
    public double getHourlyWage() {
        return hourlyWage;
    }

    /**
     * Sets the carpenter's hourly wage.
     */
    public void setHourlyWage(double newWage) {
        hourlyWage = newWage;
    }

    /**
     * Retrieves the house this carpenter is assigned to.
     */
    public House getAssignedHouse() {
        return assignedHouse;
    }

    /**
     * Sets the house this carpenter is assigned to.
     */
    public void setAssignedHouse(House assignedHouse) {
        assignedHouse = assignedHouse;
    }
}