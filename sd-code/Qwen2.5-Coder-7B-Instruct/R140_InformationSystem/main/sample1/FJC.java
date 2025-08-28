/**
 * Represents a Personnel in an agency.
 */
 class Personnel {
    private String code;
    private String name;

    /**
     * Constructs a new Personnel with the given code and name.
     * @param code the unique code of the personnel
     * @param name the name of the personnel
     */
public Personnel() {
    }
    public Personnel(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Personnel personnel = (Personnel) o;
        return code.equals(personnel.code) && name.equals(personnel.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, name);
    }
}

/**
 * Represents an Agency in a region.
 */
 class Agency {
    private String code;
    private String name;
    private List<Personnel> personnel = new ArrayList<>();

    /**
     * Constructs a new Agency with the given code and name.
     * @param code the unique code of the agency
     * @param name the name of the agency
     */
public Agency() {
    }
    public Agency(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Personnel> getPersonnel() {
        return personnel;
    }

    public void addPersonnel(Personnel personnel) {
        if (!this.personnel.contains(personnel)) {
            this.personnel.add(personnel);
        }
    }

    public boolean removePersonnel(Personnel personnel) {
        return this.personnel.remove(personnel);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Agency agency = (Agency) o;
        return code.equals(agency.code) && name.equals(agency.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, name);
    }
}

/**
 * Represents a Region with multiple agencies and a regional directorate.
 */
 class Region {
    private String code;
    private String name;
    private List<Agency> agencies = new ArrayList<>();
    private RegionalDirectorate regionalDirectorate;

    /**
     * Constructs a new Region with the given code and name.
     * @param code the unique code of the region
     * @param name the name of the region
     */
public Region() {
    }
    public Region(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Agency> getAgencies() {
        return agencies;
    }

    public void addAgency(Agency agency) {
        if (!this.agencies.contains(agency)) {
            this.agencies.add(agency);
        }
    }

    public boolean removeAgency(Agency agency) {
        return this.agencies.remove(agency);
    }

    public RegionalDirectorate getRegionalDirectorate() {
        return regionalDirectorate;
    }

    public void setRegionalDirectorate(RegionalDirectorate regionalDirectorate) {
        this.regionalDirectorate = regionalDirectorate;
    }

    /**
     * Calculates the total number of personnel in the region.
     * @return the total number of personnel
     */
    public int calculateTotalPersonnel() {
        return agencies.stream()
                .mapToInt(Agency::getPersonnelSize)
                .sum();
    }

    /**
     * Retrieves and lists personnel details (personnel and their agency) by region.
     * @return a list of personnel details, or null if no personnel
     */
    public List<String> getPersonnelDetails() {
        if (calculateTotalPersonnel() == 0) {
            return null;
        }
        List<String> details = new ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getPersonnel()) {
                details.add("Personnel: " + personnel.getName() + ", Agency: " + agency.getName());
            }
        }
        return details;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Region region = (Region) o;
        return code.equals(region.code) && name.equals(region.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, name);
    }
}

/**
 * Represents a Regional Directorate.
 */
 class RegionalDirectorate {
    private String code;
    private String word;

    /**
     * Constructs a new Regional Directorate with the given code and word.
     * @param code the unique code of the regional directorate
     * @param word the word of the regional directorate
     */
public RegionalDirectorate() {
    }
    public RegionalDirectorate(String code, String word) {
        this.code = code;
        this.word = word;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RegionalDirectorate that = (RegionalDirectorate) o;
        return code.equals(that.code) && word.equals(that.word);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, word);
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:51:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample1\src\FJC.java:54: 错误: 找不到符号
    private List<Personnel> personnel = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample1\src\FJC.java:82: 错误: 找不到符号
    public List<Personnel> getPersonnel() {
           ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample1\src\FJC.java:116: 错误: 找不到符号
    private List<Agency> agencies = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample1\src\FJC.java:145: 错误: 找不到符号
    public List<Agency> getAgencies() {
           ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample1\src\FJC.java:181: 错误: 找不到符号
    public List<String> getPersonnelDetails() {
           ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample1\src\FJC.java:44: 错误: 找不到符号
        return Objects.hash(code, name);
               ^
  符号:   变量 Objects
  位置: 类 Personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample1\src\FJC.java:54: 错误: 找不到符号
    private List<Personnel> personnel = new ArrayList<>();
                                            ^
  符号:   类 ArrayList
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample1\src\FJC.java:106: 错误: 找不到符号
        return Objects.hash(code, name);
               ^
  符号:   变量 Objects
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample1\src\FJC.java:116: 错误: 找不到符号
    private List<Agency> agencies = new ArrayList<>();
                                        ^
  符号:   类 ArrayList
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample1\src\FJC.java:173: 错误: 方法引用无效
                .mapToInt(Agency::getPersonnelSize)
                          ^
  找不到符号
    符号:   方法 getPersonnelSize()
    位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample1\src\FJC.java:185: 错误: 找不到符号
        List<String> details = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample1\src\FJC.java:185: 错误: 找不到符号
        List<String> details = new ArrayList<>();
                                   ^
  符号:   类 ArrayList
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample1\src\FJC.java:204: 错误: 找不到符号
        return Objects.hash(code, name);
               ^
  符号:   变量 Objects
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample1\src\FJC.java:251: 错误: 找不到符号
        return Objects.hash(code, word);
               ^
  符号:   变量 Objects
  位置: 类 RegionalDirectorate
14 个错误
=== END COMPILE LOG ===*/
