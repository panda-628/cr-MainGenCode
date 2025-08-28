import java.util.ArrayList;
import java.util.List;

 class RegionalManagement {
    private String code;
    private String wording;
    private List<LocalAgency> localAgencies;

public RegionalManagement() {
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

    public List<LocalAgency> getLocalAgencies() {
        return localAgencies;
    }

    public void setLocalAgencies(List<LocalAgency> localAgencies) {
        this.localAgencies = localAgencies;
    }

    /**
     * Add a new agency to the region.
     * @param agency The agency to be added
     * @return True if added successfully, false if the agency already exists
     */
    public boolean addAgency(LocalAgency agency) {
        if (!localAgencies.contains(agency)) {
            localAgencies.add(agency);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Remove an agency from the region.
     * @param agency The agency to be removed
     * @return True if removed successfully, false if the agency doesn't exist
     */
    public boolean removeAgency(LocalAgency agency) {
        if (localAgencies.contains(agency)) {
            localAgencies.remove(agency);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Calculate total personnel in the region.
     * @return The sum of all personnel across all agencies in the region
     */
    public int calculateTotalPersonnel() {
        int totalPersonnel = 0;
        for (LocalAgency agency : localAgencies) {
            totalPersonnel += agency.getPersonnelList().size();
        }
        return totalPersonnel;
    }

    /**
     * Retrieve and list personnel details (personnel and their agency) by region.
     * @return A list of personnel details; null if the region has no personnel
     */
    public List<PersonnelDetails> retrievePersonnelDetails() {
        List<PersonnelDetails> personnelDetailsList = new ArrayList<>();
        for (LocalAgency agency : localAgencies) {
            for (Personnel personnel : agency.getPersonnelList()) {
                personnelDetailsList.add(new PersonnelDetails(personnel, agency));
            }
        }
        return personnelDetailsList.isEmpty() ? null : personnelDetailsList;
    }
}

 class LocalAgency {
    private String name;
    private List<Personnel> personnelList;

public LocalAgency() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Personnel> getPersonnelList() {
        return personnelList;
    }

    public void setPersonnelList(List<Personnel> personnelList) {
        this.personnelList = personnelList;
    }

    /**
     * Add personnel to the agency.
     * @param personnel The personnel to be added
     * @return True if added successfully, false if the personnel already exists
     */
    public boolean addPersonnel(Personnel personnel) {
        if (!personnelList.contains(personnel)) {
            personnelList.add(personnel);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Remove personnel from the agency.
     * @param personnel The personnel to be removed
     * @return True if removed successfully, false if the personnel doesn't exist
     */
    public boolean removePersonnel(Personnel personnel) {
        if (personnelList.contains(personnel)) {
            personnelList.remove(personnel);
            return true;
        } else {
            return false;
        }
    }
}

 class RegionalDirectorate {
    private String code;
    private String wording;

public RegionalDirectorate() {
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
    private String position;

public Personnel() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}

 class PersonnelDetails {
    private Personnel personnel;
    private LocalAgency agency;

public PersonnelDetails() {
    }
    public PersonnelDetails(Personnel personnel, LocalAgency agency) {
        this.personnel = personnel;
        this.agency = agency;
    }

    public Personnel getPersonnel() {
        return personnel;
    }

    public void setPersonnel(Personnel personnel) {
        this.personnel = personnel;
    }

    public LocalAgency getAgency() {
        return agency;
    }

    public void setAgency(LocalAgency agency) {
        this.agency = agency;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:22:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
