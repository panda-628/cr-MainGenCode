import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a regional directorate managing multiple agencies.
 */
 class RegionalDirectorate {
    private String code;
    private String wording;
    private List<Agency> agencies;

public RegionalDirectorate() {
        this.agencies = new ArrayList<>();
    }
    public RegionalDirectorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
        this.agencies = new ArrayList<>();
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

    public List<Agency> getAgencies() {
        return agencies;
    }

    /**
     * Adds a new agency to the region if it is unique.
     * @param agency The agency to add.
     * @return true if the agency was added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false; // Agency already exists
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region along with its personnel.
     * @param agency The agency to remove.
     * @return true if the agency was removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            return false; // Agency does not exist
        }
        agencies.remove(agency);
        return true;
    }

    /**
     * Sets or changes the regional directorate if the new code and wording are valid.
     * @param code The new directorate code.
     * @param wording The new directorate wording.
     * @return true if the directorate was changed successfully, otherwise false.
     */
    public boolean setDirectorate(String code, String wording) {
        if (code == null || wording == null || code.isEmpty() || wording.isEmpty()) {
            return false; // Invalid parameters
        }
        if (this.code.equals(code) && this.wording.equals(wording)) {
            return false; // No changes
        }
        this.code = code;
        this.wording = wording;
        return true;
    }

    /**
     * Calculates the total personnel in the region.
     * @return The total number of personnel across all agencies, or 0 if no personnel exist.
     */
    public int calculateTotalPersonnel() {
        return agencies.stream().mapToInt(Agency::getPersonnelCount).sum();
    }

    /**
     * Retrieves a list of personnel details in the region.
     * @return A list of personnel details, or null if no personnel exist.
     */
    public List<String> retrievePersonnelDetails() {
        List<String> details = new ArrayList<>();
        for (Agency agency : agencies) {
            details.addAll(agency.getPersonnelDetails());
        }
        return details.isEmpty() ? null : details;
    }
}

/**
 * Represents an agency that manages its personnel.
 */
class Agency {
    private String name;
    private List<Personnel> personnel;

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

    public void setName(String name) {
        this.name = name;
    }

    public List<Personnel> getPersonnel() {
        return personnel;
    }

    /**
     * Adds a personnel to the agency if unique.
     * @param personnel The personnel to add.
     * @return true if the personnel was added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (this.personnel.contains(personnel)) {
            return false; // Personnel already exists
        }
        this.personnel.add(personnel);
        return true;
    }

    /**
     * Removes a personnel from the agency.
     * @param personnel The personnel to remove.
     * @return true if the personnel was removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        return this.personnel.remove(personnel);
    }

    /**
     * Gets the count of personnel in the agency.
     * @return The number of personnel in the agency.
     */
    public int getPersonnelCount() {
        return personnel.size();
    }

    /**
     * Retrieves the details of personnel in the agency.
     * @return A list of personnel details.
     */
    public List<String> getPersonnelDetails() {
        List<String> details = new ArrayList<>();
        for (Personnel p : personnel) {
            details.add(p.getName() + " from " + name);
        }
        return details;
    }
}

/**
 * Represents an individual personnel.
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
2025-06-30 09:58:39
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
