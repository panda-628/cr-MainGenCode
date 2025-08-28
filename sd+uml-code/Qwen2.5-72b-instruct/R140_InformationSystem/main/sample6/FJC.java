import java.util.*;

/**
 * Represents a region containing agencies and managed by a regional directorate.
 */
 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    public Region() {
        this.agencies = new ArrayList<>();
    }

    /**
     * Get the regional directorate.
     * @return The regional directorate.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Set the regional directorate.
     * @param directorate The regional directorate to set.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Change the regional directorate if the new code and wording are valid and different.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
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
     * Add an agency to the region if it is unique.
     * @param agency The agency to add.
     * @return True if the agency was added successfully, false otherwise.
     */
    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false; // Agency already exists
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Remove an agency from the region and its personnel.
     * @param agency The agency to remove.
     * @return True if the agency was removed successfully, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            return false; // Agency does not exist
        }
        agency.getEmployees().clear(); // Remove all personnel in the agency
        agencies.remove(agency);
        return true;
    }

    /**
     * Calculate the total number of personnel across all agencies in the region.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieve a map of personnel and their respective agencies.
     * @return A map of personnel and their agencies, or null if no personnel exist.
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
     * @return The list of agencies.
     */
    public List<Agency> getAgencies() {
        return agencies;
    }

    /**
     * Set the list of agencies in the region.
     * @param agencies The list of agencies to set.
     */
    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }
}

/**
 * Represents the regional directorate with a unique code and wording.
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
     * @param code The code to set.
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
 * Represents an agency containing personnel.
 */
 class Agency {
    private List<Personnel> employees;

    public Agency() {
        this.employees = new ArrayList<>();
    }

    /**
     * Add personnel to the agency if they are unique.
     * @param personnel The personnel to add.
     * @return True if the personnel was added successfully, false otherwise.
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees.contains(personnel)) {
            return false; // Personnel already exists
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Remove personnel from the agency.
     * @param personnelId The ID of the personnel to remove.
     * @return True if the personnel was removed successfully, false otherwise.
     */
    public boolean removeEmployee(String personnelId) {
        return employees.removeIf(p -> p.getId().equals(personnelId));
    }

    /**
     * Get the list of personnel in the agency.
     * @return The list of personnel.
     */
    public List<Personnel> getEmployees() {
        return employees;
    }

    /**
     * Set the list of personnel in the agency.
     * @param employees The list of personnel to set.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }
}

/**
 * Represents individual personnel with a unique ID and name.
 */
 class Personnel {
    private String id;
    private String name;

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
     * Set the ID of the personnel.
     * @param id The ID to set.
     */
    public void setId(String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("ID must not be null or empty.");
        }
        this.id = id;
    }

    /**
     * Get the name of the personnel.
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the personnel.
     * @param name The name to set.
     */
    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name must not be null or empty.");
        }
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
2025-07-02 15:35:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
