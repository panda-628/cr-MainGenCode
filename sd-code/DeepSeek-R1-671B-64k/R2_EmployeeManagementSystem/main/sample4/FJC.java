We are building an Employee Management System with the following requirements:

1. **Class Hierarchy**:
   - `Employee`: Base class with common attributes (department, name, dateOfBirth, socialInsuranceNumber).
   - `Worker`: Subclass of `Employee` with weeklyWorkingHours and hourlyRate.
     - `ShiftWorker`: Subclass of `Worker` with holidayHours and holidayPremiumRate.
     - `NonShiftWorker`: Subclass of `Worker` (no extra attributes).
   - `SalesPerson`: Subclass of `Employee` with fixedSalary, amountOfSales, commissionPercentage.
   - `Manager`: Subclass of `Employee` with fixedSalary, position, and list of subordinates.

2. **Departments**:
   - Department types: PRODUCTION, CONTROL, DELIVERY (using enum `DepartmentType`).
   - Each department has a manager (back-reference) and employees. Shift workers can only be in DELIVERY.

3. **Bidirectional Relationships**:
   - When an employee is added to a department, the employee's department is set and vice versa.
   - When a subordinate is added to a manager, the manager's subordinate list is updated.

4. **Computational Methods** (in `Company` class):
   - `calculateTotalSalary()`: Sum of all employee salaries (with specific formulas).
   - `findAverageWorkingHoursDelivery()`: Average weekly hours for workers in DELIVERY.
   - `calculateTotalCommission()`: Total commission for all salespeople.
   - `calculateTotalHolidayPremiums()`: Total holiday premiums for shift workers.
   - `getNumberOfSubordinatesPerManager()`: Map of managers to their subordinate counts.

