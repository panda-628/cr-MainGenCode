import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a regional management entity that manages local agencies.
 */
class RegionalManagement {
    private String directorateCode;
    private String directorateWording;
    private Set<Agency> agencies;

    public RegionalManagement() {
        agencies = new HashSet<>();
    }

    /**
     * Set or change the regional directorate.
     * @param code The new directorate code.
     * @param wording The new directorate wording.
     * @return True if the operation succeeds; otherwise, false.
     * @throws IllegalArgumentException if code or wording is null or empty.
     */
    public boolean setDirectorate(String code, String wording) {
        if (code == null || code.isEmpty() || wording == null || wording.isEmpty()) {
            throw new IllegalArgumentException("Code and wording cannot be null or empty.");
        }
        if (this.directorateCode != null && this.directorateWording != null &&
            this.directorateCode.equals(code) && this.directorateWording.equals(wording)) {
            return false; // No change
        }
        this.directorateCode = code;
        this.directorateWording = wording;
        return true;
    }

    /**
     * Add a new agency to the region.
     * @param agency The agency to add.
     * @return True if added successfully; otherwise, false.
     */
    public boolean addAgency(Agency agency) {
        return agencies.add(agency);
    }

    /**
     * Remove an agency from the region.
     * @param agency The agency to remove.
     * @return True if removed successfully; otherwise, false.
     */
    public boolean removeAgency(Agency agency) {
        return agencies.remove(agency);
    }

    /**
     * Calculate total personnel in the region.
     * @return The total number of personnel across all agencies.
     */
    public int calculateTotalPersonnel() {
        return agencies.stream().mapToInt(Agency::getPersonnelCount).sum();
    }

    /**
     * Retrieve and list personnel details by region.
     * @return A list of personnel details; return null if there are no personnel.
     */
    public List<String> retrievePersonnelDetails() {
        List<String> personnelDetails = new ArrayList<>();
        for (Agency agency : agencies) {
            personnelDetails.addAll(agency.getPersonnelDetails());
        }
        return personnelDetails.isEmpty() ? null : personnelDetails;
    }
}

/**
 * Represents a local agency that holds personnel information.
 */
class Agency {
    private String name;
    private Set<Personnel> personnel;

public Agency() {
        this.personnel = new HashSet<>();
    }
    public Agency(String name) {
        this.name = name;
        this.personnel = new HashSet<>();
    }

    /**
     * Add personnel to the agency.
     * @param person The personnel to add.
     * @return True if added successfully; otherwise, false.
     */
    public boolean addPersonnel(Personnel person) {
        return personnel.add(person);
    }

    /**
     * Remove personnel from the agency.
     * @param person The personnel to remove.
     * @return True if removed successfully; otherwise, false.
     */
    public boolean removePersonnel(Personnel person) {
        return personnel.remove(person);
    }

    /**
     * Get the count of personnel in the agency.
     * @return The number of personnel in this agency.
     */
    public int getPersonnelCount() {
        return personnel.size();
    }

    /**
     * Get details of all personnel in the agency.
     * @return A list of strings representing personnel details.
     */
    public List<String> getPersonnelDetails() {
        List<String> details = new ArrayList<>();
        for (Personnel person : personnel) {
            details.add(person.toString() + " (Agency: " + name + ")");
        }
        return details;
    }
}

/**
 * Represents an individual personnel member.
 */
class Personnel {
    private String id;
    private String name;

public Personnel() {
    }
    public Personnel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Personnel ID: " + id + ", Name: " + name;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:56:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
