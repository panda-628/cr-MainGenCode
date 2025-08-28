/**
 * Represents a regional directorate which manages a set of agencies.
 */
 class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Gets the code of the regional directorate.
     * @return The code of the regional directorate.
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the code of the regional directorate.
     * @param code The code of the regional directorate.
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Gets the wording of the regional directorate.
     * @return The wording of the regional directorate.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Sets the wording of the regional directorate.
     * @param wording The wording of the regional directorate.
     */
    public void setWording(String wording) {
        this.wording = wording;
    }
}

/**
 * Represents an agency within a region.
 */
 class Agency {
    private List<Personnel> employees;

    /**
     * Gets the list of employees in this agency.
     * @return The list of employees in this agency.
     */
    public List<Personnel> getEmployees() {
        return employees;
    }

    /**
     * Sets the list of employees in this agency.
     * @param employees The list of employees in this agency.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    /**
     * Adds an employee to this agency.
     * @param personnel The personnel to add.
     * @return true if the personnel is successfully added, false otherwise.
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees == null) {
            employees = new ArrayList<>();
        }
        return employees.add(personnel);
    }

    /**
     * Removes an employee from this agency.
     * @param personnelId The ID of the personnel to remove.
     * @return true if the personnel is successfully removed, false otherwise.
     */
    public boolean removeEmployee(String personnelId) {
        if (employees == null) {
            return false;
        }
        return employees.removeIf(personnel -> personnel.getId().equals(personnelId));
    }
}

/**
 * Represents a personnel member.
 */
 class Personnel {
    private String id;
    private String name;

    /**
     * Gets the ID of the personnel.
     * @return The ID of the personnel.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the personnel.
     * @param id The ID of the personnel.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the name of the personnel.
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
}

/**
 * Represents a region with agencies and a regional directorate.
 */
 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    /**
     * Gets the regional directorate of this region.
     * @return The regional directorate of this region.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Sets the regional directorate of this region.
     * @param directorate The regional directorate of this region.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Changes the regional directorate of this region.
     * @param code The new code of the regional directorate.
     * @param wording The new wording of the regional directorate.
     * @return true if the change is successful, false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        if (code.equals(directorate.getCode()) && wording.equals(directorate.getWording())) {
            return false;
        }
        directorate.setCode(code);
        directorate.setWording(wording);
        return true;
    }

    /**
     * Gets the list of agencies in this region.
     * @return The list of agencies in this region.
     */
    public List<Agency> getAgencies() {
        return agencies;
    }

    /**
     * Sets the list of agencies in this region.
     * @param agencies The list of agencies in this region.
     */
    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    /**
     * Adds an agency to this region.
     * @param agency The agency to add.
     * @return true if the agency is successfully added, false otherwise.
     */
    public boolean addAgency(Agency agency) {
        if (agencies == null) {
            agencies = new ArrayList<>();
        }
        return agencies.add(agency);
    }

    /**
     * Removes an agency from this region.
     * @param agency The agency to remove.
     * @return true if the agency is successfully removed, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies == null) {
            return false;
        }
        return agencies.remove(agency);
    }

    /**
     * Calculates the total number of personnel in this region.
     * @return The total number of personnel in this region.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieves details of all personnel in this region.
     * @return A map of personnel to their respective agencies, or null if there are no personnel.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        if (agencies == null || agencies.isEmpty()) {
            return null;
        }
        Map<Personnel, Agency> details = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getEmployees()) {
                details.put(personnel, agency);
            }
        }
        return details;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:29:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:45: 错误: 找不到符号
    private List<Personnel> employees;
            ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:51: 错误: 找不到符号
    public List<Personnel> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:59: 错误: 找不到符号
    public void setEmployees(List<Personnel> employees) {
                             ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:133: 错误: 找不到符号
    private List<Agency> agencies;
            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:173: 错误: 找不到符号
    public List<Agency> getAgencies() {
           ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:181: 错误: 找不到符号
    public void setAgencies(List<Agency> agencies) {
                            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:225: 错误: 找不到符号
    public Map<Personnel, Agency> retrievePersonnelDetails() {
           ^
  符号:   类 Map
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:70: 错误: 找不到符号
            employees = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:192: 错误: 找不到符号
            agencies = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:229: 错误: 找不到符号
        Map<Personnel, Agency> details = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample4\src\FJC.java:229: 错误: 找不到符号
        Map<Personnel, Agency> details = new HashMap<>();
                                             ^
  符号:   类 HashMap
  位置: 类 Region
11 个错误
=== END COMPILE LOG ===*/
