package {{ PackageName }}; // Replace {{ PackageName }} with the actual package name.

import java.util.*;

 class Region {
    private final RegionalDirectorate directorate;
    private final List<Agency> agencies;

    public Region() {
        this(directorate, agencies);
    }

    private Region(RegionalDirectorate directorate, List<Agency> agencies) {
        this.diretorate = directorate;
        this.agencies = agencies;
    }

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.diretorate = directorate;
    }

    public boolean changeDirectorate(String code, String wording) {
        if (code.equals(code) && wording.equals(wording)) {
            return false;
        }
        this.diretorate = new RegionalDirectorate(code, wording);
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
        agencies.add(agency);
        return true;
    }

    public boolean removeAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            return false;
        }
        agencies.remove(agency);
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
        Map<Personnel, Agency> details = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getEmployees()) {
                details.put(personnel, agency);
            }
        }
        return details;
    }
}

 class RegionalDirectorate {
    private final String code;
    private final String wording;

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

 class Agency {
    private final List<Personnel> employees;

    public Agency() {
        this.employees = new ArrayList<>();
    }

    public Agency(List<Personnel> employees) {
        this.employees = employees;
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    public boolean addEmployee(Personnel personnel) {
        if (employees.contains(personnel)) {
            return false;
        }
        employees.add(personnel);
        return true;
    }

    public boolean removeEmployee(Personnel personnel) {
        if (!employees.contains(personnel)) {
            return false;
        }
        employees.remove(personnel);
        return true;
    }
}

 interface Personnel {
    String getName();
    String getId();
    String getRole();

    boolean equals(Object obj);
    int hashCode();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(name, ((Personnel) obj).getName()) &&
               Objects.equals(id, ((Personnel) obj).getId()) &&
               Objects.equals(role, ((Personnel) obj).getRole());
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = result * 31 + name.hashCode();
        result = result * 31 + id.hashCode();
        result = result * 31 + role.hashCode();
        return result;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:11:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample9\src\FJC.java:1: 错误: 需要<标识符>
package {{ PackageName }}; // Replace {{ PackageName }} with the actual package name.
       ^
1 个错误
=== END COMPILE LOG ===*/
