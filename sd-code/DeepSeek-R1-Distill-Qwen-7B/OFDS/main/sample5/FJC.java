import java.util.ArrayList;
import java.util.List;

 class Company {
    private String name;
    private List<Employee> employees = new ArrayList<>();
    private List<Vehicle> vehicles = new ArrayList<>();

public Company() {
    }
    public void setName(String name) {
        this.name = name;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return the number of full-time employees
     */
    public int getFullTimeCount() {
        int count = 0;
        for (Employee e : getEmployees()) {
            if (e.getType().equals("FULL-TIME")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees.
     * @return a list of registration numbers or an empty list if none
     */
    public List<String> getPartTimeVehicleRegistrations() {
        List<String> result = new ArrayList<>();
        for (Employee e : getEmployees()) {
            if (e.getType().equals("PART-TIME")) {
                for (Vehicle v : e.getVehicles()) {
                    result.add(v.getRegistrationNumber());
                }
            }
        }
        return result;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return the number of rented vehicles
     */
    public int getRentedVehicleCount() {
        int count = 0;
        for (Vehicle v : getVehicles()) {
            if (v.getType().equals("RENTED")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the names of all employees currently driving a vehicle.
     * @return a list of employee names or an empty list if none
     */
    public List<String> getDrivingEmployeeNames() {
        List<String> result = new ArrayList<>();
        for (Employee e : getEmployees()) {
            if (getVehicles().stream().anyMatch(v -> v != null)) {
                result.add(e.getName());
            }
        }
        return result;
    }
}

 class Employee {
    private String name;
    private String type;
    private List<Vehicle> vehicles = new ArrayList<>();

public Employee() {
    }
    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void set Vehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    /**
     * Gets the name of the employee.
     * @return the employee's name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the type of the employee (full-time or part-time).
     * @return the employee's type
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the type of the employee.
     * @param type the type of the employee
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Gets the list of vehicles the employee is assigned to.
     * @return the list of vehicles
     */
    public List<Vehicle> get Vehicles() {
        return vehicles;
    }
}

 class Vehicle {
    private String registrationNumber;
    private String type;
    private boolean isRented;

public Vehicle() {
    }
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setIsRented(boolean isRented) {
        this.isRented = isRented;
    }

    /**
     * Gets the registration number of the vehicle.
     * @return the registration number
     */
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * Gets the type of the vehicle (owned or rented).
     * @return the type
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the type of the vehicle.
     * @param type the type of the vehicle
     */
    public void setType(String type) {
        this.type = type;
    }
}

// Example Javadoc comments for methods
/**
 * Counts the number of full-time employees in the company.
 * @param company - the company to count employees for
 * @return the number of full-time employees
 */
public int getFullTimeCount() {
    int count = 0;
    for (Employee e : getEmployees()) {
        if (e.getType().equals("FULL-TIME")) {
            count++;
        }
    }
    return count;
}

/**
 * Finds the registration numbers of all vehicles driven by part-time employees in the company.
 * @param company - the company to check
 * @return a list of registration numbers, or empty list if no part-time employees
 */
public List<String> getPartTimeVehicleRegistrations() {
    List<String> result = new ArrayList<>();
    for (Employee e : getEmployees()) {
        if (e.getType().equals("PART-TIME")) {
            for (Vehicle v : e.getVehicles()) {
                result.add(v.getRegistrationNumber());
            }
        }
    }
    return result;
}

/**
 * Counts the number of rented vehicles in the company.
 * @param company - the company to check
 * @return the number of rented vehicles
 */
public int getRentedVehicleCount() {
    int count = 0;
    for (Vehicle v : getVehicles()) {
        if (v.getType().equals("RENTED")) {
            count++;
        }
    }
    return count;
}

/**
 * Finds the names of all employees who are currently driving a vehicle in the company.
 * @param company - the company to check
 * @return a list of employee names, or empty list if no employees are driving vehicles
 */
public List<String> getDrivingEmployeeNames() {
    List<String> result = new ArrayList<>();
    for (Employee e : getEmployees()) {
        if (getVehicles().stream().anyMatch(v -> v != null)) {
            result.add(e.getName());
        }
    }
    return result;
}
/*=== COMPILE LOG ===
2025-06-29 17:13:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample5\src\FJC.java:93: 错误: 需要'('
    public void set Vehicles(List<Vehicle> vehicles) {
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample5\src\FJC.java:125: 错误: 需要';'
    public List<Vehicle> get Vehicles() {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample5\src\FJC.java:125: 错误: 方法声明无效; 需要返回类型
    public List<Vehicle> get Vehicles() {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample5\src\FJC.java:178: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
public int getFullTimeCount() {
       ^
  （请使用 --enable-preview 以启用 隐式声明的类）
4 个错误
=== END COMPILE LOG ===*/
