/**
 * Class to represent an Employee
 */
 class Employee {
    private String department;
    private String name;
    private String dateOfBirth;
    private String socialInsuranceNumber;

    // Getters and Setters
public Employee() {
    }
}

/**
 * Class to represent a Worker
 */
 class Worker extends Employee {
    private int weeklyWorkingHours;
    private double hourlyRates;

    // Getters and Setters
public Worker() {
    }
}

/**
 * Class to represent a SalesPerson
 */
 class SalesPerson extends Employee {
    private double fixedSalary;
    private double amountOfSales;
    private double commissionPercentage;

    // Getters and Setters
public SalesPerson() {
    }
}

/**
 * Class to represent a Manager
 */
 class Manager extends Employee {
    private String position;
    private List<Employee> subordinates;

    // Getters and Setters
    // Additional method to add/remove subordinates
public Manager() {
    }
    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
        // Set the manager reference of the employee
        employee.setManager(this);
    }

    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
        // Remove the manager reference of the employee
        employee.setManager(null);
    }
}

/**
 * Class to represent a Department
 */
 class Department {
    private String name;
    private Manager manager;

    // Getters and Setters
public Department() {
    }
}

/**
 * Class to represent a ShiftWorker
 */
 class ShiftWorker extends Worker {
    // Additional fields for shift workers
    private boolean weekendPermit;
    private boolean holidayPermit;

    // Getters and Setters
public ShiftWorker() {
    }
}

/**
 * Class to represent a NonShiftWorker
 */
 class NonShiftWorker extends Worker {
    // Additional fields or methods specific to non-shift workers
public NonShiftWorker() {
    }
}

