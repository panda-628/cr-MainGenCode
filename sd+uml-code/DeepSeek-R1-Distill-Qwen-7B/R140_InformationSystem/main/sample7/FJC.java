// Region class
 class Region {
    private final RegionalDirectorate directorate;
    private final List<Agency> agencies;

    public Region() {
        this.direttaire = new RegionalDirectorate();
        this.agencies = new ArrayList<>();
    }

    // Getters and setters
    public RegionalDirectorate getDirettaire() {
        return direttaire;
    }

    public void setDirettaire(RegionalDirectorate direttaire) {
        this.direttaire = direttaire;
    }

    public List<Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    // Computational requirements
    boolean addAgency(Agency agency) {
        // Verify agency uniqueness
        for (Agency existing : agencies) {
            if (existing.getDirettaire().equals(direttaire) && existing.getAgencies().contains(agency)) {
                return false;
            }
        }
        agencies.add(agency);
        return true;
    }

    boolean removeAgency(Agency agency) {
        Agency found = agencies.stream().filter(a -> a.getDirettaire().equals(direttaire) && a.getAgencies().contains(agency)).findFirst();
        if (found != null) {
            agencies.remove(found);
            return true;
        }
        return false;
    }

    boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        if (code.equals(direttaire.getCode()) && wording.equals(direttaire.getWording())) {
            return false;
        }
        direttaire.setCode(code);
        direttaire.setWording(wording);
        return true;
    }

    int calculateTotalPersonnel() {
        return getAgencies().stream().mapToInt(Agency::getPersonnelSize).sum();
    }

    Map<Personnel, Agency> retrievePersonnelDetails() {
        return getAgencies().stream()
                .flatMap(Agency::getEmployeeList)
                .collect(Collectors.toMap(Personnel::getId, p -> p));
    }
}

// RegionalDirectorate class
 class RegionalDirectorate {
    private final String code;
    private final String wording;

    public RegionalDirectorate() {
        this.code = "";
        this.wording = "";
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

    void changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return;
        }
        if (code.equals(getCode()) && wording.equals(getWording())) {
            return;
        }
        setCode(code);
        setWording(wording);
    }
}

// Agency class
 class Agency {
    private final List<Personnel> employees;

    public Agency() {
        this.employees = new ArrayList<>();
    }

    // Getters and setters
    public RegionalDirectorate getDirettaire() {
        return getDirettaire();
    }

    public void setDirettaire(RegionalDirectorate direttaire) {
        this.direttaire = direttaire;
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    boolean addEmployee(Personnel employee) {
        // Check for uniqueness
        if (employees.contains(employee)) {
            return false;
        }
        employees.add(employee);
        return true;
    }

    boolean removeEmployee(String personnelId) {
        try {
            Employee employee = employees.stream().filter(p -> p.getId().equals(personnelId)).findFirst();
            if (employee != null) {
                employees.remove(employee);
                return true;
            }
            return false;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    // Computational requirements
    int getPersonnelSize() {
        return employees.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:11:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:4: 错误: 找不到符号
    private final List<Agency> agencies;
                  ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:20: 错误: 找不到符号
    public List<Agency> getAgencies() {
           ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:24: 错误: 找不到符号
    public void setAgencies(List<Agency> agencies) {
                            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:65: 错误: 找不到符号
    Map<Personnel, Agency> retrievePersonnelDetails() {
    ^
  符号:   类 Map
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:65: 错误: 找不到符号
    Map<Personnel, Agency> retrievePersonnelDetails() {
        ^
  符号:   类 Personnel
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:112: 错误: 找不到符号
    private final List<Personnel> employees;
                  ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:112: 错误: 找不到符号
    private final List<Personnel> employees;
                       ^
  符号:   类 Personnel
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:127: 错误: 找不到符号
    public List<Personnel> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:127: 错误: 找不到符号
    public List<Personnel> getEmployees() {
                ^
  符号:   类 Personnel
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:131: 错误: 找不到符号
    public void setEmployees(List<Personnel> employees) {
                             ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:131: 错误: 找不到符号
    public void setEmployees(List<Personnel> employees) {
                                  ^
  符号:   类 Personnel
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:135: 错误: 找不到符号
    boolean addEmployee(Personnel employee) {
                        ^
  符号:   类 Personnel
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:7: 错误: 找不到符号
        this.direttaire = new RegionalDirectorate();
            ^
  符号: 变量 direttaire
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:8: 错误: 找不到符号
        this.agencies = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:13: 错误: 找不到符号
        return direttaire;
               ^
  符号:   变量 direttaire
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:17: 错误: 找不到符号
        this.direttaire = direttaire;
            ^
  符号: 变量 direttaire
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:25: 错误: 无法为 final 变量 agencies 分配值
        this.agencies = agencies;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:32: 错误: 找不到符号
            if (existing.getDirettaire().equals(direttaire) && existing.getAgencies().contains(agency)) {
                                                ^
  符号:   变量 direttaire
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:32: 错误: 找不到符号
            if (existing.getDirettaire().equals(direttaire) && existing.getAgencies().contains(agency)) {
                                                                       ^
  符号:   方法 getAgencies()
  位置: 类型为Agency的变量 existing
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:41: 错误: 找不到符号
        Agency found = agencies.stream().filter(a -> a.getDirettaire().equals(direttaire) && a.getAgencies().contains(agency)).findFirst();
                                                                              ^
  符号:   变量 direttaire
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:53: 错误: 找不到符号
        if (code.equals(direttaire.getCode()) && wording.equals(direttaire.getWording())) {
                        ^
  符号:   变量 direttaire
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:53: 错误: 找不到符号
        if (code.equals(direttaire.getCode()) && wording.equals(direttaire.getWording())) {
                                                                ^
  符号:   变量 direttaire
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:56: 错误: 找不到符号
        direttaire.setCode(code);
        ^
  符号:   变量 direttaire
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:57: 错误: 找不到符号
        direttaire.setWording(wording);
        ^
  符号:   变量 direttaire
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:67: 错误: 方法引用无效
                .flatMap(Agency::getEmployeeList)
                         ^
  找不到符号
    符号:   方法 getEmployeeList()
    位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:68: 错误: 找不到符号
                .collect(Collectors.toMap(Personnel::getId, p -> p));
                         ^
  符号:   变量 Collectors
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:68: 错误: 找不到符号
                .collect(Collectors.toMap(Personnel::getId, p -> p));
                                          ^
  符号:   变量 Personnel
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:87: 错误: 无法为 final 变量 code 分配值
        this.code = code;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:95: 错误: 无法为 final 变量 wording 分配值
        this.wording = wording;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:115: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:124: 错误: 找不到符号
        this.direttaire = direttaire;
            ^
  符号: 变量 direttaire
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:132: 错误: 无法为 final 变量 employees 分配值
        this.employees = employees;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:146: 错误: 找不到符号
            Employee employee = employees.stream().filter(p -> p.getId().equals(personnelId)).findFirst();
            ^
  符号:   类 Employee
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:152: 错误: 找不到符号
        } catch (NoSuchElementException e) {
                 ^
  符号:   类 NoSuchElementException
  位置: 类 Agency
34 个错误
=== END COMPILE LOG ===*/
