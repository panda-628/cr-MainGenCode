import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a region managed by a regional directorate and containing multiple agencies.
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
     * Change the regional directorate.
     * 
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return true if change succeeded, otherwise false.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false; // Invalid input
        }
        if (this.directorate != null && this.directorate.getCode().equals(code) 
            && this.directorate.getWording().equals(wording)) {
            return false; // No change
        }
        this.directorate = new RegionalDirectorate(code, wording);
        return true;
    }

    /**
     * Add an agency to the region if it does not already exist.
     * 
     * @param agency The agency to add.
     * @return true if added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        for (Agency existingAgency : agencies) {
            if (existingAgency.getName().equals(agency.getName())) {
                return false; // Agency already exists
            }
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Remove an agency from the region if it exists.
     * 
     * @param agency The agency to remove.
     * @return true if removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.clearAllEmployees(); // Remove personnel from agency
            return true;
        }
        return false; // Agency not found
    }

    /**
     * Calculate the total personnel across all agencies in the region.
     * 
     * @return The total count of personnel, or 0 if there are none.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieve and list personnel details by region.
     * 
     * @return A map of personnel and their corresponding agency, or null if no personnel.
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
 * Represents an agency which contains a list of personnel.
 */
class Agency {
    private String name;
    private List<Personnel> employees;

    public Agency(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean addEmployee(Personnel personnel) {
        for (Personnel existing : employees) {
            if (existing.getId().equals(personnel.getId())) {
                return false; // Personnel already exists
            }
        }
        employees.add(personnel);
        return true;
    }

    public boolean removeEmployee(String personnelId) {
        return employees.removeIf(employee -> employee.getId().equals(personnelId));
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    public void clearAllEmployees() {
        employees.clear();
    }
}

/**
 * Represents a personnel with a unique ID.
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
2025-06-30 14:44:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
