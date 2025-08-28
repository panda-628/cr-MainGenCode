// Region.java
import java.util.ArrayList;
import java.util.List;

 class Region {
    private final List<Agency> agencies = new ArrayList<>();
    private final RegionDirectorate directorate;
    
    public Region() {
        this.direorate = new RegionDirectorate();
    }

    public Region(String code, String wording) {
        this.direorate = new RegionDirectorate(code, wording);
    }

    public void addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return;
        }
        agencies.add(agency);
    }

    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    public void removeAgency(Agency agency) {
        if (agencies.contains(agency)) {
            agencies.remove(agency);
            return true;
        }
        return false;
    }

    public boolean removeAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            return false;
        }
        agencies.remove(agency);
        return true;
    }

    public void addPersonnel(Personnel personnel) {
        Agency currentAgency = agencies.stream().findFirst(a -> a.getDirectorate() == this.direorate);
        if (currentAgency == null) {
            return false;
        }
        if (currentAgency.getPersonnel().contains(personnel)) {
            return false;
        }
        currentAgency.getPersonnel().add(personnel);
        return true;
    }

    public boolean addPersonnel(Personnel personnel) {
        if (getPersonnel()) {
            return false;
        }
        return true;
    }

    public boolean removePersonnel(Personnel personnel) {
        Agency currentAgency = agencies.stream().findFirst(a -> a.getDirectorate() == this.direorate);
        if (currentAgency == null || !currentAgency.getPersonnel().contains(personnel)) {
            return false;
        }
        currentAgency.getPersonnel().remove(personnel);
        return true;
    }

    public boolean setDirectorate(RegionDirectorate newDirectorate) {
        if (newDirectorate.getCode() == this.direorate.getCode() && 
            newDirectorate.getWord() == this.direorate.getWord()) {
            return false;
        }
        this.direorate = newDirectorate;
        return true;
    }

    public List<Personnel> getPersonnel() {
        return getPersonnelInRegion();
    }

    private List<Personnel> getPersonnelInRegion() {
        List<Personnel> personnel = new ArrayList<>();
        for (Agency agency : agencies) {
            personnel.addAll(agency.getPersonnel());
        }
        return personnel;
    }

    public int getTotalPersonnel() {
        return getPersonnelInRegion().size();
    }

    public List<Personnel> retrievePersonnelByRegion() {
        return getPersonnelInRegion();
    }

    private List<Personnel> getPersonnelInRegion() {
        List<Personnel> personnel = new ArrayList<>();
        for (Agency agency : agencies) {
            personnel.addAll(agency.getPersonnel());
        }
        return personnel;
    }

    // Getters and Setters
    public Agency getAgencies() {
        return agencies;
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    public RegionDirectorate getDirectorate() {
        return direorate;
    }

    public void setDirectorate(RegionDirectorate directorate) {
        this.direorate = directorate;
    }
}

// Agency.java
 class Agency {
    private final List<Personnel> personnel;
    private final Region directorate;

public Agency() {
        this.personnel = new ArrayList<>();
    }
    public Agency(Region region) {
        this.direorate = region;
        this.personnel = new ArrayList<>();
    }

    public Agency(Region region, List<Personnel> personnel) {
        this.direorate = region;
        this.personnel = personnel;
    }

    public Agency removePersonnel(Personnel personnel) {
        if (!personnel.isUnique()) {
            return false;
        }
        if (!personnel_exists(personnel)) {
            return false;
        }
        personnel.remove(personnel);
        return true;
    }

    public boolean removePersonnel(Personnel personnel) {
        if (!personnel.isUnique()) {
            return false;
        }
        if (!personnel_exists(personnel)) {
            return false;
        }
        personnel.remove(personnel);
        return true;
    }

    public Agency addPersonnel(Personnel personnel) {
        if (!personnel.isUnique()) {
            return false;
        }
        if (!personnel_exists(personnel)) {
            addPersonnel(personnel);
            return true;
        }
        return false;
    }

    public boolean addPersonnel(Personnel personnel) {
        if (!personnel.isUnique()) {
            return false;
        }
        if (!personnel_exists(personnel)) {
            addPersonnel(personnel);
            return true;
        }
        return false;
    }

    // Getters and Setters
    public Region getDirectorate() {
        return direorate;
    }

    public void setDirectorate(Region region) {
        this.direorate = region;
    }

    public List<Personnel> getPersonnel() {
        return personnel;
    }

    public void setPersonnel(List<Personnel> personnel) {
        this.personnel = personnel;
    }
}

