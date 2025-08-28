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
    private String id;

    public Personnel(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    /**
     * Adds a new personnel to the agency. Verifies personnel uniqueness by ID.
     * @param personnel the personnel to add
     * @return true if added successfully, false if personnel already exists
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees.contains(personnel)) {
            return false;
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Removes a personnel from the agency by ID.
     * @param personnelId the ID of the personnel to remove
     * @return true if removed successfully, false if personnel not found
     */
    public boolean removeEmployee(String personnelId) {
        Iterator<Personnel> iterator = employees.iterator();
        while (iterator.hasNext()) {
            Personnel p = iterator.next();
            if (p.getId().equals(personnelId)) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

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
        if (this.region == region) {
            return;
        }
        Region oldRegion = this.region;
        this.region = region;
        if (oldRegion != null) {
            oldRegion.removeAgencyWithoutUpdatingRegion(this);
        }
        if (region != null) {
            region.addAgencyWithoutUpdatingRegion(this);
        }
    }
}

 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies = new ArrayList<>();

    /**
     * Adds an agency to the region. Ensures agency uniqueness.
     * @param agency the agency to add
     * @return true if added successfully, false if agency already exists
     */
    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        agency.setRegion(this);
        return true;
    }

    boolean addAgencyWithoutUpdatingRegion(Agency agency) {
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region and clears its personnel.
     * @param agency the agency to remove
     * @return true if removed successfully, false if agency not found
     */
    public boolean removeAgency(Agency agency) {
        boolean removed = agencies.remove(agency);
        if (removed) {
            agency.getEmployees().clear();
            agency.setRegion(null);
        }
        return removed;
    }

    boolean removeAgencyWithoutUpdatingRegion(Agency agency) {
        return agencies.remove(agency);
    }

    /**
     * Changes the regional directorate after validating input parameters.
     * @param code the new directorate code
     * @param wording the new directorate wording
     * @return true if changed successfully, false if validation fails
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.trim().isEmpty() || wording == null || wording.trim().isEmpty()) {
            return false;
        }
        RegionalDirectorate current = getDirectorate();
        if (current != null && current.getCode().equals(code) && current.getWording().equals(wording)) {
            return false;
        }
        RegionalDirectorate newDirectorate = new RegionalDirectorate();
        newDirectorate.setCode(code);
        newDirectorate.setWording(wording);
        setDirectorate(newDirectorate);
        return true;
    }

    /**
     * Calculates total personnel across all agencies in the region.
     * @return the total number of personnel
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieves personnel details mapped to their respective agencies.
     * @return a map of personnel to agencies, or null if empty
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> details = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel employee : agency.getEmployees()) {
                details.put(employee, agency);
            }
        }
        return details.isEmpty() ? null : details;
    }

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
}
/*=== COMPILE LOG ===
2025-06-27 13:06:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
