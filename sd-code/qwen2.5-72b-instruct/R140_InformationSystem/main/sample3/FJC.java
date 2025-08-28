import java.util.*;

 class RegionalManagement {
    private Map<String, Region> regions = new HashMap<>();

    /**
     * Adds a new region to the regional management.
     * @param region The region to add.
     * @return true if the region was added successfully, otherwise false.
     */
public RegionalManagement() {
    }
    public boolean addRegion(Region region) {
        if (regions.containsKey(region.getCode())) {
            return false;
        }
        regions.put(region.getCode(), region);
        return true;
    }

    /**
     * Removes a region from the regional management.
     * @param region The region to remove.
     * @return true if the region was removed successfully, otherwise false.
     */
    public boolean removeRegion(Region region) {
        if (!regions.containsKey(region.getCode())) {
            return false;
        }
        regions.remove(region.getCode());
        return true;
    }

    /**
     * Calculates the total number of personnel across all regions.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Region region : regions.values()) {
            total += region.calculateTotalPersonnel();
        }
        return total;
    }

    /**
     * Retrieves a region by its code.
     * @param code The code of the region.
     * @return The region with the given code, or null if not found.
     */
    public Region getRegionByCode(String code) {
        return regions.get(code);
    }
}

 class Region {
    private String code;
    private String wording;
    private String directorateCode;
    private String directorateWording;
    private Map<String, Agency> agencies = new HashMap<>();

public Region() {
    }
    public Region(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

    /**
     * Adds a new agency to the region.
     * @param agency The agency to add.
     * @return true if the agency was added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        if (agencies.containsKey(agency.getName())) {
            return false;
        }
        agencies.put(agency.getName(), agency);
        return true;
    }

    /**
     * Removes an agency from the region.
     * @param agency The agency to remove.
     * @return true if the agency was removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.containsKey(agency.getName())) {
            return false;
        }
        agencies.remove(agency.getName());
        return true;
    }

    /**
     * Sets or changes the regional directorate.
     * @param code The code of the directorate.
     * @param wording The wording of the directorate.
     * @return true if the operation succeeds, otherwise false.
     */
    public boolean setDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        if (this.directorateCode != null && this.directorateWording != null &&
                this.directorateCode.equals(code) && this.directorateWording.equals(wording)) {
            return false;
        }
        this.directorateCode = code;
        this.directorateWording = wording;
        return true;
    }

    /**
     * Calculates the total number of personnel in the region.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies.values()) {
            total += agency.calculateTotalPersonnel();
        }
        return total;
    }

    /**
     * Lists personnel details by region.
     * @return A list of personnel details, or null if the region has no personnel.
     */
    public List<String> listPersonnelDetails() {
        List<String> details = new ArrayList<>();
        for (Agency agency : agencies.values()) {
            for (Personnel personnel : agency.getPersonnel()) {
                details.add("Agency: " + agency.getName() + ", Personnel: " + personnel.getName());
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

    public String getDirectorateCode() {
        return directorateCode;
    }

    public void setDirectorateCode(String directorateCode) {
        this.directorateCode = directorateCode;
    }

    public String getDirectorateWording() {
        return directorateWording;
    }

    public void setDirectorateWording(String directorateWording) {
        this.directorateWording = directorateWording;
    }
}

 class Agency {
    private String name;
    private Map<String, Personnel> personnel = new HashMap<>();

public Agency() {
    }
    public Agency(String name) {
        this.name = name;
    }

    /**
     * Adds a new personnel to the agency.
     * @param personnel The personnel to add.
     * @return true if the personnel was added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (this.personnel.containsKey(personnel.getId())) {
            return false;
        }
        this.personnel.put(personnel.getId(), personnel);
        return true;
    }

    /**
     * Removes a personnel from the agency.
     * @param personnel The personnel to remove.
     * @return true if the personnel was removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        if (!this.personnel.containsKey(personnel.getId())) {
            return false;
        }
        this.personnel.remove(personnel.getId());
        return true;
    }

    /**
     * Calculates the total number of personnel in the agency.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        return personnel.size();
    }

    /**
     * Retrieves the list of personnel in the agency.
     * @return The list of personnel.
     */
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
}

 class Personnel {
    private String id;
    private String name;

public Personnel() {
    }
    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:44:17
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
