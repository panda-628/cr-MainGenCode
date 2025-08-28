// Region class
import java.util.ArrayList;
import java.util.List;

 class Region {
    private List<Agency> agencies;
    private Directorate directorate;

public Region() {
    }
    public Region(List<Agency> agencies, Directorate directorate) {
        this.agencies = agencies;
        this.directorate = directorate;
    }

    public void addAgency(Agency agency) {
        if (isAgencyUnique(agency)) {
            agencies.add(agency);
            return true;
        } else {
            return false;
        }
    }

    public boolean isAgencyUnique(Agency agency) {
        for (Agency existing : agencies) {
            if (existing == agency) {
                return false;
            }
        }
        return true;
    }

    public boolean removeAgency(Agency agency) {
        List<Agency> newAgencies = new ArrayList<>();
        for (Agency existing : agencies) {
            if (existing != agency) {
                newAgencies.add(existing);
            }
        }
        agencies = newAgencies;
        return true;
    }

    public void setDirectorate(Directorate newDirectorate) {
        if (newDirectorate.getCode() == getCode() && newDirectorate.getWord() == getWord()) {
            return false;
        }
        directorate = newDirectorate;
        return true;
    }

    public List<Agency> getAgencies() {
        return agencies;
    }

    public Directorate getDirectorate() {
        return directorate;
    }

    @Override
    public String toString() {
        return "Region with agencies: " + agencies + " and directorate: " + directorate;
    }
}

// Agency class
 class Agency {
    private List<Personnel> personnel;

    public Agency() {
        this.personnel = new ArrayList<>();
    }

    public void addPersonnel(Personnel personnel) {
        if (isPersonnelUnique(personnel)) {
            personnel.add(personnel);
            return true;
        } else {
            return false;
        }
    }

    public boolean isPersonnelUnique(Personnel personnel) {
        for (Personnel existing : personnel.getPersonnel()) {
            if (existing == personnel) {
                return false;
            }
        }
        return true;
    }

    public void removePersonnel(Personnel personnel) {
        List<Personnel> newPersonnel = new ArrayList<>();
        for (Personnel existing : personnel.getPersonnel()) {
            if (existing != personnel) {
                newPersonnel.add(existing);
            }
        }
        personnel.setPersonnel(newPersonnel);
        return true;
    }

    public List<Personnel> getPersonnel() {
        return personnel;
    }

    @Override
    public String toString() {
        return "Agency with " + personnel.size() + " personnel";
    }
}

// Personnel class
 class Personnel {
    private String name;
    private String role;

public Personnel() {
    }
    public Personnel(String name, String role) {
        this.name = name;
        this.role = role;
    }

    @Override
    public String toString() {
        return "Personnel: " + name + " (" + role + ")";
    }
}

// Directorate class
 class Directorate {
    private String code;
    private String wording;

    public Directorate() {
        this.code = "";
        this.wording = "";
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setWord(String word) {
        this.wording = word;
    }

    public boolean isValid() {
        return code != "" && wording != "";
    }

    public String getCode() {
        return code;
    }

    public String getWord() {
        return wording;
    }

    @Override
    public String toString() {
        return "Directorate with code: " + code + " and wording: " + wording;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:38:14
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample9\src\FJC.java:17: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample9\src\FJC.java:19: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample9\src\FJC.java:44: 错误: 找不到符号
        if (newDirectorate.getCode() == getCode() && newDirectorate.getWord() == getWord()) {
                                        ^
  符号:   方法 getCode()
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample9\src\FJC.java:44: 错误: 找不到符号
        if (newDirectorate.getCode() == getCode() && newDirectorate.getWord() == getWord()) {
                                                                                 ^
  符号:   方法 getWord()
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample9\src\FJC.java:45: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample9\src\FJC.java:48: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample9\src\FJC.java:75: 错误: 找不到符号
            personnel.add(personnel);
                     ^
  符号:   方法 add(Personnel)
  位置: 类型为Personnel的变量 personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample9\src\FJC.java:76: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample9\src\FJC.java:78: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample9\src\FJC.java:83: 错误: 找不到符号
        for (Personnel existing : personnel.getPersonnel()) {
                                           ^
  符号:   方法 getPersonnel()
  位置: 类型为Personnel的变量 personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample9\src\FJC.java:93: 错误: 找不到符号
        for (Personnel existing : personnel.getPersonnel()) {
                                           ^
  符号:   方法 getPersonnel()
  位置: 类型为Personnel的变量 personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample9\src\FJC.java:98: 错误: 找不到符号
        personnel.setPersonnel(newPersonnel);
                 ^
  符号:   方法 setPersonnel(List<Personnel>)
  位置: 类型为Personnel的变量 personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample9\src\FJC.java:99: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
13 个错误
=== END COMPILE LOG ===*/
