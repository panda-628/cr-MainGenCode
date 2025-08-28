/**
 * Represents a Regional Management in charge of a set of local agencies.
 */
 class RegionalManagement {
    private String code;
    private String wording;
    private List<Agency> agencies;

    /**
     * Constructor to initialize the Regional Management.
     * @param code The unique code of the regional management.
     * @param wording The description of the regional management.
     */
public RegionalManagement() {
        this.agencies = new ArrayList<>();
    }
    public RegionalManagement(String code, String wording) {
        this.code = code;
        this.wording = wording;
        this.agencies = new ArrayList<>();
    }

    /**
     * Adds a new agency to the region.
     * @param agency The agency to be added.
     * @return true if the agency is added successfully, false if the agency already exists.
     */
    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region.
     * @param agency The agency to be removed.
     * @return true if the agency is removed successfully, false if the agency does not exist.
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            return false;
        }
        agencies.remove(agency);
        return true;
    }

    /**
     * Sets or changes the regional directorate.
     * @param newCode The new code for the regional directorate.
     * @param newWord The new wording for the regional directorate.
     * @return true if the operation succeeds, false otherwise.
     */
    public boolean setRegionalDirectorate(String newCode, String newWord) {
        if (newCode == null || newWord == null || newCode.isEmpty() || newWord.isEmpty()) {
            return false;
        }
        if (this.code.equals(newCode) && this.wording.equals(newWord)) {
            return false;
        }
        this.code = newCode;
        this.wording = newWord;
        return true;
    }

    /**
     * Calculates the total number of personnel in the region.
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
     * Retrieves and lists personnel details (personnel and their agency) by region.
     * @return A list of personnel details; null if the region has no personnel.
     */
    public List<String> listPersonnelDetails() {
        if (calculateTotalPersonnel() == 0) {
            return null;
        }
        List<String> details = new ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getPersonnel()) {
                details.add(personnel.getName() + " - " + agency.getName());
            }
        }
        return details;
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

    public List<Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }
}

/**
 * Represents a Local Agency managed by a regional management.
 */
 class Agency {
    private String name;
    private List<Personnel> personnel;

    /**
     * Constructor to initialize the Agency.
     * @param name The name of the agency.
     */
public Agency() {
        this.personnel = new ArrayList<>();
    }
    public Agency(String name) {
        this.name = name;
        this.personnel = new ArrayList<>();
    }

    /**
     * Adds personnel to the agency.
     * @param personnel The personnel to be added.
     * @return true if the personnel is added successfully, false if the personnel already exists.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (personnelExists(personnel)) {
            return false;
        }
        personnel.setAgency(this);
        personnels.add(personnel);
        return true;
    }

    /**
     * Removes personnel from the agency.
     * @param personnel The personnel to be removed.
     * @return true if the personnel is removed successfully, false if the personnel does not exist.
     */
    public boolean removePersonnel(Personnel personnel) {
        if (!personnelExists(personnel)) {
            return false;
        }
        personnel.setAgency(null);
        personnels.remove(personnel);
        return true;
    }

    /**
     * Checks if the personnel exists in the agency.
     * @param personnel The personnel to check.
     * @return true if the personnel exists, false otherwise.
     */
    private boolean personnelExists(Personnel personnel) {
        return personnels.contains(personnel);
    }

    /**
     * Retrieves the name of the agency.
     * @return The name of the agency.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the agency.
     * @param name The name of the agency.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the list of personnel in the agency.
     * @return The list of personnel.
     */
    public List<Personnel> getPersonnel() {
        return personnel;
    }

    /**
     * Sets the list of personnel in the agency.
     * @param personnel The list of personnel.
     */
    public void setPersonnel(List<Personnel> personnel) {
        this.personnel = personnel;
    }
}

/**
 * Represents a Personnel in an agency.
 */
 class Personnel {
    private String name;
    private Agency agency;

    /**
     * Constructor to initialize the Personnel.
     * @param name The name of the personnel.
     */
public Personnel() {
        this.agency = null;
    }
    public Personnel(String name) {
        this.name = name;
        this.agency = null;
    }

    /**
     * Retrieves the name of the personnel.
     * @return The name of the personnel.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the personnel.
     * @param name The name of the personnel.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the agency of the personnel.
     * @return The agency of the personnel.
     */
    public Agency getAgency() {
        return agency;
    }

    /**
     * Sets the agency of the personnel.
     * @param agency The agency of the personnel.
     */
    public void setAgency(Agency agency) {
        this.agency = agency;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:51:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:7: 错误: 找不到符号
    private List<Agency> agencies;
            ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:80: 错误: 找不到符号
    public List<String> listPersonnelDetails() {
           ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:110: 错误: 找不到符号
    public List<Agency> getAgencies() {
           ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:114: 错误: 找不到符号
    public void setAgencies(List<Agency> agencies) {
                            ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:124: 错误: 找不到符号
    private List<Personnel> personnel;
            ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:192: 错误: 找不到符号
    public List<Personnel> getPersonnel() {
           ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:200: 错误: 找不到符号
    public void setPersonnel(List<Personnel> personnel) {
                             ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:17: 错误: 找不到符号
        this.agencies = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:84: 错误: 找不到符号
        List<String> details = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:84: 错误: 找不到符号
        List<String> details = new ArrayList<>();
                                   ^
  符号:   类 ArrayList
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:132: 错误: 找不到符号
        this.personnel = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:145: 错误: 找不到符号
        personnels.add(personnel);
        ^
  符号:   变量 personnels
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:159: 错误: 找不到符号
        personnels.remove(personnel);
        ^
  符号:   变量 personnels
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:169: 错误: 找不到符号
        return personnels.contains(personnel);
               ^
  符号:   变量 personnels
  位置: 类 Agency
14 个错误
=== END COMPILE LOG ===*/
