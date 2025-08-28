import java.util.*;

/**
 * Represents a regional management unit.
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
     * @param code The new code for the regional directorate.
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
     * @param wording The new wording for the regional directorate.
     */
    public void setWording(String wording) {
        this.wording = wording;
    }

    /**
     * Checks if the new code and wording are valid and different from the current ones.
     * @param newCode The new code to be set.
     * @param newWording The new wording to be set.
     * @return true if the new code and wording are valid and different, false otherwise.
     */
    public boolean isValidChange(String newCode, String newWording) {
        return newCode != null && !newCode.isEmpty() &&
               newWording != null && !newWording.isEmpty() &&
               (!newCode.equals(this.code) || !newWording.equals(this.wording));
    }
}

/**
 * Represents an agency located in a region.
 */
class Agency {
    private List<Personnel> employees = new ArrayList<>();

    /**
     * Adds a personnel to the agency.
     * @param personnel The personnel to be added.
     * @return true if the personnel was added successfully, false otherwise.
     */
    public boolean addEmployee(Personnel personnel) {
        return employees.add(personnel);
    }

    /**
     * Removes a personnel from the agency.
     * @param personnelId The ID of the personnel to be removed.
     * @return true if the personnel was removed successfully, false otherwise.
     */
    public boolean removeEmployee(String personnelId) {
        for (Personnel employee : employees) {
            if (employee.getId().equals(personnelId)) {
                employees.remove(employee);
                return true;
            }
        }
        return false;
    }

    /**
     * Gets the list of employees in the agency.
     * @return The list of employees in the agency.
     */
    public List<Personnel> getEmployees() {
        return employees;
    }

    /**
     * Sets the list of employees in the agency.
     * @param employees The new list of employees for the agency.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }
}

/**
 * Represents a personnel.
 */
class Personnel {
    private String id;
    private String name;

    /**
     * Constructs a new personnel with the given ID and name.
     * @param id The ID of the personnel.
     * @param name The name of the personnel.
     */
    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Gets the ID of the personnel.
     * @return The ID of the personnel.
     */
    public String getId() {
        return id;
    }

    /**
     * Gets the name of the personnel.
     * @return The name of the personnel.
     */
    public String getName() {
        return name;
    }
}

/**
 * Represents a region with multiple agencies and a regional directorate.
 */
class Region {
    private RegionalDirectorate directorate = new RegionalDirectorate();
    private List<Agency> agencies = new ArrayList<>();

    /**
     * Gets the regional directorate of the region.
     * @return The regional directorate of the region.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Sets the regional directorate of the region.
     * @param directorate The new regional directorate for the region.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Changes the regional directorate of the region.
     * @param code The new code for the regional directorate.
     * @param wording The new wording for the regional directorate.
     * @return true if the regional directorate was changed successfully, false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (directorate.isValidChange(code, wording)) {
            directorate.setCode(code);
            directorate.setWording(wording);
            return true;
        }
        return false;
    }

    /**
     * Gets the list of agencies in the region.
     * @return The list of agencies in the region.
     */
    public List<Agency> getAgencies() {
        return agencies;
    }

    /**
     * Sets the list of agencies in the region.
     * @param agencies The new list of agencies for the region.
     */
    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    /**
     * Adds a new agency to the region.
     * @param agency The agency to be added.
     * @return true if the agency was added successfully, false otherwise.
     */
    public boolean addAgency(Agency agency) {
        return agencies.add(agency);
    }

    /**
     * Removes a agency from the region.
     * @param agency The agency to be removed.
     * @return true if the agency was removed successfully, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        return agencies.remove(agency);
    }

    /**
     * Calculates the total number of personnel in the region.
     * @return The total number of personnel in the region.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieves and lists personnel details (personnel and their agency) by region.
     * @return A map of personnel details, or null if the region has no personnel.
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
/*=== COMPILE LOG ===
2025-06-28 21:46:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
