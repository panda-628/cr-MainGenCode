import java.util.ArrayList;
import java.util.List;

/**
 * Represents a regional management.
 */
 class RegionalManagement {
    private String code;
    private String wording;

public RegionalManagement() {
    }
    public RegionalManagement(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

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

    /**
     * Updates the regional management.
     * @param code New code for the regional management.
     * @param wording New wording for the regional management.
     * @return True if the update is successful, false otherwise.
     */
    public boolean updateRegionalManagement(String code, String wording) {
        if (code == null || wording == null || code.isEmpty() || wording.isEmpty()) {
            return false;
        }
        if (!this.code.equals(code) || !this.wording.equals(wording)) {
            this.code = code;
            this.wording = wording;
            return true;
        }
        return false;
    }
}

/**
 * Represents a personnel member.
 */
 class Personnel {
    private String name;
    private String id;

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
}

/**
 * Represents an agency.
 */
 class Agency {
    private String name;
    private List<Personnel> personnel = new ArrayList<>();

public Agency() {
    }
    public Agency(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Adds a new personnel to the agency.
     * @param personnel New personnel to be added.
     * @return True if added successfully, false otherwise.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (!personnel.getId().isEmpty() && !personnel.getName().isEmpty() && !personnelExists(personnel)) {
            personnel.add(personnel);
            return true;
        }
        return false;
    }

    /**
     * Removes a personnel from the agency.
     * @param personnel Personnel to be removed.
     * @return True if removed successfully, false otherwise.
     */
    public boolean removePersonnel(Personnel personnel) {
        return personnel.remove(personnel);
    }

    private boolean personnelExists(Personnel personnel) {
        return personnel.stream().anyMatch(p -> p.getId().equals(personnel.getId()));
    }
}

/**
 * Represents a region.
 */
 class Region {
    private List<Agency> agencies = new ArrayList<>();
    private RegionalManagement regionalManagement;

    /**
     * Sets the regional management.
     * @param regionalManagement Regional management to be set.
     */
public Region() {
    }
    public void setRegionalManagement(RegionalManagement regionalManagement) {
        this.regionalManagement = regionalManagement;
    }

    /**
     * Adds a new agency to the region.
     * @param agency New agency to be added.
     * @return True if added successfully, false otherwise.
     */
    public boolean addAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            agencies.add(agency);
            return true;
        }
        return false;
    }

    /**
     * Removes an agency from the region.
     * @param agency Agency to be removed.
     * @return True if removed successfully, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        return agencies.remove(agency);
    }

    /**
     * Calculates the total personnel in the region.
     * @return Total personnel in the region.
     */
    public int calculateTotalPersonnel() {
        return agencies.stream().mapToInt(agency -> agency.getPersonnel().size()).sum();
    }

    /**
     * Lists personnel details by region.
     * @return List of personnel details; null if the region has no personnel.
     */
    public List<String> listPersonnelDetails() {
        List<String> details = new ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getPersonnel()) {
                details.add("Agency: " + agency.getName() + ", Personnel: " + personnel.getName());
            }
        }
        return details.isEmpty() ? null : details;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:51:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample10\src\FJC.java:106: 错误: 找不到符号
            personnel.add(personnel);
                     ^
  符号:   方法 add(Personnel)
  位置: 类型为Personnel的变量 personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample10\src\FJC.java:118: 错误: 找不到符号
        return personnel.remove(personnel);
                        ^
  符号:   方法 remove(Personnel)
  位置: 类型为Personnel的变量 personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample10\src\FJC.java:122: 错误: 找不到符号
        return personnel.stream().anyMatch(p -> p.getId().equals(personnel.getId()));
                        ^
  符号:   方法 stream()
  位置: 类型为Personnel的变量 personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample10\src\FJC.java:168: 错误: 找不到符号
        return agencies.stream().mapToInt(agency -> agency.getPersonnel().size()).sum();
                                                          ^
  符号:   方法 getPersonnel()
  位置: 类型为Agency的变量 agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample10\src\FJC.java:178: 错误: 找不到符号
            for (Personnel personnel : agency.getPersonnel()) {
                                             ^
  符号:   方法 getPersonnel()
  位置: 类型为Agency的变量 agency
5 个错误
=== END COMPILE LOG ===*/
