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
     * @param personnel the personnel to add
     * @return true if added successfully, false if already exists
     */
    public boolean addEmployee(Personnel personnel) {
        for (Personnel emp : employees) {
            if (emp.getId().equals(personnel.getId())) {
                return false;
            }
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Removes a personnel from the agency by ID.
     * @param personnelId the ID of the personnel to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeEmployee(String personnelId) {
        return employees.removeIf(emp -> emp.getId().equals(personnelId));
    }

    public List<Personnel> getEmployees() {
        return new ArrayList<>(employees);
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = new ArrayList<>(employees);
    }
}

 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    public Region() {
        this.directorate = null;
        this.agencies = new ArrayList<>();
    }

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Changes the regional directorate with the specified code and wording.
     * @param code the new code for the directorate
     * @param wording the new wording for the directorate
     * @return true if the directorate was changed successfully, false otherwise
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        if (directorate == null) {
            this.directorate = new RegionalDirectorate(code, wording);
            return true;
        }
        if (directorate.getCode().equals(code) && directorate.getWording().equals(wording)) {
            return false;
        }
        this.directorate = new RegionalDirectorate(code, wording);
        return true;
    }

    public List<Agency> getAgencies() {
        return new ArrayList<>(agencies);
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = new ArrayList<>(agencies);
    }

    /**
     * Adds a new agency to the region if it does not already exist.
     * @param agency the agency to add
     * @return true if added successfully, false if it already exists
     */
    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region and clears its personnel.
     * @param agency the agency to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.remove(agency)) {
            return false;
        }
        agency.setEmployees(new ArrayList<>());
        return true;
    }

    /**
     * Calculates the total number of personnel across all agencies in the region.
     * @return the total number of personnel, 0 if there are none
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
     * @return a map of personnel to their respective agencies, or null if there are no personnel
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> details = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel emp : agency.getEmployees()) {
                details.put(emp, agency);
            }
        }
        return details.isEmpty() ? null : details;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:55:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
