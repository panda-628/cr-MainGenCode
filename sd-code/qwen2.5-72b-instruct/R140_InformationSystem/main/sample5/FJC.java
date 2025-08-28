import java.util.*;

class Region {
    private String code;
    private String wording;
    private RegionalDirectorate directorate;
    private Map<String, Agency> agencies;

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
        if (this.directorate != null && this.directorate.getCode().equals(directorate.getCode()) && this.directorate.getWording().equals(directorate.getWording())) {
            return false;
        }
        if (directorate.getCode() == null || directorate.getWording() == null || directorate.getCode().isEmpty() || directorate.getWording().isEmpty()) {
            return false;
        }
        this.directorate = directorate;
        return true;
    }

    /**
     * Calculate the total number of personnel in the region.
     * @return The total number of personnel in the region.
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
    public List<PersonnelDetail> listPersonnelDetails() {
        List<PersonnelDetail> details = new ArrayList<>();
        for (Agency agency : agencies.values()) {
            for (Personnel personnel : agency.getPersonnel()) {
                details.add(new PersonnelDetail(personnel, agency));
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

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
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
    private Region region;
    private Map<String, Personnel> personnel;

public Agency() {
        this.personnel = new HashMap<>();
    }
    public Agency(String name) {
        this.name = name;
        this.personnel = new HashMap<>();
    }

    /**
     * Add personnel to the agency.
     * @param personnel The personnel to add.
     * @return True if the personnel was added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (this.personnel.containsKey(personnel.getName())) {
            return false;
        }
        this.personnel.put(personnel.getName(), personnel);
        personnel.setAgency(this);
        return true;
    }

    /**
     * Remove personnel from the agency.
     * @param personnel The personnel to remove.
     * @return True if the personnel was removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        if (!this.personnel.containsKey(personnel.getName())) {
            return false;
        }
        this.personnel.remove(personnel.getName());
        personnel.setAgency(null);
        return true;
    }

    public int getPersonnelCount() {
        return personnel.size();
    }

    public List<Personnel> getPersonnel() {
        return new ArrayList<>(personnel.values());
    }

    // Getters and Setters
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

    public Map<String, Personnel> getPersonnelMap() {
        return personnel;
    }

    public void setPersonnelMap(Map<String, Personnel> personnel) {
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

class PersonnelDetail {
    private Personnel personnel;
    private Agency agency;

public PersonnelDetail() {
    }
    public PersonnelDetail(Personnel personnel, Agency agency) {
        this.personnel = personnel;
        this.agency = agency;
    }

    // Getters
    public Personnel getPersonnel() {
        return personnel;
    }

    public Agency getAgency() {
        return agency;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:47:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
