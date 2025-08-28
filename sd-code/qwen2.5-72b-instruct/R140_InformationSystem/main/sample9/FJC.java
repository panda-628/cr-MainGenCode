import java.util.*;

 class Region {
    private String name;
    private RegionalDirectorate regionalDirectorate;
    private Map<String, Agency> agencies;

public Region() {
        this.agencies = new HashMap<>();
    }
    public Region(String name) {
        this.name = name;
        this.agencies = new HashMap<>();
    }

    /**
     * Add a new agency to the region.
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
     * Remove an agency from the region.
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
     * Set or change the regional directorate.
     * @param directorate The new regional directorate.
     * @return True if the operation succeeds, otherwise false.
     */
    public boolean setRegionalDirectorate(RegionalDirectorate directorate) {
        if (regionalDirectorate != null && 
            directorate.getCode().equals(regionalDirectorate.getCode()) && 
            directorate.getWording().equals(regionalDirectorate.getWording())) {
            return false;
        }
        if (directorate.getCode() == null || directorate.getWording() == null || 
            directorate.getCode().isEmpty() || directorate.getWording().isEmpty()) {
            return false;
        }
        this.regionalDirectorate = directorate;
        return true;
    }

    /**
     * Calculate the total number of personnel in the region.
     * @return The total number of personnel in the region.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies.values()) {
            total += agency.getPersonnels().size();
        }
        return total;
    }

    /**
     * Retrieve and list personnel details by region.
     * @return A list of personnel details, or null if the region has no personnel.
     */
    public List<String> listPersonnelDetails() {
        List<String> details = new ArrayList<>();
        for (Agency agency : agencies.values()) {
            for (Personnel personnel : agency.getPersonnels()) {
                details.add("Agency: " + agency.getName() + ", Personnel: " + personnel.getName());
            }
        }
        return details.isEmpty() ? null : details;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public RegionalDirectorate getRegionalDirectorate() {
        return regionalDirectorate;
    }

    public void setRegionalDirectorateDirectly(RegionalDirectorate regionalDirectorate) {
        this.regionalDirectorate = regionalDirectorate;
    }

    public Map<String, Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(Map<String, Agency> agencies) {
        this.agencies = agencies;
    }
}

 class RegionalDirectorate {
    private String code;
    private String wording;

public RegionalDirectorate() {
    }
    public RegionalDirectorate(String code, String wording) {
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

 class Agency {
    private String name;
    private Region region;
    private Map<String, Personnel> personnels;

public Agency() {
        this.personnels = new HashMap<>();
    }
    public Agency(String name) {
        this.name = name;
        this.personnels = new HashMap<>();
    }

    /**
     * Add a new personnel to the agency.
     * @param personnel The personnel to be added.
     * @return True if the personnel was added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (personnels.containsKey(personnel.getName())) {
            return false;
        }
        personnels.put(personnel.getName(), personnel);
        personnel.setAgency(this);
        return true;
    }

    /**
     * Remove a personnel from the agency.
     * @param personnel The personnel to be removed.
     * @return True if the personnel was removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        if (!personnels.containsKey(personnel.getName())) {
            return false;
        }
        personnels.remove(personnel.getName());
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

    public Map<String, Personnel> getPersonnels() {
        return personnels;
    }

    public void setPersonnels(Map<String, Personnel> personnels) {
        this.personnels = personnels;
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
/*=== COMPILE LOG ===
2025-06-29 09:30:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R140_InformationSystem_sample9\src\FJC.java:79: 错误: for-each 不适用于表达式类型
            for (Personnel personnel : agency.getPersonnels()) {
                                                           ^
  要求: 数组或 java.lang.Iterable
  找到:    Map<String,Personnel>
1 个错误
=== END COMPILE LOG ===*/
