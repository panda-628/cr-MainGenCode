import java.util.*;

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
     * Change the regional directorate if the new code and wording are valid and different from the current.
     * @param code The new code for the regional directorate.
     * @param wording The new wording for the regional directorate.
     * @return true if the operation succeeds, otherwise false.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (directorate != null && directorate.getCode().equals(code) && directorate.getWording().equals(wording)) {
            return false; // No changes made
        }
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false; // Invalid inputs
        }
        this.directorate = new RegionalDirectorate(code, wording);
        return true;
    }

    /**
     * Add a new agency to the region if it is unique.
     * @param agency The agency to be added.
     * @return true if the agency was added successfully, otherwise false.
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
     * Remove an agency from the region and its personnel if it exists.
     * @param agency The agency to be removed.
     * @return true if the agency was removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.clearEmployees(); // Remove personnel from agency
            return true;
        }
        return false;
    }

    /**
     * Calculate the total number of personnel in all agencies within the region.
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
     * Retrieve and list personnel details from all agencies in the region.
     * @return A map of personnel and their associated agency, or null if no personnel exist.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> personnelMap = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getEmployees()) {
                personnelMap.put(personnel, agency);
            }
        }
        return personnelMap.isEmpty() ? null : personnelMap;
    }
}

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

class Agency {
    private List<Personnel> employees;

    public Agency() {
        this.employees = new ArrayList<>();
    }

    public boolean addEmployee(Personnel personnel) {
        for (Personnel existing : employees) {
            if (existing.equals(personnel)) {
                return false; // Personnel already exists
            }
        }
        employees.add(personnel);
        return true;
    }

    public boolean removeEmployee(String personnelId) {
        for (Personnel personnel : employees) {
            if (personnel.getId().equals(personnelId)) {
                employees.remove(personnel);
                return true; // Removed successfully
            }
        }
        return false; // Personnel not found
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void clearEmployees() {
        employees.clear();
    }
}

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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Personnel)) return false;
        Personnel other = (Personnel) obj;
        return this.id.equals(other.id);
    }
}
/*=== COMPILE LOG ===
2025-06-30 14:49:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
