import java.util.ArrayList;
import java.util.List;

 class AssignedTo {
    private Employee employee;
    private Vehicle vehicle;
    private Company company;

public AssignedTo() {
    }
    public AssignedTo(Employee employee, Vehicle vehicle, Company company) {
        this.employee = employee;
        this.vehicle = vehicle;
        this.company = company;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this vehicle = vehicle;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }
}

 class Employee {
    private String name;
    private Company company;
    private Vehicle vehicle;
    private String type;

public Employee() {
    }
    public Employee(String name, Company company, Vehicle vehicle, String type) {
        this.name = name;
        this.company = company;
        this vehicle = vehicle;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this vehicle = vehicle;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

 class Vehicle {
    private String registration;
    private String type;
    private Company company;
    private Employee driver;

public Vehicle() {
        this.driver = null;
    }
    public Vehicle(String registration, String type, Company company) {
        this.registration = registration;
        this.type = type;
        this.company = company;
        this.driver = null;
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

 class Company {
    private String name;
    private List<Employee> employees;
    private List<AssignedTo> assignedToList;

public Company() {
        this.employees = new ArrayList<>();
        this.assignedToList = new ArrayList<>();
    }
    public Company(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.assignedToList = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addEmployee(Employee employee, Company company) {
        this.employees.add(employee);
        for (Employee e : this.employees) {
            AssignedTo assignedTo = new AssignedTo(e, null, this);
        }
    }

    public void removeEmployee(Employee employee) {
        this.employees.remove(employee);
        for (AssignedTo assignedTo : this.assignedToList) {
            if (assignedTo.getEmployee() == employee) {
                assignedTo.setEmployee(null);
            }
        }
    }

    public void addVehicle(Vehicle vehicle, Company company) {
        this.vehicles.add(vehicle);
        for (Vehicle v : this.vehicles) {
            AssignedTo assignedTo = new AssignedTo(null, v, this);
        }
    }

    public void removeVehicle(Vehicle vehicle) {
        this.vehicles.remove(vehicle);
        for (AssignedTo assignedTo : this.assignedToList) {
            if (assignedTo.getVehicle() == vehicle) {
                assignedTo.setVehicle(null);
            }
        }
    }

    public void assignEmployeeToVehicle(Employee employee, Vehicle vehicle) {
        if (employee == null || vehicle == null) {
            return;
        }
        AssignedTo assignedTo = new AssignedTo(employee, vehicle, this);
        employee.addAssignedTo(assignedTo);
        vehicle.setDriver(assignedTo);
        this.assignedToList.add(assignedTo);
    }

    public void unassignEmployeeFromVehicle(Employee employee, Vehicle vehicle) {
        if (employee == null || vehicle == null) {
            return;
        }
        AssignedTo assignedTo = null;
        for (AssignedTo a : this.assignedToList) {
            if (a.getEmployee() == employee && a.getVehicle() == vehicle) {
                assignedTo = a;
                break;
            }
        }
        if (assignedTo != null) {
            employee.removeAssignedTo(assignedTo);
            vehicle.setDriver(null);
            this.assignedToList.remove(assignedTo);
        }
    }

    public int countFullTime() {
        int count = 0;
        for (Employee employee : employees) {
            if (employee.getType().equals("FULLTIME")) {
                count++;
            }
        }
        return count;
    }

    public List<String> getPartTimeEmployeeVehicles() {
        List<String> vehicles = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getType().equals("PARTTIME")) {
                for (AssignedTo assignedTo : employee.getAssignedTo()) {
                    Vehicle vehicle = assignedTo.getVehicle();
                    if (vehicle != null) {
                        vehicles.add(vehicle.getRegistration());
                    }
                }
            }
        }
        return vehicles;
    }

    public int countRentedVehicles() {
        int count = 0;
        for (Vehicle vehicle : getVehicles()) {
            if (vehicle.getType().equals("Rented")) {
                count++;
            }
        }
        return count;
    }

    public List<String> getDrivingEmployees() {
        List<String> employees = new ArrayList<>();
        for (Employee employee : employees) {
            if (!employee.getAssignedTo().isEmpty()) {
                employees.add(employee.getName());
            }
        }
        return employees;
    }

    public List<Vehicle> getVehicles() {
        return new ArrayList<>(vehicles);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:14:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample3\src\FJC.java:28: 错误: 不是语句
        this vehicle = vehicle;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample3\src\FJC.java:28: 错误: 需要';'
        this vehicle = vehicle;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample3\src\FJC.java:49: 错误: 不是语句
        this vehicle = vehicle;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample3\src\FJC.java:49: 错误: 需要';'
        this vehicle = vehicle;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample3\src\FJC.java:74: 错误: 不是语句
        this vehicle = vehicle;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample3\src\FJC.java:74: 错误: 需要';'
        this vehicle = vehicle;
            ^
6 个错误
=== END COMPILE LOG ===*/
