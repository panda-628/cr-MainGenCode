/**
 * Represents a carpenter with a unique ID, name, and hourly wage.
 */
class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse currentHouse;

public Carpenter() {
        this.currentHouse = null;
    }
    public Carpenter(int cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.currentHouse = null;
    }

    // Getters and Setters
    public int getCid() { return cid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public TimberedHouse getCurrentHouse() { return currentHouse; }
    public void setCurrentHouse(TimberedHouse currentHouse) { this.currentHouse = currentHouse; }
}

/**
 * Represents a timbered house with materials and assigned carpenters.
 */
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

    // Getters and Setters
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

    /**
     * Adds a carpenter to this house if they are not already assigned elsewhere.
     * @param carpenter The carpenter to add.
     * @return true if successful, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getCurrentHouse() != null) {
            return false;
        }
        this.carpenters.add(carpenter);
        carpenter.setCurrentHouse(this);
        return true;
    }

    /**
     * Removes a carpenter from this house.
     * @param carpenter The carpenter to remove.
     * @return true if successful, false otherwise.
     */
    public boolean removeCarpenter(Carpenter carpenter) {
        boolean removed = this.carpenters.remove(carpenter);
        if (removed) {
            carpenter.setCurrentHouse(null);
        }
        return removed;
    }

    /**
     * Adds a specified number of logs to this house.
     * @param amount The number of logs to add.
     * @return true if successful, false otherwise.
     */
    public boolean addLogs(int amount) {
        int newLogs = this.logs + amount;
        if (newLogs < 5 || newLogs > 10) {
            return false;
        }
        this.logs = newLogs;
        return true;
    }

    /**
     * Adds a specified number of bricks to this house.
     * @param amount The number of bricks to add.
     * @return true if successful, false otherwise.
     */
    public boolean addBricks(int amount) {
        int newBricks = this.bricks + amount;
        if (newBricks < 200 || newBricks > 400) {
            return false;
        }
        this.bricks = newBricks;
        return true;
    }

    /**
     * Adds a specified number of nails to this house.
     * @param amount The number of nails to add.
     * @return true if successful, false otherwise.
     */
    public boolean addNails(int amount) {
        int newNails = this.nails + amount;
        if (newNails < 1000 || newNails > 2000) {
            return false;
        }
        this.nails = newNails;
        return true;
    }

    /**
     * Removes a specified number of logs from this house.
     * @param amount The number of logs to remove.
     * @return true if successful, false otherwise.
     */
    public boolean removeLogs(int amount) {
        int newLogs = this.logs - amount;
        if (newLogs < 5 || newLogs > 10) {
            return false;
        }
        this.logs = newLogs;
        return true;
    }

    /**
     * Removes a specified number of bricks from this house.
     * @param amount The number of bricks to remove.
     * @return true if successful, false otherwise.
     */
    public boolean removeBricks(int amount) {
        int newBricks = this.bricks - amount;
        if (newBricks < 200 || newBricks > 400) {
            return false;
        }
        this.bricks = newBricks;
        return true;
    }

    /**
     * Removes a specified number of nails from this house.
     * @param amount The number of nails to remove.
     * @return true if successful, false otherwise.
     */
    public boolean removeNails(int amount) {
        int newNails = this.nails - amount;
        if (newNails < 1000 || newNails > 2000) {
            return false;
        }
        this.nails = newNails;
        return true;
    }

    /**
     * Calculates the daily labour cost for this house.
     * @return The total daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double total = 0.0;
        for (Carpenter carpenter : this.carpenters) {
            total += carpenter.getHourlyWage();
        }
        total *= 8.0;
        return Math.round(total * 100.0) / 100.0;
    }
}

/**
 * Manages the creation and modification of timbered houses and carpenters.
 */
class HouseManager {
    private java.util.List<TimberedHouse> houses;
    private java.util.List<Carpenter> carpenters;
    private int nextHid;

    public HouseManager() {
        this.houses = new java.util.ArrayList<>();
        this.carpenters = new java.util.ArrayList<>();
        this.nextHid = 1;
    }

