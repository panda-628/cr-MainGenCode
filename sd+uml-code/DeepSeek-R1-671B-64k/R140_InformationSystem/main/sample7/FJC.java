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

 class Personnel {
    private String personnelId;
    private Agency agency;

    public String getPersonnelId() {
        return personnelId;
    }

    public void setPersonnelId(String personnelId) {
        this.personnelId = personnelId;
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
        return Objects.equals(personnelId, personnel.personnelId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(personnelId);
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
     * Adds a personnel to the agency if they have a unique ID.
     * @param personnel the personnel to add
     * @return true if added successfully, false otherwise
     */
    public boolean addEmployee(Personnel personnel) {
        if (personnel == null || employees.contains(personnel)) return false;
        for (Personnel emp : employees) {
            if (emp.getPersonnelId().equals(personnel.getPersonnelId())) return false;
        }
        employees.add(personnel);
        personnel.setAgency(this);
        return true;
    }

    /**
     * Removes a personnel by their ID and clears their agency reference.
     * @param personnelId the ID of the personnel to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeEmployee(String personnelId) {
        Iterator<Personnel> iterator = employees.iterator();
        while (iterator.hasNext()) {
            Personnel emp = iterator.next();
            if (emp.getPersonnelId().equals(personnelId)) {
                emp.setAgency(null);
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    /**
     * Clears all employees and their agency references.
     */
    public void clearEmployees() {
        Iterator<Personnel> iterator = employees.iterator();
        while (iterator.hasNext()) {
            iterator.next().setAgency(null);
            iterator.remove();
        }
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
        this.agencies = agencies;
    }

    /**
     * Changes the regional directorate after validating new parameters.
     * @param code new directorate code
     * @param wording new directorate wording
     * @return true if changed successfully, false otherwise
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
     * Adds an agency to the region with bidirectional reference management.
     * @param agency agency to add
     * @return true if added successfully, false otherwise
     */
    public boolean addAgency(Agency agency) {
        if (agency == null || agencies.contains(agency)) return false;
        agencies.add(agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Removes an agency and clears all associated personnel references.
     * @param agency agency to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeAgency(Agency agency) {
        if (agency == null || !agencies.contains(agency)) return false;
        agencies.remove(agency);
        agency.setRegion(null);
        agency.clearEmployees();
        return true;
    }

    /**
     * Calculates total personnel count across all agencies.
     * @return total number of personnel in the region
     */
    public int calculateTotalPersonnel() {
        return agencies.stream().mapToInt(a -> a.getEmployees().size()).sum();
    }

    /**
     * Retrieves personnel details mapped to their agencies.
     * @return map of personnel-agency pairs, or null if empty
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> details = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel emp : agency.getEmployees()) {
                details.put(emp, agency);
            }
        }
        return details.isEmpty() ? null : details;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:05:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
