 class RegionalManagement {
    private List<Agency> agencies;
    private Directorate directorate;

    public RegionalManagement() {
        this.agencies = new ArrayList<>();
        this.directorate = null;
    }

    // Getters and Setters
    public List<Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    public Directorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(Directorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Adds a new agency to the region if it doesn't already exist.
     * @param agencyName The name of the agency to add.
     * @return true if the agency was added successfully, false otherwise.
     */
    public boolean addAgency(String agencyName) {
        for (Agency agency : agencies) {
            if (agency.getName().equals(agencyName)) {
                return false;
            }
        }
        Agency newAgency = new Agency(agencyName);
        return agencies.add(newAgency);
    }

    /**
     * Removes an agency from the region if it exists.
     * @param agencyName The name of the agency to remove.
     * @return true if the agency was removed successfully, false otherwise.
     */
    public boolean removeAgency(String agencyName) {
        return agencies.removeIf(agency -> agency.getName().equals(agencyName));
    }

    /**
     * Sets or changes the regional directorate.
     * @param newDirectorate The new Directorate object.
     * @return true if the directorate was set successfully, false otherwise.
     */
    public boolean setDirectorate(Directorate newDirectorate) {
        if (newDirectorate == null || newDirectorate.getCode() == null || newDirectorate.getCode().isEmpty() ||
                newDirectorate.getWording() == null || newDirectorate.getWording().isEmpty()) {
            return false;
        }
        
        if (this.directorate != null && 
                this.directorate.getCode().equals(newDirectorate.getCode()) && 
                this.directorate.getWording().equals(newDirectorate.getWording())) {
            return false;
        }
        
        this.directorate = newDirectorate;
        return true;
    }

    /**
     * Calculates the total number of personnel in the region.
     * @return The total number of personnel, or 0 if there are none.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnel().size();
        }
        return total;
    }

    /**
     * Retrieves a list of personnel details across all agencies in the region.
     * @return A list of strings formatted as "PersonnelName (AgencyName)", or null if there are no personnel.
     */
    public List<String> retrievePersonnelDetails() {
        List<String> details = new ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getPersonnel()) {
                details.add(personnel.getName() + " (" + agency.getName() + ")");
            }
        }
        return details.isEmpty() ? null : details;
    }
}

class Agency {
    private String name;
    private List<Personnel> personnel;

public Agency() {
        this.personnel = new ArrayList<>();
    }
    public Agency(String name) {
        this.name = name;
        this.personnel = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Personnel> getPersonnel() {
        return personnel;
    }

    public void setPersonnel(List<Personnel> personnel) {
        this.personnel = personnel;
    }

    /**
     * Adds a new personnel to the agency if they don't already exist.
     * @param personnel The personnel to add.
     * @return true if the personnel was added successfully, false otherwise.
     */
    public boolean addPersonnel(Personnel personnel) {
        for (Personnel p : this.personnel) {
            if (p.getName().equals(personnel.getName())) {
                return false;
            }
        }
        return this.personnel.add(personnel);
    }

    /**
     * Removes a personnel from the agency if they exist.
     * @param personnel The personnel to remove.
     * @return true if the personnel was removed successfully, false otherwise.
     */
    public boolean removePersonnel(Personnel personnel) {
        return this.personnel.removeIf(p -> p.getName().equals(personnel.getName()));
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

class Personnel {
    private String name;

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
}
/*=== COMPILE LOG ===
2025-06-29 20:24:09
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample6\src\FJC.java:2: 错误: 找不到符号
    private List<Agency> agencies;
            ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample6\src\FJC.java:11: 错误: 找不到符号
    public List<Agency> getAgencies() {
           ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample6\src\FJC.java:15: 错误: 找不到符号
    public void setAgencies(List<Agency> agencies) {
                            ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample6\src\FJC.java:56: 错误: 已在类 RegionalManagement中定义了方法 setDirectorate(Directorate)
    public boolean setDirectorate(Directorate newDirectorate) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample6\src\FJC.java:88: 错误: 找不到符号
    public List<String> retrievePersonnelDetails() {
           ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample6\src\FJC.java:101: 错误: 找不到符号
    private List<Personnel> personnel;
            ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample6\src\FJC.java:117: 错误: 找不到符号
    public List<Personnel> getPersonnel() {
           ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample6\src\FJC.java:121: 错误: 找不到符号
    public void setPersonnel(List<Personnel> personnel) {
                             ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample6\src\FJC.java:6: 错误: 找不到符号
        this.agencies = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample6\src\FJC.java:89: 错误: 找不到符号
        List<String> details = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample6\src\FJC.java:89: 错误: 找不到符号
        List<String> details = new ArrayList<>();
                                   ^
  符号:   类 ArrayList
  位置: 类 RegionalManagement
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample6\src\FJC.java:105: 错误: 找不到符号
        this.personnel = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Agency
12 个错误
=== END COMPILE LOG ===*/
