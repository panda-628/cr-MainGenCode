import java.util.ArrayList;
import java.util.List;

/**
 * Represents a timbered house.
 */
class TimberedHouse {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private List<BuildingMaterial> materials;
    private List<Carpenter> carpenters;

public TimberedHouse() {
        this.materials = new ArrayList<>();
        this.carpenters = new ArrayList<>();
    }
    public TimberedHouse(String hid, int numberOfRooms, int numberOfFloors) {
        this.hid = hid;
        this.numberOfRooms = numberOfRooms;
        this.numberOfFloors = numberOfFloors;
        this.materials = new ArrayList<>();
        this.carpenters = new ArrayList<>();
    }

    public String getHid() {
        return hid;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public List<BuildingMaterial> getMaterials() {
        return materials;
    }

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    /**
     * Adds a carpenter to the house if they are not already assigned elsewhere.
     * @param carpenter The carpenter to add.
     * @return True if added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter != null && !carpenters.contains(carpenter)) {
            carpenters.add(carpenter);
            return true;
        }
        return false;
    }

    /**
     * Removes a carpenter from the house.
     * @param cid The unique id of the carpenter to remove.
     * @return True if removed successfully, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        return carpenters.removeIf(carpenter -> carpenter.getCid().equals(cid));
    }

    /**
     * Adds materials to the house.
     * @param material The building material to add.
     * @return True if added successfully and within limits, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material) {
        if (material != null) {
            materials.add(material);
            return validateMaterials();
        }
        return false;
    }

    /**
     * Removes materials from the house.
     * @param material The building material to remove.
     * @return True if removed successfully and within limits, false otherwise.
     */
    public boolean removeMaterial(BuildingMaterial material) {
        if (materials.remove(material)) {
            return validateMaterials();
        }
        return false;
    }

    /**
     * Validates that the materials are within the allowed ranges.
     * @return True if all materials are within limits, false otherwise.
     */
    private boolean validateMaterials() {
        int logsCount = 0;
        int bricksCount = 0;
        int nailsCount = 0;

        for (BuildingMaterial material : materials) {
            if (material instanceof Log) {
                logsCount++;
            } else if (material instanceof Brick) {
                bricksCount++;
            } else if (material instanceof Nail) {
                nailsCount++;
            }
        }

        return (logsCount >= 5 && logsCount <= 10) &&
               (bricksCount >= 200 && bricksCount <= 400) &&
               (nailsCount >= 1000 && nailsCount <= 2000);
    }

    /**
     * Calculates the daily labor cost based on the assigned carpenters' hourly wages.
     * @return The total daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLaborCost() {
        double totalWage = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return Math.round(totalWage * 8 * 100.0) / 100.0; // Daily cost for 8 hours
    }
}

/**
 * Represents a carpenter.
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

    public String getName() {
        return name;
    }

    public double getHourlyWage() {
        return hourlyWage;
    }
}

/**
 * Base class for building materials.
 */
abstract class BuildingMaterial {
    // Base class for logs, bricks, nails.
public BuildingMaterial() {
    }
}

/**
 * Represents a log.
 */
class Log extends BuildingMaterial {
    // Log-specific properties can be added here.
public Log() {
    }
}

/**
 * Represents a brick.
 */
class Brick extends BuildingMaterial {
    // Brick-specific properties can be added here.
public Brick() {
    }
}

/**
 * Represents a nail.
 */
class Nail extends BuildingMaterial {
    // Nail-specific properties can be added here.
public Nail() {
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:04:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
