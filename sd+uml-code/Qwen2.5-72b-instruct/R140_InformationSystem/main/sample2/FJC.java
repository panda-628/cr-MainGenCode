import java.util.*;

/**
 * Represents a region managed by a regional directorate and containing multiple agencies.
 */
 class Region {
    private RegionalDirectorate directorate;
    private final List<Agency> agencies = new ArrayList<>();

    /**
     * Get the regional directorate.
     * @return The current regional directorate.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Set the regional directorate.
     * @param directorate The new regional directorate.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Change the regional directorate.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return True if the directorate was changed successfully, false otherwise.
     * @throws IllegalArgumentException If the code or wording is null or empty.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            throw new IllegalArgumentException("Code and wording must not be null or empty.");
        }
        if (directorate != null && directorate.getCode().equals(code) && directorate.getWording().equals(wording)) {
            return false; // No change needed
        }
        this.directorate = new RegionalDirectorate(code, wording);
        return true;
    }

    /**
     * Get the list of agencies in the region.
     * @return An unmodifiable list of agencies.
     */
    public List<Agency> getAgencies() {
        return Collections.unmodifiableList(agencies);
    }

    /**
     * Add a new agency to the region.
     * @param agency The agency to add.
     * @return True if the agency was added successfully, false if it already exists.
     */
    public boolean addAgency(Agency agency) {
        if (agencies.stream().anyMatch(a -> a.equals(agency))) {
            return false; // Agency already exists
        }
        agencies.add(agency);
        agency.setRegion(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Remove an agency from the region.
     * @param agency The agency to remove.
     * @return True if the agency was removed successfully, false if it does not exist.
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            return false; // Agency does not exist
        }
        agencies.remove(agency);
        agency.setRegion(null); // Break bidirectional relationship
        return true;
    }

    /**
     * Calculate the total number of personnel in the region.
     * @return The total number of personnel across all agencies.
     */
    public int calculateTotalPersonnel() {
        return agencies.stream().mapToInt(a -> a.getEmployees().size()).sum();
    }

    /**
     * Retrieve personnel details in the region.
     * @return A map of personnel to their respective agencies, or null if no personnel exist.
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

    /**
     * Constructor for RegionalDirectorate.
     * @param code The unique code for the directorate.
     * @param wording The wording for the directorate.
     */
    public RegionalDirectorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

    /**
     * Get the code of the directorate.
     * @return The code of the directorate.
     */
    public String getCode() {
        return code;
    }

    /**
     * Set the code of the directorate.
     * @param code The new code for the directorate.
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Get the wording of the directorate.
     * @return The wording of the directorate.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Set the wording of the directorate.
     * @param wording The new wording for the directorate.
     */
    public void setWording(String wording) {
        this.wording = wording;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RegionalDirectorate that = (RegionalDirectorate) o;
        return Objects.equals(code, that.code) && Objects.equals(wording, that.wording);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, wording);
    }
}

/**
 * Represents a local agency with a list of personnel.
 */
 class Agency {
    private Region region;
    private final List<Personnel> employees = new ArrayList<>();

    /**
     * Add a new employee to the agency.
     * @param personnel The employee to add.
     * @return True if the employee was added successfully, false if they already exist.
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees.contains(personnel)) {
            return false; // Employee already exists
        }
        employees.add(personnel);
        personnel.setAgency(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Remove an employee from the agency.
     * @param personnelId The ID of the employee to remove.
     * @return True if the employee was removed successfully, false if they do not exist.
     */
    public boolean removeEmployee(String personnelId) {
        Personnel toRemove = employees.stream()
                .filter(p -> p.getId().equals(personnelId))
                .findFirst()
                .orElse(null);
        if (toRemove == null) {
            return false; // Employee does not exist
        }
        employees.remove(toRemove);
        toRemove.setAgency(null); // Break bidirectional relationship
        return true;
    }

    /**
     * Get the list of employees in the agency.
     * @return An unmodifiable list of employees.
     */
    public List<Personnel> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    /**
     * Set the list of employees in the agency.
     * @param employees The new list of employees.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees.clear();
        this.employees.addAll(employees);
        employees.forEach(e -> e.setAgency(this)); // Maintain bidirectional relationship
    }

    /**
     * Get the region to which the agency belongs.
     * @return The region of the agency.
     */
    public Region getRegion() {
        return region;
    }

    /**
     * Set the region to which the agency belongs.
     * @param region The new region for the agency.
     */
    public void setRegion(Region region) {
        this.region = region;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Agency agency = (Agency) o;
        return Objects.equals(region, agency.region);
    }

    @Override
    public int hashCode() {
        return Objects.hash(region);
    }
}

/**
 * Represents an individual employee.
 */
 class Personnel {
    private String id;
    private String name;
    private Agency agency;

    /**
     * Constructor for Personnel.
     * @param id The unique ID of the employee.
     * @param name The name of the employee.
     */
    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Get the ID of the employee.
     * @return The ID of the employee.
     */
    public String getId() {
        return id;
    }

    /**
     * Set the ID of the employee.
     * @param id The new ID for the employee.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Get the name of the employee.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the employee.
     * @param name The new name for the employee.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the agency to which the employee belongs.
     * @return The agency of the employee.
     */
    public Agency getAgency() {
        return agency;
    }

    /**
     * Set the agency to which the employee belongs.
     * @param agency The new agency for the employee.
     */
    public void setAgency(Agency agency) {
        this.agency = agency;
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
2025-07-02 15:35:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
