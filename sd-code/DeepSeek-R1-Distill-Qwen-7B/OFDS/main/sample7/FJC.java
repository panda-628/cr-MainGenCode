import java.util.ArrayList;
import java.util.List;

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

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Vehicle> get Vehicles() {
        return vehicles;
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return The count of full-time employees.
     */
    public int countFullTime() {
        int count = 0;
        for (Employee e : employees) {
            if (e.getRole().equals("full-time")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Collects the registration numbers of vehicles driven by part-time employees.
     * @return A list of registration numbers or an empty list.
     */
    public List<String> getPartTimeEmployeeVehicles() {
        List<String> vehicles = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getRole().equals("part-time") && e.getAssignedVehicle() != null) {
                Vehicle v = e.getAssignedVehicle();
                vehicles.add(v.getRegistration());
            }
        }
        return vehicles;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The count of rented vehicles.
     */
    public int countRentedVehicles() {
        int count = 0;
        for (Vehicle v : vehicles) {
            if (v.getType().equals("rented")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Collects the names of employees currently driving vehicles.
     * @return A list of employee names or an empty list.
     */
    public List<String> getDrivingEmployees() {
        List<String> employees = new ArrayList<>();
        for (Vehicle v : vehicles) {
            if (v.getDriver() != null) {
                employees.add(v.getDriver().getName());
            }
        }
        return employees;
    }
}

 class Employee {
    private String name;
    private String role;
    private Vehicle assignedVehicle;

public Employee() {
        this.assignedVehicle = null;
    }
    public Employee(String name, String role) {
        this.name = name;
        this.role = role;
        this.assignedVehicle = null;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public Vehicle getAssignedVehicle() {
        return assignedVehicle;
    }

    public void assignVehicle(Vehicle vehicle) {
        assignedVehicle = vehicle;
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
/*=== COMPILE LOG ===
2025-06-29 17:13:40
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample7\src\FJC.java:27: 错误: 需要';'
    public List<Vehicle> get Vehicles() {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample7\src\FJC.java:27: 错误: 方法声明无效; 需要返回类型
    public List<Vehicle> get Vehicles() {
                             ^
2 个错误
=== END COMPILE LOG ===*/
