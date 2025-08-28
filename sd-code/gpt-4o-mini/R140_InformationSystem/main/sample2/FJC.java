import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a regional management that manages a set of local agencies.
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
     * @return true if agency added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        for (Agency a : agencies) {
            if (a.getName().equals(agency.getName())) {
                return false; // Agency already exists
            }
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region and its personnel.
     * @param agency The agency to be removed.
     * @return true if agency removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.clearPersonnel(); // Clear personnel in the agency
            return true;
        }
        return false; // Agency does not exist
    }

    /**
     * Sets or changes the regional directorate if the new details are valid.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return true if the directorate was changed successfully, otherwise false.
     */
    public boolean setDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty() ||
            this.code.equals(code) && this.wording.equals(wording)) {
            return false; // Invalid or same as current
        }
        this.code = code;
        this.wording = wording;
        return true;
    }

    /**
     * Calculates the total personnel in the region across all agencies.
     * @return Total number of personnel, or 0 if there are none.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnelCount();
        }
        return total;
    }

    /**
     * Retrieves and lists personnel details from all agencies in the region.
     * @return List of personnel details or null if no personnel exists.
     */
    public List<String> retrievePersonnelDetails() {
        List<String> details = new ArrayList<>();
        for (Agency agency : agencies) {
            details.addAll(agency.getPersonnelDetails());
        }
        return details.isEmpty() ? null : details;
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

    public List<Agency> getAgencies() {
        return agencies;
    }
}

/**
 * Represents a local agency that manages personnel.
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
     * Adds personnel to the agency if unique.
     * @param person The personnel to be added.
     * @return true if personnel added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel person) {
        return personnel.add(person); // Set ensures uniqueness
    }

    /**
     * Removes personnel from the agency if exists.
     * @param person The personnel to be removed.
     * @return true if personnel removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel person) {
        return personnel.remove(person);
    }

    /**
     * Clears all personnel from the agency.
     */
    public void clearPersonnel() {
        personnel.clear();
    }

    /**
     * Gets the number of personnel in the agency.
     * @return Count of personnel.
     */
    public int getPersonnelCount() {
        return personnel.size();
    }

    /**
     * Retrieves personnel details in the agency.
     * @return List of personnel details.
     */
    public List<String> getPersonnelDetails() {
        List<String> details = new ArrayList<>();
        for (Personnel p : personnel) {
            details.add(p.getName() + " (ID: " + p.getId() + ")");
        }
        return details;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a personnel in an agency.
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
2025-06-30 10:00:26
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
