import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

class RegionalDirectorate {
    private String code;
    private String wording;

    public RegionalDirectorate() {}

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RegionalDirectorate that = (RegionalDirectorate) o;
        return Objects.equals(code, that.code) && 
               Objects.equals(wording, that.wording);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, wording);
    }
}

class Agency {
    private String id;
    private String name;
    private Set<Personnel> personnelSet = new HashSet<>();

    public Agency() {}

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

    public Set<Personnel> getPersonnelSet() {
        return personnelSet;
    }

    public void setPersonnelSet(Set<Personnel> personnelSet) {
        this.personnelSet = personnelSet;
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
    private String name;

    public Personnel() {}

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

 class Region {
    private RegionalDirectorate directorate;
    private Set<Agency> agencies = new HashSet<>();

public Region() {
    }
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    public Set<Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(Set<Agency> agencies) {
        this.agencies = agencies;
    }

    /**
     * Adds an agency to the region if it doesn't already exist.
     * @param agency Agency to add
     * @return true if agency was added, false if agency already exists
     */
    public boolean addAgency(Agency agency) {
        if (agency == null) {
            return false;
        }
        return agencies.add(agency);
    }

    /**
     * Removes an agency and all its personnel.
     * @param agency Agency to remove
     * @return true if agency was removed, false if agency doesn't exist
     */
    public boolean removeAgency(Agency agency) {
        if (agency == null) {
            return false;
        }
        if (agencies.remove(agency)) {
            agency.getPersonnelSet().clear();
            return true;
        }
        return false;
    }

    /**
     * Adds personnel to an agency if personnel doesn't exist in that agency.
     * @param agency Target agency
     * @param personnel Personnel to add
     * @return true if personnel was added, false if personnel already exists
     */
    public boolean addPersonnelToAgency(Agency agency, Personnel personnel) {
        if (agency == null || personnel == null || !agencies.contains(agency)) {
            return false;
        }
        return agency.getPersonnelSet().add(personnel);
    }

    /**
     * Removes personnel from an agency.
     * @param agency Target agency
     * @param personnel Personnel to remove
     * @return true if personnel was removed, false if personnel doesn't exist
     */
    public boolean removePersonnelFromAgency(Agency agency, Personnel personnel) {
        if (agency == null || personnel == null || !agencies.contains(agency)) {
            return false;
        }
        return agency.getPersonnelSet().remove(personnel);
    }

    /**
     * Sets or changes the regional directorate with validation.
     * @param directorate New directorate
     * @return true if directorate was set/changed, false for invalid input or same directorate
     */
    public boolean setRegionalDirectorate(RegionalDirectorate directorate) {
        if (directorate == null || 
            directorate.getCode() == null || directorate.getCode().isEmpty() || 
            directorate.getWording() == null || directorate.getWording().isEmpty()) {
            return false;
        }
        
        if (this.directorate == null) {
            this.directorate = directorate;
            return true;
        }
        
        if (this.directorate.equals(directorate)) {
            return false;
        }
        
        this.directorate = directorate;
        return true;
    }

    /**
     * Calculates total personnel across all agencies in the region.
     * @return Total personnel count (0 if no personnel)
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnelSet().size();
        }
        return total;
    }

    /**
     * Retrieves personnel details in the region.
     * @return List of personnel details or null if no personnel exists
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

    public static class PersonnelDetail {
        private Personnel personnel;
        private Agency agency;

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
2025-07-01 17:14:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
