import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a personnel member in an agency.
 */
class Personnel {
    private String name;

public Personnel() {
    }
    public Personnel(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents an agency within a region.
 */
class Agency {
    private String name;
    private Set<Personnel> personnelSet;

public Agency() {
        this.personnelSet = new HashSet<>();
    }
    public Agency(String name) {
        this.name = name;
        this.personnelSet = new HashSet<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Adds a personnel member to the agency if they do not already exist.
     * @param personnel The personnel member to add.
     * @return True if added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        return personnelSet.add(personnel);
    }

    /**
     * Removes a personnel member from the agency.
     * @param personnel The personnel member to remove.
     * @return True if removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        return personnelSet.remove(personnel);
    }

    /**
     * Retrieves all personnel members in the agency.
     * @return A list of personnel members.
     */
    public List<Personnel> getPersonnel() {
        return new ArrayList<>(personnelSet);
    }
}

/**
 * Represents a region that manages multiple agencies.
 */
class Region {
    private String code;
    private String wording;
    private Set<Agency> agencySet;

public Region() {
        this.agencySet = new HashSet<>();
    }
    public Region(String code, String wording) {
        this.code = code;
        this.wording = wording;
        this.agencySet = new HashSet<>();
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

    /**
     * Adds a new agency to the region if it doesn't already exist.
     * @param agency The agency to add.
     * @return True if added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        return agencySet.add(agency);
    }

    /**
     * Removes an agency from the region and its personnel.
     * @param agency The agency to remove.
     * @return True if removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        return agencySet.remove(agency);
    }

    /**
     * Changes the regional directorate if the new code or wording is different.
     * @param newCode The new code for the regional directorate.
     * @param newWording The new wording for the regional directorate.
     * @return True if changed successfully, otherwise false.
     */
    public boolean changeDirectorate(String newCode, String newWording) {
        if (newCode == null || newCode.isEmpty() || newWording == null || newWording.isEmpty()) {
            return false;
        }
        if (!newCode.equals(code) || !newWording.equals(wording)) {
            this.code = newCode;
            this.wording = newWording;
            return true;
        }
        return false;
    }

    /**
     * Calculates the total personnel across all agencies in the region.
     * @return The total number of personnel, or 0 if no personnel exists.
     */
    public int calculateTotalPersonnel() {
        return agencySet.stream()
                .mapToInt(agency -> agency.getPersonnel().size())
                .sum();
    }

    /**
     * Retrieves a list of personnel details from all agencies in the region.
     * @return A list of personnel details or null if no personnel exist.
     */
    public List<Personnel> listPersonnelDetails() {
        List<Personnel> allPersonnel = new ArrayList<>();
        for (Agency agency : agencySet) {
            allPersonnel.addAll(agency.getPersonnel());
        }
        return allPersonnel.isEmpty() ? null : allPersonnel;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:06:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
