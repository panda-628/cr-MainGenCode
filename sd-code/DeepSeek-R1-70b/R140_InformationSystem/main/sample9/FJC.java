import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Represents a regional directorate with a code and wording.
 */
class Directorate {
    private String code;
    private String wording;

    /**
     * Constructs a Directorate with the given code and wording.
     *
     * @param code    The unique identifier of the directorate.
     * @param wording The descriptive text of the directorate.
     */
public Directorate() {
    }
    public Directorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

    /**
     * Gets the code of the directorate.
     *
     * @return The code.
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the code of the directorate.
     *
     * @param code The new code.
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Gets the wording of the directorate.
     *
     * @return The wording.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Sets the wording of the directorate.
     *
     * @param wording The new wording.
     */
    public void setWording(String wording) {
        this.wording = wording;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Directorate)) return false;
        Directorate other = (Directorate) obj;
        return Objects.equals(this.code, other.code) &&
               Objects.equals(this.wording, other.wording);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, wording);
    }
}

/**
 * Represents personnel with an ID and name.
 */
class Personnel {
    private String id;
    private String name;

    /**
     * Constructs a Personnel with the given ID and name.
     *
     * @param id   The unique identifier of the personnel.
     * @param name The name of the personnel.
     */
public Personnel() {
    }
    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Gets the ID of the personnel.
     *
     * @return The ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the personnel.
     *
     * @param id The new ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the name of the personnel.
     *
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the personnel.
     *
     * @param name The new name.
     */
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Personnel)) return false;
        Personnel other = (Personnel) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

/**
 * Represents an agency with a name and a set of personnel.
 */
class Agency {
    private String name;
    private Region region;
    private Set<Personnel> personnel;

    /**
     * Constructs an Agency with the given name.
     *
     * @param name The name of the agency.
     */
public Agency() {
        this.personnel = new HashSet<>();
    }
    public Agency(String name) {
        this.name = name;
        this.personnel = new HashSet<>();
    }

    /**
     * Gets the name of the agency.
     *
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the agency.
     *
     * @param name The new name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the region this agency belongs to.
     *
     * @return The region.
     */
    public Region getRegion() {
        return region;
    }

    /**
     * Sets the region this agency belongs to.
     *
     * @param region The new region.
     */
    public void setRegion(Region region) {
        this.region = region;
    }

    /**
     * Gets the set of personnel in this agency.
     *
     * @return The set of personnel.
     */
    public Set<Personnel> getPersonnel() {
        return personnel;
    }

    /**
     * Adds a personnel to this agency if not already present.
     *
     * @param p The personnel to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addPersonnel(Personnel p) {
        return personnel.add(p);
    }

    /**
     * Removes a personnel from this agency if present.
     *
     * @param p The personnel to remove.
     * @return true if removed successfully, false otherwise.
     */
    public boolean removePersonnel(Personnel p) {
        return personnel.remove(p);
    }

    /**
     * Clears all personnel from this agency.
     */
    public void clearPersonnel() {
        personnel.clear();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Agency)) return false;
        Agency other = (Agency) obj;
        return Objects.equals(this.name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

/**
 * Represents a region with agencies and a directorate.
 */
 class Region {
    private String name;
    private Directorate directorate;
    private Set<Agency> agencies;

    /**
     * Constructs a Region with the given name.
     *
     * @param name The name of the region.
     */
public Region() {
        this.agencies = new HashSet<>();
    }
    public Region(String name) {
        this.name = name;
        this.agencies = new HashSet<>();
    }

    /**
     * Gets the name of the region.
     *
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the region.
     *
     * @param name The new name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the directorate of the region.
     *
     * @return The directorate.
     */
    public Directorate getDirectorate() {
        return directorate;
    }

    /**
     * Gets the set of agencies in this region.
     *
     * @return The set of agencies.
     */
    public Set<Agency> getAgencies() {
        return agencies;
    }

    /**
     * Adds a new agency to this region if it doesn't already exist.
     *
     * @param agency The agency to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addAgency(Agency agency) {
        if (agency == null) {
            return false;
        }
        // Check if an agency with the same name already exists in this region
        for (Agency existing : agencies) {
            if (existing.getName().equals(agency.getName())) {
                return false;
            }
        }
        agency.setRegion(this);
        return agencies.add(agency);
    }

    /**
     * Removes an agency from this region if present.
     *
     * @param agency The agency to remove.
     * @return true if removed successfully, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        if (agency == null) {
            return false;
        }
        if (!agencies.contains(agency)) {
            return false;
        }
        agencies.remove(agency);
        agency.clearPersonnel();
        return true;
    }

    /**
     * Sets or changes the regional directorate.
     *
     * @param newDirectorate The new directorate to set.
     * @return true if the operation succeeds, false otherwise.
     */
    public boolean setDirectorate(Directorate newDirectorate) {
        if (newDirectorate == null) {
            return false;
        }
        String newCode = newDirectorate.getCode();
        String newWording = newDirectorate.getWording();
        if (newCode == null || newCode.isEmpty() || newWording == null || newWording.isEmpty()) {
            return false;
        }
        if (this.directorate != null) {
            if (this.directorate.getCode().equals(newCode) &&
                this.directorate.getWording().equals(newWording)) {
                return false;
            }
        }
        this.directorate = newDirectorate;
        return true;
    }

    /**
     * Calculates the total number of personnel in the region.
     *
     * @return The total number of personnel across all agencies.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies) {
            total += agency.getPersonnel().size();
        }
        return total;
    }

    /**
     * Retrieves and lists personnel details (personnel and their agency) by region.
     *
     * @return A list of PersonnelDetail objects, or null if there are no personnel.
     */
    public List<PersonnelDetail> retrievePersonnelDetails() {
        List<PersonnelDetail> details = new ArrayList<>();
        for (Agency agency : agencies) {
            for (Personnel p : agency.getPersonnel()) {
                details.add(new PersonnelDetail(p, agency.getName()));
            }
        }
        return details.isEmpty() ? null : details;
    }

    /**
     * Represents personnel details along with their agency.
     */
    public static class PersonnelDetail {
        private Personnel personnel;
        private String agencyName;

        /**
         * Constructs a PersonnelDetail with the given personnel and agency name.
         *
         * @param p         The personnel.
         * @param agencyName The name of the agency.
         */
        public PersonnelDetail(Personnel p, String agencyName) {
            this.personnel = p;
            this.agencyName = agencyName;
        }

        /**
         * Gets the personnel.
         *
         * @return The personnel.
         */
        public Personnel getPersonnel() {
            return personnel;
        }

        /**
         * Gets the agency name.
         *
         * @return The agency name.
         */
        public String getAgencyName() {
            return agencyName;
        }

        @Override
        public String toString() {
            return "Personnel: " + personnel.getName() + ", Agency: " + agencyName;
        }
    }
}cy: " + agencyName;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:39:50
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
