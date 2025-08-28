import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    public boolean changeDirectorate(String code, String wording) {
        if (this.directorate.getCode().equals(code) && this.directorate.getWording().equals(wording)) {
            return false;
        } else {
            this.directorate.setCode(code);
            this.directorate.setWording(wording);
            return true;
        }
    }

    public List<Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    public boolean removeAgency(Agency agency) {
        if (agencies.contains(agency)) {
            agencies.remove(agency);
            return true;
        }
        return false;
    }

    public int calculateTotalPersonnel() {
        int totalPersonnel = 0;
        for (Agency agency : agencies) {
            totalPersonnel += agency.getEmployees().size();
        }
        return totalPersonnel;
    }

    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> personnelDetails = new HashMap<>();
        for (Agency agency : agencies) {
            List<Personnel> employees = agency.getEmployees();
            for (Personnel personnel : employees) {
                personnelDetails.put(personnel, agency);
            }
        }
        if (personnelDetails.isEmpty()) {
            return null;
        } else {
            return personnelDetails;
        }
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

    public boolean addEmployee(Personnel personnel) {
        if (employees.contains(personnel)) {
            return false;
        }
        employees.add(personnel);
        return true;
    }

    public boolean removeEmployee(String personnelId) {
        for (Personnel personnel : employees) {
            if (personnel.getId().equals(personnelId)) {
                employees.remove(personnel);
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
}

class Personnel {
    private String id;
    private String name;
    private String designation;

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

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }
}
/*=== COMPILE LOG ===
2025-06-29 04:38:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