Key implementation points:
- Use `BigDecimal` for precise monetary calculations (rounded to 2 decimals).
- Enforce constraints (e.g., shift workers only in DELIVERY) via validation in setters.
- Maintain bidirectional relationships with safe update methods to avoid recursion.
- Abstract `calculateSalary()` in `Employee` subclasses for polymorphic salary calculation.
- Detailed Javadoc for computational methods as specified.
</think>
/*=== COMPILE LOG ===
2025-07-01 19:26:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:1: 错误: 需要 class、interface、enum 或 record
We are building an Employee Management System with the following requirements:
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:4: 错误: 非法字符: '`'
   - `Employee`: Base class with common attributes (department, name, dateOfBirth, socialInsuranceNumber).
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:4: 错误: 非法字符: '`'
   - `Employee`: Base class with common attributes (department, name, dateOfBirth, socialInsuranceNumber).
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:4: 错误: 需要'{'
   - `Employee`: Base class with common attributes (department, name, dateOfBirth, socialInsuranceNumber).
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:5: 错误: 非法字符: '`'
   - `Worker`: Subclass of `Employee` with weeklyWorkingHours and hourlyRate.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:5: 错误: 非法字符: '`'
   - `Worker`: Subclass of `Employee` with weeklyWorkingHours and hourlyRate.
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:5: 错误: 非法字符: '`'
   - `Worker`: Subclass of `Employee` with weeklyWorkingHours and hourlyRate.
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:5: 错误: 非法字符: '`'
   - `Worker`: Subclass of `Employee` with weeklyWorkingHours and hourlyRate.
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:6: 错误: 非法字符: '`'
     - `ShiftWorker`: Subclass of `Worker` with holidayHours and holidayPremiumRate.
       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:6: 错误: 非法字符: '`'
     - `ShiftWorker`: Subclass of `Worker` with holidayHours and holidayPremiumRate.
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:6: 错误: 非法字符: '`'
     - `ShiftWorker`: Subclass of `Worker` with holidayHours and holidayPremiumRate.
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:6: 错误: 非法字符: '`'
     - `ShiftWorker`: Subclass of `Worker` with holidayHours and holidayPremiumRate.
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:7: 错误: 非法字符: '`'
     - `NonShiftWorker`: Subclass of `Worker` (no extra attributes).
       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:7: 错误: 非法字符: '`'
     - `NonShiftWorker`: Subclass of `Worker` (no extra attributes).
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:7: 错误: 非法字符: '`'
     - `NonShiftWorker`: Subclass of `Worker` (no extra attributes).
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:7: 错误: 非法字符: '`'
     - `NonShiftWorker`: Subclass of `Worker` (no extra attributes).
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:8: 错误: 非法字符: '`'
   - `SalesPerson`: Subclass of `Employee` with fixedSalary, amountOfSales, commissionPercentage.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:8: 错误: 非法字符: '`'
   - `SalesPerson`: Subclass of `Employee` with fixedSalary, amountOfSales, commissionPercentage.
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:8: 错误: 非法字符: '`'
   - `SalesPerson`: Subclass of `Employee` with fixedSalary, amountOfSales, commissionPercentage.
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:8: 错误: 非法字符: '`'
   - `SalesPerson`: Subclass of `Employee` with fixedSalary, amountOfSales, commissionPercentage.
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:9: 错误: 非法字符: '`'
   - `Manager`: Subclass of `Employee` with fixedSalary, position, and list of subordinates.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:9: 错误: 非法字符: '`'
   - `Manager`: Subclass of `Employee` with fixedSalary, position, and list of subordinates.
             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:9: 错误: 非法字符: '`'
   - `Manager`: Subclass of `Employee` with fixedSalary, position, and list of subordinates.
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:9: 错误: 非法字符: '`'
   - `Manager`: Subclass of `Employee` with fixedSalary, position, and list of subordinates.
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:12: 错误: 非法字符: '`'
   - Department types: PRODUCTION, CONTROL, DELIVERY (using enum `DepartmentType`).
                                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:12: 错误: 非法字符: '`'
   - Department types: PRODUCTION, CONTROL, DELIVERY (using enum `DepartmentType`).
                                                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:12: 错误: 非法的类型开始
   - Department types: PRODUCTION, CONTROL, DELIVERY (using enum `DepartmentType`).
                                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Each department has a manager (back-reference) and employees. Shift workers can only be in DELIVERY.
         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Each department has a manager (back-reference) and employees. Shift workers can only be in DELIVERY.
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Each department has a manager (back-reference) and employees. Shift workers can only be in DELIVERY.
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Each department has a manager (back-reference) and employees. Shift workers can only be in DELIVERY.
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Each department has a manager (back-reference) and employees. Shift workers can only be in DELIVERY.
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Each department has a manager (back-reference) and employees. Shift workers can only be in DELIVERY.
                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Each department has a manager (back-reference) and employees. Shift workers can only be in DELIVERY.
                                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Each department has a manager (back-reference) and employees. Shift workers can only be in DELIVERY.
                                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Each department has a manager (back-reference) and employees. Shift workers can only be in DELIVERY.
                                                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Each department has a manager (back-reference) and employees. Shift workers can only be in DELIVERY.
                                                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Each department has a manager (back-reference) and employees. Shift workers can only be in DELIVERY.
                                                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Each department has a manager (back-reference) and employees. Shift workers can only be in DELIVERY.
                                                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Each department has a manager (back-reference) and employees. Shift workers can only be in DELIVERY.
                                                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:13: 错误: 需要',', '}'或';'
   - Each department has a manager (back-reference) and employees. Shift workers can only be in DELIVERY.
                                                                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:15: 错误: 需要',', '}'或';'
3. **Bidirectional Relationships**:
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:15: 错误: 需要',', '}'或';'
3. **Bidirectional Relationships**:
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:16: 错误: 需要',', '}'或';'
   - When an employee is added to a department, the employee's department is set and vice versa.
         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:16: 错误: 需要',', '}'或';'
   - When an employee is added to a department, the employee's department is set and vice versa.
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:16: 错误: 需要',', '}'或';'
   - When an employee is added to a department, the employee's department is set and vice versa.
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:16: 错误: 需要',', '}'或';'
   - When an employee is added to a department, the employee's department is set and vice versa.
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:16: 错误: 需要',', '}'或';'
   - When an employee is added to a department, the employee's department is set and vice versa.
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:16: 错误: 需要',', '}'或';'
   - When an employee is added to a department, the employee's department is set and vice versa.
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:16: 错误: 需要',', '}'或';'
   - When an employee is added to a department, the employee's department is set and vice versa.
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:16: 错误: 需要',', '}'或';'
   - When an employee is added to a department, the employee's department is set and vice versa.
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:16: 错误: 未结束的字符文字
   - When an employee is added to a department, the employee's department is set and vice versa.
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:16: 错误: 需要';'
   - When an employee is added to a department, the employee's department is set and vice versa.
                                                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:16: 错误: 需要',', '}'或';'
   - When an employee is added to a department, the employee's department is set and vice versa.
                                                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:16: 错误: 需要',', '}'或';'
   - When an employee is added to a department, the employee's department is set and vice versa.
                                                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:16: 错误: 需要',', '}'或';'
   - When an employee is added to a department, the employee's department is set and vice versa.
                                                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:17: 错误: 需要',', '}'或';'
   - When a subordinate is added to a manager, the manager's subordinate list is updated.
         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:17: 错误: 需要',', '}'或';'
   - When a subordinate is added to a manager, the manager's subordinate list is updated.
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:17: 错误: 需要',', '}'或';'
   - When a subordinate is added to a manager, the manager's subordinate list is updated.
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:17: 错误: 需要',', '}'或';'
   - When a subordinate is added to a manager, the manager's subordinate list is updated.
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:17: 错误: 需要',', '}'或';'
   - When a subordinate is added to a manager, the manager's subordinate list is updated.
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:17: 错误: 需要',', '}'或';'
   - When a subordinate is added to a manager, the manager's subordinate list is updated.
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:17: 错误: 需要',', '}'或';'
   - When a subordinate is added to a manager, the manager's subordinate list is updated.
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:17: 错误: 需要',', '}'或';'
   - When a subordinate is added to a manager, the manager's subordinate list is updated.
                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:17: 错误: 未结束的字符文字
   - When a subordinate is added to a manager, the manager's subordinate list is updated.
                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:17: 错误: 需要';'
   - When a subordinate is added to a manager, the manager's subordinate list is updated.
                                                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:17: 错误: 需要',', '}'或';'
   - When a subordinate is added to a manager, the manager's subordinate list is updated.
                                                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:19: 错误: 需要',', '}'或';'
4. **Computational Methods** (in `Company` class):
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:19: 错误: 需要',', '}'或';'
4. **Computational Methods** (in `Company` class):
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:19: 错误: 非法字符: '`'
4. **Computational Methods** (in `Company` class):
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:19: 错误: 非法字符: '`'
4. **Computational Methods** (in `Company` class):
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:19: 错误: 非法的类型开始
4. **Computational Methods** (in `Company` class):
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:20: 错误: 非法字符: '`'
   - `calculateTotalSalary()`: Sum of all employee salaries (with specific formulas).
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:20: 错误: 非法字符: '`'
   - `calculateTotalSalary()`: Sum of all employee salaries (with specific formulas).
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:20: 错误: 需要';'
   - `calculateTotalSalary()`: Sum of all employee salaries (with specific formulas).
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:20: 错误: 需要',', '}'或';'
   - `calculateTotalSalary()`: Sum of all employee salaries (with specific formulas).
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:20: 错误: 需要',', '}'或';'
   - `calculateTotalSalary()`: Sum of all employee salaries (with specific formulas).
                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:20: 错误: 需要')'或','
   - `calculateTotalSalary()`: Sum of all employee salaries (with specific formulas).
                                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:20: 错误: 需要',', '}'或';'
   - `calculateTotalSalary()`: Sum of all employee salaries (with specific formulas).
                                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:20: 错误: 需要',', '}'或';'
   - `calculateTotalSalary()`: Sum of all employee salaries (with specific formulas).
                                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:21: 错误: 非法字符: '`'
   - `findAverageWorkingHoursDelivery()`: Average weekly hours for workers in DELIVERY.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:21: 错误: 非法字符: '`'
   - `findAverageWorkingHoursDelivery()`: Average weekly hours for workers in DELIVERY.
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:21: 错误: 需要';'
   - `findAverageWorkingHoursDelivery()`: Average weekly hours for workers in DELIVERY.
                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:21: 错误: 需要',', '}'或';'
   - `findAverageWorkingHoursDelivery()`: Average weekly hours for workers in DELIVERY.
                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:21: 错误: 非法的类型开始
   - `findAverageWorkingHoursDelivery()`: Average weekly hours for workers in DELIVERY.
                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:21: 错误: 需要',', '}'或';'
   - `findAverageWorkingHoursDelivery()`: Average weekly hours for workers in DELIVERY.
                                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:21: 错误: 需要',', '}'或';'
   - `findAverageWorkingHoursDelivery()`: Average weekly hours for workers in DELIVERY.
                                                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:21: 错误: 需要',', '}'或';'
   - `findAverageWorkingHoursDelivery()`: Average weekly hours for workers in DELIVERY.
                                                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:22: 错误: 非法字符: '`'
   - `calculateTotalCommission()`: Total commission for all salespeople.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:22: 错误: 非法字符: '`'
   - `calculateTotalCommission()`: Total commission for all salespeople.
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:22: 错误: 需要';'
   - `calculateTotalCommission()`: Total commission for all salespeople.
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:22: 错误: 需要',', '}'或';'
   - `calculateTotalCommission()`: Total commission for all salespeople.
                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:22: 错误: 需要',', '}'或';'
   - `calculateTotalCommission()`: Total commission for all salespeople.
                                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:23: 错误: 非法字符: '`'
   - `calculateTotalHolidayPremiums()`: Total holiday premiums for shift workers.
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:23: 错误: 非法字符: '`'
   - `calculateTotalHolidayPremiums()`: Total holiday premiums for shift workers.
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:23: 错误: 需要';'
   - `calculateTotalHolidayPremiums()`: Total holiday premiums for shift workers.
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:23: 错误: 需要',', '}'或';'
   - `calculateTotalHolidayPremiums()`: Total holiday premiums for shift workers.
                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:23: 错误: 非法的类型开始
   - `calculateTotalHolidayPremiums()`: Total holiday premiums for shift workers.
                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:23: 错误: 需要',', '}'或';'
   - `calculateTotalHolidayPremiums()`: Total holiday premiums for shift workers.
                                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R2_EmployeeManagementSystem_sample4\src\FJC.java:23: 错误: 需要',', '}'或';'
   - `calculateTotalHolidayPremiums()`: Total holiday premiums for shift workers.
                                                                                ^
100 个错误
仅显示前 100 个错误（共 148 个）；若要查看更多错误，请使用 -Xmaxerrs
=== END COMPILE LOG ===*/
