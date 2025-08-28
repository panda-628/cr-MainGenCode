import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a region which manages a set of agencies and their personnel.
 */
class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    public Region() {
        this.agencies = new ArrayList<>();
    }

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Changes the regional directorate if the new code and wording are valid.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return true if the operation succeeds, otherwise false.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (directorate != null && directorate.getCode().equals(code) && directorate.getWording().equals(wording)) {
            return false; // No change
        }
        this.directorate = new RegionalDirectorate(code, wording);
        return true;
    }

    /**
     * Adds an agency to the region if it is unique.
     * @param agency The agency to be added.
     * @return true if added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        for (Agency existingAgency : agencies) {
            if (existingAgency.equals(agency)) {
                return false; // Agency already exists
            }
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region.
     * @param agency The agency to be removed.
     * @return true if removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.clearEmployees(); // Clear all employees
            return true;
        }
        return false;
    }

    /**
     * Calculates the total personnel across all agencies in the region.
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
     * Retrieves details of personnel by agency.
     * @return A map of personnel and their corresponding agency.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> personnelDetails = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getEmployees()) {
                personnelDetails.put(personnel, agency);
            }
        }
        return personnelDetails.isEmpty() ? null : personnelDetails;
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
 * Represents an agency that manages its own employees.
 */
class Agency {
    private List<Personnel> employees;

    public Agency() {
        this.employees = new ArrayList<>();
    }

    /**
     * Adds a personnel member to the agency if unique.
     * @param personnel The personnel to be added.
     * @return true if added successfully, otherwise false.
     */
    public boolean addEmployee(Personnel personnel) {
        for (Personnel existingPersonnel : employees) {
            if (existingPersonnel.equals(personnel)) {
                return false; // Personnel already exists
            }
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Removes a personnel member from the agency.
     * @param personnelId The ID of the personnel to be removed.
     * @return true if removed successfully, otherwise false.
     */
    public boolean removeEmployee(String personnelId) {
        for (Personnel personnel : employees) {
            if (personnel.getId().equals(personnelId)) {
                employees.remove(personnel);
                return true;
            }
        }
        return false; // Personnel not found
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    public void clearEmployees() {
        employees.clear();
    }
}

/**
 * Represents personnel with identifiable properties.
 */
class Personnel {
    private String id;
    private String name;

    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
/*=== COMPILE LOG ===
2025-06-30 14:42:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
