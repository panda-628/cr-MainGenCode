import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Region with agencies and regional directorate.
 */
 class Region {
    private String name;
    private String code;
    private RegionDirectorate regionalDirectorate;
    private List<Agency> agencies;

    /**
     * Constructs a Region with a name and code.
     * @param name The name of the region.
     * @param code The code of the region.
     */
public Region() {
        this.agencies = new ArrayList<>();
    }
    public Region(String name, String code) {
        this.name = name;
        this.code = code;
        this.agencies = new ArrayList<>();
    }

    /**
     * Adds a new agency to the region if it is unique.
     * @param agency The agency to add.
     * @return True if the agency was added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region if it exists.
     * @param agency The agency to remove.
     * @return True if the agency was removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.contains(agency)) {
            agencies.remove(agency);
            return true;
        }
        return false;
    }

    /**
     * Sets or changes the regional directorate if the code and wording are valid and not the same as the original ones.
     * @param code The code of the regional directorate.
     * @param wording The wording of the regional directorate.
     * @return True if the operation succeeded, otherwise false.
     */
    public boolean setRegionalDirectorate(String code, String wording) {
        if (code == null || wording == null || code.isEmpty() || wording.isEmpty()) {
            return false;
        }
        if (this.regionalDirectorate != null && 
            this.regionalDirectorate.getCode().equals(code) && 
            this.regionalDirectorate.getWordings().equals(wording)) {
            return false;
        }
        this.regionalDirectorate = new RegionDirectorate(code, wording);
        return true;
    }

    /**
     * Calculates the total personnel in the region.
     * @return The total number of personnel in the region.
     */
    public int getTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnel().size();
        }
        return total;
    }

    /**
     * Retrieves and lists personnel details by region.
     * @return A list of personnel details; null if the region has no personnel.
     */
    public List<String> getPersonnelDetails() {
        List<String> details = new ArrayList<>();
        if (totalPersonnel() == 0) {
            return details;
        }
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getPersonnel()) {
                details.add(personnel.getName() + " in " + agency.getName());
            }
        }
        return details;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public RegionDirectorate getRegionalDirectorate() {
        return regionalDirectorate;
    }

    public void setRegionalDirectorate(RegionDirectorate regionalDirectorate) {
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
 * Represents a Regional Directorate.
 */
class RegionDirectorate {
    private String code;
    private String wordings;

    /**
     * Constructs a RegionDirectorate with a code and wordings.
     * @param code The code of the regional directorate.
     * @param wordings The wordings of the regional directorate.
     */
public RegionDirectorate() {
    }
    public RegionDirectorate(String code, String wordings) {
        this.code = code;
        this.wordings = wordings;
    }

    // Getters and Setters
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getWordings() {
        return wordings;
    }

    public void setWordings(String wordings) {
        this.wordings = wordings;
    }
}

/**
 * Represents an Agency within a region.
 */
class Agency {
    private String name;
    private List<Personnel> personnel;

    /**
     * Constructs an Agency with a name.
     * @param name The name of the agency.
     */
public Agency() {
        this.personnel = new ArrayList<>();
    }
    public Agency(String name) {
        this.name = name;
        this.personnel = new ArrayList<>();
    }

    /**
     * Adds a new personnel to the agency if it is unique.
     * @param personnel The personnel to add.
     * @return True if the personnel was added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (personnelExists(personnel)) {
            return false;
        }
        personnel.add(this);
        this.personnel.add(personnel);
        return true;
    }

    /**
     * Removes a personnel from the agency if it exists.
     * @param personnel The personnel to remove.
     * @return True if the personnel was removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        if (!personnelExists(personnel)) {
            return false;
        }
        personnel.remove(this);
        this.personnel.remove(personnel);
        return true;
    }

    /**
     * Checks if the agency already contains the given personnel.
     * @param personnel The personnel to check.
     * @return True if the agency contains the personnel, otherwise false.
     */
    private boolean personnelExists(Personnel personnel) {
        return this.personnel.contains(personnel);
    }

    // Getters and Setters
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
 * Represents a Personnel within an agency.
 */
class Personnel {
    private String name;
    private Agency agency;

    /**
     * Constructs a Personnel with a name.
     * @param name The name of the personnel.
     */
public Personnel() {
        this.agency = null;
    }
    public Personnel(String name) {
        this.name = name;
        this.agency = null;
    }

    // Getters and Setters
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
}
/*=== COMPILE LOG ===
2025-06-29 23:51:31
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample2\src\FJC.java:87: 错误: 找不到符号
        if (totalPersonnel() == 0) {
            ^
  符号:   方法 totalPersonnel()
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample2\src\FJC.java:192: 错误: 找不到符号
        personnel.add(this);
                 ^
  符号:   方法 add(Agency)
  位置: 类型为Personnel的变量 personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample2\src\FJC.java:206: 错误: 找不到符号
        personnel.remove(this);
                 ^
  符号:   方法 remove(Agency)
  位置: 类型为Personnel的变量 personnel
3 个错误
=== END COMPILE LOG ===*/
