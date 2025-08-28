import java.util.*;

class Personnel {
    private String name;
    private Agency agency;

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

    public Agency getAgency() {
        return agency;
    }

    public void setAgency(Agency agency) {
        this.agency = agency;
    }
}

class Agency {
    private String name;
    private Region region;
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

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    public boolean addPersonnel(Personnel personnel) {
        if (personnelSet.contains(personnel)) {
            return false;
        }
        personnelSet.add(personnel);
        personnel.setAgency(this);
        return true;
    }

    public boolean removePersonnel(Personnel personnel) {
        if (!personnelSet.contains(personnel)) {
            return false;
        }
        personnelSet.remove(personnel);
        personnel.setAgency(null);
        return true;
    }

    public Set<Personnel> getPersonnelSet() {
        return personnelSet;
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

class Region {
    private String name;
    private RegionalDirectorate directorate;
    private Set<Agency> agencySet;

public Region() {
        this.agencySet = new HashSet<>();
    }
    public Region(String name) {
        this.name = name;
        this.agencySet = new HashSet<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    public Set<Agency> getAgencySet() {
        return agencySet;
    }

    /**
     * Add a new agency to the region.
     * @param agency The agency to be added.
     * @return True if the agency was added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        if (agencySet.contains(agency)) {
            return false;
        }
        agencySet.add(agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Remove an agency from the region.
     * @param agency The agency to be removed.
     * @return True if the agency was removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (!agencySet.contains(agency)) {
            return false;
        }
        agencySet.remove(agency);
        agency.setRegion(null);
        for (Personnel personnel : agency.getPersonnelSet()) {
            personnel.setAgency(null);
        }
        return true;
    }

    /**
     * Set or change the regional directorate.
     * @param directorate The new regional directorate.
     * @return True if the operation succeeds, otherwise false.
     */
    public boolean setRegionalDirectorate(RegionalDirectorate directorate) {
        if (directorate == null || directorate.getCode() == null || directorate.getCode().isEmpty() ||
            directorate.getWording() == null || directorate.getWording().isEmpty()) {
            return false;
        }
        if (this.directorate != null && this.directorate.getCode().equals(directorate.getCode()) &&
            this.directorate.getWording().equals(directorate.getWording())) {
            return false;
        }
        this.directorate = directorate;
        return true;
    }

    /**
     * Calculate the total number of personnel in the region.
     * @return The total number of personnel across all agencies in the region.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencySet) {
            total += agency.getPersonnelSet().size();
        }
        return total;
    }

    /**
     * Retrieve and list personnel details by region.
     * @return A list of personnel details; null if the region has no personnel.
     */
    public List<String> listPersonnelDetails() {
        List<String> personnelDetails = new ArrayList<>();
        for (Agency agency : agencySet) {
            for (Personnel personnel : agency.getPersonnelSet()) {
                personnelDetails.add("Personnel: " + personnel.getName() + ", Agency: " + agency.getName());
            }
        }
        return personnelDetails.isEmpty() ? null : personnelDetails;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:43:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
