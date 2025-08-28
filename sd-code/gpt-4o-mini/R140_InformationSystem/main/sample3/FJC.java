import java.util.ArrayList;
import java.util.List;

/**
 * Represents a regional management system that manages local agencies.
 */
class Region {
    private String code;
    private String wording;
    private List<Agency> agencies;

public Region() {
        this.agencies = new ArrayList<>();
    }
    public Region(String code, String wording) {
        this.code = code;
        this.wording = wording;
        this.agencies = new ArrayList<>();
    }

    /**
     * Adds a new agency to the region if it is unique.
     * @param agency The agency to be added.
     * @return true if the agency was added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        for (Agency a : agencies) {
            if (a.getName().equals(agency.getName())) {
                return false; // Agency already exists
            }
        }
        agencies.add(agency);
        agency.setRegion(this); // Set back-reference
        return true;
    }

    /**
     * Removes an agency from the region if it exists.
     * @param agency The agency to be removed.
     * @return true if the agency was removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.clearPersonnel(); // Remove personnel in the agency
            return true;
        }
        return false; // Agency does not exist
    }

    /**
     * Sets or changes the regional directorate.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return true if the operation succeeds, otherwise false.
     */
    public boolean setDirectorate(String code, String wording) {
        if (code == null || wording == null || code.isEmpty() || wording.isEmpty() ||
                this.code.equals(code) && this.wording.equals(wording)) {
            return false; // Invalid input or no change
        }
        this.code = code;
        this.wording = wording;
        return true;
    }

    /**
     * Calculates the total personnel across all agencies in the region.
     * @return the total number of personnel, or 0 if there are none.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnelCount();
        }
        return total;
    }

    /**
     * Retrieves details of all personnel in the region, including their agency.
     * @return a list of personnel details, or null if no personnel exist.
     */
    public List<String> retrievePersonnelDetails() {
        List<String> personnelDetails = new ArrayList<>();
        for (Agency agency : agencies) {
            List<Personnel> personnelList = agency.getPersonnel();
            for (Personnel p : personnelList) {
                personnelDetails.add("Agency: " + agency.getName() + ", Personnel: " + p.getName());
            }
        }
        return personnelDetails.isEmpty() ? null : personnelDetails;
    }
}

/**
 * Represents a local agency within a region.
 */
class Agency {
    private String name;
    private List<Personnel> personnel;
    private Region region;

public Agency() {
        this.personnel = new ArrayList<>();
    }
    public Agency(String name) {
        this.name = name;
        this.personnel = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    /**
     * Adds personnel to the agency if unique.
     * @param personnel The personnel to be added.
     * @return true if personnel was added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        for (Personnel p : this.personnel) {
            if (p.getId() == personnel.getId()) {
                return false; // Personnel already exists
            }
        }
        this.personnel.add(personnel);
        return true;
    }

    /**
     * Removes personnel from the agency if they exist.
     * @param personnel The personnel to be removed.
     * @return true if personnel was removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        return this.personnel.remove(personnel); // Returns true if removed
    }

    /**
     * Clears all personnel from the agency.
     */
    public void clearPersonnel() {
        this.personnel.clear();
    }

    /**
     * Gets the count of personnel in the agency.
     * @return The number of personnel.
     */
    public int getPersonnelCount() {
        return this.personnel.size();
    }

    /**
     * Gets the list of personnel in the agency.
     * @return The list of personnel.
     */
    public List<Personnel> getPersonnel() {
        return new ArrayList<>(this.personnel); // Return a copy to prevent modification
    }
}

/**
 * Represents an individual personnel working at an agency.
 */
class Personnel {
    private String name;
    private int id;

public Personnel() {
    }
    public Personnel(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:04:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
