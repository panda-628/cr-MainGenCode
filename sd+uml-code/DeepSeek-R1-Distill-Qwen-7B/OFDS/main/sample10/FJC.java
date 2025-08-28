import java.util.ArrayList;
import java.util.List;

 class Company {
    private String name;
    private final List<Employee> employees;
    private final List<Vehicle> vehicles;

    public Company(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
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

    /**
     * Returns the count of full-time employees in the company.
     * @param company the company to query
     * @return the count of full-time employees
     */
    public int getFullTimeEmployeeCount(final Company company) {
        int count = 0;
        for (Employee e : company.getEmployees()) {
            if (e.getType() == EmployeeType.FULL) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the list of registration numbers of vehicles driven by part-time employees.
     * @param company the company to query
     * @return a list of registration numbers
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers(final Company company) {
        List<String> result = new ArrayList<>();
        for (Vehicle v : company.getVehicles()) {
            Employee driver = v.getCurrentDriver();
            if (driver != null && driver.getType() == EmployeeType.PART_TIME) {
                result.add(v.getRegistrationNumber());
            }
        }
        return result;
    }

    /**
     * Returns the count of rented vehicles in the company.
     * @param company the company to query
     * @return the count of rented vehicles
     */
    public int getRentedVehicleCount(final Company company) {
        int count = 0;
        for (Vehicle v : company.getVehicles()) {
            if (v.getRegistrationNumber().contains("Rented")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the names of all employees who are currently driving a vehicle.
     * @param company the company to query
     * @return a list of employee names
     */
    public List<String> getCurrentDriversNames(final Company company) {
        List<String> drivers = new ArrayList<>();
        for (Employee e : company.getEmployees()) {
            if (!e.getCurrentVehicles().isEmpty()) {
                drivers.add(e.getName());
            }
        }
        return drivers;
    }
}

 class Employee {
    private String name;
    private EmployeeType type;
    private Company company;
    private final List<Vehicle> currentVehicles;

    public Employee(String name, EmployeeType type, Company company) {
        this.name = name;
        this.type = type;
        this.company = company;
        this.currentVehicles = new ArrayList<>();
    }

    public void setCurrentVehicles(List<Vehicle> vehicles) {
        this.currentVehicles = vehicles;
    }

    public List<Vehicle> getCurrentVehicles() {
        return currentVehicles;
    }

    /**
     * Accessor method for the name of the employee.
     * @param e the employee to get the name from
     * @return the name of the employee
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

 class Vehicle {
    private final String registrationNumber;
    private final Company company;

    public Vehicle(String registrationNumber, Company company) {
        this.registrationNumber = registrationNumber;
        this.company = company;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public final Company getCompany() {
        return company;
    }

    public boolean isRented() {
        return false;
    }

    public boolean isOwned() {
        return false;
    }

    private final Employee currentDriver;

    public Vehicle(Employee driver, String registrationNumber, Company company) {
        this.currentDriver = driver;
        this.registrationNumber = registrationNumber;
        this.company = company;
    }

    public void setCurrentDriver(Employee driver) {
        this.currentDriver = driver;
    }

    public Employee getCurrentDriver() {
        return currentDriver;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public final Company getCompany() {
        return company;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:01:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample10\src\FJC.java:181: 错误: 已在类 Vehicle中定义了方法 getRegistrationNumber()
    public String getRegistrationNumber() {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample10\src\FJC.java:185: 错误: 已在类 Vehicle中定义了方法 setRegistrationNumber(String)
    public void setRegistrationNumber(String registrationNumber) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample10\src\FJC.java:189: 错误: 已在类 Vehicle中定义了方法 getCompany()
    public final Company getCompany() {
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample10\src\FJC.java:103: 错误: 找不到符号
    private EmployeeType type;
            ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample10\src\FJC.java:107: 错误: 找不到符号
    public Employee(String name, EmployeeType type, Company company) {
                                 ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample10\src\FJC.java:28: 错误: 无法为 final 变量 employees 分配值
        this.employees = employees;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample10\src\FJC.java:36: 错误: 无法为 final 变量 vehicles 分配值
        this.vehicles = vehicles;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample10\src\FJC.java:47: 错误: 找不到符号
            if (e.getType() == EmployeeType.FULL) {
                 ^
  符号:   方法 getType()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample10\src\FJC.java:47: 错误: 找不到符号
            if (e.getType() == EmployeeType.FULL) {
                               ^
  符号:   变量 EmployeeType
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample10\src\FJC.java:63: 错误: 找不到符号
            if (driver != null && driver.getType() == EmployeeType.PART_TIME) {
                                        ^
  符号:   方法 getType()
  位置: 类型为Employee的变量 driver
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample10\src\FJC.java:63: 错误: 找不到符号
            if (driver != null && driver.getType() == EmployeeType.PART_TIME) {
                                                      ^
  符号:   变量 EmployeeType
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample10\src\FJC.java:115: 错误: 无法为 final 变量 currentVehicles 分配值
        this.currentVehicles = vehicles;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample10\src\FJC.java:150: 错误: 无法为 final 变量 registrationNumber 分配值
        this.registrationNumber = registrationNumber;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample10\src\FJC.java:174: 错误: 无法为 final 变量 currentDriver 分配值
        this.currentDriver = driver;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample10\src\FJC.java:186: 错误: 无法为 final 变量 registrationNumber 分配值
        this.registrationNumber = registrationNumber;
            ^
15 个错误
=== END COMPILE LOG ===*/
