import java.util.ArrayList;
import java.util.List;

 class House {
    private String hid;
    private int numberOfRooms;
    private int numberOfFloors;
    private List<Log> logs;
    private List<Brick> bricks;
    private List<Nail> nails;
    private List<Carpenter> carpenters;

    public String getHid() { return hid; }
    public int getNumberOfRooms() { return numberOfRooms; }
    public int getNumberOfFloors() { return numberOfFloors; }
    public List<Log> getLogs() { return logs; }
    public List<Brick> getBricks() { return bricks; }
    public List<Nail> getNails() { return nails; }
    public List<Carpenter> getCarpenters() { return carpenters; }

    public void setHid(String hid) { this.hid = hid; }
    public void setNumberOfRooms(int numberOfRooms) { this.numberOfRooms = numberOfRooms; }
    public void setNumberOfFloors(int numberOfFloors) { this.numberOfFloors = numberOfFloors; }
    public void addCarpenter(Carpenter carpenter) { this.carpenters.add(carpenter); }
    public void removeCarpenter(String cid) { this.removeCarpenter(cid); }
    public void removeCarpenter(String cid) { 
        for (int i = 0; i < this.getCarpenters().size(); i++) {
            if (this.getCarpenters().get(i).getCid().equals(cid)) {
                this.getCarpenters().remove(i);
                return;
            }
        }
    }
    public double calculateDailyLabourCost() {
        double total = 0.0;
        for (Carpenter carpenter : this.getCarpenters()) {
            total += carpenter.getHourlyWage();
        }
        total *= 8;
        return Math.round(total * 100.0) / 100.0;
    }
}

 class Carpenter {
    private String cid;
    private String name;
    private String[] hourlyWage;
    private String assignedHouse;
    private String[] hammer;
    private String[] saw;

    public String getCid() { return cid; }
    public String getName() { return name; }
    public String[] getHourlyWage() { return hourlyWage; }
    public String getAssignedHouse() { return assignedHouse; }
    public String[] getHammer() { return hammer; }
    public String[] getSaw() { return saw; }

    public void setCid(String cid) { this.cid = cid; }
    public void setName(String name) { this.name = name; }
    public void setHourlyWage(String[] hourlyWage) { this.hourlyWage = hourlyWage; }
    public void setAssignedHouse(String assignedHouse) { this.assignedHouse = assignedHouse; }
    public void setHammer(String[] hammer) { this.hammer = hammer; }
    public void setSaw(String[] saw) { this.saw = saw; }

    public boolean addCarpenter(Carpenter carpenter) {
        if (this.assignedHouse != null && this.assignedHouse.contains(carpenter.getCid())) {
            return false;
        }
        this.assignedHouse = this.assignedHouse == null ? this.assignedHouse : this.assignedHouse + "," + carpenter.getCid();
        this.hammer = this.hammer == null ? carpenter.getHammer() : Arrays.asList(this.hammer, carpenter.getHammer());
        this.saw = this.saw == null ? carpenter.getSaw() : Arrays.asList(this.saw, carpenter.getSaw());
        return true;
    }

    public boolean removeCarpenter(String cid) {
        for (int i = 0; i < this.hammer.length; i++) {
            if (this.hammer[i].equals(cid)) {
                this.hammer.remove(i);
                return true;
            }
        }
        for (int i = 0; i < this.saw.length; i++) {
            if (this.saw[i].equals(cid)) {
                this.saw.remove(i);
                return true;
            }
        }
        return false;
    }
}

 interface BuildingMaterial {
    String getName();
    int getQuantity();
}

 class Log implements BuildingMaterial {
    private String name;
    private int quantity;

    public String getName() { return "Log"; }
    public int getQuantity() { return quantity; }
}

 class Brick implements BuildingMaterial {
    private String name;
    private int quantity;

    public String getName() { return "Brick"; }
    public int getQuantity() { return quantity; }
}

 class Nail implements BuildingMaterial {
    private String name;
    private int quantity;

    public String getName() { return "Nail"; }
    public int getQuantity() { return quantity; }
}

 class Hammer {
    private String name;
    private double weight;

    public String getName() { return name; }
    public double getWeight() { return weight; }
    private void add(String name, double weight) { this.name = name; this.weight = weight; }
}

 class Saw {
    private String name;
    private double weight;

    public String getName() { return name; }
    public double getWeight() { return weight; }
    private void add(String name, double weight) { this.name = name; this.weight = weight; }
}