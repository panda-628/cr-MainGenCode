import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

/**
 * Represents a Timbered House with components like logs, bricks, nails, and carpenters.
 */
 class TimberedHouse {
    private String hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters;
    private Set<Material> materials;

    /**
     * Creates a timbered house with the specified properties.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logs Number of logs required for the house.
     * @param bricks Number of bricks required for the house.
     * @param nails Number of nails required for the house.
     * @return true if the house is created successfully, false otherwise.
     */
public TimberedHouse() {
    }
    public boolean createTimberedHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (logs >= 5 && logs <= 10 && bricks >= 200 && bricks <= 400 && nails >= 1000 && nails <= 2000) {
            this.rooms = rooms;
            this.floors = floors;
            this.logs = logs;
            this.bricks = bricks;
            this.nails = nails;
            this.carpenters = new ArrayList<>();
            this.materials = new HashSet<>();
            return true;
        }
        return false;
    }

    /**
     * Adds a carpenter to the house if they are not already assigned elsewhere.
     * @param carpenter The carpenter to add.
     * @return true if the carpenter is added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        return carpenters.stream().noneMatch(c -> c.getCid().equals(carpenter.getCid())) && carpenters.add(carpenter);
    }

    /**
     * Removes a carpenter from the house by their unique cid.
     * @param cid The unique cid of the carpenter to remove.
     * @return true if the carpenter is removed successfully, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        return carpenters.removeIf(c -> c.getCid().equals(cid));
    }

    /**
     * Adds building materials to the house while validating the new totals.
     * @param type The type of building material.
     * @param quantity The quantity of the material to add.
     * @return true if the material is added successfully, false otherwise.
     */
    public boolean addMaterial(MaterialType type, int quantity) {
        Material material = materials.stream().filter(m -> m.getType() == type).findFirst().orElse(null);
        if (material == null) {
            material = new Material(type, quantity);
            materials.add(material);
        } else {
            int newQuantity = material.getQuantity() + quantity;
            if (newQuantity >= type.getMinQuantity() && newQuantity <= type.getMaxQuantity()) {
                material.setQuantity(newQuantity);
            } else {
                return false;
            }
        }
        return true;
    }

    /**
     * Removes building materials from the house while validating the new totals.
     * @param type The type of building material.
     * @param quantity The quantity of the material to remove.
     * @return true if the material is removed successfully, false otherwise.
     */
    public boolean removeMaterial(MaterialType type, int quantity) {
        Material material = materials.stream().filter(m -> m.getType() == type).findFirst().orElse(null);
        if (material != null) {
            int newQuantity = material.getQuantity() - quantity;
            if (newQuantity >= type.getMinQuantity() && newQuantity <= type.getMaxQuantity()) {
                material.setQuantity(newQuantity);
            } else {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    /**
     * Calculates the daily labour cost for the house.
     * @return The daily labour cost rounded to two decimal places.
     */
    public String calculateDailyLabourCost() {
        double totalWage = carpenters.stream().mapToDouble(Carpenter::getHourlyWage).sum();
        BigDecimal dailyCost = new BigDecimal(totalWage * 8).setScale(2, RoundingMode.HALF_UP);
        return dailyCost.toString();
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

    public Set<Material> getMaterials() {
        return materials;
    }

    public void setMaterials(Set<Material> materials) {
        this.materials = materials;
    }
}

/**
 * Represents a Carpenter with a cid, name, and hourly wage.
 */
 class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;

    /**
     * Constructs a new Carpenter.
     * @param cid The unique cid of the carpenter.
     * @param name The name of the carpenter.
     * @param hourlyWage The hourly wage of the carpenter.
     */
public Carpenter() {
    }
    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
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

/**
 * Represents a building material with a type and quantity.
 */
 enum MaterialType {
    Log(5, 10),
    Brick(200, 400),
    Nail(1000, 2000);

    private final int minQuantity;
    private final int maxQuantity;

    MaterialType(int minQuantity, int maxQuantity) {
        this.minQuantity = minQuantity;
        this.maxQuantity = maxQuantity;
    }

    public int getMinQuantity() {
        return minQuantity;
    }

    public int getMaxQuantity() {
        return maxQuantity;
    }
}

/**
 * Represents a building material object.
 */
class Material {
    private MaterialType type;
    private int quantity;

    /**
     * Constructs a new Material.
     * @param type The type of the building material.
     * @param quantity The quantity of the building material.
     */
public Material() {
    }
    public Material(MaterialType type, int quantity) {
        this.type = type;
        this.quantity = quantity;
    }

    // Getters and Setters
    public MaterialType getType() {
        return type;
    }

    public void setType(MaterialType type) {
        this.type = type;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:07:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
