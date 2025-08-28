import java.util.*;

/**
 * Represents a regional directorate with a unique code and wording.
 */
 class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Constructs a RegionalDirectorate with specified code and wording.
     *
     * @param code     Unique identifier for the directorate
     * @param wording  Descriptive wording for the directorate
     * @throws IllegalArgumentException if code or wording is null or empty
     */
public RegionalDirectorate() {
    }
    public RegionalDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            throw new IllegalArgumentException("Code and wording must be non-null and non-empty");
        }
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RegionalDirectorate that = (RegionalDirectorate) o;
        return Objects.equals(code, that.code) && Objects.equals(wording, that.wording);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, wording);
    }
}

/**
 * Represents a personnel member within an agency.
 */
 class Personnel {
    private String id;
    private String name;
    private Agency agency;

public Personnel() {
    }
    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
    }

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

    public Agency getAgency() {
        return agency;
    }

    void setAgency(Agency agency) {
        this.agency = agency;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Personnel personnel = (Personnel) o;
        return Objects.equals(id, personnel.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

/**
 * Represents an agency within a region, containing personnel.
 */
 class Agency {
    private String id;
    private String name;
    private Region region;
    private Set<Personnel> personnelSet = new HashSet<>();

public Agency() {
    }
    public Agency(String id, String name) {
        this.id = id;
        this.name = name;
    }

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

    public Region getRegion() {
        return region;
    }

    void setRegion(Region region) {
        this.region = region;
    }

    public Set<Personnel> getPersonnelSet() {
        return Collections.unmodifiableSet(personnelSet);
    }

    /**
     * Adds personnel to this agency.
     *
     * @param personnel The personnel to add
     * @return true if personnel was added successfully, false if personnel already exists in agency
     * @throws IllegalArgumentException if personnel is null
     */
    public boolean addPersonnel(Personnel personnel) {
        if (personnel == null) {
            throw new IllegalArgumentException("Personnel must not be null");
        }
        if (personnelSet.contains(personnel)) {
            return false;
        }
        personnelSet.add(personnel);
        personnel.setAgency(this);
        return true;
    }

    /**
     * Removes personnel from this agency.
     *
     * @param personnel The personnel to remove
     * @return true if personnel was removed successfully, false if personnel not found in agency
     * @throws IllegalArgumentException if personnel is null
     */
    public boolean removePersonnel(Personnel personnel) {
        if (personnel == null) {
            throw new IllegalArgumentException("Personnel must not be null");
        }
        if (!personnelSet.contains(personnel)) {
            return false;
        }
        personnelSet.remove(personnel);
        personnel.setAgency(null);
        return true;
    }

    /**
     * Removes all personnel from this agency.
     */
    public void clearPersonnel() {
        Iterator<Personnel> iterator = personnelSet.iterator();
        while (iterator.hasNext()) {
            Personnel p = iterator.next();
            p.setAgency(null);
            iterator.remove();
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Agency agency = (Agency) o;
        return Objects.equals(id, agency.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

/**
 * Represents a region managed by a regional directorate, containing agencies.
 */
 class Region {
    private RegionalDirectorate regionalDirectorate;
    private Set<Agency> agencies = new HashSet<>();

    /**
     * Sets or changes the regional directorate.
     *
     * @param directorate The new regional directorate
     * @return true if directorate was set successfully, false if directorate is invalid or same as current
     * @throws IllegalArgumentException if directorate is null
     */
public Region() {
    }
    public boolean setRegionalDirectorate(RegionalDirectorate directorate) {
        if (directorate == null) {
            throw new IllegalArgumentException("Directorate must not be null");
        }
        if (directorate.getCode() == null || directorate.getCode().isEmpty() || 
            directorate.getWording() == null || directorate.getWording().isEmpty()) {
            return false;
        }
        if (Objects.equals(regionalDirectorate, directorate)) {
            return false;
        }
        this.regionalDirectorate = directorate;
        return true;
    }

    /**
     * Adds an agency to the region.
     *
     * @param agency The agency to add
     * @return true if agency was added successfully, false if agency already exists in region
     * @throws IllegalArgumentException if agency is null
     */
    public boolean addAgency(Agency agency) {
        if (agency == null) {
            throw new IllegalArgumentException("Agency must not be null");
        }
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Removes an agency from the region and clears its personnel.
     *
     * @param agency The agency to remove
     * @return true if agency was removed successfully, false if agency not found in region
     * @throws IllegalArgumentException if agency is null
     */
    public boolean removeAgency(Agency agency) {
        if (agency == null) {
            throw new IllegalArgumentException("Agency must not be null");
        }
        if (!agencies.contains(agency)) {
            return false;
        }
        agencies.remove(agency);
        agency.clearPersonnel();
        agency.setRegion(null);
        return true;
    }

    /**
     * Calculates total personnel count in the region.
     *
     * @return Total number of personnel across all agencies in the region (0 if empty)
     */
    public int calculateTotalPersonnel() {
        int count = 0;
        for (Agency agency : agencies) {
            count += agency.getPersonnelSet().size();
        }
        return count;
    }

    /**
     * Retrieves personnel details (personnel and their agency) for the region.
     *
     * @return List of personnel details if region has personnel; otherwise null
     */
    public List<PersonnelDetail> listPersonnelDetails() {
        List<PersonnelDetail> details = new ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getPersonnelSet()) {
                details.add(new PersonnelDetail(personnel, agency));
            }
        }
        return details.isEmpty() ? null : details;
    }

    public RegionalDirectorate getRegionalDirectorate() {
        return regionalDirectorate;
    }

    public Set<Agency> getAgencies() {
        return Collections.unmodifiableSet(agencies);
    }

    /**
     * Inner class representing personnel details with agency reference.
     */
    public static class PersonnelDetail {
        private final Personnel personnel;
        private final Agency agency;

        public PersonnelDetail(Personnel personnel, Agency agency) {
            this.personnel = personnel;
            this.agency = agency;
        }

        public Personnel getPersonnel() {
            return personnel;
        }

        public Agency getAgency() {
            return agency;
        }
    }
}     return agency;
        }
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:09:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
