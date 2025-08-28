import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a region with agencies and a regional directorate.
 */
 class Region {
    private String code;
    private String name;
    private RegionalDirectorate regionalDirectorate;
    private List<Agency> agencies = new ArrayList<>();

    /**
     * Constructor for Region.
     * @param code The code of the region.
     * @param name The name of the region.
     */
public Region() {
    }
    public Region(String code, String name) {
        this.code = code;
        this.name = name;
    }

    /**
     * Adds a new agency to the region if it is unique.
     * @param agency The agency to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addAgency(Agency agency) {
        if (agency == null) {
            return false;
        }
        for (Agency a : agencies) {
            if (Objects.equals(a.getCode(), agency.getCode())) {
                return false;
            }
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region and clears its personnel.
     * @param agency The agency to remove.
     * @return true if removed successfully, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        if (agency == null) {
            return false;
        }
        if (agencies.remove(agency)) {
            agency.clearPersonnel();
            return true;
        }
        return false;
    }

    /**
     * Sets the regional directorate if it is unique.
     * @param directorate The regional directorate to set.
     * @return true if the operation succeeds, false otherwise.
     */
    public boolean setRegionalDirectorate(RegionalDirectorate directorate) {
        if (directorate == null || directorate.getCode() == null || directorate.getName() == null) {
            return false;
        }
        if (!Objects.equals(this.regionalDirectorate, directorate)) {
            this.regionalDirectorate = directorate;
            return true;
        }
        return false;
    }

    /**
     * Calculates the total number of personnel in all agencies in the region.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnelCount();
        }
        return total;
    }

    /**
     * Retrieves and lists personnel details (personnel and their agency) by region.
     * @return A list of personnel details; null if the region has no personnel.
     */
    public List<String> getPersonnelDetails() {
        if (agencies.isEmpty()) {
            return null;
        }
        List<String> details = new ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getPersonnel()) {
                details.add(personnel.getName() + " in " + agency.getName());
            }
        }
        return details;
    }

    // Getters and setters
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

    public RegionalDirectorate getRegionalDirectorate() {
        return regionalDirectorate;
    }

    public void setRegionalDirectorate(RegionalDirectorate regionalDirectorate) {
        this.regionalDirectorate = regionalDirectorate;
    }

    public List<Agency> getAgencies() {
        return agencies;
    }

    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }
}

/**
 * Represents an agency within a region.
 */
 class Agency {
    private String code;
    private String name;
    private List<Personnel> personnel = new ArrayList<>();

    /**
     * Constructor for Agency.
     * @param code The code of the agency.
     * @param name The name of the agency.
     */
public Agency() {
    }
    public Agency(String code, String name) {
        this.code = code;
        this.name = name;
    }

    /**
     * Adds a new personnel to the agency if they are unique.
     * @param personnel The personnel to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (personnel == null) {
            return false;
        }
        for (Personnel p : personnel) {
            if (Objects.equals(p.getName(), personnel.getName())) {
                return false;
            }
        }
        personnel.add(personnel);
        return true;
    }

    /**
     * Removes personnel from the agency.
     * @param personnel The personnel to remove.
     * @return true if removed successfully, false otherwise.
     */
    public boolean removePersonnel(Personnel personnel) {
        if (personnel == null) {
            return false;
        }
        return personnel.remove(personnel);
    }

    /**
     * Clears all personnel from the agency.
     */
    public void clearPersonnel() {
        personnel.clear();
    }

    /**
     * Retrieves the count of personnel in the agency.
     * @return The count of personnel.
     */
    public int getPersonnelCount() {
        return personnel.size();
    }

    /**
     * Retrieves the list of personnel in the agency.
     * @return The list of personnel.
     */
    public List<Personnel> getPersonnel() {
        return new ArrayList<>(personnel);
    }

    // Getters and setters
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

    public void setPersonnel(List<Personnel> personnel) {
        this.personnel = personnel;
    }
}

/**
 * Represents a personnel member.
 */
 class Personnel {
    private String name;

    /**
     * Constructor for Personnel.
     * @param name The name of the personnel.
     */
public Personnel() {
    }
    public Personnel(String name) {
        this.name = name;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a regional directorate.
 */
 class RegionalDirectorate {
    private String code;
    private String name;

    /**
     * Constructor for RegionalDirectorate.
     * @param code The code of the regional directorate.
     * @param name The name of the regional directorate.
     */
public RegionalDirectorate() {
    }
    public RegionalDirectorate(String code, String name) {
        this.code = code;
        this.name = name;
    }

    // Getters and setters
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
}
/*=== COMPILE LOG ===
2025-06-29 23:51:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample3\src\FJC.java:124: 错误: 已在类 Region中定义了方法 setRegionalDirectorate(RegionalDirectorate)
    public void setRegionalDirectorate(RegionalDirectorate regionalDirectorate) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample3\src\FJC.java:225: 错误: 已在类 Agency中定义了方法 getPersonnel()
    public List<Personnel> getPersonnel() {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample3\src\FJC.java:164: 错误: for-each 不适用于表达式类型
        for (Personnel p : personnel) {
                           ^
  要求: 数组或 java.lang.Iterable
  找到:    Personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample3\src\FJC.java:169: 错误: 找不到符号
        personnel.add(personnel);
                 ^
  符号:   方法 add(Personnel)
  位置: 类型为Personnel的变量 personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample3\src\FJC.java:182: 错误: 找不到符号
        return personnel.remove(personnel);
                        ^
  符号:   方法 remove(Personnel)
  位置: 类型为Personnel的变量 personnel
5 个错误
=== END COMPILE LOG ===*/
