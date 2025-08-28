import java.util.*;

 class PersonnelMonitoringSystem {

    public static class RegionalDirectorate {
        private String code;
        private String wording;

public PersonnelMonitoringSystem() {
        }
        public RegionalDirectorate(String code, String wording) {
            this.code = code;
            this.wording = wording;
        }

        // Getters and Setters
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

    public static class Region {
        private RegionalDirectorate regionalDirectorate;
        private Map<String, Agency> agenciesByCode = new HashMap<>();

        /**
         * Add a new agency to the region.
         * Verifies agency must be unique within the region.
         * Sets back-reference from agency to region.
         * 
         * @param agency Agency to be added
         * @return true if added successfully, false if agency already exists
         */
        public boolean addAgency(Agency agency) {
            if (agency == null || agenciesByCode.containsKey(agency.getCode())) {
                return false;
            }
            
            // Remove from previous region if exists
            if (agency.getRegion() != null) {
                agency.getRegion().removeAgency(agency.getCode());
            }
            
            agenciesByCode.put(agency.getCode(), agency);
            agency.setRegion(this);
            return true;
        }

        /**
         * Remove an agency from the region.
         * Verifies agency exists and removes all its personnel.
         * Clears back-reference from agency to region.
         * 
         * @param agencyCode Code of the agency to remove
         * @return true if removed successfully, false if agency doesn't exist
         */
        public boolean removeAgency(String agencyCode) {
            Agency agency = agenciesByCode.get(agencyCode);
            if (agency == null) {
                return false;
            }
            
            // Remove all personnel in the agency
            agency.removeAllPersonnel();
            agenciesByCode.remove(agencyCode);
            agency.setRegion(null);
            return true;
        }

        /**
         * Set or change the regional directorate.
         * Validates directorate's code and wording are non-blank.
         * Only changes if new directorate is different from current.
         * 
         * @param newDirectorate New regional directorate
         * @return true if changed successfully, false otherwise
         */
        public boolean setRegionalDirectorate(RegionalDirectorate newDirectorate) {
            if (newDirectorate == null || 
                newDirectorate.getCode() == null || newDirectorate.getCode().isBlank() ||
                newDirectorate.getWording() == null || newDirectorate.getWording().isBlank()) {
                return false;
            }
            
            if (regionalDirectorate != null &&
                regionalDirectorate.getCode().equals(newDirectorate.getCode()) &&
                regionalDirectorate.getWording().equals(newDirectorate.getWording())) {
                return false;
            }
            
            regionalDirectorate = newDirectorate;
            return true;
        }

        /**
         * Calculate total personnel in the region.
         * 
         * @return Sum of personnel across all agencies, 0 if no personnel
         */
        public int calculateTotalPersonnel() {
            int total = 0;
            for (Agency agency : agenciesByCode.values()) {
                total += agency.getPersonnelCount();
            }
            return total;
        }

        /**
         * Retrieve personnel details (personnel and agency) by region.
         * 
         * @return List of personnel details, null if no personnel exists
         */
        public List<PersonnelDetail> listPersonnelDetails() {
            List<PersonnelDetail> details = new ArrayList<>();
            for (Agency agency : agenciesByCode.values()) {
                for (Personnel personnel : agency.getAllPersonnel()) {
                    details.add(new PersonnelDetail(personnel, agency));
                }
            }
            return details.isEmpty() ? null : details;
        }

        // Getters
        public RegionalDirectorate getRegionalDirectorate() {
            return regionalDirectorate;
        }

        public Collection<Agency> getAllAgencies() {
            return agenciesByCode.values();
        }

        // Personnel detail inner class
        public static class PersonnelDetail {
            private final Personnel personnel;
            private final Agency agency;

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
    }

    public static class Agency {
        private final String code;
        private Region region;
        private Map<String, Personnel> personnelById = new HashMap<>();

        public Agency(String code) {
            this.code = code;
        }

        /**
         * Add personnel to the agency.
         * Verifies personnel must be unique within the agency.
         * Sets back-reference from personnel to agency.
         * 
         * @param personnel Personnel to be added
         * @return true if added successfully, false if personnel already exists
         */
        public boolean addPersonnel(Personnel personnel) {
            if (personnel == null || personnelById.containsKey(personnel.getId())) {
                return false;
            }
            
            // Remove from previous agency if exists
            if (personnel.getAgency() != null) {
                personnel.getAgency().removePersonnel(personnel.getId());
            }
            
            personnelById.put(personnel.getId(), personnel);
            personnel.setAgency(this);
            return true;
        }

        /**
         * Remove personnel from the agency.
         * Verifies personnel exists in the agency.
         * Clears back-reference from personnel to agency.
         * 
         * @param personnelId ID of personnel to remove
         * @return true if removed successfully, false otherwise
         */
        public boolean removePersonnel(String personnelId) {
            Personnel personnel = personnelById.remove(personnelId);
            if (personnel == null) {
                return false;
            }
            
            personnel.setAgency(null);
            return true;
        }

        /**
         * Remove all personnel from the agency.
         */
        public void removeAllPersonnel() {
            for (Personnel personnel : new ArrayList<>(personnelById.values())) {
                removePersonnel(personnel.getId());
            }
        }

        // Getters
        public String getCode() {
            return code;
        }

        public Region getRegion() {
            return region;
        }

        public int getPersonnelCount() {
            return personnelById.size();
        }

        public Collection<Personnel> getAllPersonnel() {
            return personnelById.values();
        }

        // Setter for region (package-private)
        void setRegion(Region region) {
            this.region = region;
        }
    }

    public static class Personnel {
        private final String id;
        private String name;
        private Agency agency;

        public Personnel(String id, String name) {
            this.id = id;
            this.name = name;
        }

        // Getters and Setters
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

        void setAgency(Agency agency) {
            this.agency = agency;
        }
    }
} }

        public Agency getAgency() {
            return agency;
        }

        void setAgency(Agency agency) {
            this.agency = agency;
        }
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:03:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
