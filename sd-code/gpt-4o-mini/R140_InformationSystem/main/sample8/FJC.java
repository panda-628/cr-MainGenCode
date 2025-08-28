import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a personnel member in an agency.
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

/**
 * Represents a local agency that manages personnel.
 */
class Agency {
    private String agencyName;
    private Set<Personnel> personnelSet;

public Agency() {
        this.personnelSet = new HashSet<>();
    }
    public Agency(String agencyName) {
        this.agencyName = agencyName;
        this.personnelSet = new HashSet<>();
    }

    public String getAgencyName() {
        return agencyName;
    }

    public void setAgencyName(String agencyName) {
        this.agencyName = agencyName;
    }

    /**
     * Adds a personnel member to the agency.
     * @param personnel The personnel member to add.
     * @return true if added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        return personnelSet.add(personnel);
    }

    /**
     * Removes a personnel member from the agency.
     * @param personnel The personnel member to remove.
     * @return true if removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        return personnelSet.remove(personnel);
    }

    public Set<Personnel> getPersonnelSet() {
        return personnelSet;
    }
}

/**
 * Represents the regional management overseeing multiple agencies.
 */
class RegionalManagement {
    private String regionalCode;
    private String regionalWording;
    private List<Agency> agencyList;

public RegionalManagement() {
        this.agencyList = new ArrayList<>();
    }
    public RegionalManagement(String regionalCode, String regionalWording) {
        this.regionalCode = regionalCode;
        this.regionalWording = regionalWording;
        this.agencyList = new ArrayList<>();
    }

    /**
     * Adds a new agency to the region.
     * @param agency The agency to add.
     * @return true if added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        for (Agency a : agencyList) {
            if (a.getAgencyName().equals(agency.getAgencyName())) {
                return false; // Agency already exists
            }
        }
        agencyList.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region and its personnel.
     * @param agency The agency to remove.
     * @return true if removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        return agencyList.remove(agency);
    }

    /**
     * Sets or changes the regional directorate.
     * @param code The new code.
     * @param wording The new wording.
     * @return true if changed successfully, otherwise false.
     */
    public boolean setRegionalDirectorate(String code, String wording) {
        if (code == null || wording == null || code.isEmpty() || wording.isEmpty()) {
            return false; // Invalid parameters
        }
        if (this.regionalCode.equals(code) && this.regionalWording.equals(wording)) {
            return false; // No change
        }
        this.regionalCode = code;
        this.regionalWording = wording;
        return true;
    }

    /**
     * Calculates the total personnel in the region.
     * @return The total number of personnel across all agencies.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencyList) {
            total += agency.getPersonnelSet().size();
        }
        return total;
    }

    /**
     * Retrieves and lists personnel details by region.
     * @return A list of personnel details, or null if there are no personnel.
     */
    public List<String> retrievePersonnelDetails() {
        List<String> personnelDetails = new ArrayList<>();
        for (Agency agency : agencyList) {
            for (Personnel personnel : agency.getPersonnelSet()) {
                personnelDetails.add("Agency: " + agency.getAgencyName() + ", Personnel: " + personnel.getName());
            }
        }
        return personnelDetails.isEmpty() ? null : personnelDetails;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:01:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
