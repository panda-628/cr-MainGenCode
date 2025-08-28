import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

interface Company {
    List<Employee> getEmployees();
    List<Vehicle> getVehicles();
}

interface Employee {
    Company getCompany();
    List<Vehicle> getVehicles();
}

interface Vehicle {
    Company getCompany();
    List<Employee> getDrivers();
}

 class Company implements Company {
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    public Company() {
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    public int countFullTimeEmployees() {
        int count = 0;
        for (Employee e : employees) {
            if (e instanceof FullTimeEmployee) {
                count++;
            }
        }
        return count;
    }

    public List<String> getPartTimeEmployeeVehicleRegistrations() {
        Set<String> registrations = new HashSet<>();
        for (Employee e : employees) {
            if (e instanceof PartTimeEmployee) {
                for (Vehicle v : ((PartTimeEmployee) e).getVehicles()) {
                    registrations.add(v.getRegistrationNumber());
                }
            }
        }
        return new ArrayList<>(registrations);
    }

    public int countRentedVehicles() {
        int count = 0;
        for (Vehicle v : vehicles) {
            if (v instanceof RentedVehicle) {
                count++;
            }
        }
        return count;
    }

    public List<String> getDrivingEmployeeNames() {
        Set<String> names = new HashSet<>();
        for (Vehicle v : vehicles) {
            if (!v.getDrivers().isEmpty()) {
                for (Employee e : v.getDrivers()) {
                    names.add(e.getName());
                }
            }
        }
        return new ArrayList<>(names);
    }
}

 class Employee implements Employee {
    private Company company;
    private List<Vehicle> vehicles;

public Employee() {
    }
    public Employee(Company company, List<Vehicle> vehicles) {
        this.company = company;
        this.vehicles = vehicles;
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
}

 class Vehicle implements Vehicle {
    private Company company;
    private List<Employee> drivers;

public Vehicle() {
    }
    public Vehicle(Company company, List<Employee> drivers) {
        this.company = company;
        this.drivers = drivers;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public List<Employee> getDrivers() {
        return drivers;
    }

    public void setDrivers(List<Employee> drivers) {
        this.drivers = drivers;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }
}

interface FullTimeEmployee {
    // No fields or methods needed
}

interface PartTimeEmployee {
    // No fields or methods needed
}

interface OwnedVehicle {
    // No fields or methods needed
}

interface RentedVehicle {
    // No fields or methods needed
}
/*=== COMPILE LOG ===
2025-06-29 17:13:30
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:21: 错误: 类重复: Company
 class Company implements Company {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:83: 错误: 类重复: Employee
 class Employee implements Employee {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:109: 错误: 类重复: Vehicle
 class Vehicle implements Vehicle {
 ^
3 个错误
=== END COMPILE LOG ===*/
public Company() {
}
public Employee() {
}
public Vehicle() {
}
