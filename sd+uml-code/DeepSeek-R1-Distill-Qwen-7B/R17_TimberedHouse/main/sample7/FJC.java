package com.example软件工程;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a building material used in a house.
 */
class BuildingMaterial {
    private final String name;
    private final String type;

    public BuildingMaterial(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return String.format("BuildingMaterial {%s, %s}", getName(), getType());
    }
}

/**
 * Represents a hammer, a type of tool used in construction.
 */
class Hammer extends BuildingMaterial {
    public Hammer() {
        super("Hammer", "hammer");
    }
}

/**
 * Represents a saw, a type of tool used in construction.
 */
class Saw extends BuildingMaterial {
    public Saw() {
        super("Saw", "saw");
    }
}

/**
 * Represents a carpenter with their details and assigned tools.
 */
class Carpenter {
    private final String cid;
    private final String name;
    private final double hourlyWage;
    private final House assignedHouse;
    private final Hammer hammer;
    private final Saw saw;

    public Carpenter(String cid, String name, double hourlyWage, House assignedHouse, Hammer hammer, Saw saw) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.assignedHouse = assignedHouse;
        this.hammer = hammer;
        this.saw = saw;
    }

    public String getCid() {
        return cid;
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

    public House getAssignedHouse() {
        return assignedHouse;
    }

    public void useHammer(Hammer hammer) {
        this.hammer = hammer;
    }

    public void useSaw(Saw saw) {
        this.saw = saw;
    }

    @Override
    public String toString() {
        return String.format("Carpenter (%s) assigned to %s", getName(), getAssignedHouse() != null ? getAssignedHouse().getName() : "No House");
    }
}

/**
 * The main house class containing construction details.
 */
class House {
    private final String hid;
    private final int numberOfRooms;
    private final int numberOfFloors;
    private final List<BuildingMaterial> logs = new ArrayList<>();
    private final List<BuildingMaterial> bricks = new ArrayList<>();
    private final List<BuildingMaterial> nails = new ArrayList<>();
    private final List<Carpenter> carpenters = new ArrayList<>();

