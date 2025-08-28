import java.util.*;

/**
 * Represents a region managed by a regional directorate and containing multiple agencies.
 */
 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies = new ArrayList<>();

    /**
     * Adds a new agency to the region if it is unique within the region.
     * @param agency The agency to be added.
     * @return true if the agency was added successfully, false if it already exists.
     */
    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region and ensures all personnel in the agency are removed.
     * @param agency The agency to be removed.
     * @return true if the agency was removed successfully, false if it does not exist.
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            return false;
        }
        agency.getEmployees().clear(); // Remove all personnel in the agency
        agencies.remove(agency);
        return true;
    }

    /**
     * Sets or changes the regional directorate.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return true if the directorate was updated successfully, false if the input is invalid or unchanged.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        if (directorate != null && directorate.getCode().equals(code) && directorate.getWording().equals(wording)) {
            return false;
        }
        this.directorate = new RegionalDirectorate(code, wording);
        return true;
    }

    /**
     * Calculates the total number of personnel across all agencies in the region.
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
     * Retrieves a map of personnel and their respective agencies.
     * @return A map where the key is the personnel and the value is their agency.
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

    // Getters and setters
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    public List<Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }
}

/**
 * Represents a regional directorate with a unique code and wording.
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
 * Represents an agency with a list of employees.
 */
 class Agency {
    private List<Personnel> employees = new ArrayList<>();

    /**
     * Adds a new employee to the agency if they are unique.
     * @param personnel The employee to be added.
     * @return true if the employee was added successfully, false if they already exist.
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees.contains(personnel)) {
            return false;
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Removes an employee from the agency by their ID.
     * @param personnelId The ID of the employee to be removed.
     * @return true if the employee was removed successfully, false if they do not exist.
     */
    public boolean removeEmployee(String personnelId) {
        return employees.removeIf(emp -> emp.getId().equals(personnelId));
    }

    // Getters and setters
    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }
}

/**
 * Represents a personnel with a unique ID and name.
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Personnel personnel = (Personnel) o;
        return Objects.equals(id, personnel.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:35:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
