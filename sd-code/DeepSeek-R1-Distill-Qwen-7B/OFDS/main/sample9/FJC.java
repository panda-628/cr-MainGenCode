import java.util.*;
import java.util.Set;
import java.util.List;

 class Company {
    private String name;
    private Set<Employee> employees;

public Company() {
        this.employees = new HashSet<>();
    }
    public Company(String name) {
        this.name = name;
        this.employees = new HashSet<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public int countFullTimeEmployees() {
        int count = 0;
        for (Employee employee : getEmployees()) {
            if ("full-time".equals(employee.getType())) {
                count++;
            }
        }
        return count;
    }

    public List<String> getPartTimeEmployeeVehicles() {
        List<String> vehicles = new ArrayList<>();
        for (Employee employee : getEmployees()) {
            if ("part-time".equals(employee.getType())) {
                for (Vehicle vehicle : employee.getVehicles()) {
                    vehicles.add(vehicle.getRegistration());
                }
            }
        }
        return vehicles;
    }

    public int countRentedVehicles() {
        int count = 0;
        for (Vehicle vehicle : getVehicles()) {
            if ("rented".equals(vehicle.getType())) {
                count++;
            }
        }
        return count;
    }

    public List<String> getDrivingEmployees() {
        List<String> employees = new ArrayList<>();
        for (Employee employee : getEmployees()) {
            if (!employee.getVehicles().isEmpty()) {
                employees.add(employee.getName());
            }
        }
        return employees;
    }
}

 class Employee {
    private String name;
    private String type;
    private Set<Vehicle> vehicles;

public Employee() {
        this.vehicles = new HashSet<>();
    }
    public Employee(String name) {
        this.name = name;
        this.vehicles = new HashSet<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Set<Vehicle> getVehicles() {
        return vehicles;
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }
}

 class Vehicle {
    private String registration;
    private String type;
    private Set<Employee> drivers;

public Vehicle() {
        this.drivers = new HashSet<>();
    }
    public Vehicle(String registration) {
        this.registration = registration;
        this.drivers = new HashSet<>();
    }

    public String getRegistration() {
        return registration;
    }

    public void setRegistration(String registration) {
        this.registration = registration;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Set<Employee> getDrivers() {
        return drivers;
    }

    public void addDriver(Employee employee) {
        drivers.add(employee);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:14:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample9\src\FJC.java:54: 错误: 找不到符号
        for (Vehicle vehicle : getVehicles()) {
                               ^
  符号:   方法 getVehicles()
  位置: 类 Company
1 个错误
=== END COMPILE LOG ===*/
