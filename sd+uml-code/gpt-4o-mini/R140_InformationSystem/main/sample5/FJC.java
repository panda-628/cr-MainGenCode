import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a region which manages a set of agencies and a regional directorate.
 */
class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    public Region() {
        this.agencies = new ArrayList<>();
    }

    /**
     * Get the current regional directorate.
     * @return the current RegionalDirectorate object.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Set the regional directorate.
     * @param directorate the new RegionalDirectorate object.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Change the regional directorate if the new code and wording are valid.
     * @param code the new code for the directorate.
     * @param wording the new wording for the directorate.
     * @return true if the operation succeeds, false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (directorate != null && directorate.getCode().equals(code) && directorate.getWording().equals(wording)) {
            return false;
        }
        this.directorate = new RegionalDirectorate(code, wording);
        return true;
    }

    /**
     * Adds a new agency to the region if it is unique.
     * @param agency the agency to be added.
     * @return true if added successfully, false if agency already exists.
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
     * Removes an agency from the region and its personnel.
     * @param agency the agency to be removed.
     * @return true if removed successfully, false if agency does not exist.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.clearEmployees(); // Remove personnel from the agency
            return true;
        }
        return false;
    }

    /**
     * Calculates the total personnel in the region across all agencies.
     * @return the total number of personnel, or 0 if no personnel exist.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieves details of personnel and their agencies in the region.
     * @return a map of personnel to their respective agencies, or null if no personnel exist.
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
 * Represents an agency that manages personnel.
 */
class Agency {
    private List<Personnel> employees;

    public Agency() {
        this.employees = new ArrayList<>();
    }

    /**
     * Adds a personnel to the agency if unique.
     * @param personnel the personnel to be added.
     * @return true if added successfully, false if personnel already exists.
     */
    public boolean addEmployee(Personnel personnel) {
        for (Personnel p : employees) {
            if (p.equals(personnel)) {
                return false; // Personnel already exists
            }
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Removes personnel from the agency.
     * @param personnelId the ID of the personnel to be removed.
     * @return true if removed successfully, false if personnel does not exist.
     */
    public boolean removeEmployee(String personnelId) {
        for (Personnel p : employees) {
            if (p.getId().equals(personnelId)) {
                employees.remove(p);
                return true;
            }
        }
        return false; // Personnel not found
    }

    /**
     * Gets all employees in the agency.
     * @return a list of personnel in the agency.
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
}

/**
 * Represents a personnel in the agency.
 */
class Personnel {
    private String id;

    public Personnel(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Personnel)) return false;
        Personnel personnel = (Personnel) obj;
        return id.equals(personnel.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
/*=== COMPILE LOG ===
2025-06-30 14:46:21
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
