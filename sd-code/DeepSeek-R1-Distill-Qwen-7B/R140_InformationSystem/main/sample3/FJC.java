import java.util.ArrayList;
import java.util.List;

 class Region {
    private List<Agency> agencies;
    private Agency directorate;
    private String code;
    private String name;

public Region() {
    }
    public Agency getDirectorate() {
        return directorate;
    }

    public void setDirectorate(Agency newDirectorate) {
        if (newDirectorate.getCode().equals(code) && newDirectorate.getName().equals(name)) {
            return false;
        }
        directorate = newDirectorate;
        return true;
    }

    public List<Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(List<Agency> newAgencies) {
        this.agencies = newAgencies;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String newCode) {
        this.code = newCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        this.name = newName;
    }

    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    public boolean removeAgency(Agency agency) {
        int index = -1;
        for (int i = 0; i < agencies.size(); i++) {
            if (agencies.get(i) == agency) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            return false;
        }
        agencies.remove(index);
        Agency foundAgency = agencies.get(index);
        for (Personnel p : foundAgency.getPersonnel()) {
            p.setAgency(null);
            p.removeFromAgency();
        }
        return true;
    }

    public List<Personnel> getPersonnel() {
        List<Personnel> result = new ArrayList<>();
        for (Agency agency : agencies) {
            result.addAll(agency.getPersonnel());
        }
        return result;
    }

    public List<Personnel> retrievePersonnel() {
        List<Personnel> personnel = getPersonnel();
        return personnel.isEmpty() ? null : personnel;
    }
}

 class Agency {
    private Region region;
    private Agency directorate;
    private String code;
    private String name;

public Agency() {
    }
    public Agency getDirectorate() {
        return directorate;
    }

    public void setDirectorate(Agency newDirectorate) {
        if (newDirectorate.getCode().equals(code) && newDirectorate.getName().equals(name)) {
            return false;
        }
        directorate = newDirectorate;
        return true;
    }

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    public boolean addPersonnel(Personnel personnel) {
        for (Personnel p : getPersonnel()) {
            if (p == personnel) {
                return false;
            }
        }
        getPersonnel().add(personnel);
        return true;
    }

    public boolean removePersonnel(Personnel personnel) {
        for (Personnel p : getPersonnel()) {
            if (p == personnel) {
                getPersonnel().remove(p);
                return true;
            }
        }
        return false;
    }

    public List<Personnel> getPersonnel() {
        return getPersonnel();
    }

    public List<Personnel> retrievePersonnelByRegion() {
        return retrievePersonnel();
    }
}

 class Personnel {
    private String name;
    private Agency agency;

public Personnel() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAgency() {
        return agency;
    }

    public void setAgency(Agency agency) {
        this.agency = agency;
    }

    public boolean isUnique(String name) {
        return name != null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:39:14
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample3\src\FJC.java:15: 错误: 找不到符号
        if (newDirectorate.getCode().equals(code) && newDirectorate.getName().equals(name)) {
                          ^
  符号:   方法 getCode()
  位置: 类型为Agency的变量 newDirectorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample3\src\FJC.java:15: 错误: 找不到符号
        if (newDirectorate.getCode().equals(code) && newDirectorate.getName().equals(name)) {
                                                                   ^
  符号:   方法 getName()
  位置: 类型为Agency的变量 newDirectorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample3\src\FJC.java:16: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample3\src\FJC.java:19: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample3\src\FJC.java:69: 错误: 找不到符号
            p.removeFromAgency();
             ^
  符号:   方法 removeFromAgency()
  位置: 类型为Personnel的变量 p
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample3\src\FJC.java:99: 错误: 找不到符号
        if (newDirectorate.getCode().equals(code) && newDirectorate.getName().equals(name)) {
                          ^
  符号:   方法 getCode()
  位置: 类型为Agency的变量 newDirectorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample3\src\FJC.java:99: 错误: 找不到符号
        if (newDirectorate.getCode().equals(code) && newDirectorate.getName().equals(name)) {
                                                                   ^
  符号:   方法 getName()
  位置: 类型为Agency的变量 newDirectorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample3\src\FJC.java:100: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample3\src\FJC.java:103: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample3\src\FJC.java:139: 错误: 找不到符号
        return retrievePersonnel();
               ^
  符号:   方法 retrievePersonnel()
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample3\src\FJC.java:156: 错误: 不兼容的类型: Agency无法转换为String
        return agency;
               ^
11 个错误
=== END COMPILE LOG ===*/
