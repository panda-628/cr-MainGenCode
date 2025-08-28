/**
 * Calculate the total salary of all employees in the company.
 * @return The total salary of all employees, rounded to two decimal places.
 */
public double calculateTotalSalary();

/**
 * Find the average working hours per week for all workers in the delivery department.
 * @return The average working hours, rounded to two decimal places. Returns 0 if no workers exist.
 */
public double calculateAverageWorkingHoursInDelivery();

/**
 * Determine the total commission amount for all salespeople in the company.
 * @return The total commission amount, rounded to two decimal places.
 */
public double calculateTotalCommission();

/**
 * Calculate the total holiday premiums paid to all shift workers in the company.
 * @return The total holiday premiums, rounded to two decimal places. Returns 0 if no shift workers exist.
 */
public double calculateTotalHolidayPremiums();

/**
 * Get the number of direct subordinate employees for each manager.
 * @return A map where the key is the manager's name and the value is the number of direct subordinates.
 */
public Map<String, Integer> getDirectSubordinatesCount();
/*=== COMPILE LOG ===
2025-06-29 12:13:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_114210_qwen2.5-72b-instruct\R2_EmployeeManagementSystem_sample7\src\FJC.java:5: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
public double calculateTotalSalary();
       ^
  （请使用 --enable-preview 以启用 隐式声明的类）
1 个错误
=== END COMPILE LOG ===*/
