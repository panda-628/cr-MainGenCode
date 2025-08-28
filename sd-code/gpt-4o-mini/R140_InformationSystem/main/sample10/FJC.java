import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a regional management system that manages local agencies.
 */
 class RegionalManagement {
    private String directorateCode;
    private String directorateWording;
    private Set<Agency> agencies;

    public RegionalManagement() {
        this.agencies = new HashSet<>();
    }

    /**
     * Adds a new agency to the region.
     * @param agency The agency to be added.
     * @return true if the agency was added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        return agencies.add(agency);
    }

    /**
     * Removes an agency from the region.
     * @param agency The agency to be removed.
     * @return true if the agency was removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        return agencies.remove(agency);
    }

    /**
     * Sets or changes the regional directorate.
     * @param code The new directorate code.
     * @param wording The new directorate wording.
     * @return true if the directorate was changed successfully, otherwise false.
     */
    public boolean setDirectorate(String code, String wording) {
        if (code == null || wording == null || code.isEmpty() || wording.isEmpty()) {
            return false;
        }
        if (this.directorateCode != null && this.directorateWording != null &&
            this.directorateCode.equals(code) && this.directorateWording.equals(wording)) {
            return false;
        }
        this.directorateCode = code;
        this.directorateWording = wording;
        return true;
    }

    /**
     * Calculates the total personnel in the region.
     * @return The total count of personnel across all agencies; returns 0 if there are no personnel.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnelCount();
        }
        return total;
    }

    /**
     * Retrieves a list of personnel details by region.
     * @return A list of personnel details or null if there are no personnel.
     */
    public List<Personnel> retrievePersonnelDetails() {
        List<Personnel> personnelDetails = new ArrayList<>();
        for (Agency agency : agencies) {
            personnelDetails.addAll(agency.getPersonnelDetails());
        }
        return personnelDetails.isEmpty() ? null : personnelDetails;
    }

    // Getters and Setters
    public String getDirectorateCode() {
        return directorateCode;
    }

    public void setDirectorateCode(String directorateCode) {
        this.directorateCode = directorateCode;
    }

    public String getDirectorateWording() {
        return directorateWording;
    }

    public void setDirectorateWording(String directorateWording) {
        this.directorateWording = directorateWording;
    }

    public Set<Agency> getAgencies() {
        return agencies;
    }
}

/**
 * Represents a local agency managed by the regional management.
 */
class Agency {
    private String name;
    private Set<Personnel> personnel;

public Agency() {
        this.personnel = new HashSet<>();
    }
    public Agency(String name) {
        this.name = name;
        this.personnel = new HashSet<>();
    }

    /**
     * Adds personnel to the agency.
     * @param person The personnel to be added.
     * @return true if the personnel was added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel person) {
        return personnel.add(person);
    }

    /**
     * Removes personnel from the agency.
     * @param person The personnel to be removed.
     * @return true if the personnel was removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel person) {
        return personnel.remove(person);
    }

    /**
     * Gets the count of personnel in the agency.
     * @return The number of personnel in the agency.
     */
    public int getPersonnelCount() {
        return personnel.size();
    }

    /**
     * Retrieves a list of personnel details in the agency.
     * @return A list of personnel in the agency.
     */
    public List<Personnel> getPersonnelDetails() {
        return new ArrayList<>(personnel);
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Personnel> getPersonnel() {
        return personnel;
    }
}

/**
 * Represents a personnel member within an agency.
 */
class Personnel {
    private String name;
    private String id;

public Personnel() {
    }
    public Personnel(String name, String id) {
        this.name = name;
        this.id = id;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:05:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
