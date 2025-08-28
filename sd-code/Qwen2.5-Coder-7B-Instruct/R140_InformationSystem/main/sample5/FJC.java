import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a regional directorate with a code and wording.
 */
 class RegionalDirectorate {
    private String code;
    private String wording;

public RegionalDirectorate() {
    }
    public RegionalDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            throw new IllegalArgumentException("Code and wording cannot be null or empty");
        }
        this.code = code;
        this.wording = wording;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("Code cannot be null or empty");
        }
        this.code = code;
    }

    public String getWording() {
        return wording;
    }

    public void setWording(String wording) {
        if (wording == null || wording.isEmpty()) {
            throw new IllegalArgumentException("Wording cannot be null or empty");
        }
        this.wording = wording;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RegionalDirectorate that = (RegionalDirectorate) o;
        return Objects.equals(code, that.code) && Objects.equals(wording, that.wording);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, wording);
    }
}

/**
 * Represents an agency within a region.
 */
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

    public List<Personnel> getPersonnel() {
        return personnel;
    }

    public void addPersonnel(Personnel personnel) {
        if (personnel.getAgency() != null) {
            personnel.getAgency().removePersonnel(personnel);
        }
        personnel.setAgency(this);
        this.personnel.add(personnel);
    }

    public void removePersonnel(Personnel personnel) {
        if (personnel.getAgency() == this) {
            personnel.setAgency(null);
            this.personnel.remove(personnel);
        }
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

/**
 * Represents personnel within an agency.
 */
 class Personnel {
    private String name;
    private Agency agency;

public Personnel() {
    }
    public Personnel(String name) {
        this.name = name;
    }

    public Agency getAgency() {
        return agency;
    }

    public void setAgency(Agency agency) {
        this.agency = agency;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Personnel personnel = (Personnel) o;
        return Objects.equals(name, personnel.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

/**
 * Represents a region with a set of agencies and a regional directorate.
 */
 class Region {
    private String name;
    private List<Agency> agencies;
    private RegionalDirectorate regionalDirectorate;

public Region() {
        this.agencies = new ArrayList<>();
    }
    public Region(String name) {
        this.name = name;
        this.agencies = new ArrayList<>();
    }

    public List<Agency> getAgencies() {
        return agencies;
    }

    public boolean addAgency(Agency agency) {
        if (agencies.stream().anyMatch(a -> a.equals(agency))) {
            return false;
        }
        agencies.add(agency);
        return true;
    }

    public boolean removeAgency(Agency agency) {
        if (agencies.remove(agency)) {
            agency.getPersonnel().forEach(p -> p.setAgency(null));
            return true;
        }
        return false;
    }

    public boolean setRegionalDirectorate(RegionalDirectorate directorate) {
        if (regionalDirectorate != null && regionalDirectorate.equals(directorate)) {
            return false;
        }
        this.regionalDirectorate = directorate;
        return true;
    }

    public int getTotalPersonnel() {
        return agencies.stream().mapToInt(a -> a.getPersonnel().size()).sum();
    }

    public List<Personnel> listPersonnelDetails() {
        if (agencies.isEmpty()) {
            return null;
        }
        List<Personnel> details = new ArrayList<>();
        for (Agency agency : agencies) {
            agency.getPersonnel().forEach(p -> details.add(p));
        }
        return details;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Region region = (Region) o;
        return Objects.equals(name, region.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:08:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
