import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

class Personnel {
    private String id;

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

class Agency {
    private List<Personnel> employees;

    public Agency() {
        this.employees = new ArrayList<>();
    }

    /**
     * Adds a personnel to the agency if not already present.
     * @param personnel The personnel to add.
     * @return true if added successfully, false if already exists.
     */
    public boolean addEmployee(Personnel personnel) {
        if (personnel != null && !employees.contains(personnel)) {
            return employees.add(personnel);
        }
        return false;
    }

    /**
     * Removes a personnel from the agency by their ID.
     * @param personnelId The ID of the personnel to remove.
     * @return true if removed successfully, false if not found.
     */
    public boolean removeEmployee(String personnelId) {
        Personnel toRemove = null;
        for (Personnel employee : employees) {
            if (employee.getId().equals(personnelId)) {
                toRemove = employee;
                break;
            }
        }
        if (toRemove != null) {
            return employees.remove(toRemove);
        }
        return false;
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }
}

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
     * Changes the regional directorate's code and wording.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return true if the change was successful, false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        if (directorate == null) {
            return false;
        }
        if (directorate.getCode().equals(code) && directorate.getWording().equals(wording)) {
            return false;
        }
        directorate.setCode(code);
        directorate.setWording(wording);
        return true;
    }

    public List<Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    /**
     * Adds a new agency to the region if it doesn't already exist.
     * @param agency The agency to add.
     * @return true if the agency was added successfully, false if it already exists.
     */
    public boolean addAgency(Agency agency) {
        if (agency != null && !agencies.contains(agency)) {
            return agencies.add(agency);
        }
        return false;
    }

    /**
     * Removes an agency from the region and clears its personnel.
     * @param agency The agency to remove.
     * @return true if the agency was removed successfully, false if not found.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.contains(agency)) {
            agencies.remove(agency);
            List<Personnel> employees = agency.getEmployees();
            for (Personnel employee : employees) {
                agency.removeEmployee(employee.getId());
            }
            return true;
        }
        return false;
    }

    /**
     * Calculates the total number of personnel in the region.
     * @return The total number of personnel across all agencies.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieves a map of personnel details, mapping each personnel to their agency.
     * @return A map of personnel to their respective agencies, or null if there are none.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> details = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel employee : agency.getEmployees()) {
                details.put(employee, agency);
            }
        }
        return details.isEmpty() ? null : details;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:53:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
