import java.util.*;

/**
 * Represents a regional directorate with a unique code and wording.
 */
class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Gets the code of the regional directorate.
     * @return The code of the regional directorate.
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the code of the regional directorate.
     * @param code The new code (must not be null or empty).
     * @throws IllegalArgumentException If the code is null or empty.
     */
    public void setCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Code must not be null or empty.");
        }
        this.code = code;
    }

    /**
     * Gets the wording of the regional directorate.
     * @return The wording of the regional directorate.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Sets the wording of the regional directorate.
     * @param wording The new wording (must not be null or empty).
     * @throws IllegalArgumentException If the wording is null or empty.
     */
    public void setWording(String wording) {
        if (wording == null || wording.trim().isEmpty()) {
            throw new IllegalArgumentException("Wording must not be null or empty.");
        }
        this.wording = wording;
    }
}

/**
 * Represents a region managed by a regional directorate and containing multiple agencies.
 */
class Region {
    private RegionalDirectorate directorate;
    private final List<Agency> agencies = new ArrayList<>();

    /**
     * Gets the regional directorate managing this region.
     * @return The regional directorate.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Sets the regional directorate managing this region.
     * @param directorate The new regional directorate.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Changes the regional directorate of the region.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return True if the directorate was successfully changed, false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (directorate != null && code.equals(directorate.getCode()) && wording.equals(directorate.getWording())) {
            return false; // No change needed
        }
        try {
            directorate = new RegionalDirectorate();
            directorate.setCode(code);
            directorate.setWording(wording);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * Gets the list of agencies in the region.
     * @return An unmodifiable list of agencies.
     */
    public List<Agency> getAgencies() {
        return Collections.unmodifiableList(agencies);
    }

    /**
     * Adds a new agency to the region if it is unique.
     * @param agency The agency to add.
     * @return True if the agency was added, false otherwise.
     */
    public boolean addAgency(Agency agency) {
        if (agency == null || agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region and its personnel.
     * @param agency The agency to remove.
     * @return True if the agency was removed, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        if (agency == null || !agencies.contains(agency)) {
            return false;
        }
        agency.getEmployees().clear(); // Remove all personnel in the agency
        agencies.remove(agency);
        return true;
    }

    /**
     * Calculates the total number of personnel in the region.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        return agencies.stream().mapToInt(agency -> agency.getEmployees().size()).sum();
    }

    /**
     * Retrieves a mapping of personnel to their respective agencies.
     * @return A map of personnel to their agencies, or null if no personnel exist.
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
 * Represents an agency with a list of employees.
 */
class Agency {
    private final List<Personnel> employees = new ArrayList<>();

    /**
     * Gets the list of employees in the agency.
     * @return An unmodifiable list of employees.
     */
    public List<Personnel> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    /**
     * Sets the list of employees in the agency.
     * @param employees The new list of employees.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees.clear();
        if (employees != null) {
            this.employees.addAll(employees);
        }
    }

    /**
     * Adds a new employee to the agency if they are unique.
     * @param personnel The employee to add.
     * @return True if the employee was added, false otherwise.
     */
    public boolean addEmployee(Personnel personnel) {
        if (personnel == null || employees.contains(personnel)) {
            return false;
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Removes an employee from the agency by ID.
     * @param personnelId The ID of the employee to remove.
     * @return True if the employee was removed, false otherwise.
     */
    public boolean removeEmployee(String personnelId) {
        return employees.removeIf(employee -> employee.getId().equals(personnelId));
    }
}

/**
 * Represents an individual personnel member.
 */
class Personnel {
    private final String id;
    private final String name;

    /**
     * Constructs a new personnel member.
     * @param id The unique ID of the personnel.
     * @param name The name of the personnel.
     */
    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Gets the ID of the personnel.
     * @return The ID of the personnel.
     */
    public String getId() {
        return id;
    }

    /**
     * Gets the name of the personnel.
     * @return The name of the personnel.
     */
    public String getName() {
        return name;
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
2025-07-02 15:35:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
