// RegionalDirectorate.java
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

// Personnel.java
class Personnel {
    private String id;
    private String name;
    private String role;

    public Personnel(String id, String name, String role) {
        this.id = id;
        this.name = name;
        this.role = role;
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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}

// Agency.java
import java.util.ArrayList;
import java.util.List;

class Agency {
    private List<Personnel> employees;

    public Agency() {
        this.employees = new ArrayList<>();
    }

    public boolean addEmployee(Personnel personnel) {
        if (!employees.contains(personnel)) {
            return employees.add(personnel);
        }
        return false;
    }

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

// Region.java
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    public Region() {
        this.directorate = null;
        this.agencies = new ArrayList<>();
    }

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        if (directorate == null) {
            directorate = new RegionalDirectorate(code, wording);
            return true;
        }
        if (directorate.getCode().equals(code) && directorate.getWording().equals(wording)) {
            return false;
        }
        directorate.setCode(code);
        directorate.setWording(wording);
        return true;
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
        return agencies.add(agency);
    }

    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.clearEmployees();
            return true;
        }
        return false;
    }

    public int calculateTotalPersonnel() {
        return agencies.stream().mapToInt(Agency::getEmployees::size).sum();
    }

    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> details = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getEmployees()) {
                details.put(personnel, agency);
            }
        }
        return details.isEmpty() ? null : details;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:38:09
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample3\src\FJC.java:66: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample3\src\FJC.java:67: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample3\src\FJC.java:101: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample3\src\FJC.java:102: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample3\src\FJC.java:103: 错误: 需要 class、interface、enum 或 record
import java.util.Map;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample3\src\FJC.java:104: 错误: 需要 class、interface、enum 或 record
import java.util.HashMap;
^
6 个错误
=== END COMPILE LOG ===*/
