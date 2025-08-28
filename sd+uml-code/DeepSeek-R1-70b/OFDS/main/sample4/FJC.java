// Define the EmployeeType enum
enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

// Abstract Vehicle class
abstract class Vehicle {
    private String registrationNumber;
    private Employee currentDriver;

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public Employee getCurrentDriver() {
        return currentDriver;
    }

    public void setCurrentDriver(Employee currentDriver) {
        this.currentDriver = currentDriver;
    }
}

// OwnedVehicle class extending Vehicle
class OwnedVehicle extends Vehicle {
    // No additional fields or methods
}

// RentedVehicle class extending Vehicle
class RentedVehicle extends Vehicle {
    // No additional fields or methods
}

// Employee class
class Employee {
    private String name;
    private EmployeeType type;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public EmployeeType getType() {
        return type;
    }

    public void setType(EmployeeType type) {
        this.type = type;
    }
}

// Company class with all the required functionality
class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    public Company() {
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
     * Counts the number of full-time employees in the company.
     * @return The count of full-time employees.
     */
    public int getFullTimeEmployeeCount() {
        int count = 0;
        for (Employee employee : employees) {
            if (employee.getType() == EmployeeType.FULL_TIME) {
                count++;
            }
        }
        return count;
    }

    /**
     * Retrieves the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers. Empty list if no part-time drivers.
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getCurrentDriver();
            if (driver != null && driver.getType() == EmployeeType.PART_TIME) {
                registrationNumbers.add(vehicle.getRegistrationNumber());
            }
        }
        return registrationNumbers;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The count of rented vehicles.
     */
    public int getRentedVehicleCount() {
        int count = 0;
        for (Vehicle vehicle : vehicles) {
            if (vehicle instanceof RentedVehicle) {
                count++;
            }
        }
        return count;
    }

    /**
     * Retrieves the names of all employees currently driving a vehicle.
     * @return A list of employee names. Empty list if no drivers.
     */
    public List<String> getCurrentDriversNames() {
        List<String> driverNames = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getCurrentDriver();
            if (driver != null) {
                driverNames.add(driver.getName());
            }
        }
        return driverNames;
    }
}
/*=== COMPILE LOG ===
2025-06-28 15:11:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OFDS_sample4\src\FJC.java:64: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OFDS_sample4\src\FJC.java:65: 错误: 找不到符号
    private List<Vehicle> vehicles;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OFDS_sample4\src\FJC.java:80: 错误: 找不到符号
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OFDS_sample4\src\FJC.java:84: 错误: 找不到符号
    public void setEmployees(List<Employee> employees) {
                             ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OFDS_sample4\src\FJC.java:88: 错误: 找不到符号
    public List<Vehicle> getVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OFDS_sample4\src\FJC.java:92: 错误: 找不到符号
    public void setVehicles(List<Vehicle> vehicles) {
                            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OFDS_sample4\src\FJC.java:114: 错误: 找不到符号
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OFDS_sample4\src\FJC.java:143: 错误: 找不到符号
    public List<String> getCurrentDriversNames() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OFDS_sample4\src\FJC.java:68: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OFDS_sample4\src\FJC.java:69: 错误: 找不到符号
        this.vehicles = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OFDS_sample4\src\FJC.java:115: 错误: 找不到符号
        List<String> registrationNumbers = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OFDS_sample4\src\FJC.java:115: 错误: 找不到符号
        List<String> registrationNumbers = new ArrayList<>();
                                               ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OFDS_sample4\src\FJC.java:144: 错误: 找不到符号
        List<String> driverNames = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OFDS_sample4\src\FJC.java:144: 错误: 找不到符号
        List<String> driverNames = new ArrayList<>();
                                       ^
  符号:   类 ArrayList
  位置: 类 Company
14 个错误
=== END COMPILE LOG ===*/
