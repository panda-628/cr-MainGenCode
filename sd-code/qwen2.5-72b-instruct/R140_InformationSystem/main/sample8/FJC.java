import java.util.*;

 class RegionalManagement {
    private String code;
    private String wording;
    private Map<String, LocalAgency> agencies;
    private Directorate directorate;

public RegionalManagement() {
        this.agencies = new HashMap<>();
        this.directorate = null;
    }
    public RegionalManagement(String code, String wording) {
        this.code = code;
        this.wording = wording;
        this.agencies = new HashMap<>();
        this.directorate = null;
    }

    /**
     * Add a new agency to the region.
     * @param agency The agency to be added.
     * @return True if the agency is added successfully, otherwise false.
     */
    public boolean addAgency(LocalAgency agency) {
        if (agencies.containsKey(agency.getName())) {
            return false;
        }
        agencies.put(agency.getName(), agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Remove an agency from the region.
     * @param agency The agency to be removed.
     * @return True if the agency is removed successfully, otherwise false.
     */
    public boolean removeAgency(LocalAgency agency) {
        if (!agencies.containsKey(agency.getName())) {
            return false;
        }
        agency.getPersonnel().clear();
        agencies.remove(agency.getName());
        agency.setRegion(null);
        return true;
    }

    /**
     * Set or change the regional directorate.
     * @param code The code of the directorate.
     * @param wording The wording of the directorate.
     * @return True if the operation succeeds, otherwise false.
     */
    public boolean setDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            return false;
        }
        if (directorate != null && directorate.getCode().equals(code) && directorate.getWording().equals(wording)) {
            return false;
        }
        directorate = new Directorate(code, wording);
        return true;
    }

    /**
     * Calculate the total number of personnel in the region.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (LocalAgency agency : agencies.values()) {
            total += agency.getPersonnel().size();
        }
        return total;
    }

    /**
     * Retrieve and list personnel details by region.
     * @return A list of personnel details, or null if the region has no personnel.
     */
    public List<PersonnelDetail> listPersonnelDetails() {
        List<PersonnelDetail> details = new ArrayList<>();
        for (LocalAgency agency : agencies.values()) {
            for (Personnel personnel : agency.getPersonnel()) {
                details.add(new PersonnelDetail(personnel.getName(), agency.getName()));
            }
        }
        return details.isEmpty() ? null : details;
    }

    // Getters and Setters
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

    public Map<String, LocalAgency> getAgencies() {
        return agencies;
    }

    public void setAgencies(Map<String, LocalAgency> agencies) {
        this.agencies = agencies;
    }

    public Directorate getDirectorate() {
        return directorate;
    }

    public void setDirectorate(Directorate directorate) {
        this.directorate = directorate;
    }
}

 class LocalAgency {
    private String name;
    private RegionalManagement region;
    private Map<String, Personnel> personnel;

public LocalAgency() {
        this.personnel = new HashMap<>();
    }
    public LocalAgency(String name) {
        this.name = name;
        this.personnel = new HashMap<>();
    }

    /**
     * Add a new personnel to the agency.
     * @param personnel The personnel to be added.
     * @return True if the personnel is added successfully, otherwise false.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (this.personnel.containsKey(personnel.getName())) {
            return false;
        }
        this.personnel.put(personnel.getName(), personnel);
        personnel.setAgency(this);
        return true;
    }

    /**
     * Remove a personnel from the agency.
     * @param personnel The personnel to be removed.
     * @return True if the personnel is removed successfully, otherwise false.
     */
    public boolean removePersonnel(Personnel personnel) {
        if (!this.personnel.containsKey(personnel.getName())) {
            return false;
        }
        this.personnel.remove(personnel.getName());
        personnel.setAgency(null);
        return true;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public RegionalManagement getRegion() {
        return region;
    }

    public void setRegion(RegionalManagement region) {
        this.region = region;
    }

    public Map<String, Personnel> getPersonnel() {
        return personnel;
    }

    public void setPersonnel(Map<String, Personnel> personnel) {
        this.personnel = personnel;
    }
}

 class Personnel {
    private String name;
    private LocalAgency agency;

public Personnel() {
    }
    public Personnel(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalAgency getAgency() {
        return agency;
    }

    public void setAgency(LocalAgency agency) {
        this.agency = agency;
    }
}

 class Directorate {
    private String code;
    private String wording;

public Directorate() {
    }
    public Directorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

    // Getters and Setters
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

 class PersonnelDetail {
    private String personnelName;
    private String agencyName;

public PersonnelDetail() {
    }
    public PersonnelDetail(String personnelName, String agencyName) {
        this.personnelName = personnelName;
        this.agencyName = agencyName;
    }

    // Getters and Setters
    public String getPersonnelName() {
        return personnelName;
    }

    public void setPersonnelName(String personnelName) {
        this.personnelName = personnelName;
    }

    public String getAgencyName() {
        return agencyName;
    }

    public void setAgencyName(String agencyName) {
        this.agencyName = agencyName;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:31:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R140_InformationSystem_sample8\src\FJC.java:81: 错误: for-each 不适用于表达式类型
            for (Personnel personnel : agency.getPersonnel()) {
                                                          ^
  要求: 数组或 java.lang.Iterable
  找到:    Map<String,Personnel>
1 个错误
=== END COMPILE LOG ===*/
