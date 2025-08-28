package personnel management system;

import java.util.*;

 class Region {
    private final Set<Agency> agencies = new HashSet<>();
    private final RegionalDirectorate directorate;

public Region() {
    }
    public Region(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    public void addAgency(Agency agency) {
        if (contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    public boolean addAgency(Agency agency) {
        if (contains(agency)) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    public boolean removeAgency(Agency agency) {
        if (!contains(agency)) {
            return false;
        }
        agencies.remove(agency);
        return true;
    }

    public void setDirectorate(RegionalDirectorate newDirectorate) {
        if (this.directorate == null || this.directorate.getCode().equals(newDirectorate.getCode()) && 
            this.directorate.getWording().equals(newDirectorate.getWording())) {
            return false;
        }
        this.directorate = newDirectorate;
        return true;
    }

    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnel().size();
        }
        return total;
    }

    public List<Personnel> retrievePersonnel() {
        if (regions == null) {
            return null;
        }
        List<Personnel> personnel = new ArrayList<>();
        for (Agency agency : regions) {
            personnel.addAll(agency.getPersonnel());
        }
        return personnel;
    }

    public boolean contains(Agency agency) {
        return agencies.contains(agency);
    }

    public Set<Agency> getAgencies() {
        return agencies;
    }

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }
}

 class Agency {
    private final Region region;
    private final Set<Personnel> personnel;

public Agency() {
    }
    public Agency(Region region, Set<Personnel> personnel) {
        this.region = region;
        this.personnel = personnel;
    }

    public void addPersonnel(Personnel personnel) {
        if (contains(personnel)) {
            return false;
        }
        personnel.add(personnel);
        return true;
    }

    public boolean addPersonnel(Personnel personnel) {
        if (contains(personnel)) {
            return false;
        }
        personnel.add(personnel);
        return true;
    }

    public void removePersonnel(Personnel personnel) {
        if (!contains(personnel)) {
            return false;
        }
        personnel.remove(personnel);
        return true;
    }

    public void setDirectorate(RegionalDirectorate newDirectorate) {
        if (getDirectorate() != null && 
            getDirectorate().getCode().equals(newDirectorate.getCode()) && 
            getDirectorate().getWording().equals(newDirectorate.getWording())) {
            return false;
        }
        setDirectorate(newDirectorate);
        return true;
    }

    public RegionalDirectorate getDirectorate() {
        return getDirectorate();
    }

    public boolean contains(Personnel personnel) {
        return personnelSet.contains(personnel);
    }

    public Set<Personnel> getPersonnel() {
        return personnel;
    }

    public Agency(Region region, Set<Personnel> personnel) {
        this.region = region;
        this.personnel = personnel;
    }
}

 class Personnel {
    private final int id;
    private final String name;
    private final Agency agency;

public Personnel() {
    }
    public Personnel(int id, String name, Agency agency) {
        this.id = id;
        this.name = name;
        this.agency = agency;
    }

    public Personnel(int id, String name, Agency agency) {
        this.id = id;
        this.name = name;
        this.agency = agency;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Agency getAgency() {
        return agency;
    }
}

 class RegionalDirectorate {
    private final String code;
    private final String wording;

public RegionalDirectorate() {
    }
    public RegionalDirectorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

    public RegionalDirectorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

    public boolean setDirectorate(RegionalDirectorate newDirectorate) {
        if (this.code == null || this.wording == null) {
            return false;
        }
        if (this.code.equals(newDirectorate.getCode()) && 
            this.wording.equals(newDirectorate.getWording())) {
            return false;
        }
        this.code = newDirectorate.getCode();
        this.wording = newDirectorate.getWording();
        return true;
    }

    public RegionalDirectorate getDirectorate() {
        return new RegionalDirectorate(code, wording);
    }

    public String getCode() {
        return code;
    }

    public String getWording() {
        return wording;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:38:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample7\src\FJC.java:1: 错误: 需要';'
package personnel management system;
                 ^
1 个错误
=== END COMPILE LOG ===*/
