import java.util.HashSet;
import java.util.Set;

/**
 * Represents a region which contains agencies and a regional directorate.
 */
 class Region {
    private String regionCode;
    private RegionalDirectorate regionalDirectorate;
    private Set<Agency> agencies;

    /**
     * Constructs a new region.
     * @param regionCode The unique code of the region.
     */
public Region() {
        this.agencies = new HashSet<>();
    }
    public Region(String regionCode) {
        this.regionCode = regionCode;
        this.agencies = new HashSet<>();
    }

    /**
     * Adds an agency to the region if it doesn't already exist.
     * @param agency The agency to add.
     * @return true if the agency was added successfully, false otherwise.
     */
    public boolean addAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            agencies.add(agency);
            return true;
        }
        return false;
    }

    /**
     * Removes an agency from the region and its personnel.
     * @param agency The agency to remove.
     * @return true if the agency was removed successfully, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.getPersonnel().clear();
            return true;
        }
        return false;
    }

    /**
     * Sets the regional directorate if the code and wording are valid and different from the current ones.
     * @param directorate The regional directorate to set.
     * @return true if the directorate was set successfully, false otherwise.
     */
    public boolean setRegionalDirectorate(RegionalDirectorate directorate) {
        if (directorate != null && !directorate.getCode().isEmpty() && !directorate.getWording().isEmpty()
                && !directorate.getCode().equals(this.regionalDirectorate.getCode())
                && !directorate.getWording().equals(this.regionalDirectorate.getWording())) {
            this.regionalDirectorate = directorate;
            return true;
        }
        return false;
    }

    /**
     * Calculates the total number of personnel across all agencies in the region.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnel().size();
        }
        return total;
    }

    /**
     * Retrieves and lists personnel details (personnel and their agency).
     * @return A list of personnel details, or null if the region has no personnel.
     */
    public Set<String> listPersonnelDetails() {
        Set<String> details = new HashSet<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getPersonnel()) {
                details.add(personnel.getName() + " - " + agency.getName());
            }
        }
        return details.isEmpty() ? null : details;
    }

    // Getters and Setters
    public String getRegionCode() {
        return regionCode;
    }

    public void setRegionCode(String regionCode) {
        this.regionCode = regionCode;
    }

    public RegionalDirectorate getRegionalDirectorate() {
        return regionalDirectorate;
    }

    public void setRegionalDirectorate(RegionalDirectorate regionalDirectorate) {
        this.regionalDirectorate = regionalDirectorate;
    }

    public Set<Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(Set<Agency> agencies) {
        this.agencies = agencies;
    }
}

/**
 * Represents an agency within a region.
 */
 class Agency {
    private String agencyName;
    private Set<Personnel> personnel;

    /**
     * Constructs a new agency.
     * @param agencyName The name of the agency.
     */
public Agency() {
        this.personnel = new HashSet<>();
    }
    public Agency(String agencyName) {
        this.agencyName = agencyName;
        this.personnel = new HashSet<>();
    }

    /**
     * Adds a personnel to the agency if they don't already exist.
     * @param personnel The personnel to add.
     * @return true if the personnel was added successfully, false otherwise.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (!personnel.getAgencies().contains(this)) {
            personnel.getAgencies().add(this);
            personnel.setAgency(this);
            return true;
        }
        return false;
    }

    /**
     * Removes a personnel from the agency.
     * @param personnel The personnel to remove.
     * @return true if the personnel was removed successfully, false otherwise.
     */
    public boolean removePersonnel(Personnel personnel) {
        if (personnel.getAgencies().remove(this)) {
            personnel.setAgency(null);
            return true;
        }
        return false;
    }

    // Getters and Setters
    public String getAgencyName() {
        return agencyName;
    }

    public void setAgencyName(String agencyName) {
        this.agencyName = agencyName;
    }

    public Set<Personnel> getPersonnel() {
        return personnel;
    }

    public void setPersonnel(Set<Personnel> personnel) {
        this.personnel = personnel;
    }
}

/**
 * Represents a personnel within an agency.
 */
 class Personnel {
    private String name;
    private Agency agency;

    /**
     * Constructs a new personnel.
     * @param name The name of the personnel.
     */
public Personnel() {
        this.agency = null;
    }
    public Personnel(String name) {
        this.name = name;
        this.agency = null;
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

    public Set<Agency> getAgencies() {
        return Set.of(this.agency);
    }
}

/**
 * Represents a regional directorate.
 */
 class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Constructs a new regional directorate.
     * @param code The unique code of the directorate.
     * @param wording The wording of the directorate.
     */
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
/*=== COMPILE LOG ===
2025-06-29 23:51:30
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample7\src\FJC.java:101: 错误: 已在类 Region中定义了方法 setRegionalDirectorate(RegionalDirectorate)
    public void setRegionalDirectorate(RegionalDirectorate regionalDirectorate) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample7\src\FJC.java:82: 错误: 找不到符号
                details.add(personnel.getName() + " - " + agency.getName());
                                                                ^
  符号:   方法 getName()
  位置: 类型为Agency的变量 agency
2 个错误
=== END COMPILE LOG ===*/
