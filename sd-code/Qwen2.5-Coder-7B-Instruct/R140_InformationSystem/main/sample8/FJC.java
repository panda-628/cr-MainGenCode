/**
 * Represents a regional directorate with a code and wording.
 */
 class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Constructs a regional directorate with the specified code and wording.
     * @param code The unique code of the regional directorate.
     * @param wording The description of the regional directorate.
     * @throws IllegalArgumentException if the code or wording is null or empty.
     */
public RegionalDirectorate() {
    }
    public RegionalDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            throw new IllegalArgumentException("Code and wording must not be null or empty.");
        }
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
 * Represents a region consisting of local agencies and managed by a regional directorate.
 */
 class Region {
    private List<LocalAgency> agencies;
    private RegionalDirectorate regionalDirectorate;

    /**
     * Constructs a region with an empty list of agencies and no regional directorate.
     */
    public Region() {
        this.agencies = new ArrayList<>();
        this.regionalDirectorate = null;
    }

    /**
     * Adds a new agency to the region if it is unique.
     * @param agency The agency to add.
     * @return true if the agency was added successfully, false otherwise.
     */
    public boolean addAgency(LocalAgency agency) {
        if (agency == null) {
            return false;
        }
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region and all its personnel.
     * @param agency The agency to remove.
     * @return true if the agency was removed successfully, false otherwise.
     */
    public boolean removeAgency(LocalAgency agency) {
        if (agency == null || !agencies.contains(agency)) {
            return false;
        }
        agencies.remove(agency);
        agency.clearPersonnel();
        return true;
    }

    /**
     * Sets or changes the regional directorate for the region.
     * @param regionalDirectorate The new regional directorate.
     * @return true if the regional directorate was updated successfully, false otherwise.
     */
    public boolean setRegionalDirectorate(RegionalDirectorate regionalDirectorate) {
        if (regionalDirectorate == null) {
            return false;
        }
        if (this.regionalDirectorate != null && this.regionalDirectorate.equals(regionalDirectorate)) {
            return false;
        }
        this.regionalDirectorate = regionalDirectorate;
        return true;
    }

    /**
     * Calculates the total number of personnel in the region across all agencies.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        return agencies.stream()
                .mapToInt(LocalAgency::getPersonnelCount)
                .sum();
    }

    /**
     * Retrieves and lists personnel details (personnel and their agency) by region.
     * @return A list of personnel details, or null if the region has no personnel.
     */
    public List<String> listPersonnelDetails() {
        if (agencies.isEmpty()) {
            return null;
        }
        List<String> details = new ArrayList<>();
        for (LocalAgency agency : agencies) {
            for (Personnel personnel : agency.getPersonnel()) {
                details.add(personnel.getName() + " - " + agency.getName());
            }
        }
        return details;
    }
}

/**
 * Represents a local agency within a region.
 */
 class LocalAgency {
    private String name;
    private List<Personnel> personnel;

    /**
     * Constructs a local agency with the specified name and an empty list of personnel.
     * @param name The name of the agency.
     */
public LocalAgency() {
        this.personnel = new ArrayList<>();
    }
    public LocalAgency(String name) {
        this.name = name;
        this.personnel = new ArrayList<>();
    }

    // Getter and Setter methods
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Personnel> getPersonnel() {
        return Collections.unmodifiableList(personnel);
    }

    public void addPersonnel(Personnel personnel) {
        this.personnel.add(personnel);
    }

    public void removePersonnel(Personnel personnel) {
        this.personnel.remove(personnel);
    }

    public int getPersonnelCount() {
        return personnel.size();
    }

    /**
     * Clears all personnel from the agency.
     */
    public void clearPersonnel() {
        personnel.clear();
    }
}

/**
 * Represents a personnel member within a local agency.
 */
 class Personnel {
    private String name;

    /**
     * Constructs a personnel member with the specified name.
     * @param name The name of the personnel member.
     */
public Personnel() {
    }
    public Personnel(String name) {
        this.name = name;
    }

    // Getter and Setter methods
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:51:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample8\src\FJC.java:44: 错误: 找不到符号
    private List<LocalAgency> agencies;
            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample8\src\FJC.java:115: 错误: 找不到符号
    public List<String> listPersonnelDetails() {
           ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample8\src\FJC.java:134: 错误: 找不到符号
    private List<Personnel> personnel;
            ^
  符号:   类 List
  位置: 类 LocalAgency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample8\src\FJC.java:154: 错误: 找不到符号
    public List<Personnel> getPersonnel() {
           ^
  符号:   类 List
  位置: 类 LocalAgency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample8\src\FJC.java:51: 错误: 找不到符号
        this.agencies = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample8\src\FJC.java:119: 错误: 找不到符号
        List<String> details = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample8\src\FJC.java:119: 错误: 找不到符号
        List<String> details = new ArrayList<>();
                                   ^
  符号:   类 ArrayList
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample8\src\FJC.java:142: 错误: 找不到符号
        this.personnel = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 LocalAgency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample8\src\FJC.java:155: 错误: 找不到符号
        return Collections.unmodifiableList(personnel);
               ^
  符号:   变量 Collections
  位置: 类 LocalAgency
9 个错误
=== END COMPILE LOG ===*/
