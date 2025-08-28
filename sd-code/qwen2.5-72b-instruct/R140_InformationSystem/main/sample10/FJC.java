import java.util.*;

 class RegionalManagement {
    private String code;
    private String wording;
    private Map<String, Agency> agencies;

public RegionalManagement() {
        this.agencies = new HashMap<>();
    }
    public RegionalManagement(String code, String wording) {
        this.code = code;
        this.wording = wording;
        this.agencies = new HashMap<>();
    }

    /**
     * Add a new agency to the region.
     * @param agency The agency to add.
     * @return True if the agency was added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        if (agencies.containsKey(agency.getName())) {
            return false;
        }
        agencies.put(agency.getName(), agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Remove an agency from the region.
     * @param agency The agency to remove.
     * @return True if the agency was removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.containsKey(agency.getName())) {
            return false;
        }
        agencies.remove(agency.getName());
        agency.setRegion(null);
        agency.clearPersonnel();
        return true;
    }

    /**
     * Set or change the regional directorate.
     * @param code The new directorate code.
     * @param wording The new directorate wording.
     * @return True if the operation succeeds, otherwise false.
     */
    public boolean setDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        if (this.code.equals(code) && this.wording.equals(wording)) {
            return false;
        }
        this.code = code;
        this.wording = wording;
        return true;
    }

    /**
     * Calculate the total number of personnel in the region.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies.values()) {
            total += agency.getPersonnelCount();
        }
        return total;
    }

    /**
     * Retrieve and list personnel details by region.
     * @return A list of personnel details, or null if the region has no personnel.
     */
    public List<String> listPersonnelDetails() {
        List<String> details = new ArrayList<>();
        for (Agency agency : agencies.values()) {
            for (Personnel personnel : agency.getPersonnelList()) {
                details.add(personnel.getName() + " at " + agency.getName());
            }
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

    public Map<String, Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(Map<String, Agency> agencies) {
        this.agencies = agencies;
    }
}

 class Agency {
    private String name;
    private RegionalManagement region;
    private Map<String, Personnel> personnel;

public Agency() {
        this.personnel = new HashMap<>();
    }
    public Agency(String name) {
        this.name = name;
        this.personnel = new HashMap<>();
    }

    /**
     * Add a new personnel to the agency.
     * @param personnel The personnel to add.
     * @return True if the personnel was added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (personnel == null || personnel.getName() == null || personnel.getName().isEmpty()) {
            return false;
        }
        if (this.personnel.containsKey(personnel.getName())) {
            return false;
        }
        this.personnel.put(personnel.getName(), personnel);
        personnel.setAgency(this);
        return true;
    }

    /**
     * Remove a personnel from the agency.
     * @param personnel The personnel to remove.
     * @return True if the personnel was removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        if (personnel == null || !this.personnel.containsKey(personnel.getName())) {
            return false;
        }
        this.personnel.remove(personnel.getName());
        personnel.setAgency(null);
        return true;
    }

    /**
     * Clear all personnel from the agency.
     */
    public void clearPersonnel() {
        for (Personnel p : personnel.values()) {
            p.setAgency(null);
        }
        personnel.clear();
    }

    /**
     * Get the count of personnel in the agency.
     * @return The number of personnel.
     */
    public int getPersonnelCount() {
        return personnel.size();
    }

    /**
     * Get the list of personnel in the agency.
     * @return A list of personnel.
     */
    public List<Personnel> getPersonnelList() {
        return new ArrayList<>(personnel.values());
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public RegionalManagement getRegion() {
        return region;
    }

    public void setRegion(RegionalManagement region) {
        this.region = region;
    }

    public Map<String, Personnel> getPersonnel() {
        return personnel;
    }

    public void setPersonnel(Map<String, Personnel> personnel) {
        this.personnel = personnel;
    }
}

 class Personnel {
    private String name;
    private Agency agency;

public Personnel() {
    }
    public Personnel(String name) {
        this.name = name;
    }

    // Getters and Setters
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
2025-06-29 09:44:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
