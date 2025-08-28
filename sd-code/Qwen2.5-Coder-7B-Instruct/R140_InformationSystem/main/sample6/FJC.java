import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a regional directorate with a code and wording.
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

    /**
     * Getter for the code of the regional directorate.
     * @return The code of the regional directorate.
     */
    public String getCode() {
        return code;
    }

    /**
     * Setter for the code of the regional directorate.
     * @param code The code of the regional directorate.
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Getter for the wording of the regional directorate.
     * @return The wording of the regional directorate.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Setter for the wording of the regional directorate.
     * @param wording The wording of the regional directorate.
     */
    public void setWording(String wording) {
        this.wording = wording;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RegionalDirectorate that = (RegionalDirectorate) o;
        return code.equals(that.code) && wording.equals(that.wording);
    }

    @Override
    public int hashCode() {
        return code.hashCode() ^ wording.hashCode();
    }
}

/**
 * Represents an agency within a region.
 */
 class Agency {
    private String name;
    private Set<Personnel> personnel;

    /**
     * Constructor to initialize the agency.
     * @param name The name of the agency.
     */
public Agency() {
        this.personnel = new HashSet<>();
    }
    public Agency(String name) {
        this.name = name;
        this.personnel = new HashSet<>();
    }

    /**
     * Getter for the name of the agency.
     * @return The name of the agency.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for the name of the agency.
     * @param name The name of the agency.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Adds a new personnel to the agency if they are unique.
     * @param personnel The personnel to add.
     * @return True if added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        return personnel == null ? false : personnel.add(personnel);
    }

    /**
     * Removes a personnel from the agency.
     * @param personnel The personnel to remove.
     * @return True if removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        return personnel == null ? false : personnel.remove(personnel);
    }

    /**
     * Gets the set of personnel in the agency.
     * @return The set of personnel.
     */
    public Set<Personnel> getPersonnel() {
        return new HashSet<>(personnel);
    }
}

/**
 * Represents a personnel with a name.
 */
 class Personnel {
    private String name;

    /**
     * Constructor to initialize the personnel.
     * @param name The name of the personnel.
     */
public Personnel() {
    }
    public Personnel(String name) {
        this.name = name;
    }

    /**
     * Getter for the name of the personnel.
     * @return The name of the personnel.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for the name of the personnel.
     * @param name The name of the personnel.
     */
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Personnel personnel = (Personnel) o;
        return name.equals(personnel.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}

/**
 * Represents a region with agencies and regional directorate.
 */
 class Region {
    private String name;
    private RegionalDirectorate regionalDirectorate;
    private List<Agency> agencies;

    /**
     * Constructor to initialize the region.
     * @param name The name of the region.
     */
public Region() {
        this.agencies = new ArrayList<>();
    }
    public Region(String name) {
        this.name = name;
        this.agencies = new ArrayList<>();
    }

    /**
     * Getter for the name of the region.
     * @return The name of the region.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for the name of the region.
     * @param name The name of the region.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Adds a new agency to the region if it is unique.
     * @param agency The agency to add.
     * @return True if added successfully, otherwise false.
     */
    public boolean addAgency(Agency agency) {
        return !agencies.contains(agency) && agencies.add(agency);
    }

    /**
     * Removes an agency from the region and its personnel.
     * @param agency The agency to remove.
     * @return True if removed successfully, otherwise false.
     */
    public boolean removeAgency(Agency agency) {
        return agencies.remove(agency);
    }

    /**
     * Sets or changes the regional directorate. Only one directorate allowed per region.
     * @param directorate The regional directorate to set.
     * @return True if the operation succeeds, otherwise false.
     */
    public boolean setRegionalDirectorate(RegionalDirectorate directorate) {
        if (directorate == null || directorate.getCode().isEmpty() || directorate.getWording().isEmpty()) {
            return false;
        }
        if (this.regionalDirectorate != null && this.regionalDirectorate.equals(directorate)) {
            return false;
        }
        this.regionalDirectorate = directorate;
        return true;
    }

    /**
     * Calculates the total number of personnel in the region.
     * @return The total number of personnel.
     */
    public int totalPersonnel() {
        int count = 0;
        for (Agency agency : agencies) {
            count += agency.getPersonnel().size();
        }
        return count;
    }

    /**
     * Retrieves and lists personnel details (personnel and their agency).
     * @return A list of personnel details, or null if the region has no personnel.
     */
    public List<String> getPersonnelDetails() {
        List<String> details = new ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getPersonnel()) {
                details.add(personnel.getName() + " - " + agency.getName());
            }
        }
        return details;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:51:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample6\src\FJC.java:107: 错误: 找不到符号
        return personnel == null ? false : personnel.add(personnel);
                                                    ^
  符号:   方法 add(Personnel)
  位置: 类型为Personnel的变量 personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample6\src\FJC.java:116: 错误: 找不到符号
        return personnel == null ? false : personnel.remove(personnel);
                                                    ^
  符号:   方法 remove(Personnel)
  位置: 类型为Personnel的变量 personnel
2 个错误
=== END COMPILE LOG ===*/
