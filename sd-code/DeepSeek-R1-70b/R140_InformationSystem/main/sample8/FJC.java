// Define the RegionalDirectorate class
class RegionalDirectorate {
    private String code;
    private String wording;

public RegionalDirectorate() {
    }
    public RegionalDirectorate(String code, String wording) {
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
     * Validates the regional directorate.
     * @return true if code and wording are not null and not empty
     */
    public boolean isValid() {
        return code != null && !code.isEmpty() && wording != null && !wording.isEmpty();
    }
}

// Define the Personnel class
class Personnel {
    private String name;
    private String role;

public Personnel() {
    }
    public Personnel(String name, String role) {
        this.name = name;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Personnel personnel = (Personnel) o;
        return Objects.equals(name, personnel.name) && Objects.equals(role, personnel.role);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, role);
    }
}

// Define the PersonnelDetails class
class PersonnelDetails {
    private String name;
    private String role;
    private String agency;

public PersonnelDetails() {
    }
    public PersonnelDetails(String name, String role, String agency) {
        this.name = name;
        this.role = role;
        this.agency = agency;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String getAgency() {
        return agency;
    }
}

// Define the Agency class
class Agency {
    private String name;
    private List<Personnel> personnel;

public Agency() {
        this.personnel = new ArrayList<>();
    }
    public Agency(String name) {
        this.name = name;
        this.personnel = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Personnel> getPersonnel() {
        return personnel;
    }

    /**
     * Adds personnel to the agency if not already present.
     * @param p the personnel to add
     * @return true if added successfully, false otherwise
     */
    public boolean addPersonnel(Personnel p) {
        if (!personnel.contains(p)) {
            return personnel.add(p);
        }
        return false;
    }

    /**
     * Removes personnel from the agency if present.
     * @param p the personnel to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removePersonnel(Personnel p) {
        return personnel.remove(p);
    }

    /**
     * Clears all personnel from the agency.
     */
    public void clearPersonnel() {
        personnel.clear();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Agency agency = (Agency) o;
        return Objects.equals(name, agency.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

// Define the Region class
class Region {
    private String name;
    private List<Agency> agencies;
    private RegionalDirectorate regionalDirectorate;

public Region() {
        this.agencies = new ArrayList<>();
        this.regionalDirectorate = null;
    }
    public Region(String name) {
        this.name = name;
        this.agencies = new ArrayList<>();
        this.regionalDirectorate = null;
    }

    public String getName() {
        return name;
    }

    public List<Agency> getAgencies() {
        return agencies;
    }

    public RegionalDirectorate getRegionalDirectorate() {
        return regionalDirectorate;
    }

    /**
     * Adds an agency to the region if not already present.
     * @param agency the agency to add
     * @return true if added successfully, false otherwise
     */
    public boolean addAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            return agencies.add(agency);
        }
        return false;
    }

    /**
     * Removes an agency from the region if present and clears its personnel.
     * @param agency the agency to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.clearPersonnel();
            return true;
        }
        return false;
    }

    /**
     * Sets or changes the regional directorate if the new one is valid and different.
     * @param newDirectorate the new regional directorate
     * @return true if successful, false otherwise
     */
    public boolean setRegionalDirectorate(RegionalDirectorate newDirectorate) {
        if (newDirectorate == null || !newDirectorate.isValid()) {
            return false;
        }
        if (regionalDirectorate != null) {
            if (regionalDirectorate.getCode().equals(newDirectorate.getCode()) &&
                regionalDirectorate.getWording().equals(newDirectorate.getWording())) {
                return false;
            }
        }
        regionalDirectorate = newDirectorate;
        return true;
    }

    /**
     * Calculates the total number of personnel in the region.
     * @return the total number of personnel, 0 if none
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnel().size();
        }
        return total;
    }

    /**
     * Retrieves a list of personnel details for the region.
     * @return a list of PersonnelDetails or null if none
     */
    public List<PersonnelDetails> retrievePersonnelDetails() {
        List<PersonnelDetails> details = new ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel p : agency.getPersonnel()) {
                details.add(new PersonnelDetails(p.getName(), p.getRole(), agency.getName()));
            }
        }
        return details.isEmpty() ? null : details;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:25:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample8\src\FJC.java:104: 错误: 找不到符号
    private List<Personnel> personnel;
            ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample8\src\FJC.java:115: 错误: 找不到符号
    public List<Personnel> getPersonnel() {
           ^
  符号:   类 List
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample8\src\FJC.java:164: 错误: 找不到符号
    private List<Agency> agencies;
            ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample8\src\FJC.java:177: 错误: 找不到符号
    public List<Agency> getAgencies() {
           ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample8\src\FJC.java:245: 错误: 找不到符号
    public List<PersonnelDetails> retrievePersonnelDetails() {
           ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample8\src\FJC.java:67: 错误: 找不到符号
        return Objects.equals(name, personnel.name) && Objects.equals(role, personnel.role);
               ^
  符号:   变量 Objects
  位置: 类 Personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample8\src\FJC.java:67: 错误: 找不到符号
        return Objects.equals(name, personnel.name) && Objects.equals(role, personnel.role);
                                                       ^
  符号:   变量 Objects
  位置: 类 Personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample8\src\FJC.java:72: 错误: 找不到符号
        return Objects.hash(name, role);
               ^
  符号:   变量 Objects
  位置: 类 Personnel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample8\src\FJC.java:108: 错误: 找不到符号
        this.personnel = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample8\src\FJC.java:152: 错误: 找不到符号
        return Objects.equals(name, agency.name);
               ^
  符号:   变量 Objects
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample8\src\FJC.java:157: 错误: 找不到符号
        return Objects.hash(name);
               ^
  符号:   变量 Objects
  位置: 类 Agency
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample8\src\FJC.java:169: 错误: 找不到符号
        this.agencies = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample8\src\FJC.java:246: 错误: 找不到符号
        List<PersonnelDetails> details = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample8\src\FJC.java:246: 错误: 找不到符号
        List<PersonnelDetails> details = new ArrayList<>();
                                             ^
  符号:   类 ArrayList
  位置: 类 Region
14 个错误
=== END COMPILE LOG ===*/
