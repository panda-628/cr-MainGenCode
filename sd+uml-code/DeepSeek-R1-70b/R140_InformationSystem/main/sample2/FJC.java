class RegionalDirectorate {
    private String code;
    private String wording;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("Code must not be null or empty.");
        }
        this.code = code;
    }

    public String getWording() {
        return wording;
    }

    public void setWording(String wording) {
        if (wording == null || wording.isEmpty()) {
            throw new IllegalArgumentException("Wording must not be null or empty.");
        }
        this.wording = wording;
    }

    public RegionalDirectorate(String code, String wording) {
        setCode(code);
        setWording(wording);
    }
}

class Personnel {
    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Personnel(String id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Personnel personnel = (Personnel) o;
        return getId() != null ? getId().equals(personnel.getId()) : personnel.getId() == null;
    }

    @Override
    public int hashCode() {
        return getId() != null ? getId().hashCode() : 0;
    }
}

class Agency {
    private List<Personnel> employees;

    public Agency() {
        this.employees = new ArrayList<>();
    }

    public boolean addEmployee(Personnel personnel) {
        if (personnel == null) {
            return false;
        }
        if (employees.contains(personnel)) {
            return false;
        }
        employees.add(personnel);
        return true;
    }

    public boolean removeEmployee(String personnelId) {
        for (Personnel p : employees) {
            if (p.getId().equals(personnelId)) {
                employees.remove(p);
                return true;
            }
        }
        return false;
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees != null ? employees : new ArrayList<>();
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

    public boolean setDirectorate(RegionalDirectorate directorate) {
        if (directive == null) {
            return false;
        }
        if (directive.getCode() == null || directive.getCode().isEmpty() ||
                directive.getWording() == null || directive.getWording().isEmpty()) {
            return false;
        }
        if (this.directorate != null &&
                this.directorate.getCode().equals(directorate.getCode()) &&
                this.directorate.getWording().equals(directorate.getWording())) {
            return false;
        }
        this.directorate = directorate;
        return true;
    }

    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        if (directive == null) {
            this.directorate = new RegionalDirectorate(code, wording);
            return true;
        }
        if (directive.getCode().equals(code) && directive.getWording().equals(wording)) {
            return false;
        }
        directive.setCode(code);
        directive.setWording(wording);
        return true;
    }

    public List<Agency> getAgencies() {
        return agencies;
    }

    public boolean addAgency(Agency agency) {
        if (agency == null) {
            return false;
        }
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    public boolean removeAgency(Agency agency) {
        if (agency == null || !agencies.remove(agency)) {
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
            for (Personnel p : agency.getEmployees()) {
                details.put(p, agency);
            }
        }
        return details.isEmpty() ? null : details;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:39:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:63: 错误: 找不到符号
    private List<Personnel> employees;
            ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:90: 错误: 找不到符号
    public List<Personnel> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:94: 错误: 找不到符号
    public void setEmployees(List<Personnel> employees) {
                             ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:101: 错误: 找不到符号
    private List<Agency> agencies;
            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:144: 错误: 找不到符号
    public List<Agency> getAgencies() {
           ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:175: 错误: 找不到符号
    public Map<Personnel, Agency> retrievePersonnelDetails() {
           ^
  符号:   类 Map
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:66: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:95: 错误: 找不到符号
        this.employees = employees != null ? employees : new ArrayList<>();
                                                             ^
  符号:   类 ArrayList
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:104: 错误: 找不到符号
        this.agencies = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:112: 错误: 找不到符号
        if (directive == null) {
            ^
  符号:   变量 directive
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:115: 错误: 找不到符号
        if (directive.getCode() == null || directive.getCode().isEmpty() ||
            ^
  符号:   变量 directive
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:115: 错误: 找不到符号
        if (directive.getCode() == null || directive.getCode().isEmpty() ||
                                           ^
  符号:   变量 directive
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:116: 错误: 找不到符号
                directive.getWording() == null || directive.getWording().isEmpty()) {
                ^
  符号:   变量 directive
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:116: 错误: 找不到符号
                directive.getWording() == null || directive.getWording().isEmpty()) {
                                                  ^
  符号:   变量 directive
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:132: 错误: 找不到符号
        if (directive == null) {
            ^
  符号:   变量 directive
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:136: 错误: 找不到符号
        if (directive.getCode().equals(code) && directive.getWording().equals(wording)) {
            ^
  符号:   变量 directive
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:136: 错误: 找不到符号
        if (directive.getCode().equals(code) && directive.getWording().equals(wording)) {
                                                ^
  符号:   变量 directive
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:139: 错误: 找不到符号
        directive.setCode(code);
        ^
  符号:   变量 directive
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:140: 错误: 找不到符号
        directive.setWording(wording);
        ^
  符号:   变量 directive
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:163: 错误: 找不到符号
        agency.setEmployees(new ArrayList<>());
                                ^
  符号:   类 ArrayList
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:176: 错误: 找不到符号
        Map<Personnel, Agency> details = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample2\src\FJC.java:176: 错误: 找不到符号
        Map<Personnel, Agency> details = new HashMap<>();
                                             ^
  符号:   类 HashMap
  位置: 类 Region
22 个错误
=== END COMPILE LOG ===*/
