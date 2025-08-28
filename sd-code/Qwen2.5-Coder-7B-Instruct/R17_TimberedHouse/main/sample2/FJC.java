import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Represents a Timbered House.
 */
 class TimberedHouse {
    private String hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters;

    /**
     * Constructs a new timbered house.
     * @param hid Unique house ID.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logs Number of logs required.
     * @param bricks Number of bricks required.
     * @param nails Number of nails required.
     * @return True if the house is successfully created, false otherwise.
     */
public TimberedHouse() {
    }
    public boolean createHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false;
        }
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new ArrayList<>();
        return true;
    }

    /**
     * Adds a carpenter to the house.
     * @param carpenterId ID of the carpenter to be added.
     * @return True if the carpenter is successfully added, false otherwise.
     */
    public boolean addCarpenter(String carpenterId) {
        Optional<Carpenter> carpenter = carpenters.stream().filter(c -> c.getCid().equals(carpenterId)).findFirst();
        if (carpenter.isPresent()) {
            return false;
        }
        carpenters.add(new Carpenter(carpenterId));
        return true;
    }

    /**
     * Removes a carpenter from the house.
     * @param carpenterId ID of the carpenter to be removed.
     * @return True if the carpenter is successfully removed, false otherwise.
     */
    public boolean removeCarpenter(String carpenterId) {
        Optional<Carpenter> carpenter = carpenters.stream().filter(c -> c.getCid().equals(carpenterId)).findFirst();
        if (carpenter.isPresent()) {
            carpenters.remove(carpenter.get());
            return true;
        }
        return false;
    }

    /**
     * Adds or removes building materials from the house.
     * @param materialType Type of material ('logs', 'bricks', 'nails').
     * @param quantity Quantity to add (positive) or remove (negative).
     * @return True if the update is successful, false otherwise.
     */
    public boolean updateMaterials(String materialType, int quantity) {
        switch (materialType) {
            case "logs":
                if (quantity < -5 || quantity > 5) {
                    return false;
                }
                logs += quantity;
                break;
            case "bricks":
                if (quantity < -200 || quantity > 200) {
                    return false;
                }
                bricks += quantity;
                break;
            case "nails":
                if (quantity < -1000 || quantity > 1000) {
                    return false;
                }
                nails += quantity;
                break;
            default:
                return false;
        }
        return true;
    }

    /**
     * Calculates the daily labour cost of the house.
     * @return Daily labour cost rounded to two decimal places.
     */
    public BigDecimal calculateDailyLabourCost() {
        BigDecimal totalWage = carpenters.stream()
                .map(Carpenter::getHourlyWage)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return totalWage.multiply(new BigDecimal("8")).setScale(2, RoundingMode.HALF_UP);
    }

    // Getters and Setters
    public String getHid() { return hid; }
    public void setHid(String hid) { this.hid = hid; }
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
    public List<Carpenter> getCarpenters() { return carpenters; }
    public void setCarpenters(List<Carpenter> carpenters) { this.carpenters = carpenters; }
}

/**
 * Represents a Carpenter.
 */
class Carpenter {
    private String cid;
    private BigDecimal hourlyWage;
    private Tool tool;

    /**
     * Constructs a new carpenter.
     * @param cid Unique carpenter ID.
     */
public Carpenter() {
        this.hourlyWage = BigDecimal.ZERO;
        this.tool = new Tool();
    }
    public Carpenter(String cid) {
        this.cid = cid;
        this.hourlyWage = BigDecimal.ZERO;
        this.tool = new Tool();
    }

    /**
     * Assigns a tool to the carpenter.
     */
    public void assignTool() {
        // Logic to assign tool
    }

    /**
     * Gets the hourly wage of the carpenter.
     * @return Hourly wage.
     */
    public BigDecimal getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(BigDecimal hourlyWage) { this.hourlyWage = hourlyWage; }

    // Getters and Setters
    public String getCid() { return cid; }
    public void setCid(String cid) { this.cid = cid; }
    public Tool getTool() { return tool; }
    public void setTool(Tool tool) { this.tool = tool; }
}

/**
 * Represents a Tool.
 */
class Tool {
    // Tool properties and methods
public Tool() {
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:03:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
