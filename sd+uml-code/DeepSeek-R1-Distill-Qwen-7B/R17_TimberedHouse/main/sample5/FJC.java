import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

 class House {
    private String cid;
    private int numberOfRooms;
    private int numberOfFloors;
    private List<Log> logs;
    private List<Brick> bricks;
    private List<Nail> nails;
    private List<Carpenter> carpenters;
    private List<Tool> tools;

    public House() {
        cid = "";
        numberOfRooms = 0;
        numberOfFloors = 0;
        logs = new ArrayList<>();
        bricks = new ArrayList<>();
        nails = new ArrayList<>();
        carpenters = new ArrayList<>();
        tools = new ArrayList<>();
    }

    public String getId() {
        return cid;
    }

    public String getNumberOfRooms() {
        return numberOfRooms;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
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

    public List<Tool> getTools() {
        return tools;
    }

    @Override
    public String toString() {
        return String.format("House: cid: %s, rooms: %d, floors: %d, logs: %d, bricks: %d, nails: %d, carpenters: %d", cid, numberOfRooms, numberOfFloors, logs.size(), bricks.size(), nails.size(), carpenters.size());
    }

    public boolean addCarpenter(Carpenter carpenter) {
        for (Carpenter existing : getCarpenters()) {
            if (existing.getCid().equals(carpenter.getCid())) {
                return false;
            }
        }
        house.carpenters.add(carpenter);
        house.tools.add(new Hammer());
        house.tools.add(new Saw());
        carpenter.setAssignedHouse(house);
        return true;
    }

    public boolean removeCarpenter(String cid) {
        for (Carpenter carpenter : getCarpenters()) {
            if (carpenter.getCid().equals(cid)) {
                house.carpenters.remove(carpenter);
                house.tools.remove(house.tools.get(0));
                house.tools.remove(house.tools.get(1));
                carpenter.setAssignedHouse(null);
                return true;
            }
        }
        return false;
    }

    public boolean addMaterial(BuildingMaterial material, int delta) {
        if (delta > 0) {
            if (material instanceof Log) {
                house.logs.add((Log) material);
            } else if (material instanceof Brick) {
                house.bricks.add((Brick) material);
            } else if (material instanceof Nail) {
                house.nails.add((Nail) material);
            }
            return true;
        } else if (delta < 0) {
            delta = -delta;
            if (material instanceof Log) {
                house.logs.remove((Log) material);
            } else if (material instanceof Brick) {
                house.bricks.remove((Brick) material);
            } else if (material instanceof Nail) {
                house.nails.remove((Nail) material);
            }
            return true;
        }
        return false;
    }

    public double calculateDailyLabourCost() {
        double total = 0;
        for (Carpenter carpenter : getCarpenters()) {
            total += carpenter.getHourlyWage();
        }
        return Math.round(total * 100.0) / 100.0;
    }
}

class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;
    private Carpenter cid;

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

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHourlyWage(double hourlyWage) {
        this.hourlyWage = hourlyWage;
    }

    public void setAssignedHouse(House house) {
        this.house = house;
    }

    private House house;

    public boolean isAssigned() {
        return house != null;
    }
}

class Tool {
    private String type;

    public Tool(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}