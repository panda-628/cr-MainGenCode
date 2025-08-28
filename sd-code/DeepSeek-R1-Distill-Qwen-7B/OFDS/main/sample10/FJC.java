import java.util.ArrayList;
import java.util.List;

 class Employee {
    private String name;
    private String type;
    private Vehicle vehicle;

public Employee() {
        this.vehicle = null;
    }
    public Employee(String name, String type) {
        this.name = name;
        this.type = type;
        this.vehicle = null;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
}

 class Vehicle {
    private String registration;
    private String type;
    private Employee driver;

public Vehicle() {
        this.driver = null;
    }
    public Vehicle(String registration, String type) {
        this.registration = registration;
        this.type = type;
        this.driver = null;
    }

    public String getRegistration() {
        return registration;
    }

    public String getType() {
        return type;
    }

    public Employee getDriver() {
        return driver;
    }

    public void setDriver(Employee driver) {
        this.driver = driver;
    }
}

 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

public Company() {
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }
    public Company(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    /**
     * Counts the number of full-time employees in the company.
     * @param company - the company to count employees for
     * @return the count of full-time employees
     */
    public int countFullTimeEmployees() {
        int count = 0;
        for (Employee e : employees) {
            if (e.getType().equals("FULL-TIME")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees.
     * @param company - the company to check
     * @return a list of registration numbers, or empty list if none
     */
    public List<String> getPartTimeEmployeeVehicles() {
        List<Vehicle> vehicles = new ArrayList<>();
        for (Employee e : employees) {
            Vehicle v = e.getVehicle();
            if (v != null && v.getType().equals("PART-TIME")) {
                vehicles.add(v);
            }
        }
        return vehicles;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @param company - the company to check
     * @return the count of rented vehicles
     */
    public int countRentedVehicles() {
        int count = 0;
        for (Vehicle v : vehicles) {
            if (v.getType().equals("RENTED")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle.
     * @param company - the company to check
     * @return a list of names, or empty list if none
     */
    public List<String> getActiveDriverNames() {
        List<String> names = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getVehicle() != null) {
                names.add(e.getVehicle().getDriver().getName());
            }
        }
        return names;
    }

    /**
     * Checks if an employee is a driver (i.e., has a vehicle assigned)
     * @param employee - the employee to check
     * @return true if the employee is a driver, false otherwise
     */
    public boolean isDriver(Employee employee) {
        return employee.getVehicle() != null;
    }

    /**
     * Returns the names of all active drivers in the company
     * @param company - the company to check
     * @return a list of driver names, or empty list if none
     */
    public List<String> getActiveDriverNames() {
        List<String> names = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getVehicle() != null) {
                names.add(e.getVehicle().getDriver().getName());
            }
        }
        return names;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:13:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample10\src\FJC.java:158: 错误: 已在类 Company中定义了方法 getActiveDriverNames()
    public List<String> getActiveDriverNames() {
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample10\src\FJC.java:111: 错误: 不兼容的类型: List<Vehicle>无法转换为List<String>
        return vehicles;
               ^
2 个错误
=== END COMPILE LOG ===*/
