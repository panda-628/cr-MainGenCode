import java.util.*;

 class Region {
    private String code;
    private String wording;
    private Map<String, Agency> agencies;
    private RegionalDirectorate regionalDirectorate;

public Region() {
        this.agencies = new HashMap<>();
    }
    public Region(String code, String wording) {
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
        agency.getPersonnelList().clear();
        agencies.remove(agency.getName());
        agency.setRegion(null);
        return true;
    }

    /**
     * Set or change the regional directorate.
     * @param directorate The new regional directorate.
     * @return True if the operation succeeds, otherwise false.
     */
    public boolean setRegionalDirectorate(RegionalDirectorate directorate) {
        if (this.regionalDirectorate != null && 
            this.regionalDirectorate.getCode().equals(directorate.getCode()) && 
            this.regionalDirectorate.getWording().equals(directorate.getWording())) {
            return false;
        }
        if (directorate.getCode() == null || directorate.getWording() == null || 
            directorate.getCode().isEmpty() || directorate.getWording().isEmpty()) {
            return false;
        }
        this.regionalDirectorate = directorate;
        return true;
    }

    /**
     * Calculate the total number of personnel in the region.
     * @return The total number of personnel in the region.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies.values()) {
            total += agency.getPersonnelList().size();
        }
        return total;
    }

    /**
     * List personnel details by region.
     * @return A list of personnel details, or null if the region has no personnel.
     */
    public List<String> listPersonnelDetails() {
        List<String> personnelDetails = new ArrayList<>();
        for (Agency agency : agencies.values()) {
            for (Personnel personnel : agency.getPersonnelList()) {
                personnelDetails.add(personnel.getName() + " at " + agency.getName());
            }
        }
        return personnelDetails.isEmpty() ? null : personnelDetails;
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

    public RegionalDirectorate getRegionalDirectorate() {
        return regionalDirectorate;
    }

    public void setRegionalDirectorateDirectly(RegionalDirectorate regionalDirectorate) {
        this.regionalDirectorate = regionalDirectorate;
    }
}

 class RegionalDirectorate {
    private String code;
    private String wording;

public RegionalDirectorate() {
    }
    public RegionalDirectorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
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
}

 class Agency {
    private String name;
    private List<Personnel> personnelList;
    private Region region;

public Agency() {
        this.personnelList = new ArrayList<>();
    }
    public Agency(String name) {
        this.name = name;
        this.personnelList = new ArrayList<>();
    }

    /**
     * Add a new personnel to the agency.
     * @param personnel The personnel to add.
     * @return True if the personnel was added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (personnelList.stream().anyMatch(p -> p.getName().equals(personnel.getName()))) {
            return false;
        }
        personnelList.add(personnel);
        personnel.setAgency(this);
        return true;
    }

    /**
     * Remove a personnel from the agency.
     * @param personnel The personnel to remove.
     * @return True if the personnel was removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        if (!personnelList.removeIf(p -> p.getName().equals(personnel.getName()))) {
            return false;
        }
        personnel.setAgency(null);
        return true;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Personnel> getPersonnelList() {
        return personnelList;
    }

    public void setPersonnelList(List<Personnel> personnelList) {
        this.personnelList = personnelList;
    }

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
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
2025-06-29 09:39:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
