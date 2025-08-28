import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company consisting of departments, offices, and employees.
 */
 class Company {
  private List<Department> departments = new ArrayList<>();
  private List<Employee> employees = new ArrayList<>();

  /**
   * Adds a department to the company.
   * @param department The department to add.
   * @return true if the department was added successfully, false otherwise.
   */
  public boolean addDepartment(Department department) {
    return departments.add(department);
  }

  /**
   * Deletes a department from the company.
   * @param department The department to delete.
   * @return true if the department was deleted successfully, false otherwise.
   */
  public boolean deleteDepartment(Department department) {
    boolean removed = departments.remove(department);
    if (removed) {
      department.deleteAllOffices();
      department.deleteManager();
    }
    return removed;
  }

  /**
   * Lists departments that do not have a manager assigned.
   * @return A list of departments without a manager, or null if all have managers.
   */
  public List<Department> listDepartmentsWithoutManager() {
    List<Department> result = new ArrayList<>();
    for (Department department : departments) {
      if (!department.hasManager()) {
        result.add(department);
      }
    }
    return result.isEmpty() ? null : result;
  }

  /**
   * Returns a list of all employees in the company.
   * @return A list of employees.
   */
  public List<Employee> getEmployees() {
    return new ArrayList<>(employees);
  }

  /**
   * Assigns an employee as the manager of a department.
   * @param employee The employee to assign as manager.
   * @param department The department to assign the manager to.
   * @return true if the assignment was successful, false otherwise.
   */
  public boolean assignManager(Employee employee, Department department) {
    if (department.hasManager()) {
      return false;
    }
    if (!employees.contains(employee)) {
      return false;
    }
    department.setManager(employee);
    return true;
  }

  /**
   * Returns a list of all departments in the company.
   * @return A list of departments.
   */
  public List<Department> getDepartments() {
    return new ArrayList<>(departments);
  }
}

/**
 * Represents a department within a company.
 */
 class Department {
  private List<Office> offices = new ArrayList<>();
  private Office headquarter;
  private Employee manager;

  /**
   * Assigns an office as the headquarter for the department.
   * @param office The office to assign as headquarter.
   * @return true if the office was assigned as headquarter successfully, false otherwise.
   */
  public boolean assignOfficeAsHeadquarter(Office office) {
    if (!offices.contains(office)) {
      return false;
    }
    if (headquarter != null) {
      headquarter.setIsHeadquarter(false);
    }
    headquarter = office;
    headquarter.setIsHeadquarter(true);
    return true;
  }

  /**
   * Checks if the department has a manager assigned.
   * @return true if a manager is assigned, false otherwise.
   */
  public boolean hasManager() {
    return manager != null;
  }

  /**
   * Deletes an employee from the department.
   * @param employee The employee to delete.
   * @return true if the employee was deleted successfully, false otherwise.
   */
  public boolean deleteEmployee(Employee employee) {
    return employees.remove(employee);
  }

  /**
   * Deletes an office from the department.
   * @param office The office to delete.
   * @return true if the office was deleted successfully, false otherwise.
   */
  public boolean deleteOffice(Office office) {
    if (office.equals(headquarter)) {
      headquarter = null;
    }
    return offices.remove(office);
  }

  /**
   * Returns a list of all offices in the department.
   * @return A list of offices.
   */
  public List<Office> getOffices() {
    return new ArrayList<>(offices);
  }

  /**
   * Sets an office for the department.
   * @param office The office to set.
   */
  public void setOffice(Office office) {
    offices.add(office);
  }

  /**
   * Returns the headquarter office of the department.
   * @return The headquarter office.
   */
  public Office getHeadquarter() {
    return headquarter;
  }

  /**
   * Sets the manager of the department.
   * @param manager The manager to set.
   */
  public void setManager(Employee manager) {
    this.manager = manager;
  }

  /**
   * Deletes all offices associated with the department.
   */
  public void deleteAllOffices() {
    offices.clear();
  }

  /**
   * Deletes the manager associated with the department.
   */
  public void deleteManager() {
    manager = null;
  }
}

/**
 * Represents an office within a department.
 */
 class Office {
  private boolean isHeadquarter;

  /**
   * Sets whether this office is the headquarter.
   * @param isHeadquarter true if this office is the headquarter, false otherwise.
   */
  public void setIsHeadquarter(boolean isHeadquarter) {
    this.isHeadquarter = isHeadquarter;
  }

  /**
   * Checks if this office is the headquarter.
   * @return true if this office is the headquarter, false otherwise.
   */
  public boolean isHeadquarter() {
    return isHeadquarter;
  }
}

/**
 * Represents an employee within a company.
 */
 class Employee {
  // Employee fields and methods
}
/*=== COMPILE LOG ===
2025-06-28 21:27:42
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample6\src\FJC.java:121: 错误: 找不到符号
    return employees.remove(employee);
           ^
  符号:   变量 employees
  位置: 类 Department
1 个错误
=== END COMPILE LOG ===*/
