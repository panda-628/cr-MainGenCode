import java.util.*;

/**
 * Represents a region with agencies and a regional directorate.
 */
 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    /**
     * Returns the regional directorate.
     * @return The regional directorate.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Sets the regional directorate.
     * @param directorate The regional directorate to set.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Changes the regional directorate if the code and wording are valid and different from the current ones.
     * @param code The new code for the regional directorate.
     * @param wording The new wording for the regional directorate.
     * @return true if the operation succeeds; otherwise, false.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code != null && !code.isEmpty() && wording != null && !wording.isEmpty() &&
            !code.equals(directorate.getCode()) && !wording.equals(directorate.getWording())) {
            directorate.setCode(code);
            directorate.setWording(wording);
            return true;
        }
        return false;
    }

    /**
     * Returns the list of agencies.
     * @return The list of agencies.
     */
    public List<Agency> getAgencies() {
        return agencies;
    }

    /**
     * Sets the list of agencies.
     * @param agencies The list of agencies to set.
     */
    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    /**
     * Adds a new agency if it is unique within the region.
     * @param agency The agency to add.
     * @return true on success, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            agencies.add(agency);
            return true;
        }
        return false;
    }

    /**
     * Removes an agency and its personnel if it exists in the region.
     * @param agency The agency to remove.
     * @return true on success, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.getEmployees().clear();
            return true;
        }
        return false;
    }

    /**
     * Calculates the total number of personnel across all agencies in the region.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        return agencies.stream().mapToInt(agency -> agency.getEmployees().size()).sum();
    }

    /**
     * Retrieves and lists personnel details (personnel and their agency).
     * @return A map of personnel details; null if the region has no personnel.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        if (calculateTotalPersonnel() == 0) {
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
}

/**
 * Represents the regional directorate.
 */
class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Returns the code.
     * @return The code.
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the code.
     * @param code The code to set.
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Returns the wording.
     * @return The wording.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Sets the wording.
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
    private List<Personnel> employees;

    /**
     * Returns the list of employees.
     * @return The list of employees.
     */
    public List<Personnel> getEmployees() {
        return employees;
    }

    /**
     * Sets the list of employees.
     * @param employees The list of employees to set.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    /**
     * Adds a new personnel if they are unique within the agency.
     * @param personnel The personnel to add.
     * @return true if added successfully, otherwise false.
     */
    public boolean addEmployee(Personnel personnel) {
        if (!employees.contains(personnel)) {
            employees.add(personnel);
            return true;
        }
        return false;
    }

    /**
     * Removes a personnel if they exist in the agency.
     * @param personnelId The ID of the personnel to remove.
     * @return true if removed successfully, otherwise false.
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
}

/**
 * Represents a personnel with an ID.
 */
class Personnel {
    private String id;

    /**
     * Returns the ID.
     * @return The ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID.
     * @param id The ID to set.
     */
    public void setId(String id) {
        this.id = id;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:48:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
