 class TimberedHouse {
    private String hid;
    private int rooms;
    private int floors;
    private List<Carpenter> carpenters;
    private List<BuildingMaterial> materials;

    /**
     * Creates a timbered house.
     * @param rooms Number of rooms in the house.
     * @param floors Number of floors in the house.
     * @param logs Number of logs in the house.
     * @param bricks Number of bricks in the house.
     * @param nails Number of nails in the house.
     * @return true if the house is created successfully, false otherwise.
     */
public TimberedHouse() {
    }
    public boolean createTimberedHouse(int rooms, int floors, int logs, int bricks, int nails) {
        if (rooms < 5 || rooms > 10 || bricks < 200 || bricks > 400 || nails < 1000 || nails > 2000) {
            return false;
        }
        this.rooms = rooms;
        this.floors = floors;
        this.carpenters = new ArrayList<>();
        this.materials = new ArrayList<>();
        return true;
    }

    /**
     * Adds a carpenter to the house.
     * @param carpenter The carpenter to add.
     * @return true if the carpenter is added successfully, false otherwise.
     */
    public boolean addCarpenter(Carpenter carpenter) {
        if (carpenter == null || carpenters.contains(carpenter)) {
            return false;
        }
        carpenters.add(carpenter);
        return true;
    }

    /**
     * Removes a carpenter from the house.
     * @param cid The id of the carpenter to remove.
     * @return true if the carpenter is removed successfully, false otherwise.
     */
    public boolean removeCarpenter(String cid) {
        if (cid == null || carpenters.stream().noneMatch(c -> c.getCid().equals(cid))) {
            return false;
        }
        carpenters.removeIf(c -> c.getCid().equals(cid));
        return true;
    }

    /**
     * Adds a building material to the house.
     * @param material The material to add.
     * @return true if the material is added successfully, false otherwise.
     */
    public boolean addMaterial(BuildingMaterial material) {
        if (material == null || materials.contains(material)) {
            return false;
        }
        materials.add(material);
        return true;
    }

    /**
     * Removes a building material from the house.
     * @param material The material to remove.
     * @return true if the material is removed successfully, false otherwise.
     */
    public boolean removeMaterial(BuildingMaterial material) {
        if (material == null || !materials.contains(material)) {
            return false;
        }
        materials.remove(material);
        return true;
    }

    /**
     * Calculates the daily labour cost for the house.
     * @return The daily labour cost rounded to two decimal places.
     */
    public double calculateDailyLabourCost() {
        double totalWage = carpenters.stream().mapToDouble(Carpenter::getHourlyWage).sum();
        return Math.round(totalWage * 8 * 100.0) / 100.0;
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

    public List<Carpenter> getCarpenters() {
        return carpenters;
    }

    public void setCarpenters(List<Carpenter> carpenters) {
        this.carpenters = carpenters;
    }

    public List<BuildingMaterial> getMaterials() {
        return materials;
    }

    public void setMaterials(List<BuildingMaterial> materials) {
        this.materials = materials;
    }
}

 class Carpenter {
    private String cid;
    private String name;
    private double hourlyWage;

    /**
     * Constructor for Carpenter.
     * @param cid The unique id of the carpenter.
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

 class Tool {
    private String toolId;
    private String name;

    /**
     * Constructor for Tool.
     * @param toolId The unique id of the tool.
     * @param name The name of the tool.
     */
public Tool() {
    }
    public Tool(String toolId, String name) {
        this.toolId = toolId;
        this.name = name;
    }

    // Getters and Setters
    public String getToolId() {
        return toolId;
    }

    public void setToolId(String toolId) {
        this.toolId = toolId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

 class BuildingMaterial {
    private String materialId;
    private String name;
    private int quantity;

    /**
     * Constructor for BuildingMaterial.
     * @param materialId The unique id of the material.
     * @param name The name of the material.
     * @param quantity The quantity of the material.
     */
public BuildingMaterial() {
    }
    public BuildingMaterial(String materialId, String name, int quantity) {
        this.materialId = materialId;
        this.name = name;
        this.quantity = quantity;
    }

    // Getters and Setters
    public String getMaterialId() {
        return materialId;
    }

    public void setMaterialId(String materialId) {
        this.materialId = materialId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:45:09
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample1\src\FJC.java:5: 错误: 找不到符号
    private List<Carpenter> carpenters;
            ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample1\src\FJC.java:6: 错误: 找不到符号
    private List<BuildingMaterial> materials;
            ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample1\src\FJC.java:114: 错误: 找不到符号
    public List<Carpenter> getCarpenters() {
           ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample1\src\FJC.java:118: 错误: 找不到符号
    public void setCarpenters(List<Carpenter> carpenters) {
                              ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample1\src\FJC.java:122: 错误: 找不到符号
    public List<BuildingMaterial> getMaterials() {
           ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample1\src\FJC.java:126: 错误: 找不到符号
    public void setMaterials(List<BuildingMaterial> materials) {
                             ^
  符号:   类 List
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample1\src\FJC.java:23: 错误: 找不到符号
        this.carpenters = new ArrayList<>();
                              ^
  符号:   类 ArrayList
  位置: 类 TimberedHouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R17_TimberedHouse_sample1\src\FJC.java:24: 错误: 找不到符号
        this.materials = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 TimberedHouse
8 个错误
=== END COMPILE LOG ===*/
