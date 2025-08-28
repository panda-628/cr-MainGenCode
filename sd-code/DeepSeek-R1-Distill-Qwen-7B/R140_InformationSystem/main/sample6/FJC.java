import java.util.ArrayList;
import java.util.List;

class Directorate {
    private String code;
    private String name;

public Directorate() {
    }
    public Directorate(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public boolean set(Directorate newDirectorate) {
        if (newDirectorate == this) {
            return false;
        }
        if (newDirectorate.code == null || newDirectorate.name == null) {
            return false;
        }
        if (newDirectorate.code.isEmpty() || newDirectorate.name.isEmpty()) {
            return false;
        }
        this.code = newDirectorate.code;
        this.name = newDirectorate.name;
        return true;
    }
}

class Agency {
    private Region region;
    private List<Person> personnel;

public Agency() {
    }
    public Agency(Region region) {
        this.region = region;
    }

    public Region getRegion() {
        return region;
    }

    public void addPersonnel(Person p) {
        if (personnel.contains(p)) {
            return;
        }
        personnel.add(p);
    }

    public boolean removePersonnel(Person p) {
        if (personnel.contains(p)) {
            personnel.remove(p);
            return true;
        } else {
            return false;
        }
    }

    public List<Person> getPersonnel() {
        return personnel;
    }
}

class Region {
    private Directorate directorate;
    private List<Agency> agencies;

public Region() {
    }
    public Region(Directorate directorate, List<Agency> agencies) {
        this.directorate = directorate;
        this.agencies = agencies;
    }

    public Directorate getDirectorate() {
        return directorate;
    }

    public boolean addAgency(Agency agency) {
        if (directorate == null || directorate.getCode() == null || directorate.getName() == null) {
            return false;
        }
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        agency.region = this;
        return true;
    }

    public boolean removeAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            return false;
        }
        agencies.remove(agency);
        return true;
    }

    public int totalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnel().size();
        }
        return total;
    }

    public List<Person> retrievePersonnel() {
        List<Person> personnel = new ArrayList<>();
        for (Agency agency : agencies) {
            personnel.addAll(agency.getPersonnel());
        }
        return personnel.isEmpty() ? null : personnel;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:39:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:31: 错误: 找不到符号
    private List<Person> personnel;
                 ^
  符号:   类 Person
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:41: 错误: 找不到符号
    public void addPersonnel(Person p) {
                             ^
  符号:   类 Person
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:48: 错误: 找不到符号
    public boolean removePersonnel(Person p) {
                                   ^
  符号:   类 Person
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:57: 错误: 找不到符号
    public List<Person> getPersonnel() {
                ^
  符号:   类 Person
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:103: 错误: 找不到符号
    public List<Person> retrievePersonnel() {
                ^
  符号:   类 Person
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:76: 错误: 找不到符号
        if (directorate == null || directorate.getCode() == null || directorate.getName() == null) {
                                              ^
  符号:   方法 getCode()
  位置: 类型为Directorate的变量 directorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:76: 错误: 找不到符号
        if (directorate == null || directorate.getCode() == null || directorate.getName() == null) {
                                                                               ^
  符号:   方法 getName()
  位置: 类型为Directorate的变量 directorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:83: 错误: region 在 Agency 中是 private 访问控制
        agency.region = this;
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample6\src\FJC.java:104: 错误: 找不到符号
        List<Person> personnel = new ArrayList<>();
             ^
  符号:   类 Person
  位置: 类 Region
9 个错误
=== END COMPILE LOG ===*/
