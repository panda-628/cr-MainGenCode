import java.util.ArrayList;
import java.util.List;

/**
 * Manages a region with its agencies and personnel.
 */
 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    /**
     * Constructs a region with a directorate and list of agencies.
     */
    public Region(RegionalDirectorate directorate, List<Agency> agencies) {
        this.direttaire = directorate;
        this.agencies = agencies;
    }

    /**
     * Retrieves the current directorate of the region.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Sets the current directorate of the region.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.direttaire = directorate;
    }

    /**
     * Changes the regional directorate of the region if the new code and wording are different.
     * @param code The new directorate code.
     * @param wording The new directorate wording.
     * @return true if the change was successful, false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        if (direttaire != null && direttaire.getCode().equals(code) && direttaire.getWording().equals(wording)) {
            return false;
        }
        setDirectorate(new RegionalDirectorate(code, wording));
        return true;
    }

    /**
     * Adds an agency to the region if it does not already exist.
     * @param agency The agency to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addAgency(Agency agency) {
        if (agencies == null || agencies.isEmpty()) {
            agencies = new ArrayList<>();
        }
        if (!agencies.contains(agency)) {
            agencies.add(agency);
            return true;
        }
        return false;
    }

    /**
     * Removes an agency from the region if it exists.
     * @param agency The agency to remove.
     * @return true if removed successfully, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies == null || agencies.isEmpty()) {
            return false;
        }
        agencies.remove(agency);
        return true;
    }

    /**
     * Retrieves the total number of personnel across all agencies in the region.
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
     * Retrieves a map of personnel details along with their respective agency.
     * @return A map of personnel details; null if no personnel.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        return retrievePersonnelDetails();
    }
}

/**
 * Manages a regional directorate with a code and wording.
 */
 class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Constructs a regional directorate with a code and wording.
     */
    public RegionalDirectorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

    /**
     * Retrieves the current code of the regional directorate.
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the new code of the regional directorate.
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Retrieves the current wording of the regional directorate.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Sets the new wording of the regional directorate.
     */
    public void setWording(String wording) {
        this.wording = wording;
    }
}

/**
 * Manages an agency with its list of personnel.
 */
 class Agency {
    private List<Personnel> employees;

    /**
     * Constructs an agency with a list of personnel.
     */
    public Agency(List<Personnel> employees) {
        this.employees = employees;
    }

    /**
     * Retrieves the current list of employees in the agency.
     */
    public List<Personnel> getEmployees() {
        return employees;
    }

    /**
     * Sets the new list of employees for the agency.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    /**
     * Adds a personnel to the agency if they don't already exist.
     * @param personnel The personnel to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees == null || employees.isEmpty()) {
            employees = new ArrayList<>();
        }
        if (!employees.contains(personnel)) {
            employees.add(personnel);
            return true;
        }
        return false;
    }

    /**
     * Removes a personnel from the agency if they exist.
     * @param personnelId The employee's ID to remove.
     * @return true if removed successfully, false otherwise.
     */
    public boolean removeEmployee(String personnelId) {
        if (employees == null || employees.isEmpty()) {
            return false;
        }
        for (Personnel personnel : employees) {
            if (personnel.getPersonnelId().equals(personnelId)) {
                employees.remove(personnel);
                return true;
            }
        }
        return false;
    }
}

/**
 * Manages a personnel with their personal details.
 */
 class Personnel {
    private String personnelId;

    /**
     * Constructs a personnel with a personnel ID.
     */
    public Personnel(String personnelId) {
        this.personnelId = personnelId;
    }

    /**
     * Retrieves the personnel's ID.
     */
    public String getPersonnelId() {
        return personnelId;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:11:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:95: 错误: 找不到符号
    public Map<Personnel, Agency> retrievePersonnelDetails() {
           ^
  符号:   类 Map
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:15: 错误: 找不到符号
        this.direttaire = directorate;
            ^
  符号: 变量 direttaire
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:30: 错误: 找不到符号
        this.direttaire = directorate;
            ^
  符号: 变量 direttaire
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:43: 错误: 找不到符号
        if (direttaire != null && direttaire.getCode().equals(code) && direttaire.getWording().equals(wording)) {
            ^
  符号:   变量 direttaire
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:43: 错误: 找不到符号
        if (direttaire != null && direttaire.getCode().equals(code) && direttaire.getWording().equals(wording)) {
                                  ^
  符号:   变量 direttaire
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:43: 错误: 找不到符号
        if (direttaire != null && direttaire.getCode().equals(code) && direttaire.getWording().equals(wording)) {
                                                                       ^
  符号:   变量 direttaire
  位置: 类 Region
6 个错误
=== END COMPILE LOG ===*/
