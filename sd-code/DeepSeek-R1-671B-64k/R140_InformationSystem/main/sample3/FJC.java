import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

 class Directorate {
    private String code;
    private String wording;

    /**
     * Constructs a new Directorate instance.
     *
     * @param code    The unique code of the directorate.
     * @param wording The descriptive wording of the directorate.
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
}

 class Region {
    private Directorate directorate;
    private Set<Agency> agencies = new HashSet<>();

public Region() {
    }
    public Directorate getDirectorate() {
        return directorate;
    }

    public Set<Agency> getAgencies() {
        return Collections.unmodifiableSet(agencies);
    }

    /**
     * Adds an agency to this region. The agency must not already exist in the region (based on agency ID).
     * If the agency is in another region, it is removed from that region before being added here.
     *
     * @param agency The agency to add.
     * @return true if the agency was added; false if it already exists in this region.
     */
    public boolean addAgency(Agency agency) {
        if (agencies.contains(agency)) {
            return false;
        }
        if (agency.getRegion() != null) {
            agency.getRegion().removeAgency(agency);
        }
        agencies.add(agency);
        agency.setRegion(this);
        return true;
    }

    /**
     * Removes an agency from this region and clears its personnel.
     *
     * @param agency The agency to remove.
     * @return true if the agency was found and removed; false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.contains(agency)) {
            return false;
        }
        agencies.remove(agency);
        agency.setRegion(null);
        agency.removeAllPersonnel();
        return true;
    }

    /**
     * Sets or changes the regional directorate. Validates the new directorate's code and wording.
     * The new directorate must not be the same as the current one (by code and wording).
     *
     * @param newDirectorate The new directorate to set.
     * @return true if the directorate was set; false if validation failed or new directorate is the same.
     */
    public boolean setDirectorate(Directorate newDirectorate) {
        if (newDirectorate == null || newDirectorate.getCode() == null || newDirectorate.getCode().isEmpty()
                || newDirectorate.getWording() == null || newDirectorate.getWording().isEmpty()) {
            return false;
        }
        if (directorate != null && directorate.getCode().equals(newDirectorate.getCode())
                && directorate.getWording().equals(newDirectorate.getWording())) {
            return false;
        }
        directorate = newDirectorate;
        return true;
    }

    /**
     * Calculates the total number of personnel across all agencies in the region.
     *
     * @return The total personnel count; 0 if no personnel exists.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnel().size();
        }
        return total;
    }

    /**
     * Retrieves all personnel details in the region.
     *
     * @return A list of personnel; null if no personnel exists.
     */
    public List<Personnel> getPersonnelDetails() {
        List<Personnel> allPersonnel = new ArrayList<>();
        for (Agency agency : agencies) {
            allPersonnel.addAll(agency.getPersonnel());
        }
        if (allPersonnel.isEmpty()) {
            return null;
        }
        return allPersonnel;
    }
}

 class Agency {
    private String id;
    private String name;
    private Region region;
    private Set<Personnel> personnel = new HashSet<>();

public Agency() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    public Set<Personnel> getPersonnel() {
        return Collections.unmodifiableSet(personnel);
    }

    /**
     * Adds a personnel to this agency. Removes the personnel from its current agency if necessary.
     *
     * @param p The personnel to add.
     * @return true if added; false if already exists in this agency.
     */
    public boolean addPersonnel(Personnel p) {
        if (personnel.contains(p)) {
            return false;
        }
        if (p.getAgency() != null) {
            p.getAgency().removePersonnel(p);
        }
        personnel.add(p);
        p.setAgency(this);
        return true;
    }

    /**
     * Removes a personnel from this agency.
     *
     * @param p The personnel to remove.
     * @return true if removed; false if not found.
     */
    public boolean removePersonnel(Personnel p) {
        if (!personnel.contains(p)) {
            return false;
        }
        personnel.remove(p);
        p.setAgency(null);
        return true;
    }

    /**
     * Removes all personnel from this agency.
     */
    public void removeAllPersonnel() {
        for (Personnel p : personnel) {
            p.setAgency(null);
        }
        personnel.clear();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Agency agency = (Agency) o;
        return Objects.equals(id, agency.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

 class Personnel {
    private String id;
    private String name;
    private Agency agency;

public Personnel() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Personnel personnel = (Personnel) o;
        return Objects.equals(id, personnel.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:07:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
