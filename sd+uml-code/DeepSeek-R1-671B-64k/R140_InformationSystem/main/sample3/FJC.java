import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies = new ArrayList<>();

    /**
     * Adds an agency to the region if it does not already exist.
     * Maintains bidirectional relationship by setting the agency's region.
     * @param agency The agency to add
     * @return true if the agency was added successfully, false if already present
     */
    public boolean addAgency(Agency agency) {
        if (agency == null || agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Removes an agency from the region and clears its personnel.
     * Maintains bidirectional relationship by resetting the agency's region.
     * @param agency The agency to remove
     * @return true if the agency was removed successfully, false if not found
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.clearEmployees();
            agency.setRegion(null);
            return true;
        }
        return false;
    }

    /**
     * Changes the regional directorate after validating the new code and wording.
     * @param code New directorate code (non-empty)
     * @param wording New directorate wording (non-empty)
     * @return true if directorate was changed, false for invalid input or no change
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        if (directorate != null && directorate.getCode().equals(code) && directorate.getWording().equals(wording)) {
            return false;
        }
        RegionalDirectorate newDirectorate = new RegionalDirectorate();
        newDirectorate.setCode(code);
        newDirectorate.setWording(wording);
        this.directorate = newDirectorate;
        return true;
    }

    /**
     * Calculates the total number of personnel across all agencies in the region.
     * @return Total personnel count; 0 if region has no agencies or personnel
     */
    public int calculateTotalPersonnel() {
        return agencies.stream().mapToInt(a -> a.getEmployees().size()).sum();
    }

    /**
     * Retrieves a map of all personnel to their respective agencies in the region.
     * @return Map of personnel-agency pairs; null if no personnel exists
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> details = new HashMap<>();
        agencies.forEach(agency -> 
            agency.getEmployees().forEach(personnel -> 
                details.put(personnel, agency)));
        return details.isEmpty() ? null : details;
    }

    // Standard getters and setters
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    public List<Agency> getAgencies() {
        return new ArrayList<>(agencies);
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = new ArrayList<>(agencies);
    }
}

 class RegionalDirectorate {
    private String code;
    private String wording;

    // Standard getters and setters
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

 class Agency {
    private Region region;
    private List<Personnel> employees = new ArrayList<>();

    /**
     * Adds a personnel to the agency if their ID is unique.
     * @param personnel The personnel to add
     * @return true if added successfully, false for duplicate or invalid personnel
     */
    public boolean addEmployee(Personnel personnel) {
        if (personnel == null || personnel.getId() == null || 
            employees.stream().anyMatch(p -> p.getId().equals(personnel.getId()))) {
            return false;
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Removes a personnel from the agency by their ID.
     * @param personnelId The ID of the personnel to remove
     * @return true if removed successfully, false if not found
     */
    public boolean removeEmployee(String personnelId) {
        return employees.removeIf(p -> p.getId().equals(personnelId));
    }

    /**
     * Clears all personnel from the agency.
     */
    public void clearEmployees() {
        employees.clear();
    }

    // Standard getters and setters
    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    public List<Personnel> getEmployees() {
        return new ArrayList<>(employees);
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = new ArrayList<>(employees);
    }
}

 class Personnel {
    private String id;

    /**
     * Gets the unique identifier of the personnel.
     * @return The personnel's ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the personnel.
     * @param id The new ID (non-null)
     */
    public void setId(String id) {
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
2025-06-27 13:04:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