/**
 * Class to represent the company
 */
 class Company {
    private List<Employee> employees;
    private List<Department> departments;

    // Getters and Setters
    // Additional method to add/remove employees and departments

    /**
     * Calculate the total salary of all employees in the company.
     *
     * @return The total salary of all employees in the company.
     */
public Company() {
    }
    public double calculateTotalSalary() {
        double totalSalary = 0;
        for (Employee employee : employees) {
            if (employee instanceof Worker) {
                Worker worker = (Worker) employee;
                totalSalary += (worker.getWeeklyWorkingHours() * worker.getHourlyRates());
                if (worker instanceof ShiftWorker && ((ShiftWorker) worker).isHolidayPermit()) {
                    totalSalary += 50; // Assuming a fixed holiday premium amount
                }
            } else if (employee instanceof SalesPerson) {
                SalesPerson salesPerson = (SalesPerson) employee;
                totalSalary += (salesPerson.getFixedSalary() + (salesPerson.getAmountOfSales() * salesPerson.getCommissionPercentage()));
            } else if (employee instanceof Manager) {
                totalSalary += ((Manager) employee).getFixedSalary();
            }
        }
        return Math.round(totalSalary * 100.0) / 100.0;
    }

    /**
     * Find average working hours per week for all workers in the delivery department.
     *
     * @return The average working hours per week for all workers in the delivery department.
     */
    public double findAverageWorkingHoursInDeliveryDepartment() {
        int totalWorkingHours = 0;
        int numWorkers = 0;
        for (Department department : departments) {
            if (department.getName().equals("Delivery")) {
                if (department.getManager() != null) {
                    Manager manager = department.getManager();
                    for (Employee subordinate : manager.getSubordinates()) {
                        if (subordinate instanceof Worker) {
                            totalWorkingHours += ((Worker) subordinate).getWeeklyWorkingHours();
                            numWorkers++;
                        }
                    }
                }
            }
        }
        if (numWorkers == 0) {
            return 0;
        }
        return Math.round((totalWorkingHours / (double) numWorkers) * 100.0) / 100.0;
    }

    /**
     * Determine the total commission amount for all salespeople in the company.
     *
     * @return The total commission amount for all salespeople in the company.
     */
    public double calculateTotalCommissionAmount() {
        double totalCommission = 0;
        for (Employee employee : employees) {
            if (employee instanceof SalesPerson) {
                SalesPerson salesPerson = (SalesPerson) employee;
                totalCommission += (salesPerson.getAmountOfSales() * salesPerson.getCommissionPercentage());
            }
        }
        return Math.round(totalCommission * 100.0) / 100.0;
    }

    /**
     * Calculate total holiday premiums paid to all shift workers in the company.
     *
     * @return The total holiday premiums paid to all shift workers in the company.
     */
    public double calculateTotalHolidayPremiums() {
        double totalPremiums = 0;
        for (Employee employee : employees) {
            if (employee instanceof ShiftWorker) {
                ShiftWorker shiftWorker = (ShiftWorker) employee;
                if (shiftWorker.isHolidayPermit()) {
                    totalPremiums += 50; // Assuming a fixed holiday premium amount
                }
            }
        }
        return Math.round(totalPremiums * 100.0) / 100.0;
    }

    /**
     * Get the number of direct subordinate employees for each manager.
     *
     * @return A map containing the number of direct subordinate employees for each manager.
     */
    public Map<Manager, Integer> getNumberOfSubordinatesForManagers() {
        Map<Manager, Integer> managerSubordinateCount = new HashMap<>();
        for (Employee employee : employees) {
            if (employee instanceof Manager) {
                Manager manager = (Manager) employee;
                managerSubordinateCount.put(manager, manager.getSubordinates().size());
            }
        }
        return managerSubordinateCount;
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:06:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:39: 错误: 找不到符号
    private List<Employee> subordinates;
            ^
  符号:   类 List
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:88: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:89: 错误: 找不到符号
    private List<Department> departments;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:184: 错误: 找不到符号
    public Map<Manager, Integer> getNumberOfSubordinatesForManagers() {
           ^
  符号:   类 Map
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:46: 错误: 找不到符号
        employee.setManager(this);
                ^
  符号:   方法 setManager(Manager)
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:52: 错误: 找不到符号
        employee.setManager(null);
                ^
  符号:   方法 setManager(<空值>)
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:104: 错误: 找不到符号
                totalSalary += (worker.getWeeklyWorkingHours() * worker.getHourlyRates());
                                      ^
  符号:   方法 getWeeklyWorkingHours()
  位置: 类型为Worker的变量 worker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:104: 错误: 找不到符号
                totalSalary += (worker.getWeeklyWorkingHours() * worker.getHourlyRates());
                                                                       ^
  符号:   方法 getHourlyRates()
  位置: 类型为Worker的变量 worker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:105: 错误: 找不到符号
                if (worker instanceof ShiftWorker && ((ShiftWorker) worker).isHolidayPermit()) {
                                                                           ^
  符号:   方法 isHolidayPermit()
  位置: 类 ShiftWorker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:110: 错误: 找不到符号
                totalSalary += (salesPerson.getFixedSalary() + (salesPerson.getAmountOfSales() * salesPerson.getCommissionPercentage()));
                                           ^
  符号:   方法 getFixedSalary()
  位置: 类型为SalesPerson的变量 salesPerson
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:110: 错误: 找不到符号
                totalSalary += (salesPerson.getFixedSalary() + (salesPerson.getAmountOfSales() * salesPerson.getCommissionPercentage()));
                                                                           ^
  符号:   方法 getAmountOfSales()
  位置: 类型为SalesPerson的变量 salesPerson
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:110: 错误: 找不到符号
                totalSalary += (salesPerson.getFixedSalary() + (salesPerson.getAmountOfSales() * salesPerson.getCommissionPercentage()));
                                                                                                            ^
  符号:   方法 getCommissionPercentage()
  位置: 类型为SalesPerson的变量 salesPerson
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:112: 错误: 找不到符号
                totalSalary += ((Manager) employee).getFixedSalary();
                                                   ^
  符号:   方法 getFixedSalary()
  位置: 类 Manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:127: 错误: 找不到符号
            if (department.getName().equals("Delivery")) {
                          ^
  符号:   方法 getName()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:128: 错误: 找不到符号
                if (department.getManager() != null) {
                              ^
  符号:   方法 getManager()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:129: 错误: 找不到符号
                    Manager manager = department.getManager();
                                                ^
  符号:   方法 getManager()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:130: 错误: 找不到符号
                    for (Employee subordinate : manager.getSubordinates()) {
                                                       ^
  符号:   方法 getSubordinates()
  位置: 类型为Manager的变量 manager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:132: 错误: 找不到符号
                            totalWorkingHours += ((Worker) subordinate).getWeeklyWorkingHours();
                                                                       ^
  符号:   方法 getWeeklyWorkingHours()
  位置: 类 Worker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:155: 错误: 找不到符号
                totalCommission += (salesPerson.getAmountOfSales() * salesPerson.getCommissionPercentage());
                                               ^
  符号:   方法 getAmountOfSales()
  位置: 类型为SalesPerson的变量 salesPerson
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:155: 错误: 找不到符号
                totalCommission += (salesPerson.getAmountOfSales() * salesPerson.getCommissionPercentage());
                                                                                ^
  符号:   方法 getCommissionPercentage()
  位置: 类型为SalesPerson的变量 salesPerson
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:171: 错误: 找不到符号
                if (shiftWorker.isHolidayPermit()) {
                               ^
  符号:   方法 isHolidayPermit()
  位置: 类型为ShiftWorker的变量 shiftWorker
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:185: 错误: 找不到符号
        Map<Manager, Integer> managerSubordinateCount = new HashMap<>();
        ^
  符号:   类 Map
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:185: 错误: 找不到符号
        Map<Manager, Integer> managerSubordinateCount = new HashMap<>();
                                                            ^
  符号:   类 HashMap
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R2_EmployeeManagementSystem_sample6\src\FJC.java:189: 错误: 找不到符号
                managerSubordinateCount.put(manager, manager.getSubordinates().size());
                                                            ^
  符号:   方法 getSubordinates()
  位置: 类型为Manager的变量 manager
24 个错误
=== END COMPILE LOG ===*/
