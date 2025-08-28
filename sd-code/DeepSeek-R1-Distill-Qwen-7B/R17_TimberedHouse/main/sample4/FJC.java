package com.example.softwareengineeringexam;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a timber house with its materials and assigned carpenters.
 */
 class TimberHouse {
    private String hid;
    private int rooms;
    private int floors;
    private int logs;
    private int bricks;
    private int nails;
    private List<Integer> assignedCarpenters;

    /**
     * Constructs a new TimberHouse with default values.
     */
    public TimberHouse() {
        this.hid = "default";
        this.rooms = 0;
        this.floors = 0;
        this.logs = 0;
        this.bricks = 0;
        this.nails = 0;
        this.assignedCarpenters = new ArrayList<>();
    }

    /**
     * Constructs a new TimberHouse with specified values.
     */
    public TimberHouse(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        this.hid = hid;
        this.rooms = rooms;
        this.floors = floors;
        this.logs = logs;
        this.bricks = bricks;
        this.nails = nails;
        this.assignedCarpenters = new ArrayList<>();
    }

    /**
     * Gets the unique identifier of the house.
     */
    public String getHid() {
        return hid;
    }

    /**
     * Sets the unique identifier of the house.
     */
    public void setHid(String hid) {
        this.hid = hid;
    }

    /**
     * Gets the number of rooms in the house.
     */
    public int getRooms() {
        return rooms;
    }

    /**
     * Sets the number of rooms in the house.
     */
    public void setRooms(int rooms) {
        this.rooms = rooms;
    }

    /**
     * Gets the number of floors in the house.
     */
    public int getFloors() {
        return floors;
    }

    /**
     * Sets the number of floors in the house.
     */
    public void setFloors(int floors) {
        this.floors = floors;
    }

    /**
     * Gets the number of logs in the house.
     */
    public int getLogs() {
        return logs;
    }

    /**
     * Sets the number of logs in the house.
     */
    public void setLogs(int logs) {
        this.logs = logs;
    }

    /**
     * Gets the number of bricks in the house.
     */
    public int getBricks() {
        return bricks;
    }

    /**
     * Sets the number of bricks in the house.
     */
    public void setBricks(int bricks) {
        this.bricks = bricks;
    }

    /**
     * Gets the number of nails in the house.
     */
    public int getNails() {
        return nails;
    }

    /**
     * Sets the number of nails in the house.
     */
    public void setNails(int nails) {
        this.nails = nails;
    }

    /**
     * Adds a carpenter to the house.
     */
    public boolean addCarpenter(int cid) {
        if (this == null) {
            return false;
        }
        Integer existingCarpenter = this.assignedCarpenters.stream()
                .filter(c -> c == cid)
                .findFirst();
        if (existingCarpenter.isPresent()) {
            return false;
        }
        this.assignedCarpenters.add(cid);
        return true;
    }

    /**
     * Removes a carpenter from the house.
     */
    public boolean removeCarpenter(int cid) {
        if (this == null || this.assignedCarpenters == null || !this.assignedCarpenters.contains(cid)) {
            return false;
        }
        this.assignedCarpenters.remove(Integer.valueOf(cid));
        return true;
    }

    /**
     * Validates and adds building materials to the house.
     */
    public boolean addBuildingMaterials(int logs, int bricks, int nails) {
        if (this == null) {
            return false;
        }
        this.logs += logs;
        this.bricks += bricks;
        this.nails += nails;
        return isHouseValid();
    }

    /**
     * Validates and removes building materials from the house.
     */
    public boolean removeBuildingMaterials(int logs, int bricks, int nails) {
        if (this == null) {
            return false;
        }
        this.logs -= logs;
        this.bricks -= bricks;
        this.nails -= nails;
        return isHouseValid();
    }

    /**
     * Checks if the current material counts are within valid ranges.
     */
    private boolean isHouseValid() {
        return (5 <= this.logs && this.logs <= 10 &&
                200 <= this.bricks && this.bricks <= 400 &&
                1000 <= this.nails && this.nails <= 2000);
    }

    /**
     * Calculates the daily labour cost.
     */
    public double calculateLabourCost() {
        if (this == null || this.assignedCarpenters == null) {
            return 0.0;
        }
        double total = 0.0;
        for (Integer cid : this.assignedCarpenters) {
            Carpenter carpenter = getCarpentersById(cid);
            if (carpententer != null) {
                total += carpenter.getHourlyWage();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }
}

package com.example.softwareengineeringexam;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a carpenter with unique identifier, name, and hourly wage.
 */
 class Carpenter {
    private int cid;
    private String name;
    private double hourlyWage;

    /**
     * Constructs a new Carpenter with default values.
     */
    public Carpenter() {
        this.cid = Integer.MAX_VALUE;
        this.name = "";
        this.hourlyWage = 0.0;
    }

    /**
     * Constructs a new Carpenter with specified values.
     */
    public Carpenter(int cid, String name, double hourlyWage) {
        this.cid = cid;
        this.name = name;
        this.hourlyWage = hourlyWage;
    }

    /**
     * Gets the unique identifier of the carpenter.
     */
    public int getCid() {
        return cid;
    }

    /**
     * Sets the unique identifier of the carpenter.
     */
    public void setCid(int cid) {
        this.cid = cid;
    }

    /**
     * Gets the name of the carpenter.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the carpenter.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the hourly wage of the carpenter.
     */
    public double getHourlyWage() {
        return hourlyWage;
    }

    /**
     * Sets the hourly wage of the carpenter.
     */
    public void setHourlyWage(double hourlyWage) {
        this.hourlyWage = hourlyWage;
    }

    /**
     * Retrieves the carpenter by their CID.
     */
    public static Carpenter getCarpentersById(int cid) {
        return new Carpenter(cid, "", 0.0);
    }
}

package com.example.softwareengineeringexam;

import java.util.List;

/**
 * Manages a collection of houses.
 */
 class HouseManager {
    private List<TimberHouse> houses;

    /**
     * Constructs a new HouseManager with default values.
     */
    public HouseManager() {
        this.houses = new ArrayList<>();
    }

    /**
     * Adds a new house to the manager.
     */
    public void addHouse(TimberHouse house) {
        this.houses.add(house);
    }

    /**
     * Retrieves a house by its HID.
     */
    public TimberHouse getHouse(String hid) {
        return this.houses.stream()
                .filter(h -> h.getHid().equals(hid))
                .findFirst()
                .orElse(null);
    }

    /**
     * Removes a house from the manager.
     */
    public void removeHouse(String hid) {
        this.houses.removeAll(houses.stream()
                .filter(h -> h.getHid().equals(hid))
                .collect(Collectors.toList()));
    }

    /**
     * Validates and adds a house.
     */
    public boolean addHouseWithDetails(String hid, int rooms, int floors, int logs, int bricks, int nails) {
        if (rooms < 0 || floors < 0 || logs < 0 || bricks < 0 || nails < 0) {
            return false;
        }
        TimberHouse house = new TimberHouse(hid, rooms, floors, logs, bricks, nails);
        if (!house.isHouseValid()) {
            return false;
        }
        return true;
    }

    /**
     * Validates and removes a house.
     */
    public boolean removeHouseWithDetails(String hid) {
        return this.houses.stream()
                .filter(h -> h.getHid().equals(hid))
                .findFirst()
                .mapToObj(h -> h.isHouseValid())
                .filter(h -> !h.isHouseValid())
                .findFirst()
                .orElse(null) != null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:56:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample4\src\FJC.java:210: 错误: 需要 class、interface、enum 或 record
package com.example.softwareengineeringexam;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample4\src\FJC.java:212: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample4\src\FJC.java:213: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample4\src\FJC.java:291: 错误: 需要 class、interface、enum 或 record
package com.example.softwareengineeringexam;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R17_TimberedHouse_sample4\src\FJC.java:293: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
5 个错误
=== END COMPILE LOG ===*/
