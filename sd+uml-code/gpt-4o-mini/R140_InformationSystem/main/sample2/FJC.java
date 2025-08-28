import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    public Region() {
        agencies = new ArrayList<>();
    }

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Change the regional directorate if the new code and wording are different.
     * @param code The new code for the regional directorate.
     * @param wording The new wording for the regional directorate.
     * @return True if the directorate was changed successfully; otherwise, false.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (directorate == null || (directorate.getCode().equals(code) && directorate.getWording().equals(wording))) {
            return false;
        }
        directorate.setCode(code);
        directorate.setWording(wording);
        return true;
    }

    /**
     * Adds a new agency to the region if it is unique.
     * @param agency The agency to add.
     * @return True if the agency was added successfully; otherwise, false.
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
     * Removes an agency from the region and its personnel.
     * @param agency The agency to remove.
     * @return True if the agency was removed successfully; otherwise, false.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.clearEmployees(); // Clear personnel in agency
            return true;
        }
        return false;
    }

    /**
     * Calculates the total number of personnel in all agencies in the region.
     * @return Total number of personnel; returns 0 if no personnel exist.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieves the details of all personnel in the region along with their agencies.
     * @return A map of personnel and their respective agencies; returns null if no personnel exist.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> personnelMap = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getEmployees()) {
                personnelMap.put(personnel, agency);
            }
        }
        return personnelMap.isEmpty() ? null : personnelMap;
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
        employees = new ArrayList<>();
    }

    /**
     * Adds a unique personnel to the agency.
     * @param personnel The personnel to add.
     * @return True if the personnel was added successfully; otherwise, false.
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
     * Removes a personnel from the agency.
     * @param personnelId The ID of the personnel to remove.
     * @return True if the personnel was removed successfully; otherwise, false.
     */
    public boolean removeEmployee(String personnelId) {
        return employees.removeIf(p -> p.getId().equals(personnelId));
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }
    
    public void clearEmployees() {
        employees.clear();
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

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
/*=== COMPILE LOG ===
2025-06-30 14:44:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
