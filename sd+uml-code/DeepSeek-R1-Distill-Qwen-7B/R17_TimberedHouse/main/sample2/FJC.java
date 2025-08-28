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

    public House(String hid, int rooms, int floors, int logCnt, int brickCnt, int nailCnt) {
        setHid(hid);
        setNumberOfRooms(rooms);
        setNumberOfFloors(floors);
        setLogs(new ArrayList<>(Collections.nCopies(logCnt, Log::DEFAULT)));
        setBricks(new ArrayList<>(Collections.nCopies(brickCnt, Brick::DEFAULT)));
        setNails(new ArrayList<>(Collections.nCopies(nailCnt, Nail::DEFAULT)));
        setCarpenters(new ArrayList<>());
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

    public void setHid(String hid) {
        this.hid = hid;
    }

    public void setNumberOfRooms(int rooms) {
        this.numberOfRooms = rooms;
    }

    public void setNumberOfFloors(int floors) {
        this.numberOfFloors = floors;
    }

    public void setLogs(List<Log> logs) {
        this.logs = logs;
    }

    public void setBricks(List<Brick> bricks) {
        this.bricks = bricks;
    }

    public void setNails(List<Nail> nails) {
        this.nails = nails;
    }

    public void setCarpenters(List<Carpenter> carpenters) {
        this.carpenters = carpenters;
    }

    public boolean validateLogs(int logCnt) {
        if (logCnt < 5 || logCnt > 10) {
            return false;
        }
        return true;
    }

    public boolean validateBricks(int brickCnt) {
        if (brickCnt < 200 || brickCnt > 400) {
            return false;
        }
        return true;
    }

    public boolean validateNails(int nailCnt) {
        if (nailCnt < 1000 || nailCnt > 2000) {
            return false;
        }
        return true;
    }

    public boolean addCarpenter(Carpenter carpenter) {
        for (Carpenter existing : this.getCarpenters()) {
            if (existing.getCid().equals(carpenter.getCid())) {
                return false;
            }
        }
        this.getCarpenters().add(carpenter);
        return true;
    }

    public boolean removeCarpenter(String cid) {
        for (Carpenter existing : this.getCarpenters()) {
            if (existing.getCid().equals(cid)) {
                this.getCarpenters().remove(existing);
                return true;
            }
        }
        return false;
    }

    public boolean addMaterial(BuildingMaterial material, int delta) {
        List<BuildingMaterial> currentList = this.getLogs();
        if (material instanceof Log) {
            currentList = this.logs;
        } else if (material instanceof Brick) {
            currentList = this.bricks;
        } else if (material instanceof Nail) {
            currentList = this.nails;
        }
        if (delta > 0) {
            if (material instanceof Log) {
                int newCount = currentList.size() + delta;
                if (newCount > 10) {
                    return false;
                }
            } else if (material instanceof Brick) {
                int newCount = currentList.size() + delta;
                if (newCount > 400) {
                    return false;
                }
            } else if (material instanceof Nail) {
                int newCount = currentList.size() + delta;
                if (newCount > 2000) {
                    return false;
                }
            }
            currentList.add(delta);
        } else if (delta < 0) {
            int currentSize = currentList.size();
            if (-delta > currentSize) {
                return false;
            }
            currentList.remove(-delta);
        }
        return true;
    }

    public boolean removeMaterial(BuildingMaterial material, int delta) {
        List<BuildingMaterial> currentList = this.getLogs();
        if (material instanceof Log) {
            currentList = this.logs;
        } else if (material instanceof Brick) {
            currentList = this.bricks;
        } else if (material instanceof Nail) {
            currentList = this.nails;
        }
        if (delta > 0) {
            int currentSize = currentList.size();
            if (delta > currentSize) {
                return false;
            }
            currentList.remove(delta);
        } else if (delta < 0) {
            int newCount = currentList.size() - (-delta);
            if (newCount < 0) {
                return false;
            }
            currentList.add(-delta);
        }
        return true;
    }

    public double calculateDailyLabourCost() {
        List<Carpenter> carpenters = this.getCarpenters();
        double totalWage = 0.0;
        for (Carpenter carpenter : carpenters) {
            totalWage += carpenter.getHourlyWage();
        }
        return totalWage * 8.0;
    }
}

interface BuildingMaterial {
    abstract List<BuildingMaterial> add(int delta);
    abstract List<BuildingMaterial> remove(int delta);
}

class Log extends BuildingMaterial {
    private final String logType;

    public Log(String logType) {
        this.logType = logType;
    }

    @Override
    public List<BuildingMaterial> add(int delta) {
        return addMaterial(delta);
    }

    @Override
    public List<BuildingMaterial> remove(int delta) {
        return removeMaterial(delta);
    }
}

class Brick extends BuildingMaterial {
    private final String brickType;

    public Brick(String brickType) {
        this.brickType = brickType;
    }

    @Override
    public List<BuildingMaterial> add(int delta) {
        return addMaterial(delta);
    }

    @Override
    public List<BuildingMaterial> remove(int delta) {
        return removeMaterial(delta);
    }
}

class Nail extends BuildingMaterial {
    private final String nailType;

    public Nail(String nailType) {
        this.nailType = nailType;
    }

    @Override
    public List<BuildingMaterial> add(int delta) {
        return addMaterial(delta);
    }

    @Override
    public List<BuildingMaterial> remove(int delta) {
        return removeMaterial(delta);
    }
}

class Carpenter {
    private final String cid;
    private final String name;
    private final double hourlyWage;

    public Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

    public String getCid() {
        return this.cid;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }
}