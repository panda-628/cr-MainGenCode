/**
 * Class to represent a RegionalManagement
 */
 class RegionalManagement {
    private List<LocalAgency> localAgencies;
    private RegionalDirectorate regionalDirectorate;

    // Getter and setter for localAgencies
public RegionalManagement() {
    }
    public List<LocalAgency> getLocalAgencies() {
        return localAgencies;
    }

    public void setLocalAgencies(List<LocalAgency> localAgencies) {
        this.localAgencies = localAgencies;
    }

    // Getter and setter for regionalDirectorate
    public RegionalDirectorate getRegionalDirectorate() {
        return regionalDirectorate;
    }

    public void setRegionalDirectorate(RegionalDirectorate regionalDirectorate) {
        this.regionalDirectorate = regionalDirectorate;
    }

    /**
     * Add a new agency to the region
     * @param agency The agency to be added
     * @return True if added successfully, otherwise false
     */
    public boolean addAgency(LocalAgency agency) {
        // Check if agency already exists
        if (localAgencies.contains(agency)) {
            return false;
        }
        localAgencies.add(agency);
        return true;
    }

    /**
     * Remove an agency from the region
     * @param agency The agency to be removed
     * @return True if removed successfully, otherwise false
     */
    public boolean removeAgency(LocalAgency agency) {
        // Check if agency exists and remove personnel
        if (localAgencies.contains(agency)) {
            localAgencies.remove(agency);
            return true;
        }
        return false;
    }

    /**
     * Calculate total personnel in the region
     * @return The sum of all personnel across all agencies in the region
     */
    public int calculateTotalPersonnel() {
        int totalPersonnel = 0;
        for (LocalAgency agency : localAgencies) {
            totalPersonnel += agency.getPersonnel().size();
        }
        return totalPersonnel;
    }

    // Other methods related to RegionalManagement
}

/**
 * Class to represent a LocalAgency
 */
 class LocalAgency {
    private String name;
    private List<Personnel> personnel;

    // Getter and setter for name
public LocalAgency() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and setter for personnel
    public List<Personnel> getPersonnel() {
        return personnel;
    }

    public void setPersonnel(List<Personnel> personnel) {
        this.personnel = personnel;
    }

    /**
     * Add personnel to the agency
     * @param person The personnel to be added
     * @return True if added successfully, otherwise false
     */
    public boolean addPersonnel(Personnel person) {
        if (!personnel.contains(person)) {
            personnel.add(person);
            return true;
        }
        return false;
    }

    /**
     * Remove personnel from the agency
     * @param person The personnel to be removed
     * @return True if removed successfully, otherwise false
     */
    public boolean removePersonnel(Personnel person) {
        if (personnel.contains(person)) {
            personnel.remove(person);
            return true;
        }
        return false;
    }

    // Other methods related to LocalAgency
}

/**
 * Class to represent a RegionalDirectorate
 */
 class RegionalDirectorate {
    private String code;
    private String wording;

    // Getter and setter for code
public RegionalDirectorate() {
    }
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    // Getter and setter for wording
    public String getWording() {
        return wording;
    }

    public void setWording(String wording) {
        this.wording = wording;
    }

    // Other methods related to RegionalDirectorate
}

/**
 * Class to represent Personnel
 */
 class Personnel {
    private String name;
    private LocalAgency agency;

    // Getter and setter for name
public Personnel() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and setter for agency
    public LocalAgency getAgency() {
        return agency;
    }

    public void setAgency(LocalAgency agency) {
        this.agency = agency;
    }

    // Other methods related to Personnel
}
/*=== COMPILE LOG ===
2025-06-29 15:06:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R140_InformationSystem_sample5\src\FJC.java:5: 错误: 找不到符号
    private List<LocalAgency> localAgencies;
            ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R140_InformationSystem_sample5\src\FJC.java:9: 错误: 找不到符号
    public List<LocalAgency> getLocalAgencies() {
           ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R140_InformationSystem_sample5\src\FJC.java:13: 错误: 找不到符号
    public void setLocalAgencies(List<LocalAgency> localAgencies) {
                                 ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R140_InformationSystem_sample5\src\FJC.java:74: 错误: 找不到符号
    private List<Personnel> personnel;
            ^
  符号:   类 List
  位置: 类 LocalAgency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R140_InformationSystem_sample5\src\FJC.java:86: 错误: 找不到符号
    public List<Personnel> getPersonnel() {
           ^
  符号:   类 List
  位置: 类 LocalAgency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R140_InformationSystem_sample5\src\FJC.java:90: 错误: 找不到符号
    public void setPersonnel(List<Personnel> personnel) {
                             ^
  符号:   类 List
  位置: 类 LocalAgency
6 个错误
=== END COMPILE LOG ===*/
