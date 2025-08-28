import java.util.*;
import java.util.stream.Collectors;

 class RegionalDirectorate {
    private final String code;
    private final String wording;

public RegionalDirectorate() {
    }
    public RegionalDirectorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

    public String getCode() {
        return code;
    }

    public String getWording() {
        return wording;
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

 class Region {
    private RegionalDirectorate directorate;
    private final Set<Agency> agencies = new HashSet<>();

public Region() {
    }
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public Set<Agency> getAgencies() {
        return Collections.unmodifiableSet(agencies);
    }

    /**
     * Sets or changes the regional directorate for this region.
     * 
     * @param newDirectorate The new regional directorate to be set
     * @return true if the directorate is successfully set, false if the new directorate is invalid or identical to the current one
     */
    public boolean setRegionalDirectorate(RegionalDirectorate newDirectorate) {
        if (newDirectorate == null || 
            newDirectorate.getCode() == null || newDirectorate.getCode().isEmpty() || 
            newDirectorate.getWording() == null || newDirectorate.getWording().isEmpty()) {
            return false;
        }
        if (directorate != null && directorate.equals(newDirectorate)) {
            return false;
        }
        directorate = newDirectorate;
        return true;
    }

    /**
     * Adds an agency to this region. The agency must have a unique ID within the region.
     * 
     * @param agency The agency to be added
     * @return true if the agency is added successfully, false if the agency already exists or is null
     */
    public boolean addAgency(Agency agency) {
        if (agency == null) {
            return false;
        }
        if (agencies.contains(agency)) {
            return false;
        }
        if (agency.getRegion() != null) {
            agency.getRegion().removeAgency(agency);
        }
        agencies.add(agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Removes an agency from this region and clears all its personnel.
     * 
     * @param agency The agency to be removed
     * @return true if the agency is removed successfully, false if the agency is not in this region
     */
    public boolean removeAgency(Agency agency) {
        if (agency == null || !agencies.contains(agency)) {
            return false;
        }
        agency.removeAllPersonnel();
        agencies.remove(agency);
        agency.setRegion(null);
        return true;
    }

    /**
     * Calculates the total number of personnel across all agencies in the region.
     * 
     * @return Total count of personnel, or 0 if there are no agencies or personnel
     */
    public int calculateTotalPersonnel() {
        return agencies.stream()
                .mapToInt(agency -> agency.getPersonnel().size())
                .sum();
    }

    /**
     * Retrieves personnel details (personnel and their agency) for the entire region.
     * 
     * @return A list of PersonnelDetails objects, or null if no personnel exist
     */
    public List<PersonnelDetails> listPersonnelDetails() {
        List<PersonnelDetails> details = new ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getPersonnel()) {
                details.add(new PersonnelDetails(personnel, agency));
            }
        }
        return details.isEmpty() ? null : details;
    }

    public static class PersonnelDetails {
        private final Personnel personnel;
        private final Agency agency;

        public PersonnelDetails(Personnel personnel, Agency agency) {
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
}      return agency;
        }
    }
}

 class Agency {
    private String id;
    private Region region;
    private final Set<Personnel> personnelSet = new HashSet<>();

public Agency() {
    }
    public Agency(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    public Set<Personnel> getPersonnel() {
        return Collections.unmodifiableSet(personnelSet);
    }

    /**
     * Adds personnel to this agency. The personnel must have a unique ID within the agency.
     * 
     * @param person The personnel to be added
     * @return true if the personnel is added successfully, false if the personnel already exists or is null
     */
    public boolean addPersonnel(Personnel person) {
        if (person == null || personnelSet.contains(person)) {
            return false;
        }
        if (person.getAgency() != null) {
            person.getAgency().removePersonnel(person);
        }
        personnelSet.add(person);
        person.setAgency(this);
        return true;
    }

    /**
     * Removes personnel from this agency.
     * 
     * @param person The personnel to be removed
     * @return true if the personnel is removed successfully, false if the personnel is not in this agency
     */
    public boolean removePersonnel(Personnel person) {
        if (person == null || !personnelSet.contains(person)) {
            return false;
        }
        personnelSet.remove(person);
        person.setAgency(null);
        return true;
    }

    /**
     * Removes all personnel from this agency.
     */
    public void removeAllPersonnel() {
        Iterator<Personnel> iterator = personnelSet.iterator();
        while (iterator.hasNext()) {
            Personnel person = iterator.next();
            person.setAgency(null);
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

 class Personnel {
    private String id;
    private Agency agency;

public Personnel() {
    }
    public Personnel(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Agency getAgency() {
        return agency;
    }

    public void setAgency(Agency agency) {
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
/*=== COMPILE LOG ===
2025-07-01 17:08:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
