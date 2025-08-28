import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a region that manages multiple agencies and a regional directorate.
 */
class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    public Region() {
        this.agencies = new ArrayList<>();
    }

    /**
     * Gets the current regional directorate.
     * @return The current RegionalDirectorate.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Sets the regional directorate.
     * @param directorate The new RegionalDirectorate to set.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Changes the regional directorate if the new code and wording are different.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return true if the directorate was changed successfully, otherwise false.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (directorate == null || !directorate.getCode().equals(code) || !directorate.getWording().equals(wording)) {
            this.directorate = new RegionalDirectorate(code, wording);
            return true;
        }
        return false;
    }

    /**
     * Adds an agency to the region.
     * @param agency The Agency to add.
     * @return true if the agency was added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        for (Agency a : agencies) {
            if (a.equals(agency)) {
                return false; // Agency already exists
            }
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region.
     * @param agency The Agency to remove.
     * @return true if the agency was removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.clearEmployees(); // Remove personnel in the agency
            return true;
        }
        return false;
    }

    /**
     * Calculates the total personnel across all agencies in the region.
     * @return The total number of personnel in the region, or 0 if there are no personnel.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieves personnel details from all agencies in the region.
     * @return A map of Personnel to their respective Agency, or null if there are no personnel.
     */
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

/**
 * Represents a regional directorate characterized by a code and wording.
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
 * Represents a local agency that manages personnel.
 */
class Agency {
    private List<Personnel> employees;

    public Agency() {
        this.employees = new ArrayList<>();
    }

    /**
     * Adds an employee to the agency.
     * @param personnel The Personnel to add.
     * @return true if the employee was added successfully, otherwise false.
     */
    public boolean addEmployee(Personnel personnel) {
        for (Personnel p : employees) {
            if (p.equals(personnel)) {
                return false; // Employee already exists
            }
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Removes an employee from the agency.
     * @param personnelId The ID of the Personnel to remove.
     * @return true if the employee was removed successfully, otherwise false.
     */
    public boolean removeEmployee(String personnelId) {
        return employees.removeIf(personnel -> personnel.getId().equals(personnelId));
    }

    /**
     * Gets the list of employees in the agency.
     * @return A list of Personnel in the agency.
     */
    public List<Personnel> getEmployees() {
        return employees;
    }

    /**
     * Clears all employees from the agency.
     */
    public void clearEmployees() {
        employees.clear();
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }
}

/**
 * Represents personnel in an agency.
 */
class Personnel {
    private String id; // Unique identifier for personnel

    public Personnel(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
/*=== COMPILE LOG ===
2025-06-30 14:50:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
