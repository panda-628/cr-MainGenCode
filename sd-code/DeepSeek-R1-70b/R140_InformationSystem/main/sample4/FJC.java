import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a regional directorate with a unique code and wording.
 */
class Directorate {
    private String code;
    private String wording;

    /**
     * Constructs a Directorate with the given code and wording.
     * @param code The unique identifier for the directorate.
     * @param wording The descriptive text for the directorate.
     */
public Directorate() {
    }
    public Directorate(String code, String wording) {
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Directorate that = (Directorate) obj;
        return Objects.equals(code, that.code) && Objects.equals(wording, that.wording);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, wording);
    }
}

/**
 * Represents a personnel member with a name.
 */
class Personnel {
    private String name;

    /**
     * Constructs a Personnel with the given name.
     * @param name The name of the personnel.
     */
public Personnel() {
    }
    public Personnel(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Personnel that = (Personnel) obj;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

/**
 * Represents a local agency with a name and a set of personnel.
 */
class Agency {
    private String name;
    private Set<Personnel> personnel;

    /**
     * Constructs an Agency with the given name.
     * @param name The name of the agency.
     */
public Agency() {
        this.personnel = new HashSet<>();
    }
    public Agency(String name) {
        this.name = name;
        this.personnel = new HashSet<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Adds a personnel to the agency if not already present.
     * @param personnel The personnel to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addPersonnel(Personnel personnel) {
        return this.personnel.add(personnel);
    }

    /**
     * Removes a personnel from the agency if present.
     * @param personnel The personnel to remove.
     * @return true if removed successfully, false otherwise.
     */
    public boolean removePersonnel(Personnel personnel) {
        return this.personnel.remove(personnel);
    }

    /**
     * Gets the number of personnel in the agency.
     * @return The size of the personnel set.
     */
    public int getPersonnelSize() {
        return personnel.size();
    }

    /**
     * Gets an unmodifiable collection of the agency's personnel.
     * @return The collection of personnel.
     */
    public java.util.Collection<Personnel> getPersonnel() {
        return Collections.unmodifiableCollection(personnel);
    }

    /**
     * Clears all personnel from the agency.
     */
    public void clearPersonnel() {
        personnel.clear();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Agency agency = (Agency) obj;
        return Objects.equals(name, agency.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

/**
 * Represents a region with a directorate and a set of agencies.
 */
class Region {
    private Directorate directorate;
    private Set<Agency> agencies;

    /**
     * Constructs a Region with an empty set of agencies.
     */
    public Region() {
        this.agencies = new HashSet<>();
    }

    /**
     * Gets the regional directorate.
     * @return The current directorate.
     */
    public Directorate getDirectorate() {
        return directorate;
    }

    /**
     * Sets or changes the regional directorate if valid and different from current.
     * @param newDirectorate The new directorate to set.
     * @return true if the operation was successful, false otherwise.
     */
    public boolean setDirectorate(Directorate newDirectorate) {
        if (newDirectorate == null) {
            return false;
        }
        if (newDirectorate.getCode() == null || newDirectorate.getCode().isEmpty() ||
                newDirectorate.getWording() == null || newDirectorate.getWording().isEmpty()) {
            return false;
        }
        if (this.directorate == null) {
            this.directorate = newDirectorate;
            return true;
        }
        if (this.directorate.equals(newDirectorate)) {
            return false;
        }
        this.directorate = newDirectorate;
        return true;
    }

    /**
     * Adds a new agency to the region if not already present.
     * @param agency The agency to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addAgency(Agency agency) {
        return agencies.add(agency);
    }

    /**
     * Removes an agency from the region if present and clears its personnel.
     * @param agency The agency to remove.
     * @return true if removed successfully, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        boolean removed = agencies.remove(agency);
        if (removed) {
            agency.clearPersonnel();
        }
        return removed;
    }

    /**
     * Calculates the total number of personnel in the region.
     * @return The total number of personnel across all agencies.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnelSize();
        }
        return total;
    }

    /**
     * Retrieves a list of personnel details for all personnel in the region.
     * Each detail includes the personnel's name and their agency's name.
     * @return A list of PersonnelDetail objects, or null if there are no personnel.
     */
    public java.util.List<PersonnelDetail> retrievePersonnelDetails() {
        java.util.List<PersonnelDetail> details = new java.util.ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel p : agency.getPersonnel()) {
                details.add(new PersonnelDetail(p.getName(), agency.getName()));
            }
        }
        return details.isEmpty() ? null : details;
    }
}

/**
 * Represents a personnel detail with the personnel's name and their agency's name.
 */
class PersonnelDetail {
    private final String personnelName;
    private final String agencyName;

    /**
     * Constructs a PersonnelDetail with the given names.
     * @param personnelName The name of the personnel.
     * @param agencyName The name of the agency.
     */
public PersonnelDetail() {
    }
    public PersonnelDetail(String personnelName, String agencyName) {
        this.personnelName = personnelName;
        this.agencyName = agencyName;
    }

    /**
     * Gets the personnel's name.
     * @return The personnel's name.
     */
    public String getPersonnelName() {
        return personnelName;
    }

    /**
     * Gets the agency's name.
     * @return The agency's name.
     */
    public String getAgencyName() {
        return agencyName;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:29:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:45: 错误: 找不到符号
        return Objects.equals(code, that.code) && Objects.equals(wording, that.wording);
               ^
  符号:   变量 Objects
  位置: 类 Directorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:45: 错误: 找不到符号
        return Objects.equals(code, that.code) && Objects.equals(wording, that.wording);
                                                  ^
  符号:   变量 Objects
  位置: 类 Directorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:50: 错误: 找不到符号
        return Objects.hash(code, wording);
               ^
  符号:   变量 Objects
  位置: 类 Directorate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:81: 错误: 找不到符号
        return Objects.equals(name, that.name);
               ^
  符号:   变量 Objects
  位置: 类 Personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:86: 错误: 找不到符号
        return Objects.hash(name);
               ^
  符号:   变量 Objects
  位置: 类 Personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:160: 错误: 找不到符号
        return Objects.equals(name, agency.name);
               ^
  符号:   变量 Objects
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample4\src\FJC.java:165: 错误: 找不到符号
        return Objects.hash(name);
               ^
  符号:   变量 Objects
  位置: 类 Agency
7 个错误
=== END COMPILE LOG ===*/
