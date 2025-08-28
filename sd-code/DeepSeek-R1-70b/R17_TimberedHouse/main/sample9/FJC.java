 class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse assignedHouse;

public Carpenter() {
        this.assignedHouse = null;
    }
    public Carpenter(int cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.assignedHouse = null;
    }

    // Getters and setters
    public int getCid() { return cid; }
    public void setCid(int cid) { this.cid = cid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public TimberedHouse getAssignedHouse() { return assignedHouse; }
    public void setAssignedHouse(TimberedHouse assignedHouse) { this.assignedHouse = assignedHouse; }
}

 class TimberedHouse {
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
    public TimberedHouse(int hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new java.util.ArrayList<>();
    }

    // Getters and setters
    public int getHid() { return hid; }
    public void setHid(int hid) { this.hid = hid; }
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

    /**
     * Creates a new TimberedHouse instance if the provided material counts are within valid ranges.
     * @param hid The unique identifier for the house.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logs The number of logs (must be between 5 and 10).
     * @param bricks The number of bricks (must be between 200 and 400).
     * @param nails The number of nails (must be between 1000 and 2000).
     * @return A new TimberedHouse instance if valid, null otherwise.
     */
    public static TimberedHouse createTimberedHouse(int hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10) return null;
        if (bricks < 200 || bricks > 400) return null;
        if (nails < 1000 || nails > 2000) return null;
        return new TimberedHouse(hid, rooms, floors, logs, bricks, nails);
    }

    /**
     * Adds a carpenter to this house if they are not already assigned to another house.
     * @param carpenter The carpenter to add.
     * @return true if successfully added, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter == null || carpenter.getAssignedHouse() != null) {
            return false;
        }
        if (carpenter.getAssignedHouse() == null) {
            carpenter.setAssignedHouse(this);
            return this.carpenters.add(carpenter);
        }
        return false;
    }

    /**
     * Removes a carpenter from this house.
     * @param carpenter The carpenter to remove.
     * @return true if successfully removed, false otherwise.
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        boolean removed = this.carpenters.remove(carpenter);
        if (removed) {
            carpenter.setAssignedHouse(null);
        }
        return removed;
    }

    /**
     * Adds a specified number of logs to this house, if within the valid range.
     * @param delta The number of logs to add.
     * @return true if successful, false otherwise.
     */
    public boolean addLogs(int delta) {
        int newLogs = this.logs + delta;
        if (newLogs < 5 || newLogs > 10) {
            return false;
        }
        this.logs = newLogs;
        return true;
    }

    /**
     * Removes a specified number of logs from this house, if within the valid range.
     * @param delta The number of logs to remove.
     * @return true if successful, false otherwise.
     */
    public boolean removeLogs(int delta) {
        int newLogs = this.logs - delta;
        if (newLogs < 5 || newLogs > 10) {
            return false;
        }
        this.logs = newLogs;
        return true;
    }

    /**
     * Adds a specified number of bricks to this house, if within the valid range.
     * @param delta The number of bricks to add.
     * @return true if successful, false otherwise.
     */
    public boolean addBricks(int delta) {
        int newBricks = this.bricks + delta;
        if (newBricks < 200 || newBricks > 400) {
            return false;
        }
        this.bricks = newBricks;
        return true;
    }

    /**
     * Removes a specified number of bricks from this house, if within the valid range.
     * @param delta The number of bricks to remove.
     * @return true if successful, false otherwise.
     */
    public boolean removeBricks(int delta) {
        int newBricks = this.bricks - delta;
        if (newBricks < 200 || newBricks > 400) {
            return false;
        }
        this.bricks = newBricks;
        return true;
    }

    /**
     * Adds a specified number of nails to this house, if within the valid range.
     * @param delta The number of nails to add.
     * @return true if successful, false otherwise.
     */
    public boolean addNails(int delta) {
        int newNails = this.nails + delta;
        if (newNails < 1000 || newNails > 2000) {
            return false;
        }
        this.nails = newNails;
        return true;
    }

    /**
     * Removes a specified number of nails from this house, if within the valid range.
     * @param delta The number of nails to remove.
     * @return true if successful, false otherwise.
     */
    public boolean removeNails(int delta) {
        int newNails = this.nails - delta;
        if (newNails < 1000 || newNails > 2000) {
            return false;
        }
        this.nails = newNails;
        return true;
    }

    /**
     * Calculates the daily labor cost for this house by summing the hourly wages of all assigned carpenters and multiplying by 8 hours.
     * @return The daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalHourly = 0.0;
        for (Carpenter carpenter : this.carpenters) {
            totalHourly += carpenter.getHourlyWage();
        }
        double dailyCost = totalHourly * 8;
        return Math.round(dailyCost * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:34:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
