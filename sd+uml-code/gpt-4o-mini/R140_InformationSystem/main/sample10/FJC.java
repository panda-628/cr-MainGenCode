import java.util.*;

 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    public Region() {
        this.agencies = new ArrayList<>();
    }

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Change the regional directorate if the new code and wording are valid.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return True if the directorate was changed successfully, otherwise false.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (directorate != null && !(directorate.getCode().equals(code) && directorate.getWording().equals(wording))) {
            this.directorate.setCode(code);
            this.directorate.setWording(wording);
            return true;
        }
        return false;
    }

    /**
     * Add a new agency to the region if it is unique.
     * @param agency The agency to be added.
     * @return True if added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        for (Agency a : agencies) {
            if (a.equals(agency)) {
                return false; // Agency already exists
            }
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Remove an agency from the region. 
     * Also removes all personnel in the agency.
     * @param agency The agency to be removed.
     * @return True if removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.removeAllEmployees(); // Assuming this method is defined in Agency
            return true;
        }
        return false;
    }

    /**
     * Calculate the total number of personnel in the region.
     * @return The total number of personnel, or 0 if there are none.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieve a map of personnel details by their agency.
     * @return A map of personnel and their corresponding agency, or null if no personnel exist.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> personnelDetails = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getEmployees()) {
                personnelDetails.put(personnel, agency);
            }
        }
        return personnelDetails.isEmpty() ? null : personnelDetails;
    }

    public List<Agency> getAgencies() {
        return agencies;
    }
}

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
    private List<Personnel> employees;

    public Agency() {
        this.employees = new ArrayList<>();
    }

    /**
     * Add a new personnel to the agency if it is unique.
     * @param personnel The personnel to be added.
     * @return True if added successfully, otherwise false.
     */
    public boolean addEmployee(Personnel personnel) {
        for (Personnel p : employees) {
            if (p.equals(personnel)) {
                return false; // Personnel already exists
            }
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Remove a personnel from the agency.
     * @param personnelId The ID of the personnel to be removed.
     * @return True if removed successfully, otherwise false.
     */
    public boolean removeEmployee(String personnelId) {
        return employees.removeIf(p -> p.getId().equals(personnelId));
    }

    /**
     * Remove all employees from the agency.
     */
    public void removeAllEmployees() {
        employees.clear();
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }
}

class Personnel {
    private String id;
    private String name;

    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // Override equals and hashCode for proper comparison in lists
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Personnel personnel = (Personnel) obj;
        return id.equals(personnel.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
/*=== COMPILE LOG ===
2025-06-30 14:47:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
