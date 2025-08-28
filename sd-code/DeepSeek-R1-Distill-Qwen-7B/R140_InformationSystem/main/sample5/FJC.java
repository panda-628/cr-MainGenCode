import java.util.ArrayList;
import java.util.List;

 class Region {
    private Directorate directorate;
    private List<Agency> agencies;

public Region() {
    }
    public Directorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(Directorate newDirectorate) {
        if (newDirectorate.getCode().equals(directorate.getCode()) &&
            newDirectorate.getWording().equals(directorate.getWording())) {
            return false;
        }
        directorate = newDirectorate;
        return true;
    }

    public List<Agency> getAgtences() {
        return agencies;
    }

    public void setAgtences(List<Agency> newAgtences) {
        for (Agency agency : newAgtences) {
            if (agencies.contains(agency)) {
                return false;
            }
        }
        agencies.addAll(newAgtences);
        return true;
    }

    public boolean addAgency(Agency newAgency) {
        for (Agency existing : agencies) {
            if (existing.getCode().equals(newAgency.getCode()) &&
                existing.getWording().equals(newAgency.getWording())) {
                return false;
            }
        }
        agencies.add(newAgency);
        return true;
    }

    public boolean removeAgency(Agency agency) {
        for (int i = 0; i < agencies.size(); i++) {
            if (agencies.get(i).getCode().equals(agency.getCode()) &&
                agencies.get(i).getWording().equals(agency.getWording())) {
                agencies.remove(i);
                return true;
            }
        }
        return false;
    }
}

 class Agency {
    private Region region;
    private List<Personnel> personnel;

public Agency() {
    }
    public Region getRegion() {
        return region;
    }

    public void setRegion(Region newRegion) {
        if (newRegion.getDirectorate().getCode().equals(region.getDirectorate().getCode()) &&
            newRegion.getDirectorate().getWording().equals(region.getDirectorate().getWording())) {
            return false;
        }
        region = newRegion;
        return true;
    }

    public boolean addPersonnel(String name, Agency agency) {
        for (Personnel p : personnel) {
            if (p.getName().equals(name)) {
                return false;
            }
        }
        Personnel newPersonnel = new Personnel(name);
        newPersonnel.setAgency(agency);
        personnel.add(newPersonnel);
        return true;
    }

    public boolean removePersonnel(String name, Agency agency) {
        for (Personnel p : personnel) {
            if (p.getName().equals(name) && p.getAgency().equals(agency)) {
                personnel.remove(p);
                return true;
            }
        }
        return false;
    }

    public List<Personnel> getPersonnel() {
        return personnel;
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

    public Agency getAgency() {
        return agency;
    }

    public void setAgency(Agency agency) {
        this.agency = agency;
    }

    public boolean isUnique(String name, Agency agency) {
        for (Personnel p : getPersonnel()) {
            if (p.getName().equals(name) && p.getAgency().equals(agency)) {
                return false;
            }
        }
        return true;
    }
}

 class Directorate {
    private String code;
    private String wording;

public Directorate() {
    }
    public Directorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

    public String getCode() {
        return code;
    }

    public String getWording() {
        return wording;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:39:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample5\src\FJC.java:15: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample5\src\FJC.java:18: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample5\src\FJC.java:28: 错误: 不兼容的类型: 意外的返回值
                return false;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample5\src\FJC.java:32: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample5\src\FJC.java:37: 错误: 找不到符号
            if (existing.getCode().equals(newAgency.getCode()) &&
                        ^
  符号:   方法 getCode()
  位置: 类型为Agency的变量 existing
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample5\src\FJC.java:37: 错误: 找不到符号
            if (existing.getCode().equals(newAgency.getCode()) &&
                                                   ^
  符号:   方法 getCode()
  位置: 类型为Agency的变量 newAgency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample5\src\FJC.java:38: 错误: 找不到符号
                existing.getWording().equals(newAgency.getWording())) {
                        ^
  符号:   方法 getWording()
  位置: 类型为Agency的变量 existing
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample5\src\FJC.java:38: 错误: 找不到符号
                existing.getWording().equals(newAgency.getWording())) {
                                                      ^
  符号:   方法 getWording()
  位置: 类型为Agency的变量 newAgency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample5\src\FJC.java:48: 错误: 找不到符号
            if (agencies.get(i).getCode().equals(agency.getCode()) &&
                               ^
  符号:   方法 getCode()
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample5\src\FJC.java:48: 错误: 找不到符号
            if (agencies.get(i).getCode().equals(agency.getCode()) &&
                                                       ^
  符号:   方法 getCode()
  位置: 类型为Agency的变量 agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample5\src\FJC.java:49: 错误: 找不到符号
                agencies.get(i).getWording().equals(agency.getWording())) {
                               ^
  符号:   方法 getWording()
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample5\src\FJC.java:49: 错误: 找不到符号
                agencies.get(i).getWording().equals(agency.getWording())) {
                                                          ^
  符号:   方法 getWording()
  位置: 类型为Agency的变量 agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample5\src\FJC.java:69: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample5\src\FJC.java:72: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample5\src\FJC.java:81: 错误: 无法将类 Personnel中的构造器 Personnel应用到给定类型;
        Personnel newPersonnel = new Personnel(name);
                                 ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample5\src\FJC.java:123: 错误: 找不到符号
        for (Personnel p : getPersonnel()) {
                           ^
  符号:   方法 getPersonnel()
  位置: 类 Personnel
16 个错误
=== END COMPILE LOG ===*/
