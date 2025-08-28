import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class Region {
    private RegionalDirectorate directorate;
    private List< Agency > agencies;

    public Region() {
        this(directorate, agencies);
    }

    private Region(RegionalDirectorate directorate, List< Agency > agencies) {
        this.diretorate = directorate;
        this.agencies = agencies;
    }

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.diretorate = directorate;
    }

    public List< Agency > getAgencies() {
        return agencies;
    }

    public void setAgencies(List< Agency > agencies) {
        this.agencies = agencies;
    }

    public boolean addAgency(Agency agency) {
        if (isAgencyUnique(agency)) {
            setAgencies(getAgencies().add(agency));
            return true;
        } else {
            return false;
        }
    }

    public boolean removeAgency(Agency agency) {
        Agency removed = getAgencies().remove(agency);
        if (removed != null) {
            return true;
        } else {
            return false;
        }
    }

    public boolean changeDirectorate(String code, String wording) {
        RegionalDirectorate newDir = new RegionalDirectorate(code, wording);
        if (newDir.getCode() != getDirectorate().getCode() || newDir.getWording() != getDirectorate().getWording()) {
            setDirectorate(newDir);
            return true;
        } else {
            return false;
        }
    }

    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : getAgencies()) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> details = new HashMap<>();
        for (Agency agency : getAgencies()) {
            for (Personnel personnel : agency.getEmployees()) {
                details.put(personnel, agency);
            }
        }
        return details;
    }

    private boolean isAgencyUnique(Agency agency) {
        for (Agency current : getAgencies()) {
            if (current == agency) {
                return false;
            }
        }
        return true;
    }
}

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

 class Agency {
    private List<Personnel> employees;
    private Region region;

    public Agency() {
        this(employees, region);
    }

    private Agency(List<Personnel> employees, Region region) {
        this.employees = employees;
        this.region = region;
    }

    public void addEmployee(Personnel personnel) {
        if (isEmployeeUnique(personnel)) {
            employees.add(personnel);
            return true;
        } else {
            return false;
        }
    }

    public boolean isEmployeeUnique(Personnel personnel) {
        for (Personnel p : getEmployees()) {
            if (p == personnel) {
                return false;
            }
        }
        return true;
    }

    public boolean removeEmployee(Personnel id) {
        Personnel removed = getEmployees().removeFirst();
        if (removed != null && removed.getId() == id) {
            return true;
        } else {
            return false;
        }
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    @Override
 interface Personnel {
    String getId();
}
/*=== COMPILE LOG ===
2025-06-29 03:11:36
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample4\src\FJC.java:168: 错误: 进行语法分析时已到达文件结尾
}
 ^
1 个错误
=== END COMPILE LOG ===*/
