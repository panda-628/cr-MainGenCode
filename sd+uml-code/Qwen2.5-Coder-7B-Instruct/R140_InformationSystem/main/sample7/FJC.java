import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a region with agencies and a regional directorate.
 */
 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies = new ArrayList<>();

    /**
     * Gets the regional directorate.
     *
     * @return The regional directorate.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Sets the regional directorate.
     *
     * @param directorate The regional directorate to set.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Changes the regional directorate.
     *
     * @param code The new code for the regional directorate.
     * @param wording The new wording for the regional directorate.
     * @return true if the change is successful, false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || wording == null || code.isEmpty() || wording.isEmpty()) {
            return false;
        }
        if (!code.equals(directorate.getCode()) || !wording.equals(directorate.getWording())) {
            directorate.setCode(code);
            directorate.setWording(wording);
            return true;
        }
        return false;
    }

    /**
     * Gets the list of agencies in the region.
     *
     * @return The list of agencies.
     */
    public List<Agency> getAgencies() {
        return agencies;
    }

    /**
     * Sets the list of agencies in the region.
     *
     * @param agencies The list of agencies to set.
     */
    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    /**
     * Adds an agency to the region.
     *
     * @param agency The agency to add.
     * @return true if the agency is added successfully, false otherwise.
     */
    public boolean addAgency(Agency agency) {
        if (agencies.stream().anyMatch(a -> a.equals(agency))) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region.
     *
     * @param agency The agency to remove.
     * @return true if the agency is removed successfully, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.getEmployees().forEach(Personnel::removeAgency);
            return true;
        }
        return false;
    }

    /**
     * Calculates the total number of personnel in the region.
     *
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        return agencies.stream()
                .mapToInt(Agency::getEmployees)
                .sum();
    }

    /**
     * Retrieves and lists personnel details (personnel and their agency) by region.
     *
     * @return A map of personnel to their agency, or null if there are no personnel.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        if (agencies.isEmpty()) {
            return null;
        }
        Map<Personnel, Agency> personnelDetails = new HashMap<>();
        for (Agency agency : agencies) {
            agency.getEmployees().forEach(personnel -> personnelDetails.put(personnel, agency));
        }
        return personnelDetails;
    }
}

/**
 * Represents a regional directorate with a code and wording.
 */
class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Gets the code of the regional directorate.
     *
     * @return The code of the regional directorate.
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the code of the regional directorate.
     *
     * @param code The code of the regional directorate to set.
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Gets the wording of the regional directorate.
     *
     * @return The wording of the regional directorate.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Sets the wording of the regional directorate.
     *
     * @param wording The wording of the regional directorate to set.
     */
    public void setWording(String wording) {
        this.wording = wording;
    }
}

/**
 * Represents an agency with personnel.
 */
class Agency {
    private List<Personnel> employees = new ArrayList<>();

    /**
     * Gets the list of employees in the agency.
     *
     * @return The list of employees.
     */
    public List<Personnel> getEmployees() {
        return employees;
    }

    /**
     * Sets the list of employees in the agency.
     *
     * @param employees The list of employees to set.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    /**
     * Adds an employee to the agency.
     *
     * @param personnel The employee to add.
     * @return true if the employee is added successfully, false otherwise.
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees.stream().anyMatch(e -> e.equals(personnel))) {
            return false;
        }
        employees.add(personnel);
        personnel.addAgency(this);
        return true;
    }

    /**
     * Removes an employee from the agency.
     *
     * @param personnelId The ID of the employee to remove.
     * @return true if the employee is removed successfully, false otherwise.
     */
    public boolean removeEmployee(String personnelId) {
        Personnel personnel = employees.stream()
                .filter(e -> e.getId().equals(personnelId))
                .findFirst()
                .orElse(null);
        if (personnel != null) {
            employees.remove(personnel);
            personnel.removeAgency(this);
            return true;
        }
        return false;
    }
}

/**
 * Represents a personnel with an agency.
 */
class Personnel {
    private String id;
    private Agency agency;

    /**
     * Gets the ID of the personnel.
     *
     * @return The ID of the personnel.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the personnel.
     *
     * @param id The ID of the personnel to set.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Adds an agency to the personnel.
     *
     * @param agency The agency to add.
     */
    public void addAgency(Agency agency) {
        this.agency = agency;
    }

    /**
     * Removes an agency from the personnel.
     *
     * @param agency The agency to remove.
     */
    public void removeAgency(Agency agency) {
        this.agency = null;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:29:48
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample7\src\FJC.java:88: 错误: 不兼容的类型: 方法引用无效
            agency.getEmployees().forEach(Personnel::removeAgency);
                                          ^
    不兼容的类型: Personnel无法转换为Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample7\src\FJC.java:101: 错误: 不兼容的类型: 方法引用中的返回类型错误
                .mapToInt(Agency::getEmployees)
                          ^
    List<Personnel>无法转换为int
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
2 个错误
=== END COMPILE LOG ===*/
