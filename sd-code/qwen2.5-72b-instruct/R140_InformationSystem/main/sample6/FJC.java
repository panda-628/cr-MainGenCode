import java.util.*;

class RegionalManagement {
    private Map<String, Region> regions = new HashMap<>();

    /**
     * Adds a new region to the regional management.
     * @param region The region to be added.
     * @return True if the region was added successfully, otherwise false.
     */
public RegionalManagement() {
    }
    public boolean addRegion(Region region) {
        if (regions.containsKey(region.getCode())) {
            return false;
        }
        regions.put(region.getCode(), region);
        return true;
    }

    /**
     * Removes a region from the regional management.
     * @param region The region to be removed.
     * @return True if the region was removed successfully, otherwise false.
     */
    public boolean removeRegion(Region region) {
        if (!regions.containsKey(region.getCode())) {
            return false;
        }
        regions.remove(region.getCode());
        return true;
    }
}

class Region {
    private String code;
    private String name;
    private Directorate directorate;
    private Map<String, Agency> agencies = new HashMap<>();

public Region() {
    }
    public Region(String code, String name) {
        this.code = code;
        this.name = name;
    }

    /**
     * Adds a new agency to the region.
     * @param agency The agency to be added.
     * @return True if the agency was added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        if (agencies.containsKey(agency.getName())) {
            return false;
        }
        agencies.put(agency.getName(), agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Removes an agency from the region.
     * @param agency The agency to be removed.
     * @return True if the agency was removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.containsKey(agency.getName())) {
            return false;
        }
        agencies.remove(agency.getName());
        agency.setRegion(null);
        return true;
    }

    /**
     * Sets or changes the regional directorate.
     * @param directorate The new directorate to be set.
     * @return True if the operation succeeds, otherwise false.
     */
    public boolean setDirectorate(Directorate directorate) {
        if (this.directorate != null && this.directorate.equals(directorate)) {
            return false;
        }
        if (directorate == null || directorate.getCode() == null || directorate.getWording() == null) {
            return false;
        }
        this.directorate = directorate;
        return true;
    }

    /**
     * Calculates the total number of personnel in the region.
     * @return The total number of personnel in the region.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies.values()) {
            total += agency.getPersonnel().size();
        }
        return total;
    }

    /**
     * Lists personnel details by region.
     * @return A list of personnel details; returns null if the region has no personnel.
     */
    public List<String> listPersonnelDetails() {
        List<String> personnelDetails = new ArrayList<>();
        for (Agency agency : agencies.values()) {
            for (Personnel personnel : agency.getPersonnel()) {
                personnelDetails.add(personnel.getName() + " - " + agency.getName());
            }
        }
        return personnelDetails.isEmpty() ? null : personnelDetails;
    }

    // Getters and Setters
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Directorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(Directorate directorate) {
        this.directorate = directorate;
    }

    public Map<String, Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(Map<String, Agency> agencies) {
        this.agencies = agencies;
    }
}

class Agency {
    private String name;
    private Region region;
    private Set<Personnel> personnel = new HashSet<>();

public Agency() {
    }
    public Agency(String name) {
        this.name = name;
    }

    /**
     * Adds a new personnel to the agency.
     * @param personnel The personnel to be added.
     * @return True if the personnel was added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (this.personnel.contains(personnel)) {
            return false;
        }
        this.personnel.add(personnel);
        personnel.setAgency(this);
        return true;
    }

    /**
     * Removes a personnel from the agency.
     * @param personnel The personnel to be removed.
     * @return True if the personnel was removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        if (!this.personnel.contains(personnel)) {
            return false;
        }
        this.personnel.remove(personnel);
        personnel.setAgency(null);
        return true;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    public Set<Personnel> getPersonnel() {
        return personnel;
    }

    public void setPersonnel(Set<Personnel> personnel) {
        this.personnel = personnel;
    }
}

class Personnel {
    private String name;
    private Agency agency;

public Personnel() {
    }
    public Personnel(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Agency getAgency() {
        return agency;
    }

    public void setAgency(Agency agency) {
        this.agency = agency;
    }
}

class Directorate {
    private String code;
    private String wording;

public Directorate() {
    }
    public Directorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

    // Getters and Setters
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getWording() {
        return wording;
    }

    public void setWording(String wording) {
        this.wording = wording;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:31:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R140_InformationSystem_sample6\src\FJC.java:135: 错误: 已在类 Region中定义了方法 setDirectorate(Directorate)
    public void setDirectorate(Directorate directorate) {
                ^
1 个错误
=== END COMPILE LOG ===*/
