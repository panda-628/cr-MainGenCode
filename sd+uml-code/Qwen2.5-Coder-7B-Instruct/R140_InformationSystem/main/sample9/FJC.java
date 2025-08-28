import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a regional management unit.
 */
 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    /**
     * Gets the regional directorate.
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
     * Changes the regional directorate.
     * @param code The code of the new regional directorate.
     * @param wording The wording of the new regional directorate.
     * @return true if the operation succeeds, false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || wording == null || code.isEmpty() || wording.isEmpty()) {
            return false;
        }
        if (!code.equals(directorate.getCode()) || !wording.equals(directorate.getWording())) {
            this.directorate.setCode(code);
            this.directorate.setWording(wording);
            return true;
        }
        return false;
    }

    /**
     * Gets the list of agencies.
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
     * Adds a new agency to the region.
     * @param agency The agency to add.
     * @return true if the agency is added successfully, false otherwise.
     */
    public boolean addAgency(Agency agency) {
        if (agencies == null) {
            agencies = new ArrayList<>();
        }
        if (agency == null || agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region.
     * @param agency The agency to remove.
     * @return true if the agency is removed successfully, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies == null || agency == null) {
            return false;
        }
        if (!agencies.contains(agency)) {
            return false;
        }
        agencies.remove(agency);
        return true;
    }

    /**
     * Calculates the total number of personnel in the region.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        if (agencies == null || agencies.isEmpty()) {
            return 0;
        }
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieves and lists personnel details by region.
     * @return A map of personnel details, or null if the region has no personnel.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        if (agencies == null || agencies.isEmpty()) {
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
 * Represents a regional directorate.
 */
class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Gets the code of the regional directorate.
     * @return The code of the regional directorate.
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the code of the regional directorate.
     * @param code The code of the regional directorate.
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Gets the wording of the regional directorate.
     * @return The wording of the regional directorate.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Sets the wording of the regional directorate.
     * @param wording The wording of the regional directorate.
     */
    public void setWording(String wording) {
        this.wording = wording;
    }
}

/**
 * Represents an agency.
 */
class Agency {
    private List<Personnel> employees;

    /**
     * Adds a new employee to the agency.
     * @param personnel The personnel to add.
     * @return true if the personnel is added successfully, false otherwise.
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees == null) {
            employees = new ArrayList<>();
        }
        if (personnel == null || employees.contains(personnel)) {
            return false;
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Removes an employee from the agency.
     * @param personnelId The ID of the personnel to remove.
     * @return true if the personnel is removed successfully, false otherwise.
     */
    public boolean removeEmployee(String personnelId) {
        if (employees == null || personnelId == null) {
            return false;
        }
        Personnel personnelToRemove = null;
        for (Personnel personnel : employees) {
            if (personnelId.equals(personnel.getId())) {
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
     * Gets the list of employees.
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
}

/**
 * Represents a personnel member.
 */
class Personnel {
    private String id;
    private String name;

    /**
     * Gets the ID of the personnel.
     * @return The ID of the personnel.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the personnel.
     * @param id The ID of the personnel.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the name of the personnel.
     * @return The name of the personnel.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the personnel.
     * @param name The name of the personnel.
     */
    public void setName(String name) {
        this.name = name;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:46:58
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
