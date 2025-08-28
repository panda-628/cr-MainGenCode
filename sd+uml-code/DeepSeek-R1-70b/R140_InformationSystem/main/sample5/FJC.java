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

    public Personnel(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Personnel personnel = (Personnel) obj;
        return Objects.equals(id, personnel.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class Agency {
    private List<Personnel> employees;

    public Agency() {
        this.employees = new ArrayList<>();
    }

    public boolean addEmployee(Personnel personnel) {
        if (personnel != null && !employees.contains(personnel)) {
            employees.add(personnel);
            return true;
        }
        return false;
    }

    public boolean removeEmployee(String personnelId) {
        Personnel toRemove = null;
        for (Personnel p : employees) {
            if (p.getId().equals(personnelId)) {
                toRemove = p;
                break;
            }
        }
        if (toRemove != null) {
            employees.remove(toRemove);
            return true;
        }
        return false;
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }
}

class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    public Region(RegionalDirectorate directorate) {
        this.directorate = directorate;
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
     * @param agency The agency to add.
     * @return true if the agency was added successfully, false otherwise.
     */
    public boolean addAgency(Agency agency) {
        if (agency != null && !agencies.contains(agency)) {
            agencies.add(agency);
            return true;
        }
        return false;
    }

    /**
     * Removes an agency from the region if it exists and clears its employees.
     * @param agency The agency to remove.
     * @return true if the agency was removed successfully, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        boolean removed = agencies.remove(agency);
        if (removed) {
            agency.getEmployees().clear();
        }
        return removed;
    }

    /**
     * Changes the regional directorate if the new code and wording are valid and different from the current ones.
     * @param code The new directorate code.
     * @param wording The new directorate wording.
     * @return true if the directorate was changed successfully, false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        if (directorate.getCode().equals(code) && directorate.getWording().equals(wording)) {
            return false;
        }
        directorate.setCode(code);
        directorate.setWording(wording);
        return true;
    }

    /**
     * Calculates the total number of personnel across all agencies in the region.
     * @return The total number of personnel, or 0 if there are none.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieves a map of personnel details, mapping each personnel to their agency.
     * @return A map of personnel to their respective agencies, or null if there are no personnel.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> details = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel employee : agency.getEmployees()) {
                details.put(employee, agency);
            }
        }
        return details.isEmpty() ? null : details;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:39:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:57: 错误: 找不到符号
    private List<Personnel> employees;
            ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:86: 错误: 找不到符号
    public List<Personnel> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:90: 错误: 找不到符号
    public void setEmployees(List<Personnel> employees) {
                             ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:97: 错误: 找不到符号
    private List<Agency> agencies;
            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:112: 错误: 找不到符号
    public List<Agency> getAgencies() {
           ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:116: 错误: 找不到符号
    public void setAgencies(List<Agency> agencies) {
                            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:180: 错误: 找不到符号
    public Map<Personnel, Agency> retrievePersonnelDetails() {
           ^
  符号:   类 Map
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:47: 错误: 找不到符号
        return Objects.equals(id, personnel.id);
               ^
  符号:   变量 Objects
  位置: 类 Personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:52: 错误: 找不到符号
        return Objects.hash(id);
               ^
  符号:   变量 Objects
  位置: 类 Personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:60: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:101: 错误: 找不到符号
        this.agencies = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:181: 错误: 找不到符号
        Map<Personnel, Agency> details = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample5\src\FJC.java:181: 错误: 找不到符号
        Map<Personnel, Agency> details = new HashMap<>();
                                             ^
  符号:   类 HashMap
  位置: 类 Region
13 个错误
=== END COMPILE LOG ===*/
