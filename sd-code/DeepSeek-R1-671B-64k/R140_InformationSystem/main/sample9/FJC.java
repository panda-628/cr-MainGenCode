import java.util.*;

/**
 * Represents a regional directorate with a code and wording.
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

    // Getters and Setters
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
 * Represents a region managed by a regional directorate and containing agencies.
 */
 class Region {
    private RegionalDirectorate directorate;
    private Set<Agency> agencies = new HashSet<>();

    /**
     * Adds an agency to the region if it doesn't already exist.
     * Handles bidirectional linking:
     *   - If the agency is in another region, it is removed from that region.
     *   - Sets this region as the agency's region.
     * 
     * @param agency Agency to add.
     * @return true if added successfully, false if agency already exists in the region.
     */
public Region() {
    }
    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false;
        }
        Region currentRegion = agency.getRegion();
        if (currentRegion != null && currentRegion != this) {
            currentRegion.agencies.remove(agency);
        }
        agencies.add(agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Removes an agency from the region if it exists.
     * Handles bidirectional unlinking:
     *   - Removes all personnel from the agency.
     *   - Sets the agency's region to null.
     * 
     * @param agency Agency to remove.
     * @return true if removed successfully, false if the agency doesn't exist in the region.
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            return false;
        }
        agencies.remove(agency);
        agency.setRegion(null);
        agency.removeAllPersonnel();
        return true;
    }

    /**
     * Sets or changes the regional directorate.
     * Validates the new directorate's code and wording (non-null and non-empty).
     * Does not change if the new directorate's code and wording are identical to the current.
     * 
     * @param newDirectorate New directorate to set.
     * @return true if set successfully, false if validation fails or directorate is unchanged.
     */
    public boolean setDirectorate(RegionalDirectorate newDirectorate) {
        if (newDirectorate == null || 
            newDirectorate.getCode() == null || newDirectorate.getCode().isEmpty() ||
            newDirectorate.getWording() == null || newDirectorate.getWording().isEmpty()) {
            return false;
        }
        if (directorate != null && 
            directorate.getCode().equals(newDirectorate.getCode()) && 
            directorate.getWording().equals(newDirectorate.getWording())) {
            return false;
        }
        directorate = newDirectorate;
        return true;
    }

    /**
     * Calculates the total number of personnel across all agencies in the region.
     * 
     * @return Total personnel count; 0 if the region has no agencies or personnel.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnelSet().size();
        }
        return total;
    }

    /**
     * Retrieves a list of all personnel in the region along with their agency.
     * 
     * @return List of Personnel objects (each references its agency); 
     *         null if the region has no personnel.
     */
    public List<Personnel> listPersonnelDetails() {
        List<Personnel> allPersonnel = new ArrayList<>();
        for (Agency agency : agencies) {
            allPersonnel.addAll(agency.getPersonnelSet());
        }
        if (allPersonnel.isEmpty()) {
            return null;
        }
        return allPersonnel;
    }

    // Getters and Setters
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public Set<Agency> getAgencies() {
        return agencies;
    }
}

/**
 * Represents an agency located in a region and containing personnel.
 */
 class Agency {
    private String id;
    private String name;
    private Region region;
    private Set<Personnel> personnelSet = new HashSet<>();

public Agency() {
    }
    public Agency(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Adds personnel to the agency if not already present.
     * Handles bidirectional linking.
     * 
     * @param personnel Personnel to add.
     * @return true if added successfully, false if personnel already exists.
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
     * Removes personnel from the agency if present.
     * Handles bidirectional unlinking.
     * 
     * @param personnel Personnel to remove.
     * @return true if removed successfully, false if personnel doesn't exist.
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
     * Removes all personnel from the agency.
     * Handles bidirectional unlinking for each personnel.
     */
    public void removeAllPersonnel() {
        for (Personnel personnel : new HashSet<>(personnelSet)) {
            removePersonnel(personnel);
        }
    }

    // Getters and Setters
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

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    public Set<Personnel> getPersonnelSet() {
        return personnelSet;
    }
}

/**
 * Represents personnel belonging to an agency.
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

    // Getters and Setters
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
}
/*=== COMPILE LOG ===
2025-07-01 17:05:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
