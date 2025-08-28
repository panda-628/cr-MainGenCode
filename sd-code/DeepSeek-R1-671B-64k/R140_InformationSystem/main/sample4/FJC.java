import java.util.*;

/**
 * Represents a regional directorate with a unique code and descriptive wording.
 */
class Directorate {
    private String code;
    private String wording;

    /**
     * Constructs a new Directorate with the given code and wording.
     * 
     * @param code The unique code of the directorate.
     * @param wording The descriptive wording of the directorate.
     */
public Directorate() {
    }
    public Directorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

    // Getters and setters
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getWording() { return wording; }
    public void setWording(String wording) { this.wording = wording; }
}

/**
 * Represents a personnel member with a unique identifier and name.
 */
class Personnel {
    private String id;
    private String name;
    private Agency agency; // Back-reference to the agency

    /**
     * Constructs a new Personnel with the given ID and name.
     * 
     * @param id The unique identifier of the personnel.
     * @param name The name of the personnel.
     */
public Personnel() {
    }
    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Agency getAgency() { return agency; }
    public void setAgency(Agency agency) { this.agency = agency; }
}

/**
 * Represents an agency located in a region with unique personnel.
 */
class Agency {
    private String code;
    private Region region; // Back-reference to the region
    private Map<String, Personnel> personnel = new HashMap<>(); // Key: personnel ID

    /**
     * Constructs a new Agency with the given code.
     * 
     * @param code The unique code of the agency within its region.
     */
public Agency() {
    }
    public Agency(String code) {
        this.code = code;
    }

    // Getters and setters
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public Region getRegion() { return region; }
    public void setRegion(Region region) { this.region = region; }
    public Map<String, Personnel> getPersonnel() { 
        return Collections.unmodifiableMap(personnel); 
    }

    /**
     * Adds personnel to the agency if they don't already exist.
     * 
     * @param p The personnel to add.
     * @return true if added successfully, false if personnel already exists.
     */
    public boolean addPersonnel(Personnel p) {
        if (personnel.containsKey(p.getId())) {
            return false;
        }
        // Remove from previous agency if exists
        if (p.getAgency() != null) {
            p.getAgency().removePersonnel(p);
        }
        p.setAgency(this);
        personnel.put(p.getId(), p);
        return true;
    }

    /**
     * Removes personnel from the agency if they exist.
     * 
     * @param p The personnel to remove.
     * @return true if removed successfully, false if personnel doesn't exist.
     */
    public boolean removePersonnel(Personnel p) {
        if (!personnel.containsKey(p.getId()) || personnel.get(p.getId()) != p) {
            return false;
        }
        personnel.remove(p.getId());
        p.setAgency(null);
        return true;
    }

    /**
     * Removes all personnel from the agency.
     */
    public void removeAllPersonnel() {
        for (Personnel p : new ArrayList<>(personnel.values())) {
            removePersonnel(p);
        }
    }
}

/**
 * Represents a region managed by a directorate containing multiple agencies.
 */
class Region {
    private Directorate directorate;
    private Map<String, Agency> agencies = new HashMap<>(); // Key: agency code

    // Getters and setters
public Region() {
    }
    public Directorate getDirectorate() { return directorate; }
    public Map<String, Agency> getAgencies() { 
        return Collections.unmodifiableMap(agencies); 
    }

    /**
     * Sets or changes the regional directorate after validation.
     * 
     * @param directorate The new directorate to set.
     * @return true if the directorate was set/changed, false if validation fails or same as current.
     */
    public boolean setDirectorate(Directorate directorate) {
        // Validate directorate
        if (directorate == null || 
            directorate.getCode() == null || directorate.getCode().isEmpty() || 
            directorate.getWording() == null || directorate.getWording().isEmpty()) {
            return false;
        }
        // Check if same as current
        if (this.directorate != null && 
            this.directorate.getCode().equals(directorate.getCode()) && 
            this.directorate.getWording().equals(directorate.getWording())) {
            return false;
        }
        this.directorate = directorate;
        return true;
    }

    /**
     * Adds an agency to the region if it doesn't already exist.
     * 
     * @param agency The agency to add.
     * @return true if added successfully, false if agency already exists.
     */
    public boolean addAgency(Agency agency) {
        if (agencies.containsKey(agency.getCode())) {
            return false;
        }
        // Remove from previous region if exists
        if (agency.getRegion() != null) {
            agency.getRegion().removeAgency(agency);
        }
        agency.setRegion(this);
        agencies.put(agency.getCode(), agency);
        return true;
    }

    /**
     * Removes an agency from the region and clears its personnel.
     * 
     * @param agency The agency to remove.
     * @return true if removed successfully, false if agency doesn't exist.
     */
    public boolean removeAgency(Agency agency) {
        if (!agencies.containsKey(agency.getCode()) || agencies.get(agency.getCode()) != agency) {
            return false;
        }
        agencies.remove(agency.getCode());
        agency.removeAllPersonnel();
        agency.setRegion(null);
        return true;
    }

    /**
     * Calculates the total number of personnel in all agencies of the region.
     * 
     * @return The total personnel count, or 0 if none.
     */
    public int calculateTotalPersonnel() {
        int total = 0;
        for (Agency agency : agencies.values()) {
            total += agency.getPersonnel().size();
        }
        return total;
    }

    /**
     * Represents a personnel assignment within an agency.
     */
    public static class PersonnelDetail {
        private Personnel personnel;
        private Agency agency;

        public PersonnelDetail(Personnel personnel, Agency agency) {
            this.personnel = personnel;
            this.agency = agency;
        }

        // Getters
        public Personnel getPersonnel() { return personnel; }
        public Agency getAgency() { return agency; }
    }

    /**
     * Retrieves personnel details (personnel and their agency) for the region.
     * 
     * @return List of PersonnelDetail, or null if no personnel exists.
     */
    public List<PersonnelDetail> listPersonnelDetails() {
        List<PersonnelDetail> details = new ArrayList<>();
        for (Agency agency : agencies.values()) {
            for (Personnel p : agency.getPersonnel().values()) {
                details.add(new PersonnelDetail(p, agency));
            }
        }
        return details.isEmpty() ? null : details;
    }
}s.isEmpty() ? null : details;
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:10:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
