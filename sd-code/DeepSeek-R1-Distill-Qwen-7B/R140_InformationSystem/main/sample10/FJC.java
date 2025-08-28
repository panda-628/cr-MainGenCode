package com.example manage人员;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

 class Region {
    private final Directorate directorate;
    private List< Agency> agencies = new ArrayList<>();

public Region() {
    }
    public Region(Directorate directorate) {
        this.dorate = directorate;
    }

    public Directorate getDorate() {
        return directorate;
    }

    public void setDorate(Directorate newDorate) {
        if (newDorate.getCode() == null || newDorate.getWording() == null) {
            return false;
        }
        if (dorate != null && (dorate.getCode().equals(newDorate.getCode()) && 
                directorate.getWording().equals(newDorate.getWording()))) {
            return false;
        }
        directorate = newDorate;
        if (dorate != null) {
            for (Agency agency : agencies) {
                agency.setDorate(dorate);
            }
        }
        return true;
    }

    public boolean hasAgency(String name) {
        String[] parts = name.split(" ");
        if (parts.length != 2) {
            return false;
        }
        String code = parts[0];
        String wording = parts[1];
        for (Agency agency : agencies) {
            if (agency.getDorate().getCode().equals(code) && 
                    agency.getDorate().getWording().equals(wording)) {
                return true;
            }
        }
        return false;
    }

    public void addAgency(Agency agency) {
        if (hasAgency(agency.getName())) {
            return false;
        }
        agency.setDorate(dorate);
        agencies.add(agency);
        return true;
    }

    public boolean removeAgency(Agency agency) {
        if (!hasAgency(agency.getName())) {
            return false;
        }
        agencies.remove(agency);
        return true;
    }

    public List< Agency> getAgencies() {
        return agencies;
    }

    public void identifyAvailableCars() {
        List<Personnel> allPersonnel = new ArrayList<>();
        for (Agency agency : agencies) {
            allPersonnel.addAll(agency.getPersonnel());
        }
        Collections.sort(allPersonnel, new Comparator<Personnel>() {
            @Override
            public int compare(Personnel p1, Personnel p2) {
                return Double.compare(p1.getDailyPrice(), p2.getDailyPrice());
            }
        });
        return allPersonnel;
    }
}

 class Agency {
    private final Region region;
    private List<Personnel> personnel = new ArrayList<>();

public Agency() {
    }
    public Agency(Region region) {
        this.region = region;
    }

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        if (dorate != null) {
            for (Personnel personnel : this.personnel) {
                personnel.setDorate(region.getDorate());
            }
        }
        region = region;
    }

    public boolean addPersonnel(Personnel personnel) {
        if (hasPersonnel(personnel.getName())) {
            return false;
        }
        personnel.setRegion(region);
        personnel.setDorate(region.getDorate());
        personnel.setRegion(region);
        personnel.setDorate(region.getDorate());
        personnel.setRegion(region);
        personnel.setDorate(region.getDorate());
        personnel.setRegion(region);
        personnel.setDorate(region.getDorate());
        personnel.setRegion(region);
        personnel.setDorate(region.getDorate());
        personnel.setRegion(region);
        personnel.setDorate(region.getDorate());
        personnel.setRegion(region);
        personnel.setDorate(region.getDorate());
        personnel.setRegion(region);
        personnel.setDorate(region.getDorate());
        personnel.setRegion(region);
        personnel.setDorate(region.getDorate());
        personnel.setRegion(region);
        personnel.setDorate(region.getDorate());
        personnel.setRegion(region);
        personnel.setDorate(region.getDorate());
        return true;
    }

    public boolean removePersonnel(Personnel personnel) {
        if (!hasPersonnel(personnel.getName())) {
            return false;
        }
        personnel.remove();
        return true;
    }

    public List<Personnel> getPersonnel() {
        return personnel;
    }

    private boolean hasPersonnel(String name) {
        for (Personnel personnel : personnel) {
            if (personnel.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }
}

 class Personnel {
    private final String name;
    private final Agency agency;

public Personnel() {
    }
    public Personnel(String name, Agency agency) {
        this.name = name;
        this.agency = agency;
    }

    public String getName() {
        return name;
    }

    public Agency getAgency() {
        return agency;
    }

    public void setAgency(Agency agency) {
        this.agency = agency;
    }

    public String getDailyPrice() {
        return Double.parseDouble(name);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:39:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample10\src\FJC.java:1: 错误: 需要';'
package com.example manage人员;
                   ^
1 个错误
=== END COMPILE LOG ===*/
