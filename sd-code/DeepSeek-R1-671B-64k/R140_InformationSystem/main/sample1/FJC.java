import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Represents a regional directorate managing agencies
 */
 class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Constructs a RegionalDirectorate with code and wording
     * @param code Unique identifier for directorate
     * @param wording Descriptive name of directorate
     */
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
 * Represents an agency within a region
 */
 class Agency {
    private String agencyId;
    private Region region;
    private Set<Personnel> personnelSet = new HashSet<>();

    /**
     * Constructs an Agency with unique identifier
     * @param agencyId Unique identifier for the agency
     */
public Agency() {
    }
    public Agency(String agencyId) {
        this.agencyId = agencyId;
    }

    // Getters and setters
    public String getAgencyId() {
        return agencyId;
    }

    public void setAgencyId(String agencyId) {
        this.agencyId = agencyId;
    }

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    public Set<Personnel> getPersonnelSet() {
        return personnelSet;
    }

    /**
     * Add personnel to the agency
     * @param personnel The personnel to add
     * @return true if added successfully, false if personnel already exists in agency
     */
    public boolean addPersonnel(Personnel personnel) {
        if (personnelSet.contains(personnel)) {
            return false;
        }
        
        // Handle if personnel belongs to another agency
        if (personnel.getAgency() != null) {
            personnel.getAgency().removePersonnel(personnel);
        }
        
        personnelSet.add(personnel);
        personnel.setAgency(this);
        return true;
    }

    /**
     * Remove personnel from the agency
     * @param personnel The personnel to remove
     * @return true if removed successfully, false if personnel not found in agency
     */
    public boolean removePersonnel(Personnel personnel) {
        if (!personnelSet.contains(personnel)) {
            return false;
        }
        personnelSet.remove(personnel);
        personnel.setAgency(null);
        return true;
    }
}

/**
 * Represents personnel working in an agency
 */
 class Personnel {
    private String personnelId;
    private Agency agency;

    /**
     * Constructs Personnel with unique identifier
     * @param personnelId Unique identifier for personnel
     */
public Personnel() {
    }
    public Personnel(String personnelId) {
        this.personnelId = personnelId;
    }

    // Getters and setters
    public String getPersonnelId() {
        return personnelId;
    }

    public void setPersonnelId(String personnelId) {
        this.personnelId = personnelId;
    }

    public Agency getAgency() {
        return agency;
    }

    public void setAgency(Agency agency) {
        this.agency = agency;
    }

    // Equals/hashCode based on personnelId
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Personnel personnel = (Personnel) o;
        return Objects.equals(personnelId, personnel.personnelId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(personnelId);
    }
}

/**
 * Represents a region containing agencies and personnel
 */
 class Region {
    private RegionalDirectorate regionalDirectorate;
    private Set<Agency> agencies = new HashSet<>();

    /**
     * Add a new agency to the region
     * @param agency The agency to add
     * @return true if added successfully, false if agency already exists in region
     */
public Region() {
    }
    public boolean addAgency(Agency agency) {
        // Check for unique agencyId in region
        for (Agency a : agencies) {
            if (a.getAgencyId().equals(agency.getAgencyId())) {
                return false;
            }
        }
        
        // Ensure agency doesn't belong to another region
        if (agency.getRegion() != null) {
            return false;
        }
        
        agencies.add(agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Remove an agency from the region and all its personnel
     * @param agency The agency to remove
     * @return true if removed successfully, false if agency not found
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            return false;
        }
        
        // Remove all personnel in agency
        Set<Personnel> personnelCopy = new HashSet<>(agency.getPersonnelSet());
        for (Personnel p : personnelCopy) {
            agency.removePersonnel(p);
        }
        
        agencies.remove(agency);
        agency.setRegion(null);
        return true;
    }

    /**
     * Set or change the regional directorate
     * @param newDirectorate The new regional directorate
     * @return true if set successfully, false for invalid input or no change
     */
    public boolean setRegionalDirectorate(RegionalDirectorate newDirectorate) {
        // Validate input
        if (newDirectorate == null || 
            newDirectorate.getCode() == null || newDirectorate.getCode().isEmpty() ||
            newDirectorate.getWording() == null || newDirectorate.getWording().isEmpty()) {
            return false;
        }
        
        // Check if same as current directorate
        if (regionalDirectorate != null &&
            regionalDirectorate.getCode().equals(newDirectorate.getCode()) &&
            regionalDirectorate.getWording().equals(newDirectorate.getWording())) {
            return false;
        }
        
        regionalDirectorate = newDirectorate;
        return true;
    }

    /**
     * Calculate total personnel in the region
     * @return Total count of personnel across all agencies
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnelSet().size();
        }
        return total;
    }

    /**
     * List personnel details with their agencies
     * @return List of personnel details, or null if no personnel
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

    // Getters for relationships
    public RegionalDirectorate getRegionalDirectorate() {
        return regionalDirectorate;
    }

    public Set<Agency> getAgencies() {
        return agencies;
    }
}

/**
 * Container for personnel and agency details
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

    public Personnel getPersonnel() {
        return personnel;
    }

    public Agency getAgency() {
        return agency;
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:09:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
