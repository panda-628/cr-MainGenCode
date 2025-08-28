import java.util.*;

 class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Gets the code of the regional directorate.
     * @return The code.
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the code of the regional directorate.
     * @param code The code to set.
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Gets the wording of the regional directorate.
     * @return The wording.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Sets the wording of the regional directorate.
     * @param wording The wording to set.
     */
    public void setWording(String wording) {
        this.wording = wording;
    }
}

 class Agency {
    private List<Personnel> employees = new ArrayList<>();

    /**
     * Gets the list of employees in the agency.
     * @return The list of employees.
     */
    public List<Personnel> getEmployees() {
        return employees;
    }

    /**
     * Sets the list of employees in the agency.
     * @param employees The list of employees to set.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    /**
     * Adds a personnel to the agency if they don't already exist.
     * @param personnel The personnel to add.
     * @return true if added successfully, otherwise false.
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees.stream().noneMatch(e -> e.getId().equals(personnel.getId()))) {
            employees.add(personnel);
            return true;
        }
        return false;
    }

    /**
     * Removes a personnel from the agency by their ID.
     * @param personnelId The ID of the personnel to remove.
     * @return true if removed successfully, otherwise false.
     */
    public boolean removeEmployee(String personnelId) {
        for (Personnel employee : employees) {
            if (employee.getId().equals(personnelId)) {
                employees.remove(employee);
                return true;
            }
        }
        return false;
    }
}

 class Personnel {
    private String id;
    private String name;

    /**
     * Gets the ID of the personnel.
     * @return The ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the personnel.
     * @param id The ID to set.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the name of the personnel.
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the personnel.
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }
}

 class Region {
    private RegionalDirectorate directorate = new RegionalDirectorate();
    private List<Agency> agencies = new ArrayList<>();

    /**
     * Gets the regional directorate of the region.
     * @return The regional directorate.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Sets the regional directorate of the region.
     * @param directorate The regional directorate to set.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Changes the regional directorate if the new code and wording are valid and different from the current ones.
     * @param code The new code.
     * @param wording The new wording.
     * @return true if the operation succeeds; otherwise, false.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code != null && !code.isEmpty() && wording != null && !wording.isEmpty() &&
            !code.equals(directorate.getCode()) && !wording.equals(directorate.getWording())) {
            directorate.setCode(code);
            directorate.setWording(wording);
            return true;
        }
        return false;
    }

    /**
     * Gets the list of agencies in the region.
     * @return The list of agencies.
     */
    public List<Agency> getAgencies() {
        return agencies;
    }

    /**
     * Sets the list of agencies in the region.
     * @param agencies The list of agencies to set.
     */
    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    /**
     * Adds an agency to the region if it doesn't already exist.
     * @param agency The agency to add.
     * @return true on success, otherwise false (if the agency already exists).
     */
    public boolean addAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            agencies.add(agency);
            return true;
        }
        return false;
    }

    /**
     * Removes an agency from the region and its personnel.
     * @param agency The agency to remove.
     * @return true on success, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.contains(agency)) {
            agencies.remove(agency);
            return true;
        }
        return false;
    }

    /**
     * Calculates the total number of personnel across all agencies in the region.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        return agencies.stream().mapToInt(agency -> agency.getEmployees().size()).sum();
    }

    /**
     * Retrieves a map of personnel and their respective agencies.
     * @return A map of personnel and their respective agencies; null if the region has no personnel.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> personnelDetails = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getEmployees()) {
                personnelDetails.put(personnel, agency);
            }
        }
        return personnelDetails;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:44:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
