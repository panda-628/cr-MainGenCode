import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Represents a regional directorate with code and wording.
 */
 class RegionalDirectorate {
    private String code;
    private String wording;

public RegionalDirectorate() {
    }
    public RegionalDirectorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

    // Getters and setters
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
 * Represents personnel information with unique ID.
 */
 class Personnel {
    private String id;
    private String name;
    private Agency agency;

public Personnel() {
    }
    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and setters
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

/**
 * Represents a local agency within a region.
 */
 class Agency {
    private String code;
    private Region region;
    private Set<Personnel> personnelSet = new HashSet<>();

public Agency() {
    }
    public Agency(String code) {
        this.code = code;
    }

    // Getters and setters
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    public Set<Personnel> getPersonnelSet() {
        return new HashSet<>(personnelSet);
    }

    /**
     * Add personnel to the agency if they don't already exist.
     * 
     * @param personnel The personnel to add
     * @return true if added successfully, false if personnel exists
     */
    public boolean addPersonnel(Personnel personnel) {
        if (personnelSet.contains(personnel)) {
            return false;
        }
        personnelSet.add(personnel);
        personnel.setAgency(this);
        return true;
    }

    /**
     * Remove personnel from the agency if they exist.
     * 
     * @param personnel The personnel to remove
     * @return true if removed successfully, false if not found
     */
    public boolean removePersonnel(Personnel personnel) {
        if (!personnelSet.contains(personnel)) {
            return false;
        }
        personnelSet.remove(personnel);
        personnel.setAgency(null);
        return true;
    }

    /**
     * Remove all personnel from this agency.
     */
    public void removeAllPersonnel() {
        for (Personnel personnel : new HashSet<>(personnelSet)) {
            removePersonnel(personnel);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Agency agency = (Agency) o;
        return Objects.equals(code, agency.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}

/**
 * Represents a geographical region containing agencies.
 */
 class Region {
    private RegionalDirectorate directorate;
    private Set<Agency> agencies = new HashSet<>();

    // Getters and setters
public Region() {
    }
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public Set<Agency> getAgencies() {
        return new HashSet<>(agencies);
    }

    /**
     * Set or change the regional directorate with validation.
     * 
     * @param newDirectorate The new directorate to set
     * @return true if successful, false if invalid or same as current
     */
    public boolean setDirectorate(RegionalDirectorate newDirectorate) {
        // Validate input
        if (newDirectorate == null || 
            newDirectorate.getCode() == null || newDirectorate.getCode().isEmpty() || 
            newDirectorate.getWording() == null || newDirectorate.getWording().isEmpty()) {
            return false;
        }
        
        // Check if identical to current directorate
        if (directorate != null && 
            directorate.getCode().equals(newDirectorate.getCode()) && 
            directorate.getWording().equals(newDirectorate.getWording())) {
            return false;
        }
        
        this.directorate = newDirectorate;
        return true;
    }

    /**
     * Add an agency to the region if it doesn't already exist.
     * 
     * @param agency The agency to add
     * @return true if added successfully, false if agency exists
     */
    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Remove an agency from the region and clear its personnel.
     * 
     * @param agency The agency to remove
     * @return true if removed successfully, false if not found
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            return false;
        }
        agencies.remove(agency);
        agency.removeAllPersonnel();
        agency.setRegion(null);
        return true;
    }

    /**
     * Calculate total personnel in the region.
     * 
     * @return Total number of personnel across all agencies
     */
    public int calculateTotalPersonnel() {
        return agencies.stream()
                       .mapToInt(agency -> agency.getPersonnelSet().size())
                       .sum();
    }

    /**
     * Retrieve personnel details across all agencies in the region.
     * 
     * @return List of personnel details, or null if no personnel exists
     */
    public List<PersonnelDetail> listPersonnelDetails() {
        List<PersonnelDetail> details = new ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getPersonnelSet()) {
                details.add(new PersonnelDetail(personnel, agency));
            }
        }
        return details.isEmpty() ? null : details;
    }
}

/**
 * Helper class to store personnel and their associated agency.
 */
 class PersonnelDetail {
    private Personnel personnel;
    private Agency agency;

public PersonnelDetail() {
    }
    public PersonnelDetail(Personnel personnel, Agency agency) {
        this.personnel = personnel;
        this.agency = agency;
    }

    // Getters
    public Personnel getPersonnel() {
        return personnel;
    }

    public Agency getAgency() {
        return agency;
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:05:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
