import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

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
    private Region region;
    private List<Personnel> employees = new ArrayList<>();

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    /**
     * Adds a personnel to the agency if they don't already exist
     * @param personnel Personnel to add
     * @return true if added successfully, false if duplicate exists
     */
    public boolean addEmployee(Personnel personnel) {
        for (Personnel emp : employees) {
            if (emp.getId().equals(personnel.getId())) {
                return false;
            }
        }
        employees.add(personnel);
        return true;
    }

    /**
     * Removes personnel by ID from the agency
     * @param personnelId ID of personnel to remove
     * @return true if removed, false if not found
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
     * Changes regional directorate with validation checks
     * @param code New directorate code (non-empty)
     * @param wording New directorate wording (non-empty)
     * @return true if updated, false for invalid input or no change
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.trim().isEmpty() || wording == null || wording.trim().isEmpty()) {
            return false;
        }
        
        if (directorate != null 
            && directorate.getCode().equals(code) 
            && directorate.getWording().equals(wording)) {
            return false;
        }
        
        RegionalDirectorate newDirectorate = new RegionalDirectorate();
        newDirectorate.setCode(code);
        newDirectorate.setWording(wording);
        this.directorate = newDirectorate;
        return true;
    }

    /**
     * Adds an agency to the region with uniqueness check
     * @param agency Agency to add
     * @return true if added, false for duplicates or existing region assignment
     */
    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency) || (agency.getRegion() != null && agency.getRegion() != this)) {
            return false;
        }
        agencies.add(agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Removes an agency and clears its personnel
     * @param agency Agency to remove
     * @return true if removed, false if not found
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
     * Calculates total personnel across all agencies
     * @return Sum of personnel counts
     */
    public int calculateTotalPersonnel() {
        return agencies.stream()
            .mapToInt(a -> a.getEmployees().size())
            .sum();
    }

    /**
     * Retrieves personnel details mapped to their agencies
     * @return Map of personnel-agency pairs, null if empty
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
2025-06-27 13:03:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
