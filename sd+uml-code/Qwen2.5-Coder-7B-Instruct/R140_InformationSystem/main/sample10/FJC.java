import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a regional management system for agencies and personnel.
 */
 class Region {
    private RegionalDirectorate directorate;
    private List<Agency> agencies;

    /**
     * Initializes a new region with no directorate and an empty list of agencies.
     */
    public Region() {
        this.directorate = null;
        this.agencies = new ArrayList<>();
    }

    /**
     * Gets the regional directorate of the region.
     * 
     * @return The regional directorate.
     */
    public RegionalDirectorate getDirectorate() {
        return directorate;
    }

    /**
     * Sets the regional directorate of the region.
     * 
     * @param directorate The regional directorate to set.
     */
    public void setDirectorate(RegionalDirectorate directorate) {
        this.directorate = directorate;
    }

    /**
     * Changes the regional directorate of the region if the new code and wording are different.
     * 
     * @param code The new code for the regional directorate.
     * @param wording The new wording for the regional directorate.
     * @return true if the directorate is changed successfully, false otherwise.
     */
    public boolean changeDirectorate(String code, String wording) {
        if (code == null || wording == null || code.isEmpty() || wording.isEmpty()) {
            return false;
        }
        if (!code.equals(directorate.getCode()) || !wording.equals(directorate.getWording())) {
            this.directorate.setCode(code);
            this.directorate.setWording(wording);
            return true;
        }
        return false;
    }

    /**
     * Gets the list of agencies in the region.
     * 
     * @return The list of agencies.
     */
    public List<Agency> getAgencies() {
        return agencies;
    }

    /**
     * Sets the list of agencies in the region.
     * 
     * @param agencies The list of agencies to set.
     */
    public void setAgencies(List<Agency> agencies) {
        this.agencies = agencies;
    }

    /**
     * Adds a new agency to the region if it doesn't already exist.
     * 
     * @param agency The agency to add.
     * @return true if the agency is added successfully, false otherwise.
     */
    public boolean addAgency(Agency agency) {
        if (agency == null) {
            return false;
        }
        for (Agency existingAgency : agencies) {
            if (existingAgency.equals(agency)) {
                return false;
            }
        }
        agencies.add(agency);
        return true;
    }

    /**
     * Removes an agency from the region.
     * 
     * @param agency The agency to remove.
     * @return true if the agency is removed successfully, false otherwise.
     */
    public boolean removeAgency(Agency agency) {
        if (agency == null) {
            return false;
        }
        if (agencies.remove(agency)) {
            agency.getEmployees().clear();
            return true;
        }
        return false;
    }

    /**
     * Calculates the total number of personnel in the region.
     * 
     * @return The total number of personnel.
     */
    public int calculateTotalPersonnel() {
        return agencies.stream().mapToInt(Agency::getEmployees).sum();
    }

    /**
     * Retrieves details of all personnel in the region, associating each personnel with their agency.
     * 
     * @return A map where keys are personnel and values are their respective agencies, or null if there are no personnel.
     */
    public Map<Personnel, Agency> retrievePersonnelDetails() {
        if (agencies.isEmpty()) {
            return null;
        }
        Map<Personnel, Agency> personnelDetails = new HashMap<>();
        for (Agency agency : agencies) {
            for (Personnel personnel : agency.getEmployees()) {
                personnelDetails.put(personnel, agency);
            }
        }
        return personnelDetails;
    }
}

/**
 * Represents a regional directorate with a code and wording.
 */
 class RegionalDirectorate {
    private String code;
    private String wording;

    /**
     * Initializes a new regional directorate with the specified code and wording.
     * 
     * @param code The code for the regional directorate.
     * @param wording The wording for the regional directorate.
     */
    public RegionalDirectorate(String code, String wording) {
        this.code = code;
        this.wording = wording;
    }

    /**
     * Gets the code of the regional directorate.
     * 
     * @return The code of the regional directorate.
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the code of the regional directorate.
     * 
     * @param code The code to set.
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Gets the wording of the regional directorate.
     * 
     * @return The wording of the regional directorate.
     */
    public String getWording() {
        return wording;
    }

    /**
     * Sets the wording of the regional directorate.
     * 
     * @param wording The wording to set.
     */
    public void setWording(String wording) {
        this.wording = wording;
    }
}

/**
 * Represents an agency with a list of employees.
 */
 class Agency {
    private List<Personnel> employees;

    /**
     * Initializes a new agency with an empty list of employees.
     */
    public Agency() {
        this.employees = new ArrayList<>();
    }

    /**
     * Gets the list of employees in the agency.
     * 
     * @return The list of employees.
     */
    public List<Personnel> getEmployees() {
        return employees;
    }

    /**
     * Sets the list of employees in the agency.
     * 
     * @param employees The list of employees to set.
     */
    public void setEmployees(List<Personnel> employees) {
        this.employees = employees;
    }

    /**
     * Adds a new employee to the agency if they don't already exist.
     * 
     * @param personnel The employee to add.
     * @return true if the employee is added successfully, false otherwise.
     */
    public boolean addEmployee(Personnel personnel) {
        if (personnel == null) {
            return false;
        }
        if (!employees.contains(personnel)) {
            employees.add(personnel);
            return true;
        }
        return false;
    }

    /**
     * Removes an employee from the agency by their ID.
     * 
     * @param personnelId The ID of the employee to remove.
     * @return true if the employee is removed successfully, false otherwise.
     */
    public boolean removeEmployee(String personnelId) {
        if (personnelId == null) {
            return false;
        }
        for (Personnel personnel : employees) {
            if (personnel.getId().equals(personnelId)) {
                employees.remove(personnel);
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a personnel member with an ID, name, and role.
 */
 class Personnel {
    private String id;
    private String name;
    private String role;

    /**
     * Initializes a new personnel member with the specified ID, name, and role.
     * 
     * @param id The ID of the personnel member.
     * @param name The name of the personnel member.
     * @param role The role of the personnel member.
     */
    public Personnel(String id, String name, String role) {
        this.id = id;
        this.name = name;
        this.role = role;
    }

    /**
     * Gets the ID of the personnel member.
     * 
     * @return The ID of the personnel member.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the personnel member.
     * 
     * @param id The ID to set.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the name of the personnel member.
     * 
     * @return The name of the personnel member.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the personnel member.
     * 
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the role of the personnel member.
     * 
     * @return The role of the personnel member.
     */
    public String getRole() {
        return role;
    }

    /**
     * Sets the role of the personnel member.
     * 
     * @param role The role to set.
     */
    public void setRole(String role) {
        this.role = role;
    }

    /**
     * Checks if this personnel member is equal to another personnel member based on their ID.
     * 
     * @param o The other personnel member to compare.
     * @return true if the personnel members are equal, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Personnel personnel = (Personnel) o;
        return id.equals(personnel.id);
    }

    /**
     * Generates a hash code for this personnel member based on their ID.
     * 
     * @return The hash code of the personnel member.
     */
    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:29:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R140_InformationSystem_sample10\src\FJC.java:116: 错误: 不兼容的类型: 方法引用中的返回类型错误
        return agencies.stream().mapToInt(Agency::getEmployees).sum();
                                          ^
    List<Personnel>无法转换为int
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
1 个错误
=== END COMPILE LOG ===*/
