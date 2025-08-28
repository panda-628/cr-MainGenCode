 class Carpenter {
    private static Map<String, Carpenter> carpentersByCid = new HashMap<>();
    
    private String cid;
    private String name;
    private double hourlyWage;
    private TimberedHouse currentHouse;
    
public Carpenter() {
        this.currentHouse = null;
    }
    private Carpenter(String cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
        this.currentHouse = null;
        carpentersByCid.put(cid, this);
    }
    
    public static Carpenter createCarpenter(String cid, String name, double hourlyWage) {
        if (carpentersByCid.containsKey(cid)) {
            throw new IllegalArgumentException("Carpenter with CID " + cid + " already exists.");
        }
        return new Carpenter(cid, name, hourlyWage);
    }
    
    public static Carpenter getCarpenterByCid(String cid) {
        return carpentersByCid.get(cid);
    }
    
    // Getters
    public String getCid() { return cid; }
    public String getName() { return name; }
    public double getHourlyWage() { return hourlyWage; }
    public TimberedHouse getCurrentHouse() { return currentHouse; }
    
    // Setters
    public void setCid(String cid) { this.cid = cid; }
    public void setName(String name) { this.name = name; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }
    public void setCurrentHouse(TimberedHouse currentHouse) { this.currentHouse = currentHouse; }
}

 class TimberedHouse {
    private int hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Carpenter> carpenters;
    
public TimberedHouse() {
        this.carpenters = new ArrayList<>();
    }
    private TimberedHouse(int hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.carpenters = new ArrayList<>();
    }
    
    public static TimberedHouse createTimberedHouse(int hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (logs < 5 || logs > 10) return null;
        if (bricks < 200 || bricks > 400) return null;
        if (nails < 1000 || nails > 2000) return null;
        return new TimberedHouse(hid, rooms, floors, logs, bricks, nails);
    }
    
    /**
     * Adds a carpenter to this house if they are not already assigned elsewhere.
     * @param cid The carpenter's unique identifier.
     * @return true if the carpenter was successfully added, false otherwise.
     */
    public boolean addCarpenter(String cid) {
        Carpenter carpenter = Carpenter.getCarpenterByCid(cid);
        if (carpenter == null) {
            return false; // Carpenter doesn't exist
        }
        if (carpenter.getCurrentHouse() != null) {
            return false; // Carpenter already assigned
        }
        this.carpenters.add(carpenter);
        carpenter.setCurrentHouse(this);
        return true;
    }
    
    /**
     * Removes a carpenter from this house.
     * @param cid The carpenter's unique identifier.
     * @return true if the carpenter was removed, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        Carpenter carpenter = Carpenter.getCarpenterByCid(cid);
        if (carpenter == null) {
            return false; // Carpenter doesn't exist
        }
        if (!this.carpenters.remove(carpenter)) {
            return false; // Carpenter not in this house
        }
        carpenter.setCurrentHouse(null);
        return true;
    }
    
    /**
     * Adjusts the number of logs by a given amount.
     * @param delta The amount to add (positive) or remove (negative).
     * @return true if the adjustment is valid, false otherwise.
     */
    public boolean adjustLogs(int delta) {
        int newLogs = this.logs + delta;
        if (newLogs < 5 || newLogs > 10) {
            return false;
        }
        this.logs = newLogs;
        return true;
    }
    
    /**
     * Adjusts the number of bricks by a given amount.
     * @param delta The amount to add (positive) or remove (negative).
     * @return true if the adjustment is valid, false otherwise.
     */
    public boolean adjustBricks(int delta) {
        int newBricks = this.bricks + delta;
        if (newBricks < 200 || newBricks > 400) {
            return false;
        }
        this.bricks = newBricks;
        return true;
    }
    
    /**
     * Adjusts the number of nails by a given amount.
     * @param delta The amount to add (positive) or remove (negative).
     * @return true if the adjustment is valid, false otherwise.
     */
    public boolean adjustNails(int delta) {
        int newNails = this.nails + delta;
        if (newNails < 1000 || newNails > 2000) {
            return false;
        }
        this.nails = newNails;
        return true;
    }
    
    /**
     * Calculates the daily labor cost for this house.
     * Sum the hourly wages of all carpenters and multiply by 8 hours.
     * @return The daily labor cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double total = 0.0;
        for (Carpenter carpenter : this.carpenters) {
            total += carpenter.getHourlyWage();
        }
        total *= 8;
        return Math.round(total * 100.0) / 100.0;
    }
    
    // Getters
    public int getHid() { return hid; }
    public int getRooms() { return rooms; }
    public int getFloors() { return floors; }
    public int getLogs() { return logs; }
    public int getBricks() { return bricks; }
    public int getNails() { return nails; }
    public List<Carpenter> getCarpenters() { return new ArrayList<>(carpenters); }
    
    // Setters
    public void setHid(int hid) { this.hid = hid; }
    public void setRooms(int rooms) { this.rooms = rooms; }
    public void setFloors(int floors) { this.floors = floors; }
    public void setLogs(int logs) { this.logs = logs; }
    public void setBricks(int bricks) { this.bricks = bricks; }
    public void setNails(int nails) { this.nails = nails; }
    public void setCarpenters(List<Carpenter> carpenters) { this.carpenters = carpenters; }
}
/*=== COMPILE LOG ===
2025-06-29 21:25:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R17_TimberedHouse_sample1\src\FJC.java:2: 错误: 找不到符号
    private static Map<String, Carpenter> carpentersByCid = new HashMap<>();
                   ^
  符号:   类 Map
  位置: 类 Carpenter
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R17_TimberedHouse_sample1\src\FJC.java:48: 错误: 找不到符号
    private List<Carpenter> carpenters;
            ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R17_TimberedHouse_sample1\src\FJC.java:165: 错误: 找不到符号
    public List<Carpenter> getCarpenters() { return new ArrayList<>(carpenters); }
           ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R17_TimberedHouse_sample1\src\FJC.java:174: 错误: 找不到符号
    public void setCarpenters(List<Carpenter> carpenters) { this.carpenters = carpenters; }
                              ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R17_TimberedHouse_sample1\src\FJC.java:2: 错误: 找不到符号
    private static Map<String, Carpenter> carpentersByCid = new HashMap<>();
                                                                ^
  符号:   类 HashMap
  位置: 类 Carpenter
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R17_TimberedHouse_sample1\src\FJC.java:57: 错误: 找不到符号
        this.carpenters = new ArrayList<>();
                              ^
  符号:   类 ArrayList
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R17_TimberedHouse_sample1\src\FJC.java:165: 错误: 找不到符号
    public List<Carpenter> getCarpenters() { return new ArrayList<>(carpenters); }
                                                        ^
  符号:   类 ArrayList
  位置: 类 TimberedHouse
7 个错误
=== END COMPILE LOG ===*/
