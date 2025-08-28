import java.util.ArrayList;
import java.util.List;

/**
 * Manages a region with its agencies and calculates the total personnel.
 */
 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    /**
     * Retrieves the current directorate of the region.
     * @return The directorate of the region.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Sets the directorate of the region.
     * @param newDirectorate The new directorate to set.
     */
    public void setDirectorate(RegionalDirectorate newDirectorate) {
        this.diretta = newDirectorate;
    }

    /**
     * Changes the regional directorate.
     * @param code The new code.
     * @param wording The new wording.
     * @return True if changed, false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (getCode().equals(code) && getWording().equals(wording)) {
            return false;
        }
        this.diretta = new RegionalDirectorate(code, wording);
        return true;
    }

    /**
     * Adds an agency to the region.
     * @param agency The agency to add.
     * @return True if added successfully, false otherwise.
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
     * @return True if removed successfully, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        List<Agency> toRemove = new ArrayList<>();
        agency = toRemove.add(agency);
        if (toRemove.size() > 0) {
            agencies.remove(toRemove.get(0));
            return true;
        }
        return false;
    }

    /**
     * Retrieves all personnel across all agencies in the region.
     * @return A map from personnel to their agency.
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
}

/**
 * Manages a regional directorate with a code and wording.
 */
 class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Retrieves the code of the regional directorate.
     * @return The code of the directorate.
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the code of the regional directorate.
     * @param code The new code.
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Retrieves the wording of the regional directorate.
     * @return The wording of the directorate.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Sets the wording of the regional directorate.
     * @param wording The new wording.
     */
    public void setWording(String wording) {
        this.wording = wording;
    }

    /**
     * Changes the regional directorate.
     * @param code The new code.
     * @param wording The new wording.
     * @return True if changed, false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (getCode().equals(code) && getWording().equals(wording)) {
            return false;
        }
        this.code = code;
        this.wording = wording;
        return true;
    }
}

/**
 * Manages an agency with its employees.
 */
 class Agency {
    private List<Personnel> employees;

    /**
     * Retrieves the employees of the agency.
     * @return The list of employees.
     */
    public List<Personnel> getEmployees() {
        return employees;
    }

    /**
     * Sets the employees of the agency.
     * @param employees The new list of employees.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    /**
     * Adds an employee to the agency.
     * @param personnel The personnel to add.
     * @return True if added successfully, false otherwise.
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees.containsAll(personnel.get employeeIds())) {
            return false;
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Removes an employee from the agency.
     * @param personnelId The employee's ID to remove.
     * @return True if removed successfully, false otherwise.
     */
    public boolean removeEmployee(String personnelId) {
        List<Personnel> toRemove = new ArrayList<>();
        personnelId = toRemove.add(personnelId);
        if (toRemove.size() > 0) {
            employees.remove(toRemove.get(0));
            return true;
        }
        return false;
    }
}

/**
 * Represents a personnel with an ID and name.
 */
 class Personnel {
    private String id;
    private String name;

    /**
     * Constructs a personnel with the given ID and name.
     * @param id The personnel's ID.
     * @param name The personnel's name.
     */
    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Retrieves a personnel by their ID.
     * @param id The personnel's ID.
     */
    public Personnel getPersonnel(String id) {
        return new Personnel(id, name);
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:11:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample3\src\FJC.java:179: 错误: 需要')'或','
        if (employees.containsAll(personnel.get employeeIds())) {
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample3\src\FJC.java:179: 错误: 需要';'
        if (employees.containsAll(personnel.get employeeIds())) {
                                                             ^
2 个错误
=== END COMPILE LOG ===*/
