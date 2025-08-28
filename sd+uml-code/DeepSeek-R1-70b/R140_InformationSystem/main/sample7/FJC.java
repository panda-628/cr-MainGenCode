class RegionalDirectorate {
    private String code;
    private String wording;

    public RegionalDirectorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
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
}

class Personnel {
    private String id;
    private String name;

    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
    }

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
}

class Agency {
    private List<Personnel> employees;

    public Agency() {
        this.employees = new ArrayList<>();
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    /**
     * Adds a personnel to the agency if not already present.
     * @param personnel the personnel to add
     * @return true if added successfully, false otherwise
     */
    public boolean addEmployee(Personnel personnel) {
        if (!employees.contains(personnel)) {
            employees.add(personnel);
            return true;
        }
        return false;
    }

    /**
     * Removes a personnel from the agency by their ID.
     * @param personnelId the ID of the personnel to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeEmployee(String personnelId) {
        return employees.removeIf(p -> p.getId().equals(personnelId));
    }
}

class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    public Region() {
        this.agencies = new ArrayList<>();
    }

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    public List<Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    /**
     * Adds a new agency to the region if it doesn't already exist.
     * @param agency the agency to add
     * @return true if added successfully, false otherwise
     */
    public boolean addAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            agencies.add(agency);
            return true;
        }
        return false;
    }

    /**
     * Removes an agency from the region and clears its personnel.
     * @param agency the agency to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.getEmployees().clear();
            return true;
        }
        return false;
    }

    /**
     * Changes the regional directorate if the new code and wording are valid and different from the current ones.
     * @param code the new directorate code
     * @param wording the new directorate wording
     * @return true if the change was successful, false otherwise
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        if (directorate == null) {
            directorate = new RegionalDirectorate(code, wording);
            return true;
        }
        if (!directorate.getCode().equals(code) && !directorate.getWording().equals(wording)) {
            directorate.setCode(code);
            directorate.setWording(wording);
            return true;
        }
        return false;
    }

    /**
     * Calculates the total number of personnel in the region.
     * @return the total number of personnel
     */
    public int calculateTotalPersonnel() {
        return agencies.stream()
                .mapToInt(Agency::getEmployees)
                .map(List::size)
                .sum();
    }

    /**
     * Retrieves a map of personnel details with their respective agencies.
     * @return a map of personnel to their agency, or null if there are no personnel
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> personnelMap = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getEmployees()) {
                personnelMap.put(personnel, agency);
            }
        }
        return personnelMap.isEmpty() ? null : personnelMap;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:37:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:54: 错误: 找不到符号
    private List<Personnel> employees;
            ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:60: 错误: 找不到符号
    public List<Personnel> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:64: 错误: 找不到符号
    public void setEmployees(List<Personnel> employees) {
                             ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:93: 错误: 找不到符号
    private List<Agency> agencies;
            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:107: 错误: 找不到符号
    public List<Agency> getAgencies() {
           ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:111: 错误: 找不到符号
    public void setAgencies(List<Agency> agencies) {
                            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:178: 错误: 找不到符号
    public Map<Personnel, Agency> retrievePersonnelDetails() {
           ^
  符号:   类 Map
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:57: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:96: 错误: 找不到符号
        this.agencies = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:170: 错误: 找不到符号
                .map(List::size)
                     ^
  符号:   变量 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:179: 错误: 找不到符号
        Map<Personnel, Agency> personnelMap = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample7\src\FJC.java:179: 错误: 找不到符号
        Map<Personnel, Agency> personnelMap = new HashMap<>();
                                                  ^
  符号:   类 HashMap
  位置: 类 Region
12 个错误
=== END COMPILE LOG ===*/
