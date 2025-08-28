import java.util.*;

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

 class Region {
    private RegionalDirectorate directorate;
    private Set<Agency> agencies = new HashSet<>();

    /**
     * Adds an agency to the region. The agency must not already exist in the region.
     * @param agency The agency to add
     * @return true if added, false if the agency is already in the region
     */
public Region() {
    }
    public boolean addAgency(Agency agency) {
        if (agency == null) {
            return false;
        }
        if (agencies.contains(agency)) {
            return false;
        }
        agencies.add(agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Removes an agency and its personnel from the region.
     * @param agency The agency to remove
     * @return true if removed, false if the agency was not found
     */
    public boolean removeAgency(Agency agency) {
        if (agency == null || !agencies.contains(agency)) {
            return false;
        }
        List<Personnel> personnelList = new ArrayList<>(agency.getPersonnel());
        for (Personnel p : personnelList) {
            agency.removePersonnel(p);
        }
        agencies.remove(agency);
        agency.setRegion(null);
        return true;
    }

    /**
     * Sets or changes the regional directorate.
     * @param newDirectorate The new directorate
     * @return true if changed, false if validation fails or same as current
     */
    public boolean setDirectorate(RegionalDirectorate newDirectorate) {
        if (newDirectorate == null || 
            newDirectorate.getCode() == null || newDirectorate.getCode().isEmpty() || 
            newDirectorate.getWording() == null || newDirectorate.getWording().isEmpty()) {
            return false;
        }
        if (directorate != null && 
            directorate.getCode().equals(newDirectorate.getCode()) && 
            directorate.getWording().equals(newDirectorate.getWording())) {
            return false;
        }
        directorate = newDirectorate;
        return true;
    }

    /**
     * Calculates the total personnel count across all agencies.
     * @return Total personnel count, 0 if none
     */
    public int getTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnel().size();
        }
        return total;
    }

    /**
     * Lists personnel details (personnel and their agency) in the region.
     * @return List of PersonnelDetail objects, or null if no personnel
     */
    public List<PersonnelDetail> listPersonnelDetails() {
        if (getTotalPersonnel() == 0) {
            return null;
        }
        List<PersonnelDetail> details = new ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getPersonnel()) {
                details.add(new PersonnelDetail(personnel, agency));
            }
        }
        return details;
    }

    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    public Set<Agency> getAgencies() {
        return Collections.unmodifiableSet(agencies);
    }

    public static class PersonnelDetail {
        private Personnel personnel;
        private Agency agency;

        public PersonnelDetail(Personnel personnel, Agency agency) {
            this.personnel = personnel;
            this.agency = agency;
        }

        public Personnel getPersonnel() {
            return personnel;
        }

        public Agency getAgency() {
            return agency;
        }
    }
}     return agency;
        }
    }
}

 class Agency {
    private Region region;
    private Map<String, Personnel> personnelMap = new HashMap<>();

public Agency() {
    }
    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    /**
     * Adds personnel to the agency. Ensures unique ID.
     * @param p Personnel to add
     * @return true if added, false if ID exists
     */
    public boolean addPersonnel(Personnel p) {
        if (p == null || p.getId() == null) {
            return false;
        }
        if (personnelMap.containsKey(p.getId())) {
            return false;
        }
        personnelMap.put(p.getId(), p);
        p.setAgency(this);
        return true;
    }

    /**
     * Removes personnel from the agency.
     * @param p Personnel to remove
     * @return true if removed, false if not found
     */
    public boolean removePersonnel(Personnel p) {
        if (p == null || p.getId() == null) {
            return false;
        }
        Personnel current = personnelMap.get(p.getId());
        if (current != p) {
            return false;
        }
        personnelMap.remove(p.getId());
        p.setAgency(null);
        return true;
    }

    public Collection<Personnel> getPersonnel() {
        return Collections.unmodifiableCollection(personnelMap.values());
    }
}

 class Personnel {
    private final String id;
    private String name;
    private Agency agency;

public Personnel() {
    }
    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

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
2025-07-01 17:05:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
