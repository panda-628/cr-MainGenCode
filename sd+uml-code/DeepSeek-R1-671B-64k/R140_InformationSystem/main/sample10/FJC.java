import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

 class RegionalDirectorate {
    private String code;
    private String wording;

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

 class Personnel {
    private String id;
    private Agency agency;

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

 class Agency {
    private List<Personnel> employees = new ArrayList<>();
    private Region region;

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        for (Personnel p : this.employees) {
            p.setAgency(null);
        }
        this.employees.clear();
        for (Personnel p : employees) {
            if (p.getAgency() != null) {
                p.getAgency().removeEmployee(p.getId());
            }
            p.setAgency(this);
            this.employees.add(p);
        }
    }

    public boolean addEmployee(Personnel personnel) {
        if (personnel == null || employees.contains(personnel)) {
            return false;
        }
        if (personnel.getAgency() != null) {
            return false;
        }
        employees.add(personnel);
        personnel.setAgency(this);
        return true;
    }

    public boolean removeEmployee(String personnelId) {
        for (Personnel p : employees) {
            if (p.getId().equals(personnelId)) {
                employees.remove(p);
                p.setAgency(null);
                return true;
            }
        }
        return false;
    }

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }
}

 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies = new ArrayList<>();

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    public List<Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(List<Agency> agencies) {
        for (Agency agency : this.agencies) {
            agency.setRegion(null);
        }
        this.agencies.clear();
        for (Agency agency : agencies) {
            addAgency(agency);
        }
    }

    /**
     * Adds a new agency to the region after verifying uniqueness and regional association.
     * @param agency The agency to add
     * @return true if successfully added, false if already exists or belongs to another region
     */
    public boolean addAgency(Agency agency) {
        if (agency == null || agencies.contains(agency)) {
            return false;
        }
        if (agency.getRegion() != null) {
            return false;
        }
        agencies.add(agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Removes an agency from the region and clears its personnel associations.
     * @param agency The agency to remove
     * @return true if successfully removed, false if agency not found
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.setRegion(null);
            for (Personnel p : agency.getEmployees()) {
                p.setAgency(null);
            }
            agency.getEmployees().clear();
            return true;
        }
        return false;
    }

    /**
     * Updates the regional directorate's details after validating inputs and changes.
     * @param code New directorate code
     * @param wording New directorate description
     * @return true if updated, false for invalid inputs or duplicate values
     * @throws IllegalStateException if directorate is uninitialized
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        RegionalDirectorate current = getDirectorate();
        if (current == null) {
            throw new IllegalStateException("Regional directorate not initialized");
        }
        if (code.equals(current.getCode()) && wording.equals(current.getWording())) {
            return false;
        }
        current.setCode(code);
        current.setWording(wording);
        return true;
    }

    /**
     * Calculates the total number of personnel across all agencies in the region.
     * @return Total personnel count, 0 if no personnel
     */
    public int calculateTotalPersonnel() {
        return agencies.stream()
                .mapToInt(agency -> agency.getEmployees().size())
                .sum();
    }

    /**
     * Retrieves personnel details with their associated agencies for the entire region.
     * @return Map of personnel to agencies, or null if no personnel exist
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> details = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel p : agency.getEmployees()) {
                details.put(p, agency);
            }
        }
        return details.isEmpty() ? null : details;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:04:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
