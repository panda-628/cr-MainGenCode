 class Carpenter {
    private static int nextCid = 1;
    private static java.util.List<Carpenter> allCarpenters = new java.util.ArrayList<>();

    private int cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse currentHouse;

public Carpenter() {
        this.currentHouse = null;
    }
    private Carpenter(int cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.currentHouse = null;
        allCarpenters.add(this);
    }

    /**
     * Creates a new carpenter with the given name and hourly wage.
     * @param name The carpenter's name. Must not be null or empty.
     * @param hourlyWage The carpenter's hourly wage. Must be positive.
     * @return true if the carpenter was created successfully, false otherwise.
     */
    public static boolean createCarpenter(String name, double hourlyWage) {
        if (name == null || name.isEmpty() || hourlyWage <= 0) {
            return false;
        }
        new Carpenter(nextCid++, name, hourlyWage);
        return true;
    }

    /**
     * Finds a carpenter by their unique CID.
     * @param cid The carpenter's ID to search for.
     * @return The carpenter with the matching CID, or null if not found.
     */
    public static Carpenter findCarpenterById(int cid) {
        for (Carpenter carpenter : allCarpenters) {
            if (carpenter.cid == cid) {
                return carpenter;
            }
        }
        return null;
    }

    // Getters and setters
    public int getCid() { return cid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public TimberedHouse getCurrentHouse() { return currentHouse; }
    public void setCurrentHouse(TimberedHouse currentHouse) { this.currentHouse = currentHouse; }
}

 class TimberedHouse {
    private static int nextHid = 1;
    private static java.util.List<TimberedHouse> allHouses = new java.util.ArrayList<>();

    private int hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private java.util.List<Carpenter> carpenters;

public TimberedHouse() {
        this.carpenters = new java.util.ArrayList<>();
    }
    private TimberedHouse(int hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new java.util.ArrayList<>();
        allHouses.add(this);
    }

    /**
     * Creates a new timbered house with the specified parameters.
     * @param rooms The number of rooms. Must be a positive integer.
     * @param floors The number of floors. Must be a positive integer.
     * @param logs The number of logs. Must be between 5 and 10 inclusive.
     * @param bricks The number of bricks. Must be between 200 and 400 inclusive.
     * @param nails The number of nails. Must be between 1000 and 2000 inclusive.
     * @return true if the house is created successfully, false otherwise.
     */
    public static boolean createTimberedHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false;
        }
        new TimberedHouse(nextHid++, rooms, floors, logs, bricks, nails);
        return true;
    }

    /**
     * Adds a carpenter to this house, provided they are not already assigned elsewhere.
     * @param cid The carpenter's unique ID.
     * @return true if the carpenter was added successfully, false otherwise.
     */
    public boolean addCarpenterToHouse(int cid) {
        Carpenter carpenter = Carpenter.findCarpenterById(cid);
        if (carpenter == null) {
            return false;
        }
        if (carpenter.getCurrentHouse() != null) {
            return false;
        }
        this.carpenters.add(carpenter);
        carpenter.setCurrentHouse(this);
        return true;
    }

    /**
     * Removes a carpenter from this house.
     * @param cid The carpenter's unique ID.
     * @return true if the carpenter was removed successfully, false otherwise.
     */
    public boolean removeCarpenterFromHouse(int cid) {
        Carpenter carpenter = Carpenter.findCarpenterById(cid);
        if (carpenter == null) {
            return false;
        }
        if (!this.carpenters.remove(carpenter)) {
            return false;
        }
        carpenter.setCurrentHouse(null);
        return true;
    }

    /**
     * Adds a specified number of logs to this house, if within the allowed range.
     * @param logsToAdd The number of logs to add.
     * @return true if the addition was successful, false otherwise.
     */
    public boolean addLogs(int logsToAdd) {
        int newLogs = this.logs + logsToAdd;
        if (newLogs < 5 || newLogs > 10) {
            return false;
        }
        this.logs = newLogs;
        return true;
    }

    /**
     * Removes a specified number of logs from this house, if within the allowed range.
     * @param logsToRemove The number of logs to remove.
     * @return true if the removal was successful, false otherwise.
     */
    public boolean removeLogs(int logsToRemove) {
        int newLogs = this.logs - logsToRemove;
        if (newLogs < 5 || newLogs > 10) {
            return false;
        }
        this.logs = newLogs;
        return true;
    }

    /**
     * Adds a specified number of bricks to this house, if within the allowed range.
     * @param bricksToAdd The number of bricks to add.
     * @return true if the addition was successful, false otherwise.
     */
    public boolean addBricks(int bricksToAdd) {
        int newBricks = this.bricks + bricksToAdd;
        if (newBricks < 200 || newBricks > 400) {
            return false;
        }
        this.bricks = newBricks;
        return true;
    }

    /**
     * Removes a specified number of bricks from this house, if within the allowed range.
     * @param bricksToRemove The number of bricks to remove.
     * @return true if the removal was successful, false otherwise.
     */
    public boolean removeBricks(int bricksToRemove) {
        int newBricks = this.bricks - bricksToRemove;
        if (newBricks < 200 || newBricks > 400) {
            return false;
        }
        this.bricks = newBricks;
        return true;
    }

    /**
     * Adds a specified number of nails to this house, if within the allowed range.
     * @param nailsToAdd The number of nails to add.
     * @return true if the addition was successful, false otherwise.
     */
    public boolean addNails(int nailsToAdd) {
        int newNails = this.nails + nailsToAdd;
        if (newNails < 1000 || newNails > 2000) {
            return false;
        }
        this.nails = newNails;
        return true;
    }

    /**
     * Removes a specified number of nails from this house, if within the allowed range.
     * @param nailsToRemove The number of nails to remove.
     * @return true if the removal was successful, false otherwise.
     */
    public boolean removeNails(int nailsToRemove) {
        int newNails = this.nails - nailsToRemove;
        if (newNails < 1000 || newNails > 2000) {
            return false;
        }
        this.nails = newNails;
        return true;
    }

    /**
     * Calculates the daily labour cost for this house by summing each assigned carpenter's hourly wage and multiplying by 8 hours.
     * @return The daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double total = 0.0;
        for (Carpenter carpenter : this.carpenters) {
            total += carpenter.getHourlyWage();
        }
        total *= 8;
        return Math.round(total * 100.0) / 100.0;
    }

    // Getters and setters
    public int getHid() { return hid; }
    public int getRooms() { return rooms; }
    public void setRooms(int rooms) { this.rooms = rooms; }
    public int getFloors() { return floors; }
    public void setFloors(int floors) { this.floors = floors; }
    public int getLogs() { return logs; }
    public void setLogs(int logs) { this.logs = logs; }
    public int getBricks() { return bricks; }
    public void setBricks(int bricks) { this.bricks = bricks; }
    public int getNails() { return nails; }
    public void setNails(int nails) { this.nails = nails; }
    public java.util.List<Carpenter> getCarpenters() { return carpenters; }
    public void setCarpenters(java.util.List<Carpenter> carpenters) { this.carpenters = carpenters; }
}
/*=== COMPILE LOG ===
2025-06-29 21:48:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
