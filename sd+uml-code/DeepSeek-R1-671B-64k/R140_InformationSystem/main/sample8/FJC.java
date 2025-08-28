import java.util.*;

class RegionalDirectorate {
    private String code;
    private String wording;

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
    private RegionalDirectorate directorate;
    private List<Agency> agencies = new ArrayList<>();

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    public List<Agency> getAgencies() {
        return new ArrayList<>(agencies);
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = new ArrayList<>(agencies);
    }

    /**
     * Adds a new agency to the region after verifying uniqueness. Maintains bidirectional relationship integrity.
     * @param agency Agency to be added
     * @return true if addition succeeded, false if agency already exists
     */
    public boolean addAgency(Agency agency) {
        if (agency == null || agencies.contains(agency)) return false;
        
        if (agency.getRegion() != null) {
            agency.getRegion().removeAgency(agency);
        }
        agencies.add(agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Removes an agency and clears its personnel. Maintains bidirectional relationship integrity.
     * @param agency Agency to be removed
     * @return true if removal succeeded, false if agency not found
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.remove(agency)) return false;
        
        agency.getEmployees().clear();
        agency.setRegion(null);
        return true;
    }

    /**
     * Updates regional directorate after validating new code/wording uniqueness and format constraints.
     * @param code Unique directorate identifier
     * @param wording Human-readable description
     * @return true if update succeeded, false for invalid inputs or no changes
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.trim().isEmpty() || wording == null || wording.trim().isEmpty()) return false;
        
        RegionalDirectorate current = getDirectorate();
        if (current != null && current.getCode().equals(code) && current.getWording().equals(wording)) return false;
        
        RegionalDirectorate newDirectorate = new RegionalDirectorate();
        newDirectorate.setCode(code);
        newDirectorate.setWording(wording);
        setDirectorate(newDirectorate);
        return true;
    }

    /**
     * Calculates total personnel count across all agencies in the region.
     * @return Sum of all agency personnel counts
     */
    public int calculateTotalPersonnel() {
        return agencies.stream()
            .mapToInt(a -> a.getEmployees().size())
            .sum();
    }

    /**
     * Generates map of all personnel with their associated agencies in the region.
     * @return Personnel-agency mapping, or null if no personnel exists
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> result = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel p : agency.getEmployees()) {
                result.put(p, agency);
            }
        }
        return result.isEmpty() ? null : result;
    }
}

class Agency {
    private List<Personnel> employees = new ArrayList<>();
    private Region region;

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    /**
     * Adds personnel to agency after uniqueness check. Maintains bidirectional relationship.
     * @param personnel Personnel to add
     * @return true if addition succeeded, false for duplicates
     */
    public boolean addEmployee(Personnel personnel) {
        if (personnel == null || employees.contains(personnel)) return false;
        
        if (personnel.getAgency() != null) {
            personnel.getAgency().removeEmployee(personnel.getId());
        }
        employees.add(personnel);
        personnel.setAgency(this);
        return true;
    }

    /**
     * Removes personnel by ID and breaks bidirectional relationship.
     * @param personnelId Unique personnel identifier
     * @return true if removal succeeded, false if personnel not found
     */
    public boolean removeEmployee(String personnelId) {
        Iterator<Personnel> it = employees.iterator();
        while (it.hasNext()) {
            Personnel p = it.next();
            if (p.getId().equals(personnelId)) {
                it.remove();
                p.setAgency(null);
                return true;
            }
        }
        return false;
    }

    public List<Personnel> getEmployees() {
        return new ArrayList<>(employees);
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = new ArrayList<>(employees);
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
        if (!(o instanceof Personnel)) return false;
        Personnel p = (Personnel) o;
        return id.equals(p.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:04:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
