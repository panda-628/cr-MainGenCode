// PlantUML model to Java code conversion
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
}

/**
 * Represents a nail used in a house.
 */
class Nail extends BuildingMaterial {
    public Nail(String name) {
        super(name, "nail");
    }
}

/**
 * Represents a brick used in a house.
 */
class Brick extends BuildingMaterial {
    public Brick(String name) {
        super(name, "brick");
    }
}

/**
 * Represents a log used in a house.
 */
class Log extends BuildingMaterial {
    public Log(String name) {
        super(name, "log");
    }
}

/**
 * Abstract base class for a house.
 */
abstract class House implements java.io.Serializable {
    private final String hid;
    private final int numberOfRooms;
    private final int numberOfFloors;
    private final List<Log> logs;
    private final List<Brick> bricks;
    private final List<Nail> nails;
    private final List<Carpenter> carpenters;

    public House() {
        // Initialize default values
        this(hid, numberOfRooms, numberOfFloors, 0, 0, 0, 0);
    }

    public House(String hid, int rooms, int floors, int logCount, int brickCount, int nailCount, int carpenterCount) {
        this.hid = hid;
        this.numberOfRooms = rooms;
        this.numberOfFloors = floors;
        this.logs = new ArrayList<>(logCount);
        this.bricks = new ArrayList<>(brickCount);
        this.nails = new ArrayList<>(nailCount);
        this.carpenters = new ArrayList<>(carpenterCount);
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

    public List<Log> getLogs() {
        return logs;
    }

    public List<Brick> getBricks() {
        return bricks;
    }

    public List<Nail> getNails() {
        return nails;
    }

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    public void addCarpenter(Carpenter carpenter) {
        if (isCarpenterAssigned(carpenter)) {
            return;
        }
        addCarpenter(carpenter);
    }

    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter.getAssignedHouse() != null) {
            throw new IllegalStateException("Carpenter already assigned to another house.");
        }
        carpenter.setAssignedHouse(this);
        return true;
    }

    public boolean removeCarpenter(String cid) {
        return removeCarpenter(this, cid);
    }

    public boolean removeCarpenter(House house, String cid) {
        int index = house.getCarpenters().indexOf(carpenterByCid(house, cid));
        if (index == -1) {
            return false;
        }
        house.getCarpenters().remove(index);
        return true;
    }

    private static Carpenter carpenterByCid(House house, String cid) {
        for (Carpenter carpenter : house.getCarpenters()) {
            if (carpenter.getCid().equals(cid)) {
                return carpenter;
            }
        }
        return null;
    }

    public void addMaterial(BuildingMaterial material, int delta) {
        addMaterial(material, delta);
    }

    public boolean addMaterial(BuildingMaterial material, int delta) {
        switch (material.getType()) {
            case Log.class:
                if (delta < -5 || delta > 10) {
                    throw new IllegalStateException("Invalid number of logs to add.");
                }
                removeMaterial(material, -delta);
                return true;
            case Brick.class:
                if (delta < -200 || delta > 400) {
                    throw new IllegalStateException("Invalid number of bricks to add.");
                }
                removeMaterial(material, -delta);
                return true;
            case Nail.class:
                if (delta < -1000 || delta > 2000) {
                    throw new IllegalStateException("Invalid number of nails to add.");
                }
                removeMaterial(material, -delta);
                return true;
            default:
                throw new IllegalStateException("Invalid material type.");
        }
    }

    public boolean removeMaterial(BuildingMaterial material, int delta) {
        switch (material.getType()) {
            case Log.class:
                if (delta > 5 || delta < -10) {
                    throw new IllegalStateException("Invalid number of logs to remove.");
                }
                removeMaterialLogs(delta);
                return true;
            case Brick.class:
                if (delta > 200 || delta < -400) {
                    throw new IllegalStateException("Invalid number of bricks to remove.");
                }
                removeMaterialBricks(delta);
                return true;
            case Nail.class:
                if (delta > 1000 || delta < -2000) {
                    throw new IllegalStateException("Invalid number of nails to remove.");
                }
                removeMaterialNails(delta);
                return true;
            default:
                throw new IllegalStateException("Invalid material type.");
        }
    }

    public double calculateDailyLabourCost() {
        double total = 0;
        for (Carpenter carpenter : this.getCarpenters()) {
            total += carpenter.getHourlyWage();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    private static void removeMaterialLogs(int delta) {
        this.logs.remove(delta);
        if (this.logs.size() < 5 || this.logs.size() > 10) {
            throw new IllegalStateException("Logs count is out of range.");
        }
    }

    private static void removeMaterialBricks(int delta) {
        this.bricks.remove(delta);
        if (this.bricks.size() < 200 || this.bricks.size() > 400) {
            throw new IllegalStateException("Bricks count is out of range.");
        }
    }

    private static void removeMaterialNails(int delta) {
        this.nails.remove(delta);
        if (this.nails.size() < 1000 || this.nails.size() > 2000) {
            throw new IllegalStateException("Nails count is out of range.");
        }
    }

    private static void removeMaterial(BuildingMaterial material, int delta) {
        if (material == null || delta == 0) {
            return;
        }
        List<BuildingMaterial> materials = new ArrayList<>();
        materials.addAll(this.getLogs());
        materials.addAll(this.getBricks());
        materials.addAll(this.nails);
        if (delta > 0) {
            int count = this.getLogs().size() + this.getBricks().size() + this.nails.size();
            if (count < delta) {
                throw new IllegalStateException("Not enough materials to remove.");
            }
            this.getLogs().remove((int) delta);
            this.getBricks().remove((int) delta);
            this.nails.remove((int) delta);
        } else {
            int count = this.getLogs().size() + this.getBricks().size() + this.nails.size();
            if (count < -delta) {
                throw new IllegalStateException("Not enough materials to remove.");
            }
            this.getLogs().remove((int) (-delta));
            this.getBricks().remove((int) (-delta));
            this.nails.remove((int) (-delta));
        }
    }

    private static boolean isCarpenterAssigned(Carpenter carpenter) {
        for (Carpenter c : this.getCarpenters()) {
            if (c != null && c.getAssignedHouse() == this) {
                return true;
            }
        }
        return false;
    }

    private static Carpenter carpenterByCid(House house, String cid) {
        for (Carpenter c : house.getCarpenters()) {
            if (c.getCid().equals(cid)) {
                return c;
            }
        }
        return null;
    }

    public static class Tool {
        // Abstract class
    }

    public static class Hammer extends Tool {
        public Hammer() {
            this.setHammer(new Hammer());
        }
    }

    public static class Saw extends Tool {
        public Saw() {
            this.setSaw(new Saw());
        }
    }
}

/**
 * Represents a carpenter who works in a house.
 */
class Carpenter {
    private final String cid;
    private final String name;
    private final double hourlyWage;
    private final House assignedHouse;
    private final Hammer hammer;
    private final Saw saw;

    public Carpenter(String cid, String name, double hourlyWage, House assignedHouse) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.assignedHouse = assignedHouse;
        this.hourlyWage = hourlyWage;
        this.hammer = new Hammer();
        this.saw = new Saw();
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

    public void getAssignedHouse(House house) {
        this.assignedHouse = house;
    }

    public House getHammer() {
        return hammer;
    }

    public void getHammer(Hammer hammer) {
        this.hammer = hammer;
    }

    public House getSaw() {
        return saw;
    }

    public void getSaw(Saw saw) {
        this.saw = saw;
    }

    public void useHammer(Hammer hammer) {
        this.hammer = hammer;
    }

    public void useSaw(Saw saw) {
        this.saw = saw;
    }
}