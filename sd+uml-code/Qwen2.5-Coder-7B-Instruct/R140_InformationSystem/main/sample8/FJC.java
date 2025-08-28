import java.util.*;

/**
 * Represents a regional management with agencies and a regional directorate.
 */
 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies = new ArrayList<>();

    /**
     * Get the regional directorate.
     * @return The regional directorate.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Set the regional directorate.
     * @param directorate The regional directorate to set.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Change the regional directorate.
     * @param code The new code for the regional directorate.
     * @param wording The new wording for the regional directorate.
     * @return True if the operation succeeds, otherwise false.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (directorate != null && code != null && !code.isEmpty() && wording != null && !wording.isEmpty() &&
                !code.equals(directorate.getCode()) && !wording.equals(directorate.getWording())) {
            directorate.setCode(code);
            directorate.setWording(wording);
            return true;
        }
        return false;
    }

    /**
     * Get the list of agencies in the region.
     * @return The list of agencies.
     */
    public List<Agency> getAgencies() {
        return agencies;
    }

    /**
     * Set the list of agencies in the region.
     * @param agencies The list of agencies to set.
     */
    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    /**
     * Add a new agency to the region.
     * @param agency The agency to add.
     * @return True if the agency is added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            agencies.add(agency);
            return true;
        }
        return false;
    }

    /**
     * Remove an agency from the region.
     * @param agency The agency to remove.
     * @return True if the agency is removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.contains(agency)) {
            agencies.remove(agency);
            agency.setEmployees(new ArrayList<>()); // Clear agency's employees
            return true;
        }
        return false;
    }

    /**
     * Calculate the total number of personnel in the region.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        return agencies.stream()
                .mapToInt(Agency::getEmployees)
                .sum();
    }

    /**
     * Retrieve details of all personnel in the region.
     * @return A map of personnel to their respective agencies, or null if no personnel.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        if (calculateTotalPersonnel() == 0) {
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

/**
 * Represents a regional directorate with a code and wording.
 */
class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Get the code of the regional directorate.
     * @return The code.
     */
    public String getCode() {
        return code;
    }

    /**
     * Set the code of the regional directorate.
     * @param code The code to set.
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Get the wording of the regional directorate.
     * @return The wording.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Set the wording of the regional directorate.
     * @param wording The wording to set.
     */
    public void setWording(String wording) {
        this.wording = wording;
    }
}

/**
 * Represents an agency with employees.
 */
class Agency {
    private List<Personnel> employees = new ArrayList<>();

    /**
     * Get the list of employees in the agency.
     * @return The list of employees.
     */
    public List<Personnel> getEmployees() {
        return employees;
    }

    /**
     * Set the list of employees in the agency.
     * @param employees The list of employees to set.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    /**
     * Add a new employee to the agency.
     * @param personnel The employee to add.
     * @return True if the employee is added successfully, otherwise false.
     */
    public boolean addEmployee(Personnel personnel) {
        if (!employees.contains(personnel)) {
            employees.add(personnel);
            return true;
        }
        return false;
    }

    /**
     * Remove an employee from the agency.
     * @param personnelId The ID of the employee to remove.
     * @return True if the employee is removed successfully, otherwise false.
     */
    public boolean removeEmployee(String personnelId) {
        Personnel personnelToRemove = null;
        for (Personnel personnel : employees) {
            if (personnel.getId().equals(personnelId)) {
                personnelToRemove = personnel;
                break;
            }
        }
        if (personnelToRemove != null) {
            employees.remove(personnelToRemove);
            return true;
        }
        return false;
    }

    /**
     * Get the ID of the employee.
     * @return The ID of the employee.
     */
    public String getId() {
        return "someId"; // Placeholder for actual implementation
    }
}

/**
 * Represents a personnel with an ID.
 */
class Personnel {
    private String id;

    /**
     * Get the ID of the personnel.
     * @return The ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Set the ID of the personnel.
     * @param id The ID to set.
     */
    public void setId(String id) {
        this.id = id;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:29:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample8\src\FJC.java:91: 错误: 不兼容的类型: 方法引用中的返回类型错误
                .mapToInt(Agency::getEmployees)
                          ^
    List<Personnel>无法转换为int
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
1 个错误
=== END COMPILE LOG ===*/
