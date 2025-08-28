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
        return agencies;
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    /**
     * Adds an agency to the region if it does not already exist and is not part of another region.
     * @param agency The agency to be added
     * @return true if the agency was successfully added, false otherwise
     */
    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency) || agency.getRegion() != null) {
            return false;
        }
        agencies.add(agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Removes an agency from the region and clears its personnel associations.
     * @param agency The agency to be removed
     * @return true if the agency was successfully removed, false otherwise
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.getEmployees().clear();
            agency.setRegion(null);
            return true;
        }
        return false;
    }

    /**
     * Updates the regional directorate's code and wording after validating inputs and checking for changes.
     * @param code New directorate code (non-empty)
     * @param wording New directorate wording (non-empty)
     * @return true if directorate was updated, false if invalid input or no change needed
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.trim().isEmpty() || wording == null || wording.trim().isEmpty()) {
            return false;
        }

        RegionalDirectorate current = getDirectorate();
        if (current == null) {
            RegionalDirectorate newDirectorate = new RegionalDirectorate();
            newDirectorate.setCode(code);
            newDirectorate.setWording(wording);
            setDirectorate(newDirectorate);
            return true;
        } else {
            if (current.getCode().equals(code) && current.getWording().equals(wording)) {
                return false;
            }
            current.setCode(code);
            current.setWording(wording);
            return true;
        }
    }

    /**
     * Calculates the total number of personnel across all agencies in the region.
     * @return Total personnel count in the region
     */
    public int calculateTotalPersonnel() {
        return agencies.stream()
                .mapToInt(agency -> agency.getEmployees().size())
                .sum();
    }

    /**
     * Retrieves all personnel details mapped to their respective agencies in the region.
     * @return Map of personnel to agencies, or null if no personnel exist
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
}

 class Agency {
    private List<Personnel> employees = new ArrayList<>();
    private Region region;

    /**
     * Adds a unique personnel to the agency.
     * @param personnel The personnel to add
     * @return true if added successfully, false if duplicate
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
     * @param personnelId ID of the personnel to remove
     * @return true if removed successfully, false if not found
     */
    public boolean removeEmployee(String personnelId) {
        Iterator<Personnel> iterator = employees.iterator();
        while (iterator.hasNext()) {
            Personnel p = iterator.next();
            if (p.getPersonnelId().equals(personnelId)) {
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
        this.region = region;
    }
}

 class Personnel {
    private String personnelId;

    public Personnel(String personnelId) {
        this.personnelId = personnelId;
    }

    public String getPersonnelId() {
        return personnelId;
    }

    public void setPersonnelId(String personnelId) {
        this.personnelId = personnelId;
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
/*=== COMPILE LOG ===
2025-06-27 13:04:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
