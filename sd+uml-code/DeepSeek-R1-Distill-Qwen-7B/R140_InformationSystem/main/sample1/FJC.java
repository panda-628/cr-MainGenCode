import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

 class Region {
    private RegionalDirectorate directorate;

    public Region(RegionalDirectorate directorate) {
        this.directorate = directorate;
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
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    public boolean removeAgency(Agency agency) {
        int removed = 0;
        for (int i = 0; i < agencies.size(); i++) {
            Agency current = agencies.get(i);
            if (current.equals(agency)) {
                agencies.remove(i);
                for (Personnel p : current.getEmployees()) {
                    current.remove(p);
                    removed++;
                }
                return true;
            }
        }
        return false;
    }

    public boolean changeDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        RegionalDirectorate newDir = new RegionalDirectorate(code, wording);
        if (newDir.getCode() != getCode() || newDir.getWording() != getWording()) {
            setDirectorate(newDir);
            return true;
        }
        return false;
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
            for (Personnel p : agency.getEmployees()) {
                details.put(p, agency);
            }
        }
        return details;
    }
}

 class Agency {
    private List<Personnel> employees;

    public Agency(List<Personnel> employees) {
        this.employees = employees;
    }

    public List<Personnel> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    public boolean addEmployee(Personnel p) {
        if (employees.contains(p)) {
            return false;
        }
        employees.add(p);
        return true;
    }

    public boolean removeEmployee(Personnel p) {
        if (employees.contains(p)) {
            employees.remove(p);
            return true;
        }
        return false;
    }
}

 class Personnel {
    private List<Personnel> code; // Assuming code is a list of strings
    private List<Personnel> agencyIds;

    public Personnel(List<String> code, List<Integer> agencyIds) {
        this.code = code;
        this.agencyIds = agencyIds;
    }

    public List<String> getCode() {
        return code;
    }

    public List<Integer> getAgencyIds() {
        return agencyIds;
    }

    public boolean verifyAgencyId(String agencyId, int agencyId) {
        return agencyId != null && agencyId != "" && agencyId == this.getAgencyIds().get(0);
    }

    public boolean verifyCode(String code, String code) {
        return code != null && code != "" && !code.equals(this.getCode().get(0));
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:12:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:7: 错误: 找不到符号
    private RegionalDirectorate directorate;
            ^
  符号:   类 RegionalDirectorate
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:9: 错误: 找不到符号
    public Region(RegionalDirectorate directorate) {
                  ^
  符号:   类 RegionalDirectorate
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:14: 错误: 找不到符号
    public RegionalDirectorate getDirectorate() {
           ^
  符号:   类 RegionalDirectorate
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:18: 错误: 找不到符号
    public void setDirectorate(RegionalDirectorate directorate) {
                               ^
  符号:   类 RegionalDirectorate
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:134: 错误: 已在方法 verifyAgencyId中定义了变量 agencyId
    public boolean verifyAgencyId(String agencyId, int agencyId) {
                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:138: 错误: 已在方法 verifyCode中定义了变量 code
    public boolean verifyCode(String code, String code) {
                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:11: 错误: 找不到符号
        this.agencies = new ArrayList<>();
            ^
  符号: 变量 agencies
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:23: 错误: 找不到符号
        return agencies;
               ^
  符号:   变量 agencies
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:27: 错误: 找不到符号
        this.agencies = agencies;
            ^
  符号: 变量 agencies
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:31: 错误: 找不到符号
        if (agencies.contains(agency)) {
            ^
  符号:   变量 agencies
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:34: 错误: 找不到符号
        agencies.add(agency);
        ^
  符号:   变量 agencies
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:40: 错误: 找不到符号
        for (int i = 0; i < agencies.size(); i++) {
                            ^
  符号:   变量 agencies
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:41: 错误: 找不到符号
            Agency current = agencies.get(i);
                             ^
  符号:   变量 agencies
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:43: 错误: 找不到符号
                agencies.remove(i);
                ^
  符号:   变量 agencies
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:45: 错误: 找不到符号
                    current.remove(p);
                           ^
  符号:   方法 remove(Personnel)
  位置: 类型为Agency的变量 current
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:58: 错误: 找不到符号
        RegionalDirectorate newDir = new RegionalDirectorate(code, wording);
        ^
  符号:   类 RegionalDirectorate
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:58: 错误: 找不到符号
        RegionalDirectorate newDir = new RegionalDirectorate(code, wording);
                                         ^
  符号:   类 RegionalDirectorate
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:59: 错误: 找不到符号
        if (newDir.getCode() != getCode() || newDir.getWording() != getWording()) {
                                ^
  符号:   方法 getCode()
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:59: 错误: 找不到符号
        if (newDir.getCode() != getCode() || newDir.getWording() != getWording()) {
                                                                    ^
  符号:   方法 getWording()
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:68: 错误: 找不到符号
        for (Agency agency : agencies) {
                             ^
  符号:   变量 agencies
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:76: 错误: 找不到符号
        for (Agency agency : agencies) {
                             ^
  符号:   变量 agencies
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:122: 错误: 不兼容的类型: List<String>无法转换为List<Personnel>
        this.code = code;
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:123: 错误: 不兼容的类型: List<Integer>无法转换为List<Personnel>
        this.agencyIds = agencyIds;
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:127: 错误: 不兼容的类型: List<Personnel>无法转换为List<String>
        return code;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:131: 错误: 不兼容的类型: List<Personnel>无法转换为List<Integer>
        return agencyIds;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:135: 错误: 二元运算符 '!=' 的操作数类型错误
        return agencyId != null && agencyId != "" && agencyId == this.getAgencyIds().get(0);
                        ^
  第一个类型:  int
  第二个类型: <空值>
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:135: 错误: 二元运算符 '!=' 的操作数类型错误
        return agencyId != null && agencyId != "" && agencyId == this.getAgencyIds().get(0);
                                            ^
  第一个类型:  int
  第二个类型: String
27 个错误
=== END COMPILE LOG ===*/