    /**
     * Creates a new timbered house with the specified parameters.
     * @param rooms Number of rooms in the house (must be positive).
     * @param floors Number of floors in the house (must be at least 1).
     * @param logs Number of logs (must be between 5 and 10 inclusive).
     * @param bricks Number of bricks (must be between 200 and 400 inclusive).
     * @param nails Number of nails (must be between 1000 and 2000 inclusive).
     * @return true if the house was created successfully, false otherwise.
     */
    public boolean createTimberedHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10) {
            return false;
        }
        if (bricks < 200 || bricks > 400) {
            return false;
        }
        if (nails < 1000 || nails > 2000) {
            return false;
        }
        if (rooms <= 0 || floors <= 0) {
            return false;
        }

        TimberedHouse house = new TimberedHouse(nextHid, rooms, floors, logs, bricks, nails);
        houses.add(house);
        nextHid++;
        return true;
    }

    /**
     * Registers a new carpenter with the system.
     * @param cid Unique identifier for the carpenter.
     * @param name Name of the carpenter.
     * @param hourlyWage Hourly wage of the carpenter.
     * @return true if the carpenter was registered successfully, false otherwise.
     */
    public boolean registerCarpenter(int cid, String name, double hourlyWage) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid() == cid) {
                return false;
            }
        }
        Carpenter newCarpenter = new Carpenter(cid, name, hourlyWage);
        carpenters.add(newCarpenter);
        return true;
    }

    /**
     * Adds a carpenter to a house if they are not already assigned elsewhere.
     * @param hid The ID of the house.
     * @param cid The ID of the carpenter.
     * @return true if the carpenter was added successfully, false otherwise.
     */
    public boolean addCarpenterToHouse(int hid, int cid) {
        TimberedHouse house = findHouseById(hid);
        if (house == null) {
            return false;
        }
        Carpenter carpenter = findCarpenterById(cid);
        if (carpenter == null) {
            return false;
        }
        if (carpenter.getCurrentHouse() != null) {
            return false;
        }
        return house.addCarpenter(carpenter);
    }

    /**
     * Removes a carpenter from a house.
     * @param hid The ID of the house.
     * @param cid The ID of the carpenter.
     * @return true if the carpenter was removed successfully, false otherwise.
     */
    public boolean removeCarpenterFromHouse(int hid, int cid) {
        TimberedHouse house = findHouseById(hid);
        if (house == null) {
            return false;
        }
        Carpenter carpenter = findCarpenterById(cid);
        if (carpenter == null) {
            return false;
        }
        return house.removeCarpenter(carpenter);
    }

    /**
     * Adds logs to a house.
     * @param hid The ID of the house.
     * @param amount The number of logs to add.
     * @return true if successful, false otherwise.
     */
    public boolean addLogsToHouse(int hid, int amount) {
        TimberedHouse house = findHouseById(hid);
        if (house == null) {
            return false;
        }
        return house.addLogs(amount);
    }

    /**
     * Adds bricks to a house.
     * @param hid The ID of the house.
     * @param amount The number of bricks to add.
     * @return true if successful, false otherwise.
     */
    public boolean addBricksToHouse(int hid, int amount) {
        TimberedHouse house = findHouseById(hid);
        if (house == null) {
            return false;
        }
        return house.addBricks(amount);
    }

    /**
     * Adds nails to a house.
     * @param hid The ID of the house.
     * @param amount The number of nails to add.
     * @return true if successful, false otherwise.
     */
    public boolean addNailsToHouse(int hid, int amount) {
        TimberedHouse house = findHouseById(hid);
        if (house == null) {
            return false;
        }
        return house.addNails(amount);
    }

    /**
     * Removes logs from a house.
     * @param hid The ID of the house.
     * @param amount The number of logs to remove.
     * @return true if successful, false otherwise.
     */
    public boolean removeLogsFromHouse(int hid, int amount) {
        TimberedHouse house = findHouseById(hid);
        if (house == null) {
            return false;
        }
        return house.removeLogs(amount);
    }

    /**
     * Removes bricks from a house.
     * @param hid The ID of the house.
     * @param amount The number of bricks to remove.
     * @return true if successful, false otherwise.
     */
    public boolean removeBricksFromHouse(int hid, int amount) {
        TimberedHouse house = findHouseById(hid);
        if (house == null) {
            return false;
        }
        return house.removeBricks(amount);
    }

    /**
     * Removes nails from a house.
     * @param hid The ID of the house.
     * @param amount The number of nails to remove.
     * @return true if successful, false otherwise.
     */
    public boolean removeNailsFromHouse(int hid, int amount) {
        TimberedHouse house = findHouseById(hid);
        if (house == null) {
            return false;
        }
        return house.removeNails(amount);
    }

    /**
     * Calculates the daily labour cost for a house.
     * @param hid The ID of the house.
     * @return The daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost(int hid) {
        TimberedHouse house = findHouseById(hid);
        if (house == null) {
            return 0.0;
        }
        return house.calculateDailyLabourCost();
    }

    // Helper method to find a house by its ID
    private TimberedHouse findHouseById(int hid) {
        for (TimberedHouse house : houses) {
            if (house.getHid() == hid) {
                return house;
            }
        }
        return null;
    }

    // Helper method to find a carpenter by their ID
    private Carpenter findCarpenterById(int cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid() == cid) {
                return carpenter;
            }
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:51:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
