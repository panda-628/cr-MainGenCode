// House.java
package com.example softwareengineeringexam;

import java.util.List;

/**
 * Represents a house with specific characteristics and materials.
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
     * @param hid The unique identifier of the house.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logs The list of logs.
     * @param bricks The list of bricks.
     * @param nails The list of nails.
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
     * @return The hid of the house.
     */
    public String getHid() {
        return hid;
    }

    /**
     * Sets the unique identifier of the house.
     * @param hid The new hid of the house.
     */
    public void setHid(String hid) {
        this.hid = hid;
    }

    /**
     * Retrieves the number of rooms in the house.
     * @return The number of rooms.
     */
    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    /**
     * Sets the number of rooms in the house.
     * @param rooms The new number of rooms.
     */
    public void setNumberOfRooms(int rooms) {
        this.numberOfRooms = rooms;
    }

    /**
     * Retrieves the number of floors in the house.
     * @return The number of floors.
     */
    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    /**
     * Sets the number of floors in the house.
     * @param floors The new number of floors.
     */
    public void setNumberOfFloors(int floors) {
        this.numberOfFloors = floors;
    }

    /**
     * Retrieves the list of logs in the house.
     * @return The list of logs.
     */
    public List<Log> getLogs() {
        return logs;
    }

    /**
     * Sets the list of logs in the house.
     * @param logs The new list of logs.
     */
    public void setLogs(List<Log> logs) {
        this.logs = logs;
    }

    /**
     * Retrieves the list of bricks in the house.
     * @return The list of bricks.
     */
    public List<Brick> getBricks() {
        return bricks;
    }

    /**
     * Sets the list of bricks in the house.
     * @param bricks The new list of bricks.
     */
    public void setBricks(List<Brick> bricks) {
        this.bricks = bricks;
    }

    /**
     * Retrieves the list of nails in the house.
     * @return The list of nails.
     */
    public List<Nail> getNails() {
        return nails;
    }

    /**
     * Sets the list of nails in the house.
     * @param nails The new list of nails.
     */
    public void setNails(List<Nail> nails) {
        this.nails = nails;
    }

    /**
     * Retrieves the list of assigned carpenters in the house.
     * @return The list of carpenters.
     */
    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    /**
     * Sets the list of assigned carpenters in the house.
     * @param carpenters The new list of carpenters.
     */
    public void setCarpenters(List<Carpenter> carpenters) {
        this.carpenters = carpenters;
    }

    /**
     * Validates that the number of logs is within the allowed range.
     * @param logs The number of logs to validate.
     */
    private boolean validateLogs(int logs) {
        return logs >= 5 && logs <= 10;
    }

    /**
     * Validates that the number of bricks is within the allowed range.
     * @param bricks The number of bricks to validate.
     */
    private boolean validateBricks(int bricks) {
        return bricks >= 200 && bricks <= 400;
    }

    /**
     * Validates that the number of nails is within the allowed range.
     * @param nails The number of nails to validate.
     */
    private boolean validateNails(int nails) {
        return nails >= 1000 && nails <= 2000;
    }

    /**
     * Validates that the addition/removal of materials is within the allowed ranges.
     * @param delta The change in quantity.
     * @return True if the change is valid, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material, int delta) {
        switch (material) {
            case Log:
                if (!validateLogs(getLogs().size() + delta)) {
                    return false;
                }
                addLogs(delta);
                break;
            case Brick:
                if (!validateBricks(getBricks().size() + delta)) {
                    return false;
                }
                addBricks(delta);
                break;
            case Nail:
                if (!validateNails(getNails().size() + delta)) {
                    return false;
                }
                addNails(delta);
                break;
            default:
                return false;
        }
        return true;
    }

    /**
     * Removes materials from the house.
     * @param material The material to remove.
     * @param delta The negative change in quantity.
     * @return True if the removal is valid, false otherwise.
     */
    public boolean removeMaterial(BuildingMaterial material, int delta) {
        switch (material) {
            case Log:
                if (getLogs().size() >= delta) {
                    removeLogs(delta);
                    return true;
                }
                return false;
            case Brick:
                if (getBricks().size() >= delta) {
                    removeBricks(delta);
                    return true;
                }
                return false;
            case Nail:
                if (getNails().size() >= delta) {
                    removeNails(delta);
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    /**
     * Adds a carpenter to the house.
     * @param carpenter The carpenter to add.
     * @return True if added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (getCarpenters().contains(carpenter)) {
            return false;
        }
        addCarpenters(Collections.singletonList(carpenter));
        return true;
    }

    /**
     * Removes a carpenter from the house.
     * @param cid The carpenter's cid to remove.
     * @return True if removed successfully, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        List<Carpenter> existingCarpenters = getCarpenters();
        for (Carpenter carpenter : existingCarpenters) {
            if (carpenter.getCid().equals(cid)) {
                existingCarpenters.remove(carpenter);
                return true;
            }
        }
        return false;
    }

    /**
     * Calculates the daily labour cost of the house.
     * @return The total daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double total = 0;
        for (Carpenter carpenter : getCarpenters()) {
            total += carpenter.getHourlyWage();
        }
        return Math.round(total * 100.0) / 100.0;
    }
}