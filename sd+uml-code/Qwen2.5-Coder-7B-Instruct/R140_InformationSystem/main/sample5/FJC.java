import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a regional management unit.
 */
 class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Getter for the code.
     * @return The code of the regional directorate.
     */
    public String getCode() {
        return code;
    }

    /**
     * Setter for the code.
     * @param code The code to set.
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Getter for the wording.
     * @return The wording of the regional directorate.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Setter for the wording.
     * @param wording The wording to set.
     */
    public void setWording(String wording) {
        this.wording = wording;
    }
}

/**
 * Represents an agency within a region.
 */
 class Agency {
    private List<Personnel> employees;

    /**
     * Adds an employee to the agency.
     * @param personnel The personnel to add.
     * @return true if the employee was added successfully, false otherwise.
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees == null) {
            employees = new ArrayList<>();
        }
        return employees.add(personnel);
    }

    /**
     * Removes an employee from the agency.
     * @param personnelId The ID of the personnel to remove.
     * @return true if the employee was removed successfully, false otherwise.
     */
    public boolean removeEmployee(String personnelId) {
        if (employees == null) {
            return false;
        }
        return employees.removeIf(personnel -> personnel.getId().equals(personnelId));
    }

    /**
     * Getter for the list of employees.
     * @return The list of employees.
     */
    public List<Personnel> getEmployees() {
        return employees;
    }

    /**
     * Setter for the list of employees.
     * @param employees The list of employees to set.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }
}

/**
 * Represents a personnel member.
 */
 class Personnel {
    private String id;
    private String name;

    /**
     * Constructor for Personnel.
     * @param id The ID of the personnel.
     * @param name The name of the personnel.
     */
    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Getter for the ID.
     * @return The ID of the personnel.
     */
    public String getId() {
        return id;
    }

    /**
     * Getter for the name.
     * @return The name of the personnel.
     */
    public String getName() {
        return name;
    }
}

/**
 * Represents a region with agencies and a regional directorate.
 */
 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    /**
     * Adds an agency to the region.
     * @param agency The agency to add.
     * @return true if the agency was added successfully, false otherwise.
     */
    public boolean addAgency(Agency agency) {
        if (agencies == null) {
            agencies = new ArrayList<>();
        }
        return agencies.contains(agency) ? false : agencies.add(agency);
    }

    /**
     * Removes an agency from the region.
     * @param agency The agency to remove.
     * @return true if the agency was removed successfully, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies == null) {
            return false;
        }
        return agencies.remove(agency);
    }

    /**
     * Changes the regional directorate.
     * @param code The new code of the regional directorate.
     * @param wording The new wording of the regional directorate.
     * @return true if the operation was successful, false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || wording == null || code.isEmpty() || wording.isEmpty()) {
            return false;
        }
        if (this.directorate != null && this.directorate.getCode().equals(code) && this.directorate.getWording().equals(wording)) {
            return false;
        }
        if (this.directorate != null) {
            this.directorate.setCode(code);
            this.directorate.setWording(wording);
        } else {
            this.directorate = new RegionalDirectorate();
            this.directorate.setCode(code);
            this.directorate.setWording(wording);
        }
        return true;
    }

    /**
     * Getter for the list of agencies.
     * @return The list of agencies.
     */
    public List<Agency> getAgencies() {
        return agencies;
    }

    /**
     * Setter for the list of agencies.
     * @param agencies The list of agencies to set.
     */
    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    /**
     * Calculates the total number of personnel in the region.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        if (agencies != null) {
            for (Agency agency : agencies) {
                total += agency.getEmployees().size();
            }
        }
        return total;
    }

    /**
     * Retrieves personnel details (personnel and their agency) by region.
     * @return A map of personnel details, or null if there are no personnel.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        if (agencies == null) {
            return null;
        }
        Map<Personnel, Agency> personnelDetails = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getEmployees()) {
                personnelDetails.put(personnel, agency);
            }
        }
        return personnelDetails;
    }

    /**
     * Getter for the regional directorate.
     * @return The regional directorate.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Setter for the regional directorate.
     * @param directorate The regional directorate to set.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:29:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample5\src\FJC.java:58: 错误: 找不到符号
            employees = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample5\src\FJC.java:140: 错误: 找不到符号
            agencies = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 Region
2 个错误
=== END COMPILE LOG ===*/
