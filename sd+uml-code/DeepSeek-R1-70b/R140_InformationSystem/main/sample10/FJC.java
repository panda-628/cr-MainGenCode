import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Personnel personnel = (Personnel) o;
        return java.util.Objects.equals(id, personnel.id);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id);
    }
}

class Agency {
    private List<Personnel> employees;

    public Agency() {
        this.employees = new ArrayList<>();
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    public boolean addEmployee(Personnel personnel) {
        if (personnel == null) {
            return false;
        }
        if (!employees.contains(personnel)) {
            employees.add(personnel);
            return true;
        }
        return false;
    }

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

    public List<Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    public boolean addAgency(Agency agency) {
        if (agency == null) {
            return false;
        }
        if (!agencies.contains(agency)) {
            agencies.add(agency);
            return true;
        }
        return false;
    }

    public boolean removeAgency(Agency agency) {
        if (agencies.contains(agency)) {
            agencies.remove(agency);
            agency.getEmployees().clear();
            return true;
        }
        return false;
    }

    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        RegionalDirectorate current = getDirectorate();
        if (current == null) {
            setDirectorate(new RegionalDirectorate(code, wording));
            return true;
        }
        if (current.getCode().equals(code) && current.getWording().equals(wording)) {
            return false;
        }
        setDirectorate(new RegionalDirectorate(code, wording));
        return true;
    }

    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> personnelMap = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel employee : agency.getEmployees()) {
                personnelMap.put(employee, agency);
            }
        }
        return personnelMap.isEmpty() ? null : personnelMap;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:55:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
