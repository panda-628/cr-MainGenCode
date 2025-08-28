import java.util.ArrayList;
import java.util.List;

/**
 * Represents the management of a regional directorate overseeing multiple agencies.
 */
class RegionalManagement {
    private String directorateCode;
    private String directorateWording;
    private List<Agency> agencies;

    public RegionalManagement() {
        this.agencies = new ArrayList<>();
    }

    /**
     * Add a new agency to the region.
     * @param agency The agency to be added.
     * @return true if the agency was added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        if (agency == null || agencies.contains(agency)) {
            return false; // Agency must be unique
        }
        agencies.add(agency);
        agency.setRegionalManagement(this); // Back-reference
        return true;
    }

    /**
     * Remove an agency from the region.
     * @param agency The agency to be removed.
     * @return true if the agency was removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (agency == null || !agencies.contains(agency)) {
            return false; // Agency must exist to remove
        }
        agency.removeAllPersonnel(); // Remove personnel before agency removal
        agencies.remove(agency);
        return true;
    }

    /**
     * Set or change the regional directorate.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return true if the operation succeeds, otherwise false.
     */
    public boolean setDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false; // Invalid parameters
        }
        if (this.directorateCode != null && this.directorateCode.equals(code) &&
                this.directorateWording != null && this.directorateWording.equals(wording)) {
            return false; // Must be different
        }
        this.directorateCode = code;
        this.directorateWording = wording;
        return true;
    }

    /**
     * Calculate total personnel in the region.
     * @return The total number of personnel across all agencies in the region.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnelCount();
        }
        return total;
    }

    /**
     * Retrieve and list personnel details in the region.
     * @return A list of personnel details or null if no personnel exists.
     */
    public List<String> retrievePersonnelDetails() {
        List<String> details = new ArrayList<>();
        for (Agency agency : agencies) {
            List<Personnel> personnelList = agency.getPersonnel();
            for (Personnel p : personnelList) {
                details.add(p.getName() + " from agency " + agency.getName());
            }
        }
        return details.isEmpty() ? null : details;
    }

    // Getter and Setter Methods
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

    public List<Agency> getAgencies() {
        return agencies;
    }
}

/**
 * Represents an agency which contains personnel.
 */
class Agency {
    private String name;
    private List<Personnel> personnel;
    private RegionalManagement regionalManagement;

public Agency() {
        this.personnel = new ArrayList<>();
    }
    public Agency(String name) {
        this.name = name;
        this.personnel = new ArrayList<>();
    }

    /**
     * Add personnel to the agency.
     * @param person The personnel to be added.
     * @return true if added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel person) {
        if (person == null || personnel.contains(person)) {
            return false; // Personnel must be unique
        }
        personnel.add(person);
        person.setAgency(this); // Back-reference
        return true;
    }

    /**
     * Remove personnel from the agency.
     * @param person The personnel to be removed.
     * @return true if removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel person) {
        if (person == null || !personnel.contains(person)) {
            return false; // Personnel must exist to remove
        }
        personnel.remove(person);
        person.setAgency(null); // Clear back-reference
        return true;
    }

    /**
     * Remove all personnel from the agency.
     */
    public void removeAllPersonnel() {
        for (Personnel p : personnel) {
            p.setAgency(null); // Clear back-reference
        }
        personnel.clear();
    }

    /**
     * Get the count of personnel in the agency.
     * @return Number of personnel in the agency.
     */
    public int getPersonnelCount() {
        return personnel.size();
    }

    /**
     * Get the list of personnel in the agency.
     * @return List of personnel.
     */
    public List<Personnel> getPersonnel() {
        return personnel;
    }

    // Getter and Setter Methods
    public String getName() {
        return name;
    }

    public void setRegionalManagement(RegionalManagement regionalManagement) {
        this.regionalManagement = regionalManagement;
    }
}

/**
 * Represents an individual personnel member.
 */
class Personnel {
    private String name;
    private Agency agency;

public Personnel() {
    }
    public Personnel(String name) {
        this.name = name;
    }

    // Getter and Setter Methods
    public String getName() {
        return name;
    }

    public Agency getAgency() {
        return agency;
    }

    public void setAgency(Agency agency) {
        this.agency = agency;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:57:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
