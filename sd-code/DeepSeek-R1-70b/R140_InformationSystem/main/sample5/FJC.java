 class Region {
    private String name;
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    public Region() {
        this.agencies = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public RegionalDirectorate getDirectorate() { return directorate; }
    public void setDirectorate(RegionalDirectorate directorate) { this.directorate = directorate; }
    public List<Agency> getAgencies() { return agencies; }
    public void setAgencies(List<Agency> agencies) { this.agencies = agencies; }

    /**
     * Adds a new agency to the region if it doesn't already exist.
     * @param agency The agency to add.
     * @return true if the agency was added successfully, false if it already exists.
     */
    public boolean addAgency(Agency agency) {
        if (agency == null || agency.getName() == null || agency.getName().isEmpty()) {
            return false;
        }
        for (Agency existing : agencies) {
            if (existing.getName().equals(agency.getName())) {
                return false;
            }
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region if it exists.
     * @param agency The agency to remove.
     * @return true if the agency was removed successfully, false if it doesn't exist.
     */
    public boolean removeAgency(Agency agency) {
        if (agency == null || agency.getName() == null) {
            return false;
        }
        String targetName = agency.getName();
        for (Agency a : agencies) {
            if (a.getName().equals(targetName)) {
                agencies.remove(a);
                return true;
            }
        }
        return false;
    }

    /**
     * Sets or changes the regional directorate if the new code and wording are valid and different from the current ones.
     * @param directorate The new regional directorate.
     * @return true if the directorate was set successfully, false otherwise.
     */
    public boolean setRegionalDirectorate(RegionalDirectorate directorate) {
        if (directorate == null || directorate.getCode() == null || directorate.getCode().isEmpty() 
                || directorate.getWording() == null || directorate.getWording().isEmpty()) {
            return false;
        }
        if (this.directorate == null) {
            this.directorate = directorate;
            return true;
        }
        if (directorate.getCode().equals(this.directorate.getCode()) 
                && directorate.getWording().equals(this.directorate.getWording())) {
            return false;
        }
        this.directorate = directorate;
        return true;
    }

    /**
     * Calculates the total number of personnel in the region across all agencies.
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
     * Retrieves a list of personnel details, including their agency, for the region.
     * @return A list of strings representing personnel details, or null if there are none.
     */
    public List<String> retrievePersonnelDetails() {
        List<String> details = new ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getPersonnel()) {
                details.add("Name: " + personnel.getName() + ", Agency: " + agency.getName());
            }
        }
        if (details.isEmpty()) {
            return null;
        }
        return details;
    }
}

class Agency {
    private String name;
    private List<Personnel> personnel;

    public Agency() {
        this.personnel = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Personnel> getPersonnel() { return personnel; }
    public void setPersonnel(List<Personnel> personnel) { this.personnel = personnel; }

    /**
     * Adds a new personnel to the agency if they don't already exist.
     * @param personnel The personnel to add.
     * @return true if the personnel was added successfully, false if they already exist.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (personnel == null || personnel.getName() == null || personnel.getName().isEmpty()) {
            return false;
        }
        for (Personnel existing : this.personnel) {
            if (existing.getName().equals(personnel.getName())) {
                return false;
            }
        }
        this.personnel.add(personnel);
        return true;
    }

    /**
     * Removes personnel from the agency if they exist.
     * @param personnel The personnel to remove.
     * @return true if the personnel was removed successfully, false if they don't exist.
     */
    public boolean removePersonnel(Personnel personnel) {
        if (personnel == null || personnel.getName() == null) {
            return false;
        }
        String nameToRemove = personnel.getName();
        for (Personnel p : this.personnel) {
            if (p.getName().equals(nameToRemove)) {
                this.personnel.remove(p);
                return true;
            }
        }
        return false;
    }
}

class RegionalDirectorate {
    private String code;
    private String wording;

    // Getters and Setters
public RegionalDirectorate() {
    }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getWording() { return wording; }
    public void setWording(String wording) { this.wording = wording; }
}

class Personnel {
    private String name;

    // Getters and Setters
public Personnel() {
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
/*=== COMPILE LOG ===
2025-06-29 20:26:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:4: 错误: 找不到符号
    private List<Agency> agencies;
            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:15: 错误: 找不到符号
    public List<Agency> getAgencies() { return agencies; }
           ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:16: 错误: 找不到符号
    public void setAgencies(List<Agency> agencies) { this.agencies = agencies; }
                            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:93: 错误: 找不到符号
    public List<String> retrievePersonnelDetails() {
           ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:109: 错误: 找不到符号
    private List<Personnel> personnel;
            ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:118: 错误: 找不到符号
    public List<Personnel> getPersonnel() { return personnel; }
           ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:119: 错误: 找不到符号
    public void setPersonnel(List<Personnel> personnel) { this.personnel = personnel; }
                             ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:7: 错误: 找不到符号
        this.agencies = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:94: 错误: 找不到符号
        List<String> details = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:94: 错误: 找不到符号
        List<String> details = new ArrayList<>();
                                   ^
  符号:   类 ArrayList
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:112: 错误: 找不到符号
        this.personnel = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Agency
11 个错误
=== END COMPILE LOG ===*/
