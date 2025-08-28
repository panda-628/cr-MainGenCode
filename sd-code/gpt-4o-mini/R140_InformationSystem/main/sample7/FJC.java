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
 * Represents an agency within a region, managing its personnel.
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
     * Adds a personnel to the agency if they are unique.
     * @param personnel The personnel to add.
     * @return true if added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        return personnelSet.add(personnel);
    }

    /**
     * Removes a personnel from the agency if they exist.
     * @param personnel The personnel to remove.
     * @return true if removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        return personnelSet.remove(personnel);
    }

    /**
     * Gets all personnel in the agency.
     * @return A list of personnel in the agency.
     */
    public List<Personnel> getPersonnelList() {
        return new ArrayList<>(personnelSet);
    }
}

/**
 * Represents a region that manages multiple agencies and the directorate.
 */
class Region {
    private String directorateCode;
    private String directorateWording;
    private List<Agency> agencyList;

    public Region() {
        this.agencyList = new ArrayList<>();
    }

    /**
     * Adds a new agency to the region if it's unique.
     * @param agency The agency to add.
     * @return true if added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        for (Agency existingAgency : agencyList) {
            if (existingAgency.getName().equals(agency.getName())) {
                return false; // Agency already exists
            }
        }
        return agencyList.add(agency);
    }

    /**
     * Removes an agency from the region if it exists.
     * @param agency The agency to remove.
     * @return true if removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (agencyList.remove(agency)) {
            // Remove all personnel from the agency
            agency.getPersonnelList().forEach(personnel -> agency.removePersonnel(personnel));
            return true;
        }
        return false;
    }

    /**
     * Sets or changes the regional directorate.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return true if successfully changed, otherwise false.
     */
    public boolean setDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false; // Invalid input
        }
        if (directorateCode != null && directorateCode.equals(code) && directorateWording.equals(wording)) {
            return false; // No change
        }
        this.directorateCode = code;
        this.directorateWording = wording;
        return true;
    }

    /**
     * Calculates total personnel across all agencies in the region.
     * @return Total number of personnel, or 0 if there are none.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencyList) {
            total += agency.getPersonnelList().size();
        }
        return total;
    }

    /**
     * Retrieves a list of personnel details in the region.
     * @return List of personnel details, or null if there are no personnel.
     */
    public List<Personnel> retrievePersonnelDetails() {
        List<Personnel> allPersonnel = new ArrayList<>();
        for (Agency agency : agencyList) {
            allPersonnel.addAll(agency.getPersonnelList());
        }
        return allPersonnel.isEmpty() ? null : allPersonnel;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:02:00
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
