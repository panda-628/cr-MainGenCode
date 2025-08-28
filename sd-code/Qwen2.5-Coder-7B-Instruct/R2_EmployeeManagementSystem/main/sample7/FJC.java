/**
 * Represents an employee in the company.
 */
abstract class Employee {
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;
    private Department department;
    private Manager manager;

public Employee() {
    }
    public Employee(String name, String dateOfBirth, String socialInsuranceNumber, Department department, Manager manager) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.socialInsuranceNumber = socialInsuranceNumber;
        this.department = department;
        this.manager = manager;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }

    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }

    // Abstract methods to be implemented by subclasses
    public abstract double calculateSalary();
}

/**
 * Represents a worker in the company.
 */
abstract class Worker extends Employee {
    private double weeklyWorkingHours;
    private double hourlyRate;
    private boolean isShiftWorker;
    private boolean isOffShiftPermit;
    private boolean isOfficialHolidayPermit;

    public Worker(String name, String dateOfBirth, String socialInsuranceNumber, Department department, Manager manager, double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker, boolean isOffShiftPermit, boolean isOfficialHolidayPermit) {
        super(name, dateOfBirth, socialInsuranceNumber, department, manager);
        this.weeklyWorkingHours = weeklyWorkingHours;
        this.hourlyRate = hourlyRate;
        this.isShiftWorker = isShiftWorker;
        this.isOffShiftPermit = isOffShiftPermit;
        this.isOfficialHolidayPermit = isOfficialHolidayPermit;
    }

    // Getters and Setters
    public double getWeeklyWorkingHours() {
        return weeklyWorkingHours;
    }

    public void setWeeklyWorkingHours(double weeklyWorkingHours) {
        this.weeklyWorkingHours = weeklyWorkingHours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public boolean isShiftWorker() {
        return isShiftWorker;
    }

    public void setShiftWorker(boolean shiftWorker) {
        isShiftWorker = shiftWorker;
    }

    public boolean isOffShiftPermit() {
        return isOffShiftPermit;
    }

    public void setOffShiftPermit(boolean offShiftPermit) {
        isOffShiftPermit = offShiftPermit;
    }

    public boolean isOfficialHolidayPermit() {
        return isOfficialHolidayPermit;
    }

    public void setOfficialHolidayPermit(boolean officialHolidayPermit) {
        isOfficialHolidayPermit = officialHolidayPermit;
    }

    // Abstract methods to be implemented by subclasses
    public abstract double calculateSalary();
}

/**
 * Represents a salesperson in the company.
 */
class SalesPerson extends Worker {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

public SalesPerson() {
    }
    public SalesPerson(String name, String dateOfBirth, String socialInsuranceNumber, Department department, Manager manager, double weeklyWorkingHours, double hourlyRate, boolean isShiftWorker, boolean isOffShiftPermit, boolean isOfficialHolidayPermit, double fixedSalary, double amountOfSales, double commissionPercentage) {
        super(name, dateOfBirth, socialInsuranceNumber, department, manager, weeklyWorkingHours, hourlyRate, isShiftWorker, isOffShiftPermit, isOfficialHolidayPermit);
        this.fixedSalary = fixedSalary;
        this.amountOfSales = amountOfSales;
        this.commissionPercentage = commissionPercentage;
    }

    // Getters and Setters
    public double getFixedSalary() {
        return fixedSalary;
    }

    public void setFixedSalary(double fixedSalary) {
        this.fixedSalary = fixedSalary;
    }

    public double getAmountOfSales() {
        return amountOfSales;
    }

    public void setAmountOfSales(double amountOfSales) {
        this.amountOfSales = amountOfSales;
    }

    public double getCommissionPercentage() {
        return commissionPercentage;
    }

    public void setCommissionPercentage(double commissionPercentage) {
        this.commissionPercentage = commissionPercentage;
    }

    @Override
    public double calculateSalary() {
        return fixedSalary + amountOfSales * commissionPercentage;
    }
}

/**
 * Represents a manager in the company.
 */
class Manager extends Employee {
    private String position;
    private List<Employee> subordinates;

public Manager() {
        this.subordinates = new ArrayList<>();
    }
    public Manager(String name, String dateOfBirth, String socialInsuranceNumber, Department department, Manager manager, String position) {
        super(name, dateOfBirth, socialInsuranceNumber, department, manager);
        this.position = position;
        this.subordinates = new ArrayList<>();
    }

    // Getters and Setters
    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public List<Employee> getSubordinates() {
        return subordinates;
    }

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

    public void addSubordinate(Employee subordinate) {
        subordinate.setManager(this);
        subordinates.add(subordinate);
    }

    public void removeSubordinate(Employee subordinate) {
        subordinate.setManager(null);
        subordinates.remove(subordinate);
    }

    @Override
    public double calculateSalary() {
        return getFixedSalary();
    }

