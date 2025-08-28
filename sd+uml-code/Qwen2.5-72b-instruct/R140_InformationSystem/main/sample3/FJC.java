import java.util.*;

/**
 * Represents a region with a regional directorate and multiple agencies.
 */
 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies = new ArrayList<>();

    /**
     * Retrieves the regional directorate.
     * @return The current regional directorate.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Sets the regional directorate.
     * @param directorate The new regional directorate.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Adds a new agency to the region.
     * @param agency The agency to be added.
     * @return True if the agency was successfully added, false if it already exists.
     */
    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false; // Agency already exists
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region.
     * @param agency The agency to be removed.
     * @return True if the agency was successfully removed, false if it does not exist.
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            return false; // Agency does not exist
        }
        agencies.remove(agency);
        agency.setEmployees(new ArrayList<>()); // Clear employees
        return true;
    }

    /**
     * Changes the regional directorate.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return True if the directorate was successfully updated, false otherwise.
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
     * Calculates the total number of personnel in the region.
     * @return The total number of personnel across all agencies.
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
     * @return A map of personnel and their agencies, or null if there are no personnel.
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
     * Retrieves the list of agencies in the region.
     * @return The list of agencies.
     */
    public List<Agency> getAgencies() {
        return agencies;
    }

    /**
     * Sets the list of agencies in the region.
     * @param agencies The new list of agencies.
     */
    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }
}

/**
 * Represents a regional directorate with a code and wording.
 */
 class RegionalDirectorate {
    private String code;
    private String wording;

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
 * Represents an agency with a list of employees.
 */
 class Agency {
    private List<Personnel> employees = new ArrayList<>();

    /**
     * Adds a new employee to the agency.
     * @param personnel The employee to be added.
     * @return True if the employee was successfully added, false if they already exist.
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees.contains(personnel)) {
            return false; // Employee already exists
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Removes an employee from the agency by ID.
     * @param personnelId The ID of the employee to be removed.
     * @return True if the employee was successfully removed, false if they do not exist.
     */
    public boolean removeEmployee(String personnelId) {
        return employees.removeIf(emp -> emp.getId().equals(personnelId));
    }

    /**
     * Retrieves the list of employees in the agency.
     * @return The list of employees.
     */
    public List<Personnel> getEmployees() {
        return employees;
    }

    /**
     * Sets the list of employees in the agency.
     * @param employees The new list of employees.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }
}

/**
 * Represents personnel with an ID and name.
 */
 class Personnel {
    private String id;
    private String name;

    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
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
     * @param id The new ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Retrieves the name of the personnel.
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the personnel.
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
        return Objects.equals(id, personnel.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:35:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