// Personnel.java
 class Personnel {
    private final String name;
    private final String id;

public Personnel() {
    }
    public Personnel(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean isUnique() {
        return Objects.hash(name, id) != null && !Objects.equals(name, null) && !Objects.equals(id, null);
    }

    public boolean isUnique() {
        return Objects.hash(name, id) != null && !Objects.equals(name, null) && !Objects.equals(id, null);
    }

    public boolean exists(String name, String id) {
        return name != null && id != null;
    }

    public boolean exists(String name, String id) {
        return name != null && id != null;
    }
}

// RegionDirectorate.java
 class RegionDirectorate {
    private final String code;
    private final String word;

public RegionDirectorate() {
    }
    public RegionDirectorate(String code, String word) {
        this.code = code;
        this.word = word;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public boolean isNotEmpty() {
        return code != null && !code.isEmpty() && word != null && !word.isEmpty();
    }

    public boolean isNotEmpty() {
        return code != null && !code.isEmpty() && word != null && !word.isEmpty();
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:38:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:24: 错误: 已在类 Region中定义了方法 addAgency(Agency)
    public boolean addAgency(Agency agency) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:40: 错误: 已在类 Region中定义了方法 removeAgency(Agency)
    public boolean removeAgency(Agency agency) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:60: 错误: 已在类 Region中定义了方法 addPersonnel(Personnel)
    public boolean addPersonnel(Personnel personnel) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:105: 错误: 已在类 Region中定义了方法 getPersonnelInRegion()
    private List<Personnel> getPersonnelInRegion() {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:126: 错误: 已在类 Region中定义了方法 setDirectorate(RegionDirectorate)
    public void setDirectorate(RegionDirectorate directorate) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:238: 错误: 已在类 Personnel中定义了方法 isUnique()
    public boolean isUnique() {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:246: 错误: 已在类 Personnel中定义了方法 exists(String,String)
    public boolean exists(String name, String id) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:273: 错误: 已在类 RegionDirectorate中定义了方法 isNotEmpty()
    public boolean isNotEmpty() {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:157: 错误: 已在类 Agency中定义了方法 removePersonnel(Personnel)
    public boolean removePersonnel(Personnel personnel) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:179: 错误: 已在类 Agency中定义了方法 addPersonnel(Personnel)
    public boolean addPersonnel(Personnel personnel) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:10: 错误: 找不到符号
        this.direorate = new RegionDirectorate();
            ^
  符号: 变量 direorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:10: 错误: 无法将类 RegionDirectorate中的构造器 RegionDirectorate应用到给定类型;
        this.direorate = new RegionDirectorate();
                         ^
  需要: String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:14: 错误: 找不到符号
        this.direorate = new RegionDirectorate(code, wording);
            ^
  符号: 变量 direorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:35: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:37: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:49: 错误: 无法将接口 Stream<T>中的方法 findFirst应用到给定类型;
        Agency currentAgency = agencies.stream().findFirst(a -> a.getDirectorate() == this.direorate);
                                                ^
  需要: 没有参数
  找到:    (a)->a.get[...]orate
  原因: 实际参数列表和形式参数列表长度不同
  其中, T是类型变量:
    T扩展已在接口 Stream中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:49: 错误: 找不到符号
        Agency currentAgency = agencies.stream().findFirst(a -> a.getDirectorate() == this.direorate);
                                                                                          ^
  符号: 变量 direorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:51: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:54: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:57: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:61: 错误: 不兼容的类型: List<Personnel>无法转换为boolean
        if (getPersonnel()) {
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:68: 错误: 无法将接口 Stream<T>中的方法 findFirst应用到给定类型;
        Agency currentAgency = agencies.stream().findFirst(a -> a.getDirectorate() == this.direorate);
                                                ^
  需要: 没有参数
  找到:    (a)->a.get[...]orate
  原因: 实际参数列表和形式参数列表长度不同
  其中, T是类型变量:
    T扩展已在接口 Stream中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:68: 错误: 找不到符号
        Agency currentAgency = agencies.stream().findFirst(a -> a.getDirectorate() == this.direorate);
                                                                                          ^
  符号: 变量 direorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:77: 错误: 找不到符号
        if (newDirectorate.getCode() == this.direorate.getCode() && 
                          ^
  符号:   方法 getCode()
  位置: 类型为RegionDirectorate的变量 newDirectorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:77: 错误: 找不到符号
        if (newDirectorate.getCode() == this.direorate.getCode() && 
                                            ^
  符号: 变量 direorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:78: 错误: 找不到符号
            newDirectorate.getWord() == this.direorate.getWord()) {
                          ^
  符号:   方法 getWord()
  位置: 类型为RegionDirectorate的变量 newDirectorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:78: 错误: 找不到符号
            newDirectorate.getWord() == this.direorate.getWord()) {
                                            ^
  符号: 变量 direorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:81: 错误: 找不到符号
        this.direorate = newDirectorate;
            ^
  符号: 变量 direorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:115: 错误: 不兼容的类型: List<Agency>无法转换为Agency
        return agencies;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:119: 错误: 无法为 final 变量 agencies 分配值
        this.agencies = agencies;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:123: 错误: 找不到符号
        return direorate;
               ^
  符号:   变量 direorate
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:127: 错误: 找不到符号
        this.direorate = directorate;
            ^
  符号: 变量 direorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:137: 错误: 找不到符号
        this.direorate = region;
            ^
  符号: 变量 direorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:142: 错误: 找不到符号
        this.direorate = region;
            ^
  符号: 变量 direorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:148: 错误: 不兼容的类型: boolean无法转换为Agency
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:150: 错误: 找不到符号
        if (!personnel_exists(personnel)) {
             ^
  符号:   方法 personnel_exists(Personnel)
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:151: 错误: 不兼容的类型: boolean无法转换为Agency
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:153: 错误: 找不到符号
        personnel.remove(personnel);
                 ^
  符号:   方法 remove(Personnel)
  位置: 类型为Personnel的变量 personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:154: 错误: 不兼容的类型: boolean无法转换为Agency
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:161: 错误: 找不到符号
        if (!personnel_exists(personnel)) {
             ^
  符号:   方法 personnel_exists(Personnel)
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:164: 错误: 找不到符号
        personnel.remove(personnel);
                 ^
  符号:   方法 remove(Personnel)
  位置: 类型为Personnel的变量 personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:170: 错误: 不兼容的类型: boolean无法转换为Agency
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:172: 错误: 找不到符号
        if (!personnel_exists(personnel)) {
             ^
  符号:   方法 personnel_exists(Personnel)
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:174: 错误: 不兼容的类型: boolean无法转换为Agency
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:176: 错误: 不兼容的类型: boolean无法转换为Agency
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:183: 错误: 找不到符号
        if (!personnel_exists(personnel)) {
             ^
  符号:   方法 personnel_exists(Personnel)
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:192: 错误: 找不到符号
        return direorate;
               ^
  符号:   变量 direorate
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:196: 错误: 找不到符号
        this.direorate = region;
            ^
  符号: 变量 direorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:204: 错误: 无法为 final 变量 personnel 分配值
        this.personnel = personnel;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:262: 错误: 无法为 final 变量 code 分配值
        this.code = code;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:266: 错误: 无法为 final 变量 word 分配值
        this.word = word;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:223: 错误: 无法为 final 变量 name 分配值
        this.name = name;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:231: 错误: 无法为 final 变量 id 分配值
        this.id = id;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:235: 错误: 找不到符号
        return Objects.hash(name, id) != null && !Objects.equals(name, null) && !Objects.equals(id, null);
               ^
  符号:   变量 Objects
  位置: 类 Personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:235: 错误: 找不到符号
        return Objects.hash(name, id) != null && !Objects.equals(name, null) && !Objects.equals(id, null);
                                                  ^
  符号:   变量 Objects
  位置: 类 Personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:235: 错误: 找不到符号
        return Objects.hash(name, id) != null && !Objects.equals(name, null) && !Objects.equals(id, null);
                                                                                 ^
  符号:   变量 Objects
  位置: 类 Personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:239: 错误: 找不到符号
        return Objects.hash(name, id) != null && !Objects.equals(name, null) && !Objects.equals(id, null);
               ^
  符号:   变量 Objects
  位置: 类 Personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:239: 错误: 找不到符号
        return Objects.hash(name, id) != null && !Objects.equals(name, null) && !Objects.equals(id, null);
                                                  ^
  符号:   变量 Objects
  位置: 类 Personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample2\src\FJC.java:239: 错误: 找不到符号
        return Objects.hash(name, id) != null && !Objects.equals(name, null) && !Objects.equals(id, null);
                                                                                 ^
  符号:   变量 Objects
  位置: 类 Personnel
59 个错误
=== END COMPILE LOG ===*/
