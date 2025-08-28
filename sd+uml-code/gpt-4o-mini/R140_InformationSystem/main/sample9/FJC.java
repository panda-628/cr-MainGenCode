import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a region managed by a regional directorate.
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
     * Changes the regional directorate.
     * @param code New code for the directorate.
     * @param wording New wording for the directorate.
     * @return true if the directorate is changed successfully, false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (directorate == null || !directorate.getCode().equals(code) || !directorate.getWording().equals(wording)) {
            this.directorate = new RegionalDirectorate(code, wording);
            return true;
        }
        return false;
    }

    public List<Agency> getAgencies() {
        return agencies;
    }

    /**
     * Adds a new agency to the region.
     * @param agency The agency to add.
     * @return true if added successfully, false if agency already exists.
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
     * @param agency The agency to remove.
     * @return true if removed successfully, false if agency does not exist.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.clearEmployees(); // Clear personnel if agency is removed
            return true;
        }
        return false;
    }

    /**
     * Calculates the total number of personnel in the region.
     * @return Total number of personnel across all agencies, or 0 if no personnel exist.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieves personnel details by region.
     * @return A map of personnel and their associated agencies, or null if no personnel exist.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> personnelDetails = new HashMap<>();
        if (agencies.isEmpty()) {
            return null;
        }
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getEmployees()) {
                personnelDetails.put(personnel, agency);
            }
        }
        return personnelDetails;
    }
}

/**
 * Represents a regional directorate with a code and wording.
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
 * Represents an agency that manages personnel.
 */
class Agency {
    private List<Personnel> employees;

    public Agency() {
        this.employees = new ArrayList<>();
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    /**
     * Adds personnel to the agency.
     * @param personnel The personnel to add.
     * @return true if added successfully, false if personnel already exists.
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
     * Removes personnel from the agency by ID.
     * @param personnelId The ID of the personnel to remove.
     * @return true if removed successfully, false if personnel does not exist.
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
     * Clears all employees in the agency.
     */
    public void clearEmployees() {
        employees.clear();
    }
}

/**
 * Represents a personnel member.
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
2025-06-30 14:45:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
