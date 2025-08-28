import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a carpenter who can work on a timbered house.
 */
class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;

public Carpenter() {
    }
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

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

/**
 * Represents a timbered house constructed with logs, bricks, and nails.
 */
class TimberedHouse {
    private String hid;
    private int rooms;
    private int floors;
    private List<Carpenter> carpenters;
    private int logs;
    private int bricks;
    private int nails;

public TimberedHouse() {
        this.carpenters = new ArrayList<>();
    }
    public TimberedHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new ArrayList<>();
    }

    /**
     * Creates a timbered house if the material counts are valid.
     * @param rooms The number of rooms in the house.
     * @param floors The number of floors in the house.
     * @param logs The number of logs used.
     * @param bricks The number of bricks used.
     * @param nails The number of nails used.
     * @return true if the house is created successfully, false otherwise.
     */
    public boolean createTimberedHouse(int rooms, int floors, int logs, int bricks, int nails) {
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
     * Adds a carpenter to the house.
     * @param carpenter The carpenter to be added.
     * @return true if the carpenter is added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenters.size() < 2) { // Limit to 2 carpenters for simplicity
            carpenters.add(carpenter);
            return true;
        }
        return false;
    }

    /**
     * Removes a carpenter from the house by their unique cid.
     * @param cid The unique cid of the carpenter to be removed.
     * @return true if the carpenter was removed, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        return carpenters.removeIf(carpenter -> carpenter.getCid().equals(cid));
    }

    /**
     * Adds building materials to the house.
     * @param type The type of material (logs, bricks, nails).
     * @param count The number of materials to add.
     * @return true if the materials are added successfully, false if it exceeds limits.
     */
    public boolean addMaterial(String type, int count) {
        switch (type.toLowerCase()) {
            case "logs":
                if (logs + count > 10) return false;
                logs += count;
                return true;
            case "bricks":
                if (bricks + count > 400) return false;
                bricks += count;
                return true;
            case "nails":
                if (nails + count > 2000) return false;
                nails += count;
                return true;
            default:
                return false;
        }
    }

    /**
     * Removes building materials from the house.
     * @param type The type of material (logs, bricks, nails).
     * @param count The number of materials to remove.
     * @return true if the materials are removed successfully, false if it goes below limits.
     */
    public boolean removeMaterial(String type, int count) {
        switch (type.toLowerCase()) {
            case "logs":
                if (logs - count < 5) return false;
                logs -= count;
                return true;
            case "bricks":
                if (bricks - count < 200) return false;
                bricks -= count;
                return true;
            case "nails":
                if (nails - count < 1000) return false;
                nails -= count;
                return true;
            default:
                return false;
        }
    }

    /**
     * Calculates the daily labor cost based on the carpenters assigned.
     * @return The total daily labor cost, rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalCost = carpenters.stream()
                .mapToDouble(Carpenter::getHourlyWage)
                .sum() * 8; // Assuming 8 hours of work
        return Math.round(totalCost * 100.0) / 100.0; // Round to two decimal places
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:54:46
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
