// Region class
 class Region {
    private Directorate directorate;
    private List<Agency> agencies;

    public Region(Directorate directorate, List<Agency> agencies) {
        this.direcorate = directorate;
        this.agencies = agencies;
    }

    /**
     * Get the current directorate of the region.
     * @return The directorate of the region.
     */
    public Directorate getDirectorate() {
        return direcorate;
    }

    /**
     * Set the directorate of the region.
     * @throws IllegalArgumentException if the directorate is the same as the current one.
     */
    public void setDirectorate(Directorate directorate) {
        if (direcorate == null || (direcorate.getCode().equals(directorate.getCode()) &&
                direcorate.getWording().equals(directorate.getWording()))) {
            throw new IllegalArgumentException("Directorate cannot be the same as current.");
        }
        for (Agency agency : agencies) {
            agency.setDirectorate(directorate);
        }
        this.direcorate = directorate;
    }

    /**
     * Change the directorate of the region.
     * @throws IllegalArgumentException if the directorate is the same as the current one.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            throw new IllegalArgumentException("Code and wording must not be null or empty.");
        }
        if (direcorate != null && 
                direcorate.getCode().equals(code) &&
                direcorate.getWording().equals(wording)) {
            throw new IllegalArgumentException("Directorate cannot be the same as current.");
        }
        setDirectorate(new Directorate(code, wording));
        return true;
    }

    /**
     * Add an agency to the region.
     * @throws IllegalArgumentException if the agency already exists.
     */
    public boolean addAgency(Agency agency) {
        for (Agency a : agencies) {
            if (a.equals(agency)) {
                return false;
            }
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Remove an agency from the region.
     * @throws IllegalArgumentException if the agency does not exist.
     */
    public boolean removeAgency(Agency agency) {
        for (int i = agencies.size() - 1; i >= 0; i--) {
            Agency a = agencies.remove(i);
            if (a.equals(agency)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Calculate the total number of personnel in the region.
     * @return The total number of personnel, or 0 if no personnel.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieve a map of personnel to their respective agency.
     * @return A map of Personnel to Agency, or null if no personnel.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> details = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getEmployees()) {
                details.put(personnel, agency);
            }
        }
        return details;
    }
}

// Agency class
 class Agency {
    private List<Personnel> employees;

    public Agency(List<Personnel> employees) {
        this.employees = employees;
    }

    /**
     * Add an employee to the agency.
     * @throws IllegalArgumentException if the employee already exists.
     */
    public boolean addEmployee(Personnel employee) {
        for (Personnel p : employees) {
            if (p.getId().equals(employee.getId())) {
                return false;
            }
        }
        employees.add(employee);
        return true;
    }

    /**
     * Remove an employee from the agency.
     * @throws IllegalArgumentException if the employee does not exist.
     */
    public boolean removeEmployee(String id) {
        for (int i = employees.size() - 1; i >= 0; i--) {
            Personnel p = employees.remove(i);
            if (p.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Get the list of employees in the agency.
     * @return The list of employees.
     */
    public List<Personnel> getEmployees() {
        return employees;
    }
}

// Directorate class
 class Directorate {
    private String code;
    private String wording;

    public Directorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

    public String getCode() {
        return code;
    }

    public String getWording() {
        return wording;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:11:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:4: 错误: 找不到符号
    private List<Agency> agencies;
            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:6: 错误: 找不到符号
    public Region(Directorate directorate, List<Agency> agencies) {
                                           ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:95: 错误: 找不到符号
    public Map<Personnel, Agency> retrievePersonnelDetails() {
           ^
  符号:   类 Map
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:95: 错误: 找不到符号
    public Map<Personnel, Agency> retrievePersonnelDetails() {
               ^
  符号:   类 Personnel
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:108: 错误: 找不到符号
    private List<Personnel> employees;
            ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:108: 错误: 找不到符号
    private List<Personnel> employees;
                 ^
  符号:   类 Personnel
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:110: 错误: 找不到符号
    public Agency(List<Personnel> employees) {
                  ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:110: 错误: 找不到符号
    public Agency(List<Personnel> employees) {
                       ^
  符号:   类 Personnel
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:118: 错误: 找不到符号
    public boolean addEmployee(Personnel employee) {
                               ^
  符号:   类 Personnel
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:146: 错误: 找不到符号
    public List<Personnel> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:146: 错误: 找不到符号
    public List<Personnel> getEmployees() {
                ^
  符号:   类 Personnel
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:7: 错误: 找不到符号
        this.direcorate = directorate;
            ^
  符号: 变量 direcorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:16: 错误: 找不到符号
        return direcorate;
               ^
  符号:   变量 direcorate
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:24: 错误: 找不到符号
        if (direcorate == null || (direcorate.getCode().equals(directorate.getCode()) &&
            ^
  符号:   变量 direcorate
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:24: 错误: 找不到符号
        if (direcorate == null || (direcorate.getCode().equals(directorate.getCode()) &&
                                   ^
  符号:   变量 direcorate
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:25: 错误: 找不到符号
                direcorate.getWording().equals(directorate.getWording()))) {
                ^
  符号:   变量 direcorate
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:29: 错误: 找不到符号
            agency.setDirectorate(directorate);
                  ^
  符号:   方法 setDirectorate(Directorate)
  位置: 类型为Agency的变量 agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:31: 错误: 找不到符号
        this.direcorate = directorate;
            ^
  符号: 变量 direcorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:42: 错误: 找不到符号
        if (direcorate != null && 
            ^
  符号:   变量 direcorate
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:43: 错误: 找不到符号
                direcorate.getCode().equals(code) &&
                ^
  符号:   变量 direcorate
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:44: 错误: 找不到符号
                direcorate.getWording().equals(wording)) {
                ^
  符号:   变量 direcorate
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:96: 错误: 找不到符号
        Map<Personnel, Agency> details = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:96: 错误: 找不到符号
        Map<Personnel, Agency> details = new HashMap<>();
            ^
  符号:   类 Personnel
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:96: 错误: 找不到符号
        Map<Personnel, Agency> details = new HashMap<>();
                                             ^
  符号:   类 HashMap
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:98: 错误: 找不到符号
            for (Personnel personnel : agency.getEmployees()) {
                 ^
  符号:   类 Personnel
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:119: 错误: 找不到符号
        for (Personnel p : employees) {
             ^
  符号:   类 Personnel
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:134: 错误: 找不到符号
            Personnel p = employees.remove(i);
            ^
  符号:   类 Personnel
  位置: 类 Agency
27 个错误
=== END COMPILE LOG ===*/
