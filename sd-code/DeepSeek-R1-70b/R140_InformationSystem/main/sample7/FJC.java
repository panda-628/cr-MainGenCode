// Define the Personnel class
class Personnel {
    private String name;
    private Agency agency;

public Personnel() {
        this.agency = null;
    }
    public Personnel(String name) {
        this.name = name;
        this.agency = null;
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

// Define the Agency class
class Agency {
    private String name;
    private Set<Personnel> personnel;
    private RegionalManagement regionalManagement;

public Agency() {
        this.personnel = new HashSet<>();
        this.regionalManagement = null;
    }
    public Agency(String name) {
        this.name = name;
        this.personnel = new HashSet<>();
        this.regionalManagement = null;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Personnel> getPersonnel() {
        return personnel;
    }

    public RegionalManagement getRegionalManagement() {
        return regionalManagement;
    }

    public void setRegionalManagement(RegionalManagement regionalManagement) {
        this.regionalManagement = regionalManagement;
    }

    /**
     * Adds a personnel to this agency if not already present.
     * @param p the personnel to add
     * @return true if added successfully, false otherwise
     */
    public boolean addPersonnel(Personnel p) {
        if (p == null) {
            return false;
        }
        if (personnel.add(p)) {
            p.setAgency(this);
            return true;
        }
        return false;
    }

    /**
     * Removes a personnel from this agency if present.
     * @param p the personnel to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removePersonnel(Personnel p) {
        if (p == null) {
            return false;
        }
        if (personnel.remove(p)) {
            p.setAgency(null);
            return true;
        }
        return false;
    }

    /**
     * Clears all personnel in this agency.
     */
    public void clearPersonnel() {
        for (Personnel p : new ArrayList<>(personnel)) {
            removePersonnel(p);
        }
    }
}

// Define the RegionalManagement class
class RegionalManagement {
    private String code;
    private String wording;
    private Set<Agency> agencies;

public RegionalManagement() {
        this.agencies = new HashSet<>();
    }
    public RegionalManagement(String code, String wording) {
        this.code = code;
        this.wording = wording;
        this.agencies = new HashSet<>();
    }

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

    public Set<Agency> getAgencies() {
        return agencies;
    }

    /**
     * Adds a new agency to this regional management if not already present.
     * @param agency the agency to add
     * @return true if added successfully, false otherwise
     */
    public boolean addAgency(Agency agency) {
        if (agency == null) {
            return false;
        }
        if (agencies.add(agency)) {
            agency.setRegionalManagement(this);
            return true;
        }
        return false;
    }

    /**
     * Removes an agency from this regional management if present and clears its personnel.
     * @param agency the agency to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeAgency(Agency agency) {
        if (agency == null) {
            return false;
        }
        if (agencies.remove(agency)) {
            agency.clearPersonnel();
            return true;
        }
        return false;
    }

    /**
     * Sets or changes the regional directorate. Only one directorate allowed per region.
     * The code and wording must be valid (not null or empty). The new code and wording must differ from the current ones.
     * @param code the new code for the directorate
     * @param wording the new wording for the directorate
     * @return true if the operation succeeds, false otherwise
     */
    public boolean setRegionalDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        if (this.code.equals(code) && this.wording.equals(wording)) {
            return false; // No change
        }
        this.code = code;
        this.wording = wording;
        return true;
    }

    /**
     * Calculates the total number of personnel in the region.
     * @return the total number of personnel, 0 if none
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnel().size();
        }
        return total;
    }

    /**
     * Retrieves and lists personnel details (personnel and their agency) by region.
     * @return a list of personnel details, null if the region has no personnel
     */
    public List<PersonnelDetail> retrievePersonnelDetails() {
        List<PersonnelDetail> details = new ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel p : agency.getPersonnel()) {
                details.add(new PersonnelDetail(p.getName(), agency.getName()));
            }
        }
        return details.isEmpty() ? null : details;
    }
}

// Helper class to hold personnel details
class PersonnelDetail {
    private String name;
    private String agencyName;

public PersonnelDetail() {
    }
    public PersonnelDetail(String name, String agencyName) {
        this.name = name;
        this.agencyName = agencyName;
    }

    public String getName() {
        return name;
    }

    public String getAgencyName() {
        return agencyName;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:26:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:31: 错误: 找不到符号
    private Set<Personnel> personnel;
            ^
  符号:   类 Set
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:48: 错误: 找不到符号
    public Set<Personnel> getPersonnel() {
           ^
  符号:   类 Set
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:106: 错误: 找不到符号
    private Set<Agency> agencies;
            ^
  符号:   类 Set
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:130: 错误: 找不到符号
    public Set<Agency> getAgencies() {
           ^
  符号:   类 Set
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:201: 错误: 找不到符号
    public List<PersonnelDetail> retrievePersonnelDetails() {
           ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:36: 错误: 找不到符号
        this.personnel = new HashSet<>();
                             ^
  符号:   类 HashSet
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:96: 错误: 找不到符号
        for (Personnel p : new ArrayList<>(personnel)) {
                               ^
  符号:   类 ArrayList
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:111: 错误: 找不到符号
        this.agencies = new HashSet<>();
                            ^
  符号:   类 HashSet
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:202: 错误: 找不到符号
        List<PersonnelDetail> details = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:202: 错误: 找不到符号
        List<PersonnelDetail> details = new ArrayList<>();
                                            ^
  符号:   类 ArrayList
  位置: 类 RegionalManagement
10 个错误
=== END COMPILE LOG ===*/
