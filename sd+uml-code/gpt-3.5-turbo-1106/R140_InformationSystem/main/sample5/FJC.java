import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    // Getter and Setter for directorate
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    // Method to change directorate
    /**
     * Change the regional directorate.
     * @param code The code of the new directorate
     * @param wording The wording of the new directorate
     * @return true if the operation succeeds; otherwise, false
     */
    public boolean changeDirectorate(String code, String wording) {
        if (directorate.getCode().equals(code) && directorate.getWording().equals(wording)) {
            return false;
        } else {
            directorate.setCode(code);
            directorate.setWording(wording);
            return true;
        }
    }

    // Getter and Setter for agencies
    public List<Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    // Method to add agency
    /**
     * Add a new agency to the region.
     * @param agency The agency to be added
     * @return true on success, otherwise false
     */
    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false;
        } else {
            agencies.add(agency);
            return true;
        }
    }

    // Method to remove agency
    /**
     * Remove an agency from the region.
     * @param agency The agency to be removed
     * @return true on success, otherwise false
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.contains(agency)) {
            agencies.remove(agency);
            return true;
        } else {
            return false;
        }
    }

    // Method to calculate total personnel
    /**
     * Calculate total personnel in the region.
     * @return The sum of all personnel across all agencies in the region. Return 0 if the region exists but has no personnel.
     */
    public int calculateTotalPersonnel() {
        int totalPersonnel = 0;
        for (Agency agency : agencies) {
            totalPersonnel += agency.getEmployees().size();
        }
        return totalPersonnel;
    }

    // Method to retrieve personnel details
    /**
     * Retrieve and list personnel details (personnel and their agency) by region.
     * @return A map of personnel and their agency. Return null if the region has no personnel.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        if (calculateTotalPersonnel() > 0) {
            Map<Personnel, Agency> personnelDetails = new HashMap<>();
            for (Agency agency : agencies) {
                for (Personnel personnel : agency.getEmployees()) {
                    personnelDetails.put(personnel, agency);
                }
            }
            return personnelDetails;
        } else {
            return null;
        }
    }
}

class RegionalDirectorate {
    private String code;
    private String wording;

    // Getter and Setter for code
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    // Getter and Setter for wording
    public String getWording() {
        return wording;
    }

    public void setWording(String wording) {
        this.wording = wording;
    }
}

class Agency {
    private List<Personnel> employees;

    // Method to add employee
    /**
     * Add personnel to the agency.
     * @param personnel The personnel to be added
     * @return true if added successfully, otherwise false
     */
    public boolean addEmployee(Personnel personnel) {
        if (employees.contains(personnel)) {
            return false;
        } else {
            employees.add(personnel);
            return true;
        }
    }

    // Method to remove employee
    /**
     * Remove personnel from the agency.
     * @param personnelId The ID of the personnel to be removed
     * @return true if removed successfully, otherwise false
     */
    public boolean removeEmployee(String personnelId) {
        for (Personnel personnel : employees) {
            if (personnel.getId().equals(personnelId)) {
                employees.remove(personnel);
                return true;
            }
        }
        return false;
    }

    // Getter and Setter for employees
    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }
}

class Personnel {
    private String id;

    // Getter and Setter for id
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
/*=== COMPILE LOG ===
2025-06-29 04:30:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
