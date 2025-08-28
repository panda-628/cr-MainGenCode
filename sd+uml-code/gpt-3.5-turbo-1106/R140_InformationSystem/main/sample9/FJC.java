import java.util.*;

/**
 * Represents a region with a set of agencies and a regional directorate.
 */
 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    /**
     * Get the regional directorate of the region.
     * @return The regional directorate.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Set the regional directorate of the region.
     * @param directorate The regional directorate to set.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Change the regional directorate with a new code and wording.
     * @param code The new code for the regional directorate.
     * @param wording The new wording for the regional directorate.
     * @return True if the operation succeeds, otherwise false.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code != null && !code.equals(directorate.getCode()) && wording != null && !wording.equals(directorate.getWording())) {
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
     * @return True on success, otherwise false (if the agency already exists).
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
     * @return True on success, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.contains(agency)) {
            agencies.remove(agency);
            return true;
        }
        return false;
    }

    /**
     * Calculate the total personnel in the region.
     * @return The sum of all personnel across all agencies in the region.
     */
    public int calculateTotalPersonnel() {
        int totalPersonnel = 0;
        for (Agency agency : agencies) {
            totalPersonnel += agency.getEmployees().size();
        }
        return totalPersonnel;
    }

    /**
     * Retrieve and list personnel details (personnel and their agency) by region.
     * @return A map of personnel details by agency.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> personnelDetails = new HashMap<>();
        for (Agency agency : agencies) {
            List<Personnel> employees = agency.getEmployees();
            for (Personnel personnel : employees) {
                personnelDetails.put(personnel, agency);
            }
        }
        return personnelDetails;
    }
}

/**
 * Represents the regional directorate with a code and a wording.
 */
class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Get the code of the regional directorate.
     * @return The code of the regional directorate.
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
     * @return The wording of the regional directorate.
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
 * Represents an agency with a set of personnel.
 */
class Agency {
    private List<Personnel> employees;

    /**
     * Add personnel to the agency.
     * @param personnel The personnel to add.
     * @return True if added successfully, otherwise false.
     */
    public boolean addEmployee(Personnel personnel) {
        if (!employees.contains(personnel)) {
            employees.add(personnel);
            return true;
        }
        return false;
    }

    /**
     * Remove personnel from the agency.
     * @param personnelId The ID of the personnel to remove.
     * @return True if removed successfully, otherwise false.
     */
    public boolean removeEmployee(String personnelId) {
        for (Personnel personnel : employees) {
            if (personnel.getId().equals(personnelId)) {
                employees.remove(personnel);
                return true;
            }
        }
        return false;
    }

    /**
     * Get the list of personnel in the agency.
     * @return The list of personnel.
     */
    public List<Personnel> getEmployees() {
        return employees;
    }

    /**
     * Set the list of personnel in the agency.
     * @param employees The list of personnel to set.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }
}

/**
 * Represents personnel with an ID and other details.
 */
class Personnel {
    private String id;
    // Other properties and methods related to personnel
}
/*=== COMPILE LOG ===
2025-06-29 04:18:47
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R140_InformationSystem_sample9\src\FJC.java:177: 错误: 找不到符号
            if (personnel.getId().equals(personnelId)) {
                         ^
  符号:   方法 getId()
  位置: 类型为Personnel的变量 personnel
1 个错误
=== END COMPILE LOG ===*/
