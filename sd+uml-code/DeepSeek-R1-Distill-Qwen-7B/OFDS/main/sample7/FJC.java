import java.util.*;

class Employee {
    private String name;
    private EmployeeType type;

 class Enum {
        PART_TIME;
        FULL_TIME;
    }

    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public EmployeeType getType() { return type; }
    public void setType(EmployeeType type) { this.type = type; }
}

class Vehicle {
    private final String registrationNumber;
    private final Employee driver;

    public Vehicle(String registrationNumber, Employee driver) {
        this.registrationNumber = registrationNumber;
        this.driver = driver;
    }

    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }
    public Employee getDriver() { return driver; }
    public void setDriver(Employee driver) { this.driver = driver; }

    public void assignToDriver() { // Placeholder for driver assignment logic
        if (employeeToVehicles.containsKey(driver)) {
            employeeToVehicles.get(driver).add(this);
        } else {
            employeeToVehicles.put(driver, Collections.singletonList(this));
        }
    }
}

class Company {
    private List<Employee> employees;
    private List<Employee> fullTimeEmployees;
    private List<Employee> partTimeEmployees;
    private List<Vehicle> ownedVehicles;
    private List<Vehicle> rentedVehicles;
    private Map<Employee, List<Vehicle>> employeeToVehicles = new HashMap<>();

    public Company() {
        employees = new ArrayList<>();
        fullTimeEmployees = new ArrayList<>();
        partTimeEmployees = new ArrayList<>();
        ownedVehicles = new ArrayList<>();
        rentedVehicles = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
        if (employee.getType() == EmployeeType.PART_TIME) {
            partTimeEmployees.add(employee);
        } else {
            fullTimeEmployees.add(employee);
        }
        if (employeeToVehicles.containsKey(employee)) {
            List<Vehicle> existingVehicles = employeeToVehicles.get(employee);
            existingVehicles.add(new Vehicle(employeeToVehicles.getRegistrationNumber(), employee));
            employeeToVehicles.put(employee, existingVehicles);
        } else {
            employeeToVehicles.put(employee, Collections.singletonList(new Vehicle(employeeToVehicles.getRegistrationNumber(), employee)));
        }
    }

    public void addVehicle(Vehicle vehicle) {
        if (employeeToVehicles.containsKey(vehicle.getDriver())) {
            employeeToVehicles.get(vehicle.getDriver()).add(vehicle);
        } else {
            employeeToVehicles.put(vehicle.getDriver(), Collections.singletonList(vehicle));
        }
        ownedVehicles.add(vehicle);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        if (fullTimeEmployees.contains(employee)) {
            fullTimeEmployees.remove(employee);
        } else if (partTimeEmployees.contains(employee)) {
            partTimeEmployees.remove(employee);
        }
        if (employeeToVehicles.containsKey(employee)) {
            List<Vehicle> existingVehicles = employeeToVehicles.get(employee);
            existingVehicles.remove(0);
            if (existingVehicles.isEmpty()) {
                employeeToVehicles.remove(employee);
            }
        }
    }

    public void removeVehicle(Vehicle vehicle) {
        ownedVehicles.remove(vehicle);
        if (employeeToVehicles.containsKey(vehicle.getDriver())) {
            employeeToVehicles.get(vehicle.getDriver()).remove(0);
            if (employeeToVehicles.get(vehicle.getDriver()).isEmpty()) {
                employeeToVehicles.remove(vehicle.getDriver());
            }
        }
    }

    public int getFullTimeEmployeeCount() {
        return fullTimeEmployees.size();
    }

    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> result = new ArrayList<>();
        for (Employee employee : partTimeEmployees) {
            if (employeeToVehicles.containsKey(employee)) {
                for (Vehicle vehicle : employeeToVehicles.get(employee)) {
                    result.add(vehicle.getRegistrationNumber());
                }
            }
        }
        return result;
    }

    public int getRentedVehicleCount() {
        return rentedVehicles.size();
    }

    public List<String> getCurrentDriversNames() {
        List<String> result = new ArrayList<>();
        for (Employee employee : employees) {
            if (employeeToVehicles.containsKey(employee) && !employeeToVehicles.get(employee).isEmpty()) {
                result.add(employee.getName());
            }
        }
        return result;
    }

    public void assignVehicleToDriver(Vehicle vehicle) {
        if (employeeToVehicles.containsKey(vehicle.getDriver())) {
            employeeToVehicles.get(vehicle.getDriver()).add(vehicle);
        } else {
            employeeToVehicles.put(vehicle.getDriver(), Collections.singletonList(vehicle));
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:01:06
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample7\src\FJC.java:8: 错误: 需要<标识符>
        PART_TIME;
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample7\src\FJC.java:9: 错误: 需要<标识符>
        FULL_TIME;
                 ^
2 个错误
=== END COMPILE LOG ===*/
