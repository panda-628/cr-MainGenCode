import java.util.*;

/**
 * Represents a region managed by a regional directorate and containing multiple agencies.
 */
 class Region {
    private RegionalDirectorate directorate;
    private final List<Agency> agencies = new ArrayList<>();

    /**
     * Retrieves the regional directorate.
     * @return The regional directorate associated with this region.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Sets the regional directorate for this region.
     * @param directorate The regional directorate to set.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Changes the regional directorate if the new code and wording are valid and different.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return True if the directorate was successfully changed, false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (directorate == null || !directorate.getCode().equals(code) || !directorate.getWording().equals(wording)) {
            if (code != null && !code.isEmpty() && wording != null && !wording.isEmpty()) {
                directorate = new RegionalDirectorate(code, wording);
                return true;
            }
        }
        return false;
    }

    /**
     * Retrieves the list of agencies in this region.
     * @return A list of agencies.
     */
    public List<Agency> getAgencies() {
        return new ArrayList<>(agencies); // Return a copy to prevent external modification
    }

    /**
     * Adds a new agency to the region if it is unique.
     * @param agency The agency to add.
     * @return True if the agency was added successfully, false otherwise.
     */
    public boolean addAgency(Agency agency) {
        if (agency != null && !agencies.contains(agency)) {
            agencies.add(agency);
            agency.setRegion(this); // Maintain bidirectional relationship
            return true;
        }
        return false;
    }

    /**
     * Removes an agency from the region and clears its personnel.
     * @param agency The agency to remove.
     * @return True if the agency was removed successfully, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        if (agency != null && agencies.remove(agency)) {
            agency.clearEmployees(); // Clear all personnel in the agency
            agency.setRegion(null); // Break bidirectional relationship
            return true;
        }
        return false;
    }

    /**
     * Calculates the total number of personnel across all agencies in the region.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        return agencies.stream().mapToInt(agency -> agency.getEmployees().size()).sum();
    }

    /**
     * Retrieves a map of personnel and their respective agencies in the region.
     * @return A map where keys are personnel and values are their respective agencies.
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
 * Represents the regional directorate managing a region.
 */
 class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Constructs a new regional directorate.
     * @param code The unique code for the directorate.
     * @param wording The description of the directorate.
     */
    public RegionalDirectorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

    /**
     * Retrieves the code of the directorate.
     * @return The code.
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the code of the directorate.
     * @param code The new code.
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Retrieves the wording of the directorate.
     * @return The wording.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Sets the wording of the directorate.
     * @param wording The new wording.
     */
    public void setWording(String wording) {
        this.wording = wording;
    }
}

/**
 * Represents an agency within a region.
 */
 class Agency {
    private final List<Personnel> employees = new ArrayList<>();
    private Region region;

    /**
     * Adds a new employee to the agency if they are unique.
     * @param personnel The employee to add.
     * @return True if the employee was added successfully, false otherwise.
     */
    public boolean addEmployee(Personnel personnel) {
        if (personnel != null && !employees.contains(personnel)) {
            employees.add(personnel);
            return true;
        }
        return false;
    }

    /**
     * Removes an employee from the agency by ID.
     * @param personnelId The ID of the employee to remove.
     * @return True if the employee was removed successfully, false otherwise.
     */
    public boolean removeEmployee(String personnelId) {
        return employees.removeIf(emp -> emp.getId().equals(personnelId));
    }

    /**
     * Retrieves the list of employees in the agency.
     * @return A list of employees.
     */
    public List<Personnel> getEmployees() {
        return new ArrayList<>(employees); // Return a copy to prevent external modification
    }

    /**
     * Sets the list of employees in the agency.
     * @param employees The list of employees to set.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees.clear();
        if (employees != null) {
            this.employees.addAll(employees);
        }
    }

    /**
     * Clears all employees from the agency.
     */
    public void clearEmployees() {
        employees.clear();
    }

    /**
     * Retrieves the region to which the agency belongs.
     * @return The region.
     */
    public Region getRegion() {
        return region;
    }

    /**
     * Sets the region to which the agency belongs.
     * @param region The region to set.
     */
    public void setRegion(Region region) {
        this.region = region;
    }
}

/**
 * Represents an individual employee.
 */
 class Personnel {
    private final String id;
    private String name;

    /**
     * Constructs a new personnel object.
     * @param id The unique ID of the employee.
     * @param name The name of the employee.
     */
    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Retrieves the ID of the employee.
     * @return The ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Retrieves the name of the employee.
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the employee.
     * @param name The new name.
     */
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Personnel personnel = (Personnel) o;
        return id.equals(personnel.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:35:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