    public double getFixedSalary() {
        return 5000.0; // Assuming fixed salary for managers
    }
}

/**
 * Represents a department in the company.
 */
class Department {
    private String name;
    private Manager manager;
    private List<Employee> employees;

public Department() {
        this.employees = new ArrayList<>();
    }
    public Department(String name, Manager manager) {
        this.name = name;
        this.manager = manager;
        this.employees = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public void addEmployee(Employee employee) {
        employee.setDepartment(this);
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employee.setDepartment(null);
        employees.remove(employee);
    }
}

/**
 * Represents the company.
 */
class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    // Getters and Setters
    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    /**
     * Calculate the total salary of all employees in the company.
     * @return The total salary of all employees.
     */
    public double calculateTotalSalary() {
        double totalSalary = 0;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                totalSalary += employee.calculateSalary();
            }
        }
        return totalSalary;
    }

    /**
     * Find the average working hours per week for all workers in the delivery department.
     * @return The average working hours per week for all workers in the delivery department.
     */
    public double findAverageWorkingHoursInDeliveryDepartment() {
        double totalWorkingHours = 0;
        int numberOfWorkers = 0;
        for (Department department : departments) {
            if (department.getName().equals("Delivery")) {
                for (Employee employee : department.getEmployees()) {
                    if (employee instanceof Worker) {
                        totalWorkingHours += ((Worker) employee).getWeeklyWorkingHours();
                        numberOfWorkers++;
                    }
                }
            }
        }
        return numberOfWorkers > 0 ? totalWorkingHours / numberOfWorkers : 0;
    }

    /**
     * Determine the total commission amount for all salespeople in the company.
     * @return The total commission amount for all salespeople.
     */
    public double determineTotalCommissionAmount() {
        double totalCommissionAmount = 0;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                if (employee instanceof SalesPerson) {
                    totalCommissionAmount += ((SalesPerson) employee).getAmountOfSales() * ((SalesPerson) employee).getCommissionPercentage();
                }
            }
        }
        return totalCommissionAmount;
    }

    /**
     * Calculate the total holiday premiums paid to all shift workers in the company.
     * @return The total holiday premiums paid to all shift workers.
     */
    public double calculateTotalHolidayPremiums() {
        double totalHolidayPremiums = 0;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                if (employee instanceof Worker && ((Worker) employee).isShiftWorker()) {
                    if (((Worker) employee).isOfficialHolidayPermit()) {
                        totalHolidayPremiums += 100.0; // Assuming holiday premium of 100 for shift workers
                    }
                    if (((Worker) employee).isOffShiftPermit()) {
                        totalHolidayPremiums += 50.0; // Assuming holiday premium of 50 for off-shift workers
                    }
                }
            }
        }
        return totalHolidayPremiums;
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     * @return A map of managers and their number of direct subordinates.
     */
    public Map<Manager, Integer> getNumberOfDirectSubordinatesForManagers() {
        Map<Manager, Integer> numberOfSubordinatesMap = new HashMap<>();
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                if (employee instanceof Manager) {
                    numberOfSubordinatesMap.put((Manager) employee, ((Manager) employee).getSubordinates().size());
                }
            }
        }
        return numberOfSubordinatesMap;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:07:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample7\src\FJC.java:179: 错误: 找不到符号
    private List<Employee> subordinates;
            ^
  符号:   类 List
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample7\src\FJC.java:196: 错误: 找不到符号
    public List<Employee> getSubordinates() {
           ^
  符号:   类 List
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample7\src\FJC.java:200: 错误: 找不到符号
    public void setSubordinates(List<Employee> subordinates) {
                                ^
  符号:   类 List
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample7\src\FJC.java:230: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample7\src\FJC.java:255: 错误: 找不到符号
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample7\src\FJC.java:259: 错误: 找不到符号
    public void setEmployees(List<Employee> employees) {
                             ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample7\src\FJC.java:278: 错误: 找不到符号
    private List<Department> departments;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample7\src\FJC.java:285: 错误: 找不到符号
    public List<Department> getDepartments() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample7\src\FJC.java:289: 错误: 找不到符号
    public void setDepartments(List<Department> departments) {
                               ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample7\src\FJC.java:376: 错误: 找不到符号
    public Map<Manager, Integer> getNumberOfDirectSubordinatesForManagers() {
           ^
  符号:   类 Map
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample7\src\FJC.java:235: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample7\src\FJC.java:184: 错误: 找不到符号
        this.subordinates = new ArrayList<>();
                                ^
  符号:   类 ArrayList
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample7\src\FJC.java:281: 错误: 找不到符号
        this.departments = new ArrayList<>();
                               ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample7\src\FJC.java:377: 错误: 找不到符号
        Map<Manager, Integer> numberOfSubordinatesMap = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R2_EmployeeManagementSystem_sample7\src\FJC.java:377: 错误: 找不到符号
        Map<Manager, Integer> numberOfSubordinatesMap = new HashMap<>();
                                                            ^
  符号:   类 HashMap
  位置: 类 Company
15 个错误
=== END COMPILE LOG ===*/
