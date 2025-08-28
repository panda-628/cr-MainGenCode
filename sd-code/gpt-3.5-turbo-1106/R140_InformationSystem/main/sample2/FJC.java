/**
 * Represents an agency in a region.
 */
 class Agency {
    private String name;
    private List<Personnel> personnelList;

public Agency() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Personnel> getPersonnelList() {
        return personnelList;
    }

    public void setPersonnelList(List<Personnel> personnelList) {
        this.personnelList = personnelList;
    }
    
    /**
     * Add a new personnel to the agency.
     * @param personnel The personnel to be added.
     * @return True if added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (!personnelList.contains(personnel)) {
            personnelList.add(personnel);
            return true;
        }
        return false;
    }
    
    /**
     * Remove personnel from the agency.
     * @param personnel The personnel to be removed.
     * @return True if removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        if (personnelList.contains(personnel)) {
            personnelList.remove(personnel);
            return true;
        }
        return false;
    }
}

/**
 * Represents a personnel in an agency.
 */
 class Personnel {
    private String name;
    private Agency agency;

public Personnel() {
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

/**
 * Represents a regional management.
 */
 class RegionalManagement {
    private String code;
    private String wording;
    private List<Agency> agencyList;

public RegionalManagement() {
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

    public List<Agency> getAgencyList() {
        return agencyList;
    }

    public void setAgencyList(List<Agency> agencyList) {
        this.agencyList = agencyList;
    }

    /**
     * Add a new agency to the region.
     * @param agency The agency to be added.
     * @return True if added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        if (!agencyList.contains(agency)) {
            agencyList.add(agency);
            return true;
        }
        return false;
    }
    
    /**
     * Remove an agency from the region.
     * @param agency The agency to be removed.
     * @return True if removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (agencyList.contains(agency)) {
            agencyList.remove(agency);
            return true;
        }
        return false;
    }
    
    /**
     * Set or change the regional directorate.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return True if the operation succeeds, otherwise false.
     */
    public boolean setRegionalDirectorate(String code, String wording) {
        if (!code.equals(this.code) && !wording.equals(this.wording)) {
            this.code = code;
            this.wording = wording;
            return true;
        }
        return false;
    }
    
    /**
     * Calculate total personnel in the region.
     * @return The sum of all personnel across all agencies in the region. Return 0 if the region exists but has no personnel.
     */
    public int calculateTotalPersonnel() {
        int totalPersonnel = 0;
        for (Agency agency : agencyList) {
            totalPersonnel += agency.getPersonnelList().size();
        }
        return totalPersonnel;
    }
    
    /**
     * Retrieve and list personnel details by region.
     * @return A list of personnel details. Return null if the region has no personnel.
     */
    public List<String> retrievePersonnelDetailsByRegion() {
        List<String> personnelDetails = new ArrayList<>();
        for (Agency agency : agencyList) {
            for (Personnel personnel : agency.getPersonnelList()) {
                personnelDetails.add(personnel.getName() + " - " + agency.getName());
            }
        }
        if (personnelDetails.isEmpty()) {
            return null;
        }
        return personnelDetails;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:06:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R140_InformationSystem_sample2\src\FJC.java:6: 错误: 找不到符号
    private List<Personnel> personnelList;
            ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R140_InformationSystem_sample2\src\FJC.java:16: 错误: 找不到符号
    public List<Personnel> getPersonnelList() {
           ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R140_InformationSystem_sample2\src\FJC.java:20: 错误: 找不到符号
    public void setPersonnelList(List<Personnel> personnelList) {
                                 ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R140_InformationSystem_sample2\src\FJC.java:81: 错误: 找不到符号
    private List<Agency> agencyList;
            ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R140_InformationSystem_sample2\src\FJC.java:99: 错误: 找不到符号
    public List<Agency> getAgencyList() {
           ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R140_InformationSystem_sample2\src\FJC.java:103: 错误: 找不到符号
    public void setAgencyList(List<Agency> agencyList) {
                              ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R140_InformationSystem_sample2\src\FJC.java:164: 错误: 找不到符号
    public List<String> retrievePersonnelDetailsByRegion() {
           ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R140_InformationSystem_sample2\src\FJC.java:165: 错误: 找不到符号
        List<String> personnelDetails = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R140_InformationSystem_sample2\src\FJC.java:165: 错误: 找不到符号
        List<String> personnelDetails = new ArrayList<>();
                                            ^
  符号:   类 ArrayList
  位置: 类 RegionalManagement
9 个错误
=== END COMPILE LOG ===*/
