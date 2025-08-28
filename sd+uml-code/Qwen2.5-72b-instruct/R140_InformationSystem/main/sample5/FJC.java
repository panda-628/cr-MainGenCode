import java.util.*;

/**
 * Represents a region managed by a regional directorate and containing multiple agencies.
 */
 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies = new ArrayList<>();

    /**
     * Retrieves the regional directorate managing this region.
     * @return The regional directorate.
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
     * Changes the regional directorate of the region.
     * @param code New code for the directorate.
     * @param wording New wording for the directorate.
     * @return True if the directorate was successfully changed, false otherwise.
     * @throws IllegalArgumentException if the code or wording is invalid.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            throw new IllegalArgumentException("Code and wording must not be null or empty.");
        }
        if (directorate != null && directorate.getCode().equals(code) && directorate.getWording().equals(wording)) {
            return false; // No change needed
        }
        directorate = new RegionalDirectorate(code, wording);
        return true;
    }

    /**
     * Retrieves the list of agencies in this region.
     * @return The list of agencies.
     */
    public List<Agency> getAgencies() {
        return Collections.unmodifiableList(agencies);
    }

    /**
     * Sets the list of agencies for this region.
     * @param agencies The list of agencies to set.
     */
    public void setAgencies(List<Agency> agencies) {
        this.agencies = new ArrayList<>(agencies);
    }

    /**
     * Adds a new agency to the region.
     * @param agency The agency to add.
     * @return True if the agency was added successfully, false if it already exists.
     */
    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region.
     * @param agency The agency to remove.
     * @return True if the agency was removed successfully, false if it does not exist.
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
     * Calculates the total number of personnel across all agencies in the region.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        return agencies.stream().mapToInt(agency -> agency.getEmployees().size()).sum();
    }

    /**
     * Retrieves a map of personnel and their respective agencies in the region.
     * @return A map of personnel to their agencies, or null if there are no personnel.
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
 * Represents a regional directorate with a unique code and wording.
 */
 class RegionalDirectorate {
    private String code;
    private String wording;

    public RegionalDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            throw new IllegalArgumentException("Code and wording must not be null or empty.");
        }
        this.code = code;
        this.wording = wording;
    }

    /**
     * Retrieves the code of the regional directorate.
     * @return The code.
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the code of the regional directorate.
     * @param code The code to set.
     */
    public void setCode(String code) {
        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("Code must not be null or empty.");
        }
        this.code = code;
    }

    /**
     * Retrieves the wording of the regional directorate.
     * @return The wording.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Sets the wording of the regional directorate.
     * @param wording The wording to set.
     */
    public void setWording(String wording) {
        if (wording == null || wording.isEmpty()) {
            throw new IllegalArgumentException("Wording must not be null or empty.");
        }
        this.wording = wording;
    }
}

/**
 * Represents an agency with a list of employees.
 */
 class Agency {
    private List<Personnel> employees = new ArrayList<>();

    /**
     * Retrieves the list of employees in the agency.
     * @return The list of employees.
     */
    public List<Personnel> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    /**
     * Sets the list of employees for the agency.
     * @param employees The list of employees to set.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees = new ArrayList<>(employees);
    }

    /**
     * Adds a new employee to the agency.
     * @param personnel The employee to add.
     * @return True if the employee was added successfully, false if they already exist.
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees.contains(personnel)) {
            return false;
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Removes an employee from the agency by ID.
     * @param personnelId The ID of the employee to remove.
     * @return True if the employee was removed successfully, false if they do not exist.
     */
    public boolean removeEmployee(String personnelId) {
        return employees.removeIf(employee -> employee.getId().equals(personnelId));
    }
}

/**
 * Represents a personnel member with a unique ID.
 */
 class Personnel {
    private String id;

    public Personnel(String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("ID must not be null or empty.");
        }
        this.id = id;
    }

    /**
     * Retrieves the ID of the personnel.
     * @return The ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the personnel.
     * @param id The ID to set.
     */
    public void setId(String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("ID must not be null or empty.");
        }
        this.id = id;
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
2025-07-02 15:34:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
