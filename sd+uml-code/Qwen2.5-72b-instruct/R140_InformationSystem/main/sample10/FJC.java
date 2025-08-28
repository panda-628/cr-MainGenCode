import java.util.*;

/**
 * Represents a region with a regional directorate and a list of agencies.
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
     * @param directorate The new regional directorate to set.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Change the regional directorate.
     * @param code The new code for the regional directorate.
     * @param wording The new wording for the regional directorate.
     * @return True if the directorate was successfully changed, false otherwise.
     * @throws IllegalArgumentException If the code or wording is invalid.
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
     * Add a new agency to the region.
     * @param agency The agency to add.
     * @return True if the agency was successfully added, false if it already exists.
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
     * @return True if the agency was successfully removed, false if it does not exist.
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

    /**
     * Get the list of agencies in the region.
     * @return An unmodifiable list of agencies.
     */
    public List<Agency> getAgencies() {
        return Collections.unmodifiableList(agencies);
    }

    /**
     * Set the list of agencies in the region.
     * @param agencies The new list of agencies to set.
     */
    public void setAgencies(List<Agency> agencies) {
        this.agencies.clear();
        for (Agency agency : agencies) {
            addAgency(agency); // Ensure bidirectional relationship
        }
    }
}

/**
 * Represents a regional directorate with a code and wording.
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
     * Get the code of the regional directorate.
     * @return The code.
     */
    public String getCode() {
        return code;
    }

    /**
     * Set the code of the regional directorate.
     * @param code The new code to set.
     */
    public void setCode(String code) {
        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("Code must not be null or empty.");
        }
        this.code = code;
    }

    /**
     * Get the wording of the regional directorate.
     * @return The wording.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Set the wording of the regional directorate.
     * @param wording The new wording to set.
     */
    public void setWording(String wording) {
        if (wording == null || wording.isEmpty()) {
            throw new IllegalArgumentException("Wording must not be null or empty.");
        }
        this.wording = wording;
    }
}

/**
 * Represents a local agency with a list of employees.
 */
 class Agency {
    private final List<Personnel> employees = new ArrayList<>();
    private Region region;

    /**
     * Add a new employee to the agency.
     * @param personnel The employee to add.
     * @return True if the employee was successfully added, false if they already exist.
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees.stream().anyMatch(e -> e.equals(personnel))) {
            return false; // Employee already exists
        }
        employees.add(personnel);
        personnel.setAgency(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Remove an employee from the agency.
     * @param personnelId The ID of the employee to remove.
     * @return True if the employee was successfully removed, false if they do not exist.
     */
    public boolean removeEmployee(String personnelId) {
        Personnel toRemove = employees.stream()
                .filter(e -> e.getId().equals(personnelId))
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
     * @param employees The new list of employees to set.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees.clear();
        for (Personnel personnel : employees) {
            addEmployee(personnel); // Ensure bidirectional relationship
        }
    }

    /**
     * Get the region to which the agency belongs.
     * @return The region.
     */
    public Region getRegion() {
        return region;
    }

    /**
     * Set the region to which the agency belongs.
     * @param region The new region to set.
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
    private Agency agency;

    public Personnel(String id, String name) {
        if (id == null || id.isEmpty() || name == null || name.isEmpty()) {
            throw new IllegalArgumentException("ID and name must not be null or empty.");
        }
        this.id = id;
        this.name = name;
    }

    /**
     * Get the ID of the employee.
     * @return The ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Get the name of the employee.
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the employee.
     * @param name The new name to set.
     */
    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name must not be null or empty.");
        }
        this.name = name;
    }

    /**
     * Get the agency to which the employee belongs.
     * @return The agency.
     */
    public Agency getAgency() {
        return agency;
    }

    /**
     * Set the agency to which the employee belongs.
     * @param agency The new agency to set.
     */
    public void setAgency(Agency agency) {
        this.agency = agency;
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
2025-07-02 15:35:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
