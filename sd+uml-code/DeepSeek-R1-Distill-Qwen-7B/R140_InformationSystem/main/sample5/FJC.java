import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    public Region() {
        this.diretta = null;
        this.agencies = new ArrayList<>();
    }

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.diretta = directorate;
    }

    public boolean changeDirectorate(String newCode, String newWord) {
        if (newCode == null || newWord == null || newCode.isEmpty() || newWord.isEmpty()) {
            return false;
        }
        RegionalDirectorate current = getDirectorate();
        if (current != null && current.getCode().equals(newCode) && current.getWording().equals(newWord)) {
            return false;
        }
        setDirectorate(new);
        return true;
    }

    public List<Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    public boolean addAgency(Agency agency) {
        for (Agency a : getAgencies()) {
            if (a.equals(agency)) {
                return false;
            }
        }
        add(agency);
        return true;
    }

    public boolean removeAgency(Agency agency) {
        for (int i = 0; i < getAgencies().size(); i++) {
            if (getAgencies().get(i).equals(agency)) {
                getAgencies().remove(i);
                return true;
            }
        }
        return false;
    }

    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : getAgencies()) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> personnelMap = new HashMap<>();
        for (Agency agency : getAgencies()) {
            for (Personnel personnel : agency.getEmployees()) {
                personnelMap.put(personnel, agency);
            }
        }
        return personnelMap;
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
        for (Personnel p : getEmployees()) {
            if (p.equals(personnel)) {
                return false;
            }
        }
        add(personnel);
        return true;
    }

    public boolean removeEmployee(String playerId) {
        for (int i = 0; i < getEmployees().size(); i++) {
            if (getEmployees().get(i).getId().equals(playerId)) {
                getEmployees().remove(i);
                return true;
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:11:34
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample5\src\FJC.java:31: 错误: 需要<标识符>
        setDirectorate(new);
                          ^
1 个错误
=== END COMPILE LOG ===*/
