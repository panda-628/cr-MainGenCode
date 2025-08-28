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
     * Change the regional directorate if the new code and wording are valid.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return true if the directorate is changed, false if the new values are not valid or the same as current.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || wording == null || code.isEmpty() || wording.isEmpty()) {
            return false;
        }
        if (this.directorate != null && this.directorate.getCode().equals(code) && this.directorate.getWording().equals(wording)) {
            return false; // No change needed
        }
        this.directorate = new RegionalDirectorate(code, wording); // Create new instance
        return true;
    }

    /**
     * Add a new agency to the region if it is unique.
     * @param agency The agency to be added.
     * @return true if the agency was added, false if it already exists.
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
     * Remove an agency from the region and its personnel.
     * @param agency The agency to be removed.
     * @return true if the agency was removed, false if it does not exist.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.clearEmployees(); // Clear personnel from the agency
            return true;
        }
        return false;
    }

    /**
     * Calculate the total number of personnel across all agencies in the region.
     * @return Total number of personnel, or 0 if no personnel exist.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieve personnel details from all agencies in the region.
     * @return A map of personnel and their corresponding agency, or null if no personnel exist.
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

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    /**
     * Add a new employee to the agency if unique.
     * @param personnel The personnel to be added.
     * @return true if the employee was added, false if they already exist.
     */
    public boolean addEmployee(Personnel personnel) {
        for (Personnel emp : employees) {
            if (emp.equals(personnel)) {
                return false; // Employee already exists
            }
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Remove an employee from the agency by their ID.
     * @param personnelId The ID of the personnel to be removed.
     * @return true if the employee was removed, false if not found.
     */
    public boolean removeEmployee(String personnelId) {
        return employees.removeIf(emp -> emp.getId().equals(personnelId)); // Assuming Personnel has getId()
    }

    public void clearEmployees() {
        employees.clear(); // Clears all personnel
    }
}

class Personnel {
    private String id; // Assuming a unique ID for personnel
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

    // Override equals and hashCode for proper comparison in collections
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Personnel)) return false;
        Personnel personnel = (Personnel) o;
        return Objects.equals(id, personnel.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
/*=== COMPILE LOG ===
2025-06-30 14:45:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
