/**
 * Represents a personnel member with an ID and name.
 */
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

/**
 * Represents a regional directorate with a code and wording.
 */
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

/**
 * Represents an agency with a list of employees.
 */
class Agency {
    private List<Personnel> employees;

    public Agency() {
        this.employees = new ArrayList<>();
    }

    public boolean addEmployee(Personnel personnel) {
        if (!employees.contains(personnel)) {
            employees.add(personnel);
            return true;
        }
        return false;
    }

    public boolean removeEmployee(String personnelId) {
        return employees.removeIf(p -> p.getId().equals(personnelId));
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }
}

/**
 * Represents a region with agencies and a directorate.
 */
class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    public Region() {
        this.agencies = new ArrayList<>();
    }

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public boolean setDirectorate(RegionalDirectorate directorate) {
        if (directorate == null || directorate.getCode() == null || directorate.getCode().isEmpty() 
                || directorate.getWording() == null || directorate.getWording().isEmpty()) {
            return false;
        }
        if (this.directorate != null && this.directorate.getCode().equals(directorate.getCode()) 
                && this.directorate.getWording().equals(directorate.getWording())) {
            return false;
        }
        this.directorate = directorate;
        return true;
    }

    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        if (directorate == null) {
            directorate = new RegionalDirectorate(code, wording);
            return true;
        }
        if (directorate.getCode().equals(code) && directorate.getWording().equals(wording)) {
            return false;
        }
        directorate.setCode(code);
        directorate.setWording(wording);
        return true;
    }

    public List<Agency> getAgencies() {
        return agencies;
    }

    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    public boolean removeAgency(Agency agency) {
        if (!agencies.remove(agency)) {
            return false;
        }
        agency.setEmployees(new ArrayList<>());
        return true;
    }

    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> details = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getEmployees()) {
                details.put(personnel, agency);
            }
        }
        return details.isEmpty() ? null : details;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:39:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:63: 错误: 找不到符号
    private List<Personnel> employees;
            ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:81: 错误: 找不到符号
    public List<Personnel> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:85: 错误: 找不到符号
    public void setEmployees(List<Personnel> employees) {
                             ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:95: 错误: 找不到符号
    private List<Agency> agencies;
            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:134: 错误: 找不到符号
    public List<Agency> getAgencies() {
           ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:162: 错误: 找不到符号
    public Map<Personnel, Agency> retrievePersonnelDetails() {
           ^
  符号:   类 Map
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:66: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:98: 错误: 找不到符号
        this.agencies = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:150: 错误: 找不到符号
        agency.setEmployees(new ArrayList<>());
                                ^
  符号:   类 ArrayList
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:163: 错误: 找不到符号
        Map<Personnel, Agency> details = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:163: 错误: 找不到符号
        Map<Personnel, Agency> details = new HashMap<>();
                                             ^
  符号:   类 HashMap
  位置: 类 Region
11 个错误
=== END COMPILE LOG ===*/
