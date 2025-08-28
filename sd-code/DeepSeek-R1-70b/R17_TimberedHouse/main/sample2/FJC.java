/**
 * Represents a carpenter who can be assigned to a timbered house.
 */
 class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse currentHouse;

    /**
     * Constructs a new Carpenter.
     * @param cid The unique identifier of the carpenter.
     * @param name The name of the carpenter.
     * @param hourlyWage The hourly wage of the carpenter.
     */
public Carpenter() {
        this.currentHouse = null;
    }
    public Carpenter(int cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.currentHouse = null;
    }

    // Getters and setters
    public int getCid() { return cid; }
    public void setCid(int cid) { this.cid = cid; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }

    public TimberedHouse getCurrentHouse() { return currentHouse; }
    public void setCurrentHouse(TimberedHouse currentHouse) { this.currentHouse = currentHouse; }
}

/**
 * Represents a timbered house with building materials and assigned carpenters.
 */
 class TimberedHouse {
    private static int nextHid = 1;
    private int hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private java.util.List<Carpenter> carpenters;

    /**
     * Private constructor to create a TimberedHouse instance. Use the factory method createTimberedHouse instead.
     */
public TimberedHouse() {
        this.hid = nextHid++;
        this.carpenters = new java.util.ArrayList<>();
    }
    private TimberedHouse(int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = nextHid++;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new java.util.ArrayList<>();
    }

    /**
     * Factory method to create a new TimberedHouse if the parameters are valid.
     * @param rooms The number of rooms the house has.
     * @param floors The number of floors the house has.
     * @param logs The number of logs (must be between 5 and 10).
     * @param bricks The number of bricks (must be between 200 and 400).
     * @param nails The number of nails (must be between 1000 and 2000).
     * @return A new TimberedHouse instance if valid, null otherwise.
     */
    public static TimberedHouse createTimberedHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10) return null;
        if (bricks < 200 || bricks > 400) return null;
        if (nails < 1000 || nails > 2000) return null;
        return new TimberedHouse(rooms, floors, logs, bricks, nails);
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
     * Adds a carpenter to this house if they are not already assigned elsewhere.
     * @param c The carpenter to add.
     * @return true if successfully added, false otherwise.
     */
    public boolean addCarpenter(Carpenter c) {
        if (c.getCurrentHouse() != null) {
            return false;
        }
        if (this.carpenters.contains(c)) {
            return false;
        }
        c.setCurrentHouse(this);
        this.carpenters.add(c);
        return true;
    }

    /**
     * Removes a carpenter from this house by their CID.
     * @param cid The CID of the carpenter to remove.
     * @return true if successfully removed, false otherwise.
     */
    public boolean removeCarpenter(int cid) {
        for (int i = 0; i < carpenters.size(); i++) {
            if (carpenters.get(i).getCid() == cid) {
                Carpenter c = carpenters.get(i);
                c.setCurrentHouse(null);
                carpenters.remove(i);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a specified number of logs to the house.
     * @param amount The number of logs to add (must be positive).
     * @return true if successfully added without exceeding the maximum, false otherwise.
     */
    public boolean addLogs(int amount) {
        if (amount <= 0) {
            return false;
        }
        int newLogs = this.logs + amount;
        if (newLogs > 10) {
            return false;
        }
        this.logs = newLogs;
        return true;
    }

    /**
     * Removes a specified number of logs from the house.
     * @param amount The number of logs to remove (must be positive).
     * @return true if successfully removed without going below the minimum, false otherwise.
     */
    public boolean removeLogs(int amount) {
        if (amount <= 0) {
            return false;
        }
        int newLogs = this.logs - amount;
        if (newLogs < 5) {
            return false;
        }
        this.logs = newLogs;
        return true;
    }

    /**
     * Adds a specified number of bricks to the house.
     * @param amount The number of bricks to add (must be positive).
     * @return true if successfully added without exceeding the maximum, false otherwise.
     */
    public boolean addBricks(int amount) {
        if (amount <= 0) {
            return false;
        }
        int newBricks = this.bricks + amount;
        if (newBricks > 400) {
            return false;
        }
        this.bricks = newBricks;
        return true;
    }

    /**
     * Removes a specified number of bricks from the house.
     * @param amount The number of bricks to remove (must be positive).
     * @return true if successfully removed without going below the minimum, false otherwise.
     */
    public boolean removeBricks(int amount) {
        if (amount <= 0) {
            return false;
        }
        int newBricks = this.bricks - amount;
        if (newBricks < 200) {
            return false;
        }
        this.bricks = newBricks;
        return true;
    }

    /**
     * Adds a specified number of nails to the house.
     * @param amount The number of nails to add (must be positive).
     * @return true if successfully added without exceeding the maximum, false otherwise.
     */
    public boolean addNails(int amount) {
        if (amount <= 0) {
            return false;
        }
        int newNails = this.nails + amount;
        if (newNails > 2000) {
            return false;
        }
        this.nails = newNails;
        return true;
    }

    /**
     * Removes a specified number of nails from the house.
     * @param amount The number of nails to remove (must be positive).
     * @return true if successfully removed without going below the minimum, false otherwise.
     */
    public boolean removeNails(int amount) {
        if (amount <= 0) {
            return false;
        }
        int newNails = this.nails - amount;
        if (newNails < 1000) {
            return false;
        }
        this.nails = newNails;
        return true;
    }

    /**
     * Calculates the daily labour cost for this house.
     * @return The total daily cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double total = 0.0;
        for (Carpenter c : carpenters) {
            total += c.getHourlyWage();
        }
        total *= 8.0;
        return Math.round(total * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:37:28
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
