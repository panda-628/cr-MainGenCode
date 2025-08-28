import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Class representing a region with a directorate and agencies.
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
     * Changes the regional directorate with new code and wording.
     * @param code The new code for the directorate.
     * @param wording The new wording for the directorate.
     * @return true if the directorate was changed successfully; false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (directorate == null) {
            directorate = new RegionalDirectorate(code, wording);
            return true;
        }
        if (directorate.getCode().equals(code) && directorate.getWording().equals(wording)) {
            return false; // No change
        }
        directorate.setCode(code);
        directorate.setWording(wording);
        return true;
    }

    /**
     * Adds an agency to the region if it is unique.
     * @param agency The agency to add.
     * @return true if added successfully; false if agency already exists.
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
     * Removes an agency from the region.
     * @param agency The agency to remove.
     * @return true if removed successfully; false if agency does not exist.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.clearPersonnel(); // Remove personnel in agency
            return true;
        }
        return false; // Agency does not exist
    }

    /**
     * Calculates the total number of personnel across all agencies in the region.
     * @return The total number of personnel; 0 if no personnel exist.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    /**
     * Retrieves a map of personnel details by their agency.
     * @return A map of personnel and their corresponding agency; null if no personnel exist.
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
}

// Class representing a regional directorate.
class RegionalDirectorate {
    private String code;
    private String wording;

    public RegionalDirectorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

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

// Class representing an agency with its personnel.
class Agency {
    private List<Personnel> employees;

    public Agency() {
        this.employees = new ArrayList<>();
    }

    /**
     * Adds a personnel member to the agency if they are unique.
     * @param personnel The personnel to add.
     * @return true if added successfully; false if personnel already exists.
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
     * Removes a personnel member from the agency.
     * @param personnelId The unique ID of the personnel to remove.
     * @return true if removed successfully; false if personnel does not exist.
     */
    public boolean removeEmployee(String personnelId) {
        return employees.removeIf(personnel -> personnel.getId().equals(personnelId));
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    public void clearPersonnel() {
        employees.clear(); // Clear all personnel in this agency
    }
}

// Class representing personnel with basic attributes.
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

    // Override equals() and hashCode() for proper comparison in collections.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Personnel)) return false;
        Personnel other = (Personnel) obj;
        return this.id.equals(other.id); // Assuming ID is unique for personnel
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
/*=== COMPILE LOG ===
2025-06-30 14:50:34
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
