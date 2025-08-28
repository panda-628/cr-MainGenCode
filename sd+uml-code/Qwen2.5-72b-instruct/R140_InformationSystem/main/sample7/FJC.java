import java.util.*;

/**
 * Represents a region managed by a regional directorate and containing multiple agencies.
 */
 class Region {
    private RegionalDirectorate directorate;
    private final List<Agency> agencies = new ArrayList<>();

    /**
     * Get the regional directorate of this region.
     * @return The current regional directorate.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Set the regional directorate of this region.
     * @param directorate The new regional directorate.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Change the regional directorate of this region.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return True if the directorate was successfully changed, false otherwise.
     * @throws IllegalArgumentException If the code or wording is null/empty or identical to the current values.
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
     * Add a new agency to this region.
     * @param agency The agency to add.
     * @return True if the agency was added successfully, false if it already exists.
     */
    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        agency.setRegion(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Remove an agency from this region.
     * @param agency The agency to remove.
     * @return True if the agency was removed successfully, false if it does not exist.
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            return false;
        }
        agencies.remove(agency);
        agency.setRegion(null); // Break bidirectional relationship
        return true;
    }

    /**
     * Calculate the total number of personnel across all agencies in this region.
     * @return The total number of personnel in the region.
     */
    public int calculateTotalPersonnel() {
        return agencies.stream()
                .mapToInt(agency -> agency.getEmployees().size())
                .sum();
    }

    /**
     * Retrieve a map of personnel and their respective agencies in this region.
     * @return A map of personnel to their agencies, or null if there is no personnel.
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

    /**
     * Get the list of agencies in this region.
     * @return An unmodifiable list of agencies.
     */
    public List<Agency> getAgencies() {
        return Collections.unmodifiableList(agencies);
    }

    /**
     * Set the list of agencies in this region.
     * @param agencies The new list of agencies.
     */
    public void setAgencies(List<Agency> agencies) {
        this.agencies.clear();
        for (Agency agency : agencies) {
            addAgency(agency);
        }
    }
}

/**
 * Represents a regional directorate managing a region.
 */
 class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Constructor for RegionalDirectorate.
     * @param code The unique code of the directorate.
     * @param wording The description of the directorate.
     */
    public RegionalDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            throw new IllegalArgumentException("Code and wording must not be null or empty.");
        }
        this.code = code;
        this.wording = wording;
    }

    /**
     * Get the code of the directorate.
     * @return The code.
     */
    public String getCode() {
        return code;
    }

    /**
     * Set the code of the directorate.
     * @param code The new code.
     */
    public void setCode(String code) {
        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("Code must not be null or empty.");
        }
        this.code = code;
    }

    /**
     * Get the wording of the directorate.
     * @return The wording.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Set the wording of the directorate.
     * @param wording The new wording.
     */
    public void setWording(String wording) {
        if (wording == null || wording.isEmpty()) {
            throw new IllegalArgumentException("Wording must not be null or empty.");
        }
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
     * Add a new employee to this agency.
     * @param personnel The employee to add.
     * @return True if the employee was added successfully, false if they already exist.
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees.contains(personnel)) {
            return false;
        }
        employees.add(personnel);
        personnel.setAgency(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Remove an employee from this agency.
     * @param personnelId The ID of the employee to remove.
     * @return True if the employee was removed successfully, false if they do not exist.
     */
    public boolean removeEmployee(String personnelId) {
        Personnel toRemove = employees.stream()
                .filter(p -> p.getId().equals(personnelId))
                .findFirst()
                .orElse(null);
        if (toRemove == null) {
            return false;
        }
        employees.remove(toRemove);
        toRemove.setAgency(null); // Break bidirectional relationship
        return true;
    }

    /**
     * Get the list of employees in this agency.
     * @return An unmodifiable list of employees.
     */
    public List<Personnel> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    /**
     * Set the list of employees in this agency.
     * @param employees The new list of employees.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees.clear();
        for (Personnel personnel : employees) {
            addEmployee(personnel);
        }
    }

    /**
     * Get the region this agency belongs to.
     * @return The region.
     */
    public Region getRegion() {
        return region;
    }

    /**
     * Set the region this agency belongs to.
     * @param region The new region.
     */
    public void setRegion(Region region) {
        this.region = region;
    }
}

/**
 * Represents a personnel member working in an agency.
 */
 class Personnel {
    private final String id;
    private final String name;
    private Agency agency;

    /**
     * Constructor for Personnel.
     * @param id The unique ID of the personnel.
     * @param name The name of the personnel.
     */
    public Personnel(String id, String name) {
        if (id == null || id.isEmpty() || name == null || name.isEmpty()) {
            throw new IllegalArgumentException("ID and name must not be null or empty.");
        }
        this.id = id;
        this.name = name;
    }

    /**
     * Get the ID of the personnel.
     * @return The ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Get the name of the personnel.
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Get the agency this personnel belongs to.
     * @return The agency.
     */
    public Agency getAgency() {
        return agency;
    }

    /**
     * Set the agency this personnel belongs to.
     * @param agency The new agency.
     */
    public void setAgency(Agency agency) {
        this.agency = agency;
    }

    /**
     * Override equals to compare personnel by ID.
     * @param o The object to compare.
     * @return True if the objects are equal, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Personnel personnel = (Personnel) o;
        return id.equals(personnel.id);
    }

    /**
     * Override hashCode to use personnel ID.
     * @return The hash code.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:35:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
