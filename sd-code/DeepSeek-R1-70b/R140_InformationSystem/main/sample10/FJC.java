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
}

 class Personnel {
    private String name;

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
}

 class PersonnelDetails {
    private String name;
    private String agencyName;

public PersonnelDetails() {
    }
    public PersonnelDetails(String name, String agencyName) {
        this.name = name;
        this.agencyName = agencyName;
    }

    public String getName() {
        return name;
    }

    public String getAgencyName() {
        return agencyName;
    }
}

import java.util.ArrayList;
import java.util.List;

 class Agency {
    private String name;
    private Region region;
    private List<Personnel> personnel;

public Agency() {
        this.personnel = new ArrayList<>();
    }
    public Agency(String name, Region region) {
        this.name = name;
        this.region = region;
        this.personnel = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public Region getRegion() {
        return region;
    }

    public List<Personnel> getPersonnel() {
        return new ArrayList<>(personnel);
    }

    /**
     * Adds a personnel to the agency if not already present.
     * @param personnel The personnel to add.
     * @return True if added successfully, false otherwise.
     */
    public boolean addPersonnel(Personnel personnel) {
        if (personnel == null) {
            return false;
        }
        for (Personnel p : this.personnel) {
            if (p.getName().equals(personnel.getName())) {
                return false;
            }
        }
        this.personnel.add(personnel);
        return true;
    }

    /**
     * Removes a personnel from the agency if present.
     * @param personnel The personnel to remove.
     * @return True if removed successfully, false otherwise.
     */
    public boolean removePersonnel(Personnel personnel) {
        if (personnel == null) {
            return false;
        }
        for (Personnel p : this.personnel) {
            if (p.getName().equals(personnel.getName())) {
                this.personnel.remove(p);
                return true;
            }
        }
        return false;
    }
}

import java.util.ArrayList;
import java.util.List;

 class Region {
    private List<Agency> agencies;
    private RegionalDirectorate directorate;

    public Region() {
        this.agencies = new ArrayList<>();
        this.directorate = null;
    }

    /**
     * Adds a new agency to the region if it doesn't already exist.
     * @param agency The agency to add.
     * @return True if added successfully, false otherwise.
     */
    public boolean addAgency(Agency agency) {
        if (agency == null) {
            return false;
        }
        for (Agency existing : this.agencies) {
            if (existing.getName().equals(agency.getName())) {
                return false;
            }
        }
        this.agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region if present and clears its personnel.
     * @param agency The agency to remove.
     * @return True if removed successfully, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        if (agency == null) {
            return false;
        }
        for (Agency existing : this.agencies) {
            if (existing.getName().equals(agency.getName())) {
                this.agencies.remove(existing);
                existing.getPersonnel().clear();
                return true;
            }
        }
        return false;
    }

    /**
     * Sets or changes the regional directorate.
     * @param newDirectorate The new directorate to set.
     * @return True if the operation succeeds, false otherwise.
     */
    public boolean setDirectorate(RegionalDirectorate newDirectorate) {
        if (newDirectorate == null) {
            return false;
        }
        if (newDirectorate.getCode() == null || newDirectorate.getCode().isEmpty() || newDirectorate.getWording() == null || newDirectorate.getWording().isEmpty()) {
            return false;
        }
        if (this.directorate == null) {
            this.directorate = newDirectorate;
            return true;
        } else {
            boolean codeSame = this.directorate.getCode().equals(newDirectorate.getCode());
            boolean wordingSame = this.directorate.getWording().equals(newDirectorate.getWording());
            if (codeSame && wordingSame) {
                return false;
            } else {
                this.directorate = newDirectorate;
                return true;
            }
        }
    }

    /**
     * Calculates the total number of personnel in the region.
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : this.agencies) {
            total += agency.getPersonnel().size();
        }
        return total;
    }

    /**
     * Retrieves a list of personnel details in the region.
     * @return A list of PersonnelDetails or null if there are no personnel.
     */
    public List<PersonnelDetails> retrievePersonnelDetails() {
        List<PersonnelDetails> details = new ArrayList<>();
        for (Agency agency : this.agencies) {
            for (Personnel p : agency.getPersonnel()) {
                details.add(new PersonnelDetails(p.getName(), agency.getName()));
            }
        }
        return details.isEmpty() ? null : details;
    }

    public List<Agency> getAgencies() {
        return new ArrayList<>(agencies);
    }

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:26:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample10\src\FJC.java:61: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample10\src\FJC.java:62: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample10\src\FJC.java:124: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R140_InformationSystem_sample10\src\FJC.java:125: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
4 个错误
=== END COMPILE LOG ===*/
