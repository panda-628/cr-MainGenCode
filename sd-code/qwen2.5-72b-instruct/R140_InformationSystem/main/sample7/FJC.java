import java.util.*;

class RegionalManagement {
    private Map<String, Region> regions = new HashMap<>();

    /**
     * Add a new region to the regional management.
     * @param region The region to add.
     * @return true if the region was added successfully, otherwise false.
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
     * Remove a region from the regional management.
     * @param region The region to remove.
     * @return true if the region was removed successfully, otherwise false.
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
     * Add a new agency to the region.
     * @param agency The agency to add.
     * @return true if the agency was added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        if (agencies.containsKey(agency.getCode())) {
            return false;
        }
        agencies.put(agency.getCode(), agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Remove an agency from the region.
     * @param agency The agency to remove.
     * @return true if the agency was removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.containsKey(agency.getCode())) {
            return false;
        }
        agencies.remove(agency.getCode());
        agency.setRegion(null);
        return true;
    }

    /**
     * Add personnel to an agency.
     * @param agency The agency to which the personnel will be added.
     * @param personnel The personnel to add.
     * @return true if the personnel was added successfully, otherwise false.
     */
    public boolean addPersonnelToAgency(Agency agency, Personnel personnel) {
        if (!agencies.containsKey(agency.getCode())) {
            return false;
        }
        return agency.addPersonnel(personnel);
    }

    /**
     * Remove personnel from an agency.
     * @param agency The agency from which the personnel will be removed.
     * @param personnel The personnel to remove.
     * @return true if the personnel was removed successfully, otherwise false.
     */
    public boolean removePersonnelFromAgency(Agency agency, Personnel personnel) {
        if (!agencies.containsKey(agency.getCode())) {
            return false;
        }
        return agency.removePersonnel(personnel);
    }

    /**
     * Set or change the regional directorate.
     * @param directorate The new directorate to set.
     * @return true if the operation succeeds, otherwise false.
     */
    public boolean setDirectorate(Directorate directorate) {
        if (this.directorate != null && this.directorate.equals(directorate)) {
            return false;
        }
        this.directorate = directorate;
        return true;
    }

    /**
     * Calculate total personnel in the region.
     * @return The total number of personnel across all agencies in the region.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies.values()) {
            total += agency.getPersonnel().size();
        }
        return total;
    }

    /**
     * Retrieve and list personnel details by region.
     * @return A list of personnel details, or null if the region has no personnel.
     */
    public List<PersonnelDetail> listPersonnelDetails() {
        List<PersonnelDetail> details = new ArrayList<>();
        for (Agency agency : agencies.values()) {
            for (Personnel personnel : agency.getPersonnel()) {
                details.add(new PersonnelDetail(personnel, agency));
            }
        }
        return details.isEmpty() ? null : details;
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
}

class Agency {
    private String code;
    private String name;
    private Region region;
    private Map<String, Personnel> personnel = new HashMap<>();

public Agency() {
    }
    public Agency(String code, String name) {
        this.code = code;
        this.name = name;
    }

    /**
     * Add personnel to the agency.
     * @param personnel The personnel to add.
     * @return true if the personnel was added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (this.personnel.containsKey(personnel.getId())) {
            return false;
        }
        this.personnel.put(personnel.getId(), personnel);
        personnel.setAgency(this);
        return true;
    }

    /**
     * Remove personnel from the agency.
     * @param personnel The personnel to remove.
     * @return true if the personnel was removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        if (!this.personnel.containsKey(personnel.getId())) {
            return false;
        }
        this.personnel.remove(personnel.getId());
        personnel.setAgency(null);
        return true;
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

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    public Map<String, Personnel> getPersonnel() {
        return personnel;
    }
}

class Personnel {
    private String id;
    private String name;
    private Agency agency;

public Personnel() {
    }
    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

class PersonnelDetail {
    private Personnel personnel;
    private Agency agency;

public PersonnelDetail() {
    }
    public PersonnelDetail(Personnel personnel, Agency agency) {
        this.personnel = personnel;
        this.agency = agency;
    }

    // Getters and Setters
    public Personnel getPersonnel() {
        return personnel;
    }

    public void setPersonnel(Personnel personnel) {
        this.personnel = personnel;
    }

    public Agency getAgency() {
        return agency;
    }

    public void setAgency(Agency agency) {
        this.agency = agency;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:31:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R140_InformationSystem_sample7\src\FJC.java:158: 错误: 已在类 Region中定义了方法 setDirectorate(Directorate)
    public void setDirectorate(Directorate directorate) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R140_InformationSystem_sample7\src\FJC.java:130: 错误: for-each 不适用于表达式类型
            for (Personnel personnel : agency.getPersonnel()) {
                                                          ^
  要求: 数组或 java.lang.Iterable
  找到:    Map<String,Personnel>
2 个错误
=== END COMPILE LOG ===*/
