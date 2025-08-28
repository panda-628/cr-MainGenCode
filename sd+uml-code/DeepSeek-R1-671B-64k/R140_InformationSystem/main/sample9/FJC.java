import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies = new ArrayList<>();

    /**
     * Sets or changes the regional directorate. Validates the new code and wording and ensures they are not the same as the current ones.
     *
     * @param code    The code of the new directorate, must not be null or empty.
     * @param wording The wording of the new directorate, must not be null or empty.
     * @return true if the directorate was changed successfully, false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }

        RegionalDirectorate current = getDirectorate();
        if (current != null && current.getCode().equals(code) && current.getWording().equals(wording)) {
            return false;
        }

        setDirectorate(new RegionalDirectorate(code, wording));
        return true;
    }

    /**
     * Adds an agency to the region if it does not already exist.
     *
     * @param agency The agency to add.
     * @return true if the agency was added, false if it already exists.
     */
    public boolean addAgency(Agency agency) {
        if (agency == null || agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region and clears its personnel.
     *
     * @param agency The agency to remove.
     * @return true if the agency was removed, false if it did not exist.
     */
    public boolean removeAgency(Agency agency) {
        boolean removed = agencies.remove(agency);
        if (removed) {
            agency.getEmployees().clear();
        }
        return removed;
    }

    /**
     * Calculates the total number of personnel across all agencies in the region.
     *
     * @return Total count of personnel, or 0 if none exist.
     */
    public int calculateTotalPersonnel() {
        return agencies.stream()
                .mapToInt(agency -> agency.getEmployees().size())
                .sum();
    }

    /**
     * Retrieves details of all personnel in the region with their associated agencies.
     *
     * @return List of personnel details, or null if no personnel exist.
     */
    public List<PersonnelDetail> retrievePersonnelDetails() {
        List<PersonnelDetail> details = new ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getEmployees()) {
                details.add(new PersonnelDetail(personnel, agency));
            }
        }
        return details.isEmpty() ? null : details;
    }

    // Getters and setters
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

    public static class PersonnelDetail {
        private final Personnel personnel;
        private final Agency agency;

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
}

class RegionalDirectorate {
    private String code;
    private String wording;

    public RegionalDirectorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

    // Getters and setters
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
    private String code;
    private List<Personnel> employees = new ArrayList<>();

    public Agency(String code) {
        this.code = code;
    }

    /**
     * Adds a personnel to the agency if they do not already exist.
     *
     * @param personnel The personnel to add.
     * @return true if added successfully, false if personnel is null or already exists.
     */
    public boolean addEmployee(Personnel personnel) {
        if (personnel == null || employees.contains(personnel)) {
            return false;
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Removes a personnel from the agency by their ID.
     *
     * @param personnelId The ID of the personnel to remove.
     * @return true if removed successfully, false if personnel does not exist.
     */
    public boolean removeEmployee(String personnelId) {
        return employees.removeIf(p -> p.getId().equals(personnelId));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Agency agency = (Agency) o;
        return code.equals(agency.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }

    // Getters and setters
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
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

    public Personnel(String id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Personnel personnel = (Personnel) o;
        return id.equals(personnel.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:05:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
