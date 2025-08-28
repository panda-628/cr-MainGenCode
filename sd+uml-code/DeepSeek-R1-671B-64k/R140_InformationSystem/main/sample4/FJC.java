import java.util.*;
import java.util.stream.Collectors;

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

 class Agency {
    private List<Personnel> employees = new ArrayList<>();
    private Region region;

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    /**
     * Adds a personnel to the agency after verifying ID uniqueness.
     * @param personnel The personnel to add
     * @return true if added successfully, false if duplicate ID exists
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees.stream().anyMatch(p -> p.getId().equals(personnel.getId()))) {
            return false;
        }
        employees.add(personnel);
        personnel.setAgency(this);
        return true;
    }

    /**
     * Removes personnel by ID and clears bidirectional reference
     * @param personnelId Unique identifier of personnel
     * @return true if found and removed, false otherwise
     */
    public boolean removeEmployee(String personnelId) {
        Iterator<Personnel> iterator = employees.iterator();
        while (iterator.hasNext()) {
            Personnel p = iterator.next();
            if (p.getId().equals(personnelId)) {
                iterator.remove();
                p.setAgency(null);
                return true;
            }
        }
        return false;
    }
}

 class Personnel {
    private String id;
    private Agency agency;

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

 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies = new ArrayList<>();

    /**
     * Adds agency with bidirectional reference management
     * @param agency Agency to register in region
     * @return true if added, false if duplicate
     */
    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Removes agency and cascades personnel cleanup
     * @param agency Agency to remove
     * @return true if removed, false if not found
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.getEmployees().forEach(p -> p.setAgency(null));
            agency.getEmployees().clear();
            agency.setRegion(null);
            return true;
        }
        return false;
    }

    /**
     * Updates regional directorate with validation checks
     * @param code New directorate code
     * @param wording New directorate description
     * @return true if updated, false if invalid or duplicate
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isBlank() || wording == null || wording.isBlank()) {
            return false;
        }
        
        if (directorate != null && 
            directorate.getCode().equals(code) && 
            directorate.getWording().equals(wording)) {
            return false;
        }
        
        RegionalDirectorate rd = new RegionalDirectorate();
        rd.setCode(code);
        rd.setWording(wording);
        this.directorate = rd;
        return true;
    }

    /**
     * Calculates total headcount across all agencies
     * @return Sum of personnel counts, 0 if empty
     */
    public int calculateTotalPersonnel() {
        return agencies.stream()
            .mapToInt(a -> a.getEmployees().size())
            .sum();
    }

    /**
     * Generates personnel-agency relationship mapping
     * @return Map of personnel to their agency, null if empty
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> details = new HashMap<>();
        agencies.forEach(a -> 
            a.getEmployees().forEach(p -> details.put(p, a))
        );
        return details.isEmpty() ? null : details;
    }

    // Standard accessors
    public RegionalDirectorate getDirectorate() { return directorate; }
    public void setDirectorate(RegionalDirectorate directorate) { 
        this.directorate = directorate; 
    }
    public List<Agency> getAgencies() { return agencies; }
    public void setAgencies(List<Agency> agencies) { 
        this.agencies = agencies; 
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:04:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
