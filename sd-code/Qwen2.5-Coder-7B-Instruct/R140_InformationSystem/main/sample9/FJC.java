/**
 * Represents a regional directorate.
 */
 class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Constructor to initialize the regional directorate.
     * @param code The code of the regional directorate.
     * @param wording The wording of the regional directorate.
     */
public RegionalDirectorate() {
    }
    public RegionalDirectorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

    // Getter and Setter methods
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

/**
 * Represents a personnel in an agency.
 */
 class Personnel {
    private String name;
    private String id;

    /**
     * Constructor to initialize the personnel.
     * @param name The name of the personnel.
     * @param id The ID of the personnel.
     */
public Personnel() {
    }
    public Personnel(String name, String id) {
        this.name = name;
        this.id = id;
    }

    // Getter and Setter methods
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
}

/**
 * Represents an agency within a region.
 */
 class Agency {
    private List<Personnel> personnel;
    private RegionalDirectorate regionalDirectorate;

    public Agency() {
        this.personnel = new ArrayList<>();
    }

    // Getter and Setter methods
    public List<Personnel> getPersonnel() {
        return personnel;
    }

    public void setPersonnel(List<Personnel> personnel) {
        this.personnel = personnel;
    }

    public RegionalDirectorate getRegionalDirectorate() {
        return regionalDirectorate;
    }

    public void setRegionalDirectorate(RegionalDirectorate regionalDirectorate) {
        this.regionalDirectorate = regionalDirectorate;
    }

    /**
     * Adds a new personnel to the agency.
     * @param personnel The personnel to be added.
     * @return true if added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (personnel == null || personnel.getId() == null) {
            return false;
        }
        for (Personnel p : this.personnel) {
            if (p.getId().equals(personnel.getId())) {
                return false;
            }
        }
        this.personnel.add(personnel);
        return true;
    }

    /**
     * Removes a personnel from the agency.
     * @param personnel The personnel to be removed.
     * @return true if removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        if (personnel == null || personnel.getId() == null) {
            return false;
        }
        return this.personnel.removeIf(p -> p.getId().equals(personnel.getId()));
    }

    /**
     * Sets or changes the regional directorate of the agency.
     * @param regionalDirectorate The new regional directorate.
     * @return true if the operation succeeds, otherwise false.
     */
    public boolean setRegionalDirectorate(RegionalDirectorate regionalDirectorate) {
        if (regionalDirectorate == null || regionalDirectorate.getCode() == null || regionalDirectorate.getWording() == null) {
            return false;
        }
        if (this.regionalDirectorate != null && this.regionalDirectorate.getCode().equals(regionalDirectorate.getCode()) &&
                this.regionalDirectorate.getWording().equals(regionalDirectorate.getWording())) {
            return false;
        }
        this.regionalDirectorate = regionalDirectorate;
        return true;
    }
}

/**
 * Represents a region with multiple agencies.
 */
 class Region {
    private List<Agency> agencies;
    private RegionalDirectorate regionalDirectorate;

    public Region() {
        this.agencies = new ArrayList<>();
    }

    // Getter and Setter methods
    public List<Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    public RegionalDirectorate getRegionalDirectorate() {
        return regionalDirectorate;
    }

    public void setRegionalDirectorate(RegionalDirectorate regionalDirectorate) {
        this.regionalDirectorate = regionalDirectorate;
    }

    /**
     * Adds a new agency to the region.
     * @param agency The agency to be added.
     * @return true on success, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        if (agency == null || agency.getRegionalDirectorate() == null || agency.getRegionalDirectorate().getCode() == null || agency.getRegionalDirectorate().getWording() == null) {
            return false;
        }
        for (Agency a : this.agencies) {
            if (a.getRegionalDirectorate().getCode().equals(agency.getRegionalDirectorate().getCode()) &&
                    a.getRegionalDirectorate().getWording().equals(agency.getRegionalDirectorate().getWording())) {
                return false;
            }
        }
        this.agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region.
     * @param agency The agency to be removed.
     * @return true on success, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (agency == null || agency.getRegionalDirectorate() == null || agency.getRegionalDirectorate().getCode() == null || agency.getRegionalDirectorate().getWording() == null) {
            return false;
        }
        return this.agencies.removeIf(a -> a.getRegionalDirectorate().getCode().equals(agency.getRegionalDirectorate().getCode()) &&
                a.getRegionalDirectorate().getWording().equals(agency.getRegionalDirectorate().getWording()));
    }

    /**
     * Calculates the total personnel in the region.
     * @return the sum of all personnel across all agencies in the region.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : this.agencies) {
            total += agency.getPersonnel().size();
        }
        return total;
    }

    /**
     * Retrieves and lists personnel details (personnel and their agency) by region.
     * @return a list of personnel details; return null if the region has no personnel.
     */
    public List<String> getPersonnelDetails() {
        if (this.calculateTotalPersonnel() == 0) {
            return null;
        }
        List<String> details = new ArrayList<>();
        for (Agency agency : this.agencies) {
            for (Personnel personnel : agency.getPersonnel()) {
                details.add(personnel.getName() + " - " + agency.getRegionalDirectorate().getCode());
            }
        }
        return details;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:51:28
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample9\src\FJC.java:75: 错误: 找不到符号
    private List<Personnel> personnel;
            ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample9\src\FJC.java:83: 错误: 找不到符号
    public List<Personnel> getPersonnel() {
           ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample9\src\FJC.java:87: 错误: 找不到符号
    public void setPersonnel(List<Personnel> personnel) {
                             ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample9\src\FJC.java:134: 错误: 已在类 Agency中定义了方法 setRegionalDirectorate(RegionalDirectorate)
    public boolean setRegionalDirectorate(RegionalDirectorate regionalDirectorate) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample9\src\FJC.java:151: 错误: 找不到符号
    private List<Agency> agencies;
            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample9\src\FJC.java:159: 错误: 找不到符号
    public List<Agency> getAgencies() {
           ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample9\src\FJC.java:163: 错误: 找不到符号
    public void setAgencies(List<Agency> agencies) {
                            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample9\src\FJC.java:223: 错误: 找不到符号
    public List<String> getPersonnelDetails() {
           ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample9\src\FJC.java:79: 错误: 找不到符号
        this.personnel = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample9\src\FJC.java:155: 错误: 找不到符号
        this.agencies = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample9\src\FJC.java:227: 错误: 找不到符号
        List<String> details = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample9\src\FJC.java:227: 错误: 找不到符号
        List<String> details = new ArrayList<>();
                                   ^
  符号:   类 ArrayList
  位置: 类 Region
12 个错误
=== END COMPILE LOG ===*/
