package food.delivery.system;

import java.util.ArrayList;
import java.util.List;

 class Company {
    private List<Employee> fullTimeEmployees = new ArrayList<>();
    private List<Employee> partTimeEmployees = new ArrayList<>();
    private List<Vehicle> ownedVehicles = new ArrayList<>();
    private List<Vehicle> rentedVehicles = new ArrayList<>();
    
    /**
     * Counts the number of full-time employees in the company.
     * @return The count of full-time employees
     */
    public int getFullTimeEmployeeCount() {
        return fullTimeEmployees.size();
    }

    /**
     * Collects the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers or empty list if none
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Employee employee : partTimeEmployees) {
            if (employee.getType() == EmployeeType.PART_TIME && 
                employee.isCurrentDriver() && 
                !employee.getRegistrationNumber().isEmpty()) {
                registrationNumbers.add(employee.getRegistrationNumber());
            }
        }
        return registrationNumbers;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The count of rented vehicles
     */
    public int getRentedVehicleCount() {
        return rentedVehicles.size();
    }

    /**
     * Collects the names of all employees currently driving a vehicle.
     * @return A list of employee names or empty list if none
     */
    public List<String> getCurrentDriverNames() {
        List<String> names = new ArrayList<>();
        for (Employee employee : fullTimeEmployees) {
            if (employee.isCurrentDriver() && 
                !employee.getRegistrationNumber().isEmpty()) {
                names.add(employee.getName());
            }
        }
        return names;
    }

    /**
     * Sets the full-time employees of the company.
     * @param employees A list of full-time employees
     */
    public void setFullTimeEmployees(List<Employee> employees) {
        fullTimeEmployees = employees;
    }

    /**
     * Sets the part-time employees of the company.
     * @param employees A list of part-time employees
     */
    public void setPartTimeEmployees(List<Employee> employees) {
        partTimeEmployees = employees;
    }

    /**
     * Sets the owned vehicles of the company.
     * @param vehicles A list of owned vehicles
     */
    public void setOwnedVehicles(List<Vehicle> vehicles) {
        ownedVehicles = vehicles;
    }

    /**
     * Sets the rented vehicles of the company.
     * @param vehicles A list of rented vehicles
     */
    public void setRentedVehicles(List<Vehicle> vehicles) {
        rentedVehicles = vehicles;
    }

    /**
     * Marks an employee as current driver of a vehicle.
     * @param employee The employee
     */
    public void setCurrentDriver<Employee>(Employee employee) {
        if (employee != null) {
            employee.setRegistrationNumber(getNextRegistrationNumber());
            // Assuming setRegistrationNumber is called on the employee
        }
    }

    private String getNextRegistrationNumber() {
        return "VRN" + (ownedVehicles.size() + rentedVehicles.size()) * 1000;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:00:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample3\src\FJC.java:95: 错误: 需要'('
    public void setCurrentDriver<Employee>(Employee employee) {
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample3\src\FJC.java:95: 错误: 非法的类型开始
    public void setCurrentDriver<Employee>(Employee employee) {
                                          ^
2 个错误
=== END COMPILE LOG ===*/
