package personnel_management;

import java.util.*;

 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    public Region() {
        this.direttaire = new RegionalDirectorate();
        this.agencies = new ArrayList<>();
    }

    public RegionalDirectorate getDirectorate() {
        return this.direttaire;
    }

    public void setDirectorate(RegionalDirectorate directorate) {
        this.direttaire = directorate;
    }

    public boolean changeDirectorate(String code, String wording) {
        if (code == null || wording == null || code.equals(direttaire.getCode()) && wording.equals(direttaire.getWording())) {
            return false;
        }
        this.direttaire.setCode(code);
        this.direttaire.setWording(wording);
        return true;
    }

    public List<Agency> getAgencies() {
        return this.agencies;
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    public boolean addAgency(Agency agency) {
        if (containsThisAgencies(agency)) {
            return false;
        }
        agency.setRegion(this);
        this.agencies.add(agency);
        return true;
    }

    public boolean removeAgency(Agency agency) {
        int index = this.agencies.indexOf(agency);
        if (index == -1) {
            return false;
        }
        Agency removedAgency = this.agencies.remove(index);
        if (removedAgency != null) {
            removedAgency.setRegion(null);
        }
        return true;
    }

    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : this.agencies) {
            total += agency.getEmployees().size();
        }
        return total;
    }

    public Map<Personnel, Agency> retrievePersonnelDetails() {
        Map<Personnel, Agency> details = new HashMap<>();
        for (Agency agency : this.agencies) {
            for (Personnel personnel : agency.getEmployees()) {
                details.put(personnel, agency);
            }
        }
        return details;
    }
}

 class RegionalDirectorate {
    private String code;
    private String wording;

    public RegionalDirectorate() {
        this.code = "";
        this.wording = "";
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getWording() {
        return this.wording;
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

    public void addEmployee(Personnel personnel) {
        if (containsThisEmployees(personnel)) {
            return false;
        }
        personnel.setAgency(this);
        this.employees.add(personnel);
        return true;
    }

    public boolean removeEmployee(String playerId) {
        int index = this.employees.indexOf(personnelWithId(personnel, playerId));
        if (index == -1) {
            return false;
        }
        Agency removedEmployee = this.employees.remove(index);
        if (removedEmployee != null) {
            removedEmployee.setAgency(null);
        }
        return true;
    }

    private Agency personnelWithId(Agent personnel, String playerId) {
        for (int i = 0; i < this.employees.size(); i++) {
            if (this.employees.get(i).getId() == playerId) {
                return this.employees.get(i);
            }
        }
        return null;
    }

    public List<Personnel> getEmployees() {
        return this.employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }
}

 class Personnel {
    private String id;

    public Personnel(String id) {
        this.id = id;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:11:09
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:133: 错误: 找不到符号
    private Agency personnelWithId(Agent personnel, String playerId) {
                                   ^
  符号:   类 Agent
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:10: 错误: 找不到符号
        this.direttaire = new RegionalDirectorate();
            ^
  符号: 变量 direttaire
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:15: 错误: 找不到符号
        return this.direttaire;
                   ^
  符号: 变量 direttaire
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:19: 错误: 找不到符号
        this.direttaire = directorate;
            ^
  符号: 变量 direttaire
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:23: 错误: 找不到符号
        if (code == null || wording == null || code.equals(direttaire.getCode()) && wording.equals(direttaire.getWording())) {
                                                           ^
  符号:   变量 direttaire
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:23: 错误: 找不到符号
        if (code == null || wording == null || code.equals(direttaire.getCode()) && wording.equals(direttaire.getWording())) {
                                                                                                   ^
  符号:   变量 direttaire
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:26: 错误: 找不到符号
        this.direttaire.setCode(code);
            ^
  符号: 变量 direttaire
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:27: 错误: 找不到符号
        this.direttaire.setWording(wording);
            ^
  符号: 变量 direttaire
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:40: 错误: 找不到符号
        if (containsThisAgencies(agency)) {
            ^
  符号:   方法 containsThisAgencies(Agency)
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:43: 错误: 找不到符号
        agency.setRegion(this);
              ^
  符号:   方法 setRegion(Region)
  位置: 类型为Agency的变量 agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:55: 错误: 找不到符号
            removedAgency.setRegion(null);
                         ^
  符号:   方法 setRegion(<空值>)
  位置: 类型为Agency的变量 removedAgency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:113: 错误: 找不到符号
        if (containsThisEmployees(personnel)) {
            ^
  符号:   方法 containsThisEmployees(Personnel)
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:114: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:116: 错误: 找不到符号
        personnel.setAgency(this);
                 ^
  符号:   方法 setAgency(Agency)
  位置: 类型为Personnel的变量 personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:118: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:122: 错误: 找不到符号
        int index = this.employees.indexOf(personnelWithId(personnel, playerId));
                                                           ^
  符号:   变量 personnel
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:126: 错误: 不兼容的类型: Personnel无法转换为Agency
        Agency removedEmployee = this.employees.remove(index);
                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:128: 错误: 找不到符号
            removedEmployee.setAgency(null);
                           ^
  符号:   方法 setAgency(<空值>)
  位置: 类型为Agency的变量 removedEmployee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:136: 错误: 不兼容的类型: Personnel无法转换为Agency
                return this.employees.get(i);
                                         ^
19 个错误
=== END COMPILE LOG ===*/
