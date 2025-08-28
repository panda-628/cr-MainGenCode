import java.util.ArrayList;
import java.util.List;

 class TimberedHouse {
    private String hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters;

public TimberedHouse() {
        this.carpenters = new ArrayList<>();
    }
    public TimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.carpenters = new ArrayList<>();
        if (createHouse(rooms, floors, logs, bricks, nails)) {
            this.logs = logs;
            this.bricks = bricks;
            this.nails = nails;
        }
    }

    /**
     * Create a timbered house.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logs Number of logs required.
     * @param bricks Number of bricks required.
     * @param nails Number of nails required.
     * @return True if the house is created successfully, otherwise false.
     */
    public boolean createHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false;
        }
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        return true;
    }

    /**
     * Add a carpenter to the house.
     * @param carpenter The carpenter to add.
     * @return True if the carpenter is added successfully, otherwise false.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            return false;
        }
        carpenters.add(carpenter);
        carpenter.assignToHouse(this);
        return true;
    }

    /**
     * Remove a carpenter from the house.
     * @param carpenter The carpenter to remove.
     * @return True if the carpenter is removed successfully, otherwise false.
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        if (!carpenters.remove(carpenter)) {
            return false;
        }
        carpenter.removeFromHouse();
        return true;
    }

    /**
     * Add building materials to the house.
     * @param logs Number of logs to add.
     * @param bricks Number of bricks to add.
     * @param nails Number of nails to add.
     * @return True if the materials are added successfully, otherwise false.
     */
    public boolean addBuildingMaterials(int logs, int bricks, int nails) {
        this.logs += logs;
        this.bricks += bricks;
        this.nails += nails;
        return validateMaterials();
    }

    /**
     * Remove building materials from the house.
     * @param logs Number of logs to remove.
     * @param bricks Number of bricks to remove.
     * @param nails Number of nails to remove.
     * @return True if the materials are removed successfully, otherwise false.
     */
    public boolean removeBuildingMaterials(int logs, int bricks, int nails) {
        this.logs -= logs;
        this.bricks -= bricks;
        this.nails -= nails;
        return validateMaterials();
    }

    /**
     * Validate the number of building materials.
     * @return True if the materials are within the allowed ranges, otherwise false.
     */
    private boolean validateMaterials() {
        return this.logs >= 5 && this.logs <= 10 &&
               this.bricks >= 200 && this.bricks <= 400 &&
               this.nails >= 1000 && this.nails <= 2000;
    }

    /**
     * Calculate the daily labour cost for the house.
     * @return The daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0;
    }

    // Getters and Setters
    public String getHid() {
        return hid;
    }

    public void setHid(String hid) {
        this.hid = hid;
    }

    public int getRooms() {
        return rooms;
    }

    public void setRooms(int rooms) {
        this.rooms = rooms;
    }

    public int getFloors() {
        return floors;
    }

    public void setFloors(int floors) {
        this.floors = floors;
    }

    public int getLogs() {
        return logs;
    }

    public void setLogs(int logs) {
        this.logs = logs;
    }

    public int getBricks() {
        return bricks;
    }

    public void setBricks(int bricks) {
        this.bricks = bricks;
    }

    public int getNails() {
        return nails;
    }

    public void setNails(int nails) {
        this.nails = nails;
    }

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    public void setCarpenters(List<Carpenter> carpenters) {
        this.carpenters = carpenters;
    }
}

 class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse assignedHouse;

public Carpenter() {
    }
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

    /**
     * Assign the carpenter to a house.
     * @param house The house to assign to.
     */
    public void assignToHouse(TimberedHouse house) {
        this.assignedHouse = house;
    }

    /**
     * Remove the carpenter from the current house.
     */
    public void removeFromHouse() {
        this.assignedHouse = null;
    }

    /**
     * Get the assigned house.
     * @return The assigned house.
     */
    public TimberedHouse getAssignedHouse() {
        return assignedHouse;
    }

    // Getters and Setters
    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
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
}
/*=== COMPILE LOG ===
2025-06-29 11:58:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
