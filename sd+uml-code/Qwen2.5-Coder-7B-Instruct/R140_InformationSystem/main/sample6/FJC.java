/**
 * Represents a regional directorate with a unique code and wording.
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
     * @param code The new code for the regional directorate.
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
     * @param wording The new wording for the regional directorate.
     */
    public void setWording(String wording) {
        this.wording = wording;
    }
}

/**
 * Represents an agency located in a region.
 */
 class Agency {
    private List<Personnel> employees = new ArrayList<>();

    /**
     * Adds a new employee to the agency.
     * @param personnel The personnel to add.
     * @return true if the personnel was added successfully, false otherwise.
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees.contains(personnel)) {
            return false;
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Removes an employee from the agency by their ID.
     * @param personnelId The ID of the personnel to remove.
     * @return true if the personnel was removed successfully, false otherwise.
     */
    public boolean removeEmployee(String personnelId) {
        for (Personnel personnel : employees) {
            if (personnel.getId().equals(personnelId)) {
                employees.remove(personnel);
                return true;
            }
        }
        return false;
    }

    /**
     * Gets the list of employees in the agency.
     * @return The list of employees.
     */
    public List<Personnel> getEmployees() {
        return employees;
    }

    /**
     * Sets the list of employees in the agency.
     * @param employees The new list of employees.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }
}

/**
 * Represents a personnel with a unique ID.
 */
 class Personnel {
    private String id;

    /**
     * Constructs a new Personnel with a given ID.
     * @param id The unique ID of the personnel.
     */
    public Personnel(String id) {
        this.id = id;
    }

    /**
     * Gets the ID of the personnel.
     * @return The ID of the personnel.
     */
    public String getId() {
        return id;
    }
}

/**
 * Represents a region with a regional directorate and a list of agencies.
 */
 class Region {
    private RegionalDirectorate directorate = new RegionalDirectorate();
    private List<Agency> agencies = new ArrayList<>();

    /**
     * Gets the regional directorate of the region.
     * @return The regional directorate.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Sets the regional directorate of the region.
     * @param directorate The new regional directorate.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Changes the regional directorate of the region.
     * @param code The new code for the regional directorate.
     * @param wording The new wording for the regional directorate.
     * @return true if the operation was successful, false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || wording == null || code.isEmpty() || wording.isEmpty()) {
            return false;
        }
        if (code.equals(this.directorate.getCode()) && wording.equals(this.directorate.getWording())) {
            return false;
        }
        this.directorate.setCode(code);
        this.directorate.setWording(wording);
        return true;
    }

    /**
     * Gets the list of agencies in the region.
     * @return The list of agencies.
     */
    public List<Agency> getAgencies() {
        return agencies;
    }

    /**
     * Sets the list of agencies in the region.
     * @param agencies The new list of agencies.
     */
    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    /**
     * Adds a new agency to the region.
     * @param agency The agency to add.
     * @return true if the agency was added successfully, false otherwise.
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
     * @param agency The agency to remove.
     * @return true if the agency was removed successfully, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.contains(agency)) {
            agencies.remove(agency);
            return true;
        }
        return false;
    }

    /**
     * Calculates the total number of personnel in the region.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieves the details of all personnel in the region along with their agency.
     * @return A map of personnel to their agency, or null if there are no personnel.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        if (agencies.isEmpty()) {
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
2025-06-28 21:29:44
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample6\src\FJC.java:45: 错误: 找不到符号
    private List<Personnel> employees = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample6\src\FJC.java:79: 错误: 找不到符号
    public List<Personnel> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample6\src\FJC.java:87: 错误: 找不到符号
    public void setEmployees(List<Personnel> employees) {
                             ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample6\src\FJC.java:120: 错误: 找不到符号
    private List<Agency> agencies = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample6\src\FJC.java:160: 错误: 找不到符号
    public List<Agency> getAgencies() {
           ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample6\src\FJC.java:168: 错误: 找不到符号
    public void setAgencies(List<Agency> agencies) {
                            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample6\src\FJC.java:214: 错误: 找不到符号
    public Map<Personnel, Agency> retrievePersonnelDetails() {
           ^
  符号:   类 Map
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample6\src\FJC.java:45: 错误: 找不到符号
    private List<Personnel> employees = new ArrayList<>();
                                            ^
  符号:   类 ArrayList
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample6\src\FJC.java:120: 错误: 找不到符号
    private List<Agency> agencies = new ArrayList<>();
                                        ^
  符号:   类 ArrayList
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample6\src\FJC.java:218: 错误: 找不到符号
        Map<Personnel, Agency> details = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample6\src\FJC.java:218: 错误: 找不到符号
        Map<Personnel, Agency> details = new HashMap<>();
                                             ^
  符号:   类 HashMap
  位置: 类 Region
11 个错误
=== END COMPILE LOG ===*/
