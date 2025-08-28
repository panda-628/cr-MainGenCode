import java.util.*;

/**
 * Represents a Region in the system.
 */
 class Region {
    private RegionalDirectorate directorate;
    private final List<Agency> agencies = new ArrayList<>();

    /**
     * Adds a new agency to the region.
     * @param agency The agency to be added.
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
     * Removes an agency from the region.
     * @param agency The agency to be removed.
     * @return True if the agency was removed successfully, false if it does not exist.
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            return false;
        }
        agencies.remove(agency);
        agency.setRegion(null); // Break bidirectional relationship
        agency.getEmployees().clear(); // Remove all personnel
        return true;
    }

    /**
     * Changes the regional directorate.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return True if the directorate was changed successfully, false if validation fails.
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
     * Calculates the total number of personnel in the region.
     * @return The total number of personnel across all agencies.
     */
    public int calculateTotalPersonnel() {
        return agencies.stream()
                .mapToInt(agency -> agency.getEmployees().size())
                .sum();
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

    // Getters and Setters
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    public List<Agency> getAgencies() {
        return agencies;
    }
}

/**
 * Represents a Regional Directorate.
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
 * Represents an Agency within a region.
 */
 class Agency {
    private Region region;
    private final List<Personnel> employees = new ArrayList<>();

    /**
     * Adds a new employee to the agency.
     * @param personnel The personnel to be added.
     * @return True if the personnel was added successfully, false if they already exist.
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
     * Removes an employee from the agency.
     * @param personnelId The ID of the personnel to be removed.
     * @return True if the personnel was removed successfully, false if they do not exist.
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

    // Getters and Setters
    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    public List<Personnel> getEmployees() {
        return employees;
    }
}

/**
 * Represents Personnel working in an agency.
 */
 class Personnel {
    private String id;
    private String name;
    private Agency agency;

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

    public Agency getAgency() {
        return agency;
    }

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
2025-07-02 15:35:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