    public House(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        this(hid, rooms, floors, logCnt, brickCnt, nailCnt, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    public House(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt, List<BuildingMaterial> logs, List<BuildingMaterial> bricks, List<BuildingMaterial> nails, List<Carpenter> carpenters) {
        this.hid = hid;
        this.numberOfRooms = rooms;
        this.numberOfFloors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = carpenters;
    }

    public String getHid() {
        return hid;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public void setNumberOfRooms(int rooms) {
        this.numberOfRooms = rooms;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public void setNumberOfFloors(int floors) {
        this.numberOfFloors = floors;
    }

    public List<BuildingMaterial> getLogs() {
        return logs;
    }

    public List<BuildingMaterial> getBricks() {
        return bricks;
    }

    public List<BuildingMaterial> getNails() {
        return nails;
    }

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    public void addCarpenter(Carpenter carpenter) {
        if (isCarpenterAssigned(carpenter)) {
            return;
        }
        addToCarpenters(carpenter);
    }

    public boolean addCarpenter(Carpenter carpenter) {
        if (isCarpenterAssigned(carpenter)) {
            return false;
        }
        carpenter.setAssignedHouse(this);
        addToCarpenters(carpenter);
        return true;
    }

    public void removeCarpenter(String cid) {
        if (!isCarpenterAssigned(cid)) {
            return;
        }
        removeFromCarpenters(cid);
        removeAssignedCarpenter(cid);
        return true;
    }

    public boolean removeCarpenter(String cid) {
        if (!isCarpenterAssigned(cid)) {
            return false;
        }
        return removeFromCarpenters(cid) && removeAssignedCarpenter(cid);
    }

    public void addMaterial(BuildingMaterial material, int delta) {
        if (!isMaterialAssigned(material)) {
            addToMaterials(material, delta);
            validateMaterials();
        }
    }

    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (!isMaterialAssigned(material)) {
            addToMaterials(material, delta);
            return validateMaterials();
        }
        return false;
    }

    public void removeMaterial(BuildingMaterial material, int delta) {
        if (isMaterialAssigned(material)) {
            removeFromMaterials(material, delta);
            validateMaterials();
        }
    }

    public boolean removeMaterial(BuildingMaterial material, int delta) {
        if (isMaterialAssigned(material)) {
            removeFromMaterials(material, delta);
            return validateMaterials();
        }
        return false;
    }

    private boolean isCarpenterAssigned(String cid) {
        for (Carpenter carpenter : carpenters) {
            if (carpenter.getCid().equals(cid)) {
                return true;
            }
        }
        return false;
    }

    private boolean isMaterialAssigned(BuildingMaterial material) {
        for (BuildingMaterial bm : logs) {
            if (bm.equals(material)) {
                return true;
            }
        }
        for (BuildingMaterial bm : bricks) {
            if (bm.equals(material)) {
                return true;
            }
        }
        for (BuildingMaterial bm : nails) {
            if (bm.equals(material)) {
                return true;
            }
        }
        return false;
    }

    private void addToMaterials(BuildingMaterial material, int delta) {
        if (material instanceof log) {
            ((Log) material).addToLogs(delta);
        } else if (material instanceof brick) {
            ((Brick) material).addToBricks(delta);
        } else if (material instanceof nail) {
            ((Nail) material).addToNails(delta);
        }
    }

    private void removeFromMaterials(BuildingMaterial material, int delta) {
        if (material instanceof log) {
            ((Log) material).removeToLogs(delta);
        } else if (material instanceof brick) {
            ((Brick) material).removeToBricks(delta);
        } else if (material instanceof nail) {
            ((Nail) material).removeToNails(delta);
        }
    }

    private void validateMaterials() {
        for (BuildingMaterial bm : logs) {
            if (!(5 <= bm.getQuantity() && bm instanceof Log && bm.getQuantity() <= 10)) {
                throw new IllegalArgumentException("Logs must be between 5 and 10.");
            }
        }
        for (BuildingMaterial bm : bricks) {
            if (!(200 <= bm.getQuantity() && bm instanceof Brick && bm.getQuantity() <= 400)) {
                throw new IllegalArgumentException("Bricks must be between 200 and 400.");
            }
        }
        for (BuildingMaterial bm : nails) {
            if (!(1000 <= bm.getQuantity() && bm instanceof Nail && bm.getQuantity() <= 2000)) {
                throw new IllegalArgumentException("Nails must be between 1000 and 2000.");
            }
        }
    }

    public void calculateDailyLabourCost() {
        double total = 0;
        for (Carpenter carpenter : carpenters) {
            total += carpenter.getHourlyWage();
        }
        total *= 8;
        return Math.round(total * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return String.format("House %s with %d rooms, %d floors, %d logs, %d bricks, %d nails and %d carpenters", 
                getHid(), numberOfRooms, numberOfFloors, getLogs().size(), getBricks().size(), getNails().size(), getCarpenters().size());
    }
}

/**
 * A collection of houses.
 */
class Houses {
    private final List<House> houses = new ArrayList<>();

    public Houses() {
        this();
    }

    public Houses(int count) {
        for (int i = 0; i < count; i++) {
            this.add(new House("House " + i, 2, 2, 5, 200, 1000));
        }
    }

    public House getHouse(int index) {
        return houses.get(index);
    }

    public void addHouse(House house) {
        houses.add(house);
    }

    public void removeHouse(int index) {
        houses.remove(index);
    }

    public void calculateAllDailyLabourCosts() {
        for (House house : houses) {
            house.calculateDailyLabourCost();
        }
    }
}

/**
 * A tool used in construction.
 */
interface Tool {
    // No implementation needed
}

/**
 * Base class for building materials.
 */
abstract class BuildingMaterial implements Tool {
    abstract String name;
    abstract String type;

    abstract void setName(String name);
    abstract void setType(String type);

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getType() {
        return type;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void setType(String type) {
        this.type = type;
    }
}

/**
 * A hammer, a type of tool used in construction.
 */
class Hammer extends BuildingMaterial {
    public final int weight;
    public final double size;

    public Hammer(int weight, double size) {
        super("Hammer", "hammer");
        this.weight = weight;
        this.size = size;
    }

    @Override
    public String getName() {
        return "Hammer";
    }

    @Override
    public String getType() {
        return "hammer";
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return String.format("Hammer (weight: %d, size: %.2f)", weight, size);
    }
}

/**
 * A saw, a type of tool used in construction.
 */
class Saw extends BuildingMaterial {
    public final double bladeWidth;
    public final int teethCount;

    public Saw(double bladeWidth, int teethCount) {
        super("Saw", "saw");
        this.bladeWidth = bladeWidth;
        this.teethCount = teethCount;
    }

    @Override
    public String getName() {
        return "Saw";
    }

    @Override
    public String getType() {
        return "saw";
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return String.format("Saw (bladeWidth: %.2f, teethCount: %d)", bladeWidth, teethCount);
    }
}