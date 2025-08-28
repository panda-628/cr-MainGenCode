import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a personnel monitoring system for a specific region.
 */
class Region {
    private String code;
    private String wording;
    private Set<Agency> agencies;
    
    /**
     * Constructs a Region with the specified code and wording.
     * @param code The unique code of the region.
     * @param wording The descriptive wording of the region.
     */
public Region() {
        this.agencies = new HashSet<>();
    }
    public Region(String code, String wording) {
        this.code = code;
        this.wording = wording;
        this.agencies = new HashSet<>();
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
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return true if the operation succeeds, otherwise false.
     */
    public boolean setDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        if (this.code.equals(code) && this.wording.equals(wording)) {
            return false; // no change
        }
        this.code = code;
        this.wording = wording;
        return true;
    }

    /**
     * Calculates the total personnel in the region.
     * @return The total number of personnel across all agencies.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnelCount();
        }
        return total;
    }

    /**
     * Retrieves a list of personnel details in the region.
     * @return A list of personnel details or null if there are no personnel.
     */
    public List<String> getPersonnelDetails() {
        List<String> details = new ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getPersonnelList()) {
                details.add(personnel.getName() + " from " + agency.getName());
            }
        }
        return details.isEmpty() ? null : details;
    }
}

/**
 * Represents a local agency within a region.
 */
class Agency {
    private String name;
    private Set<Personnel> personnelList;

    /**
     * Constructs an Agency with the specified name.
     * @param name The name of the agency.
     */
public Agency() {
        this.personnelList = new HashSet<>();
    }
    public Agency(String name) {
        this.name = name;
        this.personnelList = new HashSet<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Adds personnel to the agency.
     * @param personnel The personnel to be added.
     * @return true if the personnel was added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        return personnelList.add(personnel);
    }

    /**
     * Removes personnel from the agency.
     * @param personnel The personnel to be removed.
     * @return true if the personnel was removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        return personnelList.remove(personnel);
    }

    /**
     * Gets the list of personnel in the agency.
     * @return A set of personnel in the agency.
     */
    public Set<Personnel> getPersonnelList() {
        return personnelList;
    }

    /**
     * Gets the personnel count in the agency.
     * @return The number of personnel in the agency.
     */
    public int getPersonnelCount() {
        return personnelList.size();
    }
}

/**
 * Represents a personnel member within an agency.
 */
class Personnel {
    private String name;
    private String id;

    /**
     * Constructs a Personnel with the specified name and id.
     * @param name The name of the personnel.
     * @param id The unique identifier for the personnel.
     */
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
2025-06-30 09:56:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
