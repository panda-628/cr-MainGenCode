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

class Agency {
    private String code;
    private List<Personnel> employees = new ArrayList<>();

    public Agency(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Adds a personnel to the agency ensuring uniqueness by personnel ID.
     * @param personnel The personnel to add
     * @return true if added successfully, false if personnel ID already exists
     */
    public boolean addEmployee(Personnel personnel) {
        if (personnel == null || personnel.getId() == null) return false;
        for (Personnel emp : employees) {
            if (emp.getId().equals(personnel.getId())) return false;
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Removes a personnel from the agency by their ID.
     * @param personnelId The ID of the personnel to remove
     * @return true if removed successfully, false if not found
     */
    public boolean removeEmployee(String personnelId) {
        Iterator<Personnel> iterator = employees.iterator();
        while (iterator.hasNext()) {
            Personnel emp = iterator.next();
            if (emp.getId().equals(personnelId)) {
                iterator.remove();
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

    /**
     * Clears all personnel from this agency.
     */
    public void clearEmployees() {
        employees.clear();
    }
}

class Personnel {
    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    /**
     * Changes the regional directorate after validating new parameters.
     * @param newCode Non-null and non-empty directorate code
     * @param newWording Non-null and non-empty directorate wording
     * @return true if changed successfully, false otherwise
     */
    public boolean changeDirectorate(String newCode, String newWording) {
        if (newCode == null || newCode.isEmpty() || newWording == null || newWording.isEmpty()) return false;
        if (directorate != null && directorate.getCode().equals(newCode) && directorate.getWording().equals(newWording)) {
            return false;
        }
        RegionalDirectorate newDir = new RegionalDirectorate();
        newDir.setCode(newCode);
        newDir.setWording(newWording);
        this.directorate = newDir;
        return true;
    }

    public List<Agency> getAgencies() {
        return new ArrayList<>(agencies);
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = new ArrayList<>(agencies);
    }

    /**
     * Adds an agency to the region with uniqueness check by agency code.
     * @param agency The agency to add
     * @return true if added, false if duplicate code exists
     */
    public boolean addAgency(Agency agency) {
        if (agency == null) return false;
        for (Agency a : agencies) {
            if (a.getCode().equals(agency.getCode())) return false;
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency and clears its personnel.
     * @param agency The agency to remove
     * @return true if removed successfully, false if not found
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.clearEmployees();
            return true;
        }
        return false;
    }

    /**
     * Calculates total personnel across all agencies in the region.
     * @return Total count of personnel, 0 if none
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieves personnel details with their associated agencies.
     * @return List of personnel-agency pairs, null if no personnel
     */
    public List<AbstractMap.SimpleEntry<Personnel, Agency>> retrievePersonnelDetails() {
        List<AbstractMap.SimpleEntry<Personnel, Agency>> details = new ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel emp : agency.getEmployees()) {
                details.add(new AbstractMap.SimpleEntry<>(emp, agency));
            }
        }
        return details.isEmpty() ? null : details;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:04:39
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
