import java.util.ArrayList;
import java.util.List;
import java.util.Map;

 class Employee {
    private String name;
    private Date birthDate;
    private String department;
    private String socialInsuranceNumber;

 class Employee {
        private String name;
        private Date birthDate;
        private String department;
        private String socialInsuranceNumber;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getBirthDate() { return birthDate; }
        public void setBirthDate(String birthDate) { this.birthDate = birthDate; }
        public String getDepartment() { return department; }
        public void setDepartment(String department) { this.department = department; }
        public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
        public void setSocialInsuranceNumber(String socialInsuranceNumber) { this.socialInsuranceNumber = socialInsuranceNumber; }
    }
}

 class Manager extends Employee {
    private List<Employee> subordinates;
    public Manager() {
        super();
        subordinates = new ArrayList<>();
    }
    public List<Employee> getSubordinates() { return subordinates; }
    public void setSubordinates(List<Employee> subordinates) { this.subordinates = subordinates; }
}

 class SalesPeople extends Employee {
    private double amountOfSales;
    private double commissionPercentage;

    public SalesPeople() {
        super();
        amountOfSales = 0.0;
        commissionPercentage = 0.0;
    }
    public double getAmountOfSales() { return amountOfSales; }
    public void setAmountOfSales(double amountOfSales) { this.amountOfSales = amountOfSales; }
    public double getCommissionPercentage() { return commissionPercentage; }
    public void setCommissionPercentage(double commissionPercentage) { this.commissionPercentage = commissionPercentage; }
}

 class Worker extends Employee {
    private double holidayPremium;
    public Worker() {
        super();
        holidayPremium = 0.0;
    }
    public double getHolidayPremium() { return holidayPremium; }
    public void setHolidayPremium(double holidayPremium) { this.holidayPremium = holidayPremium; }
}

 class Department {
    private String type;
    private String departmentName;
    private List<Employee> employees;
    public Department(String type, String departmentName) {
        this.type = type;
        this.departmentName = departmentName;
        employees = new ArrayList<>();
    }
    public String getType() { return type; }
    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }
}

 class Company {
    private List<Employee> employees;
    private Map<Manager, Department> managerToDepartmentMap;
    private Map<Department, Manager> departmentToManagerMap;
    private Map<Manager, Integer> managerSubordinateCountMap;

    public Company() {
        employees = new ArrayList<>();
        managerToDepartmentMap = new HashMap<>();
        departmentToManagerMap = new HashMap<>();
        managerSubordinateCountMap = new HashMap<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
        if (managerToDepartmentMap.containsKey(employee.getManager())) {
            managerToDepartmentMap.get(employee.getManager()).add(employee);
            departmentToManagerMap.putIfAbsent(employee.getDepartment(), employee.getManager());
            employee.setDepartment(managerToDepartmentMap.get(employee.getManager()).get(departmentToManagerMap.get(employee.getDepartment()));
        } else {
            managerToDepartmentMap.putIfAbsent(employee.getManager(), new Department());
            departmentToManagerMap.put(new Department(), employee.getManager());
            employee.setDepartment(managerToDepartmentMap.get(employee.getManager()));
            managerToDepartmentMap.get(employee.getManager()).employees.add(employee);
        }
    }

    public void removeEmployee(Employee employee) {
        if (managerToDepartmentMap.containsKey(employee.getManager())) {
            managerToDepartmentMap.get(employee.getManager()).employees.remove(employee);
            if (managerToDepartmentMap.get(employee.getManager()).employees.isEmpty()) {
                managerToDepartmentMap.remove(employee.getManager());
            }
        } else {
            employee.setDepartment(null);
            employees.remove(employee);
        }
    }

    public double calculateTotalEmployeeSalary() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof Worker) {
                Worker worker = (Worker) e;
                total += worker.getHolidayPremium() + (e instanceof ShiftWorker ? e.getHolidayPremium() : 0.0);
            } else if (e instanceof SalesPeople) {
                SalesPeople sp = (SalesPeople) e;
                total += sp.getAmountOfSales() * sp.getCommissionPercentage();
            } else if (e instanceof Manager) {
                total += e.getSalary();
            }
        }
        return Math.round(total * 100) / 100;
    }

    public double calculateTotalSalesPeopleCommission() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof SalesPeople) {
                SalesPeople sp = (SalesPeople) e;
                total += sp.getAmountOfSales() * sp.getCommissionPercentage();
            }
        }
        return Math.round(total * 100) / 100;
    }

    public double calculateTotalHolidayPremiumsForShiftWorkersInDelivery() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof ShiftWorker && e.getDepartment().equals(DepartmentType.Delivery)) {
                total += e.getHolidayPremium();
            }
        }
        return Math.round(total * 100) / 100;
    }

    public double calculateTotalCommissionForSalespeople() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof SalesPeople) {
                total += e.getAmountOfSales() * e.getCommissionPercentage();
            }
        }
        return Math.round(total * 100) / 100;
    }

    public double calculateTotalHolidayPremiumsForShiftWorkersInDelivery() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e instanceof ShiftWorker && e.getDepartment().equals(DepartmentType.Delivery)) {
                total += e.getHolidayPremium();
            }
        }
        return Math.round(total * 100) / 100;
    }

    public Map<Manager, Integer> getManagerSubordinateCounts() {
        Map<Manager, Integer> countMap = new HashMap<>();
        for (Manager m : managerToDepartmentMap.values()) {
            countMap.put(m, m.employees.size());
        }
        return countMap;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:18:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R2_EmployeeManagementSystem_sample3\src\FJC.java:97: 错误: 需要')'或','
            employee.setDepartment(managerToDepartmentMap.get(employee.getManager()).get(departmentToManagerMap.get(employee.getDepartment()));
                                                                                                                                              ^
1 个错误
=== END COMPILE LOG ===*/
