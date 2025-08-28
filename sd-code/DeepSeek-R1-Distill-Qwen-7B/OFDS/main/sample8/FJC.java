import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

 interface Company {
    String getName();
    final List<Employee> getEmployees();
    final List<Vehicle> getVehicles();
    void setEmployees(List<Employee> employees);
    void setVehicles(List<Vehicle> vehicles);
}

 interface Employee {
    String getName();
    final String type;
    final Company company;
    final List<Vehicle> vehicles;
    void setType(String type);
    void setCompany(Company company);
    void setVehicles(List<Vehicle> vehicles);
}

 interface Vehicle {
    String getRegistration();
    final String type;
    final Company company;
    final Employee driver;
    void setRegistration(String registration);
    void setType(String type);
    void setCompany(Company company);
    void setDriver(Employee driver);
}

 class Company implements Company {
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

    public void setName(final String name) {
        this.name = name;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    public int countFullTimeEmployees() {
        int count = 0;
        for (Employee employee : getEmployees()) {
            if (employee.getType().equals("FULLTIME")) {
                count++;
            }
        }
        return count;
    }

    public List<String> getPartTimeEmployeeVehicles() {
        List<String> vehicles = new ArrayList<>();
        for (Employee employee : getEmployees()) {
            if (employee.getType().equals("PARTTIME")) {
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
            if (vehicle.getType().equals("RENTED")) {
                count++;
            }
        }
        return count;
    }

    public List<String> getDrivingEmployees() {
        Set<String> employees = new HashSet<>();
        for (Vehicle vehicle : getVehicles()) {
            employees.add(vehicle.getDriver().getName());
        }
        return new ArrayList<>(employees);
    }
}

 class Employee implements Employee {
    private String name;
    private String type;
    private Company company;
    private List<Vehicle> vehicles;

public Employee() {
        this.vehicles = new ArrayList<>();
    }
    public Employee(String name, String type, Company company) {
        this.name = name;
        this.type = type;
        this.company = company;
        this.vehicles = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    public List<String> getPartTimeEmployeeVehicles() {
        List<String> vehicles = new ArrayList<>();
        for (Vehicle vehicle : getVehicles()) {
            if (getType().equals("PARTTIME")) {
                vehicles.add(vehicle.getRegistration());
            }
        }
        return vehicles;
    }
}

 class Vehicle implements Vehicle {
    private String registration;
    private String type;
    private Company company;
    private Employee driver;

public Vehicle() {
    }
    public Vehicle(String registration, String type, Company company, Employee driver) {
        this.registration = registration;
        this.type = type;
        this.company = company;
        this.driver = driver;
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

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Employee getDriver() {
        return driver;
    }

    public void setDriver(Employee driver) {
        this.driver = driver;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:14:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample8\src\FJC.java:16: 错误: 需要=
    final String type;
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample8\src\FJC.java:17: 错误: 需要=
    final Company company;
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample8\src\FJC.java:18: 错误: 需要=
    final List<Vehicle> vehicles;
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample8\src\FJC.java:26: 错误: 需要=
    final String type;
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample8\src\FJC.java:27: 错误: 需要=
    final Company company;
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample8\src\FJC.java:28: 错误: 需要=
    final Employee driver;
                         ^
6 个错误
=== END COMPILE LOG ===*/
