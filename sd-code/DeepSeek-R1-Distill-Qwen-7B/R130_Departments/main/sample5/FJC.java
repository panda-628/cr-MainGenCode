import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

 class Company {
    private final List<Department> departments;
    private final Set<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public boolean isDepartmentExists(String name) {
        return departments.stream().anyMatch(d -> d.getName().equals(name));
    }

    public boolean isEmployeeExists(String name) {
        return employees.stream().anyMatch(e -> e.getName().equals(name));
    }
}

 class Department {
    private final Company company;
    private final Set<Office> offices;
    private final Employee manager;
    private final Office headquarters;

    public Department() {
        this.company = null;
        this.offices = new ArrayList<>();
        this.manager = null;
        this.headquarters = null;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Company getCompany() {
        return company;
    }

    public Set<Office> getOffices() {
        return offices;
    }

    public void setOffices(Set<Office> offices) {
        this.offices = offices;
    }

    public boolean assignHQ(Office office) {
        if (getManager() == null || office == null) {
            return false;
        }
        if (getOffices().contains(office)) {
            return false;
        }
        setHeadquarters(office);
        return true;
    }

    public boolean assignManager(Employee employee) {
        if (getManager() != null || isEmployeeExists(employee.getName())) {
            return false;
        }
        setManager(employee);
        return true;
    }

    public boolean deleteDepartment() {
        if (getCompany() == null || getDepartments().isEmpty()) {
            return false;
        }
        Department first = getDepartments().iterator().next();
        for (Office office : first.getOffices()) {
            first.setOffices(office != null ? new ArrayList<>(office) : new ArrayList<>());
        }
        List<Department> newDepartments = getDepartments().stream()
                .filter(d -> !d.getName().equals(first.getName()))
                .collect(Collectors.toList());
        getCompany().setDepartments(newDepartments);
        for (Employee employee : first.getEmployees()) {
            getCompany().remove(employee);
        }
        return true;
    }

    public boolean hasManager(Department department) {
        return department.getManager() != null;
    }
}

 class Office {
    private final Company company;
    private final String name;
    private final String building;
    private final String floor;

    public Office() {
        this.company = null;
        this.name = null;
        this.building = null;
        this.floor = null;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Company getCompany() {
        return company;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBuilding() {
        return building;
    }

    public void setBuilding(String building) {
        this.building = building;
    }

    public String getFloor() {
        return floor;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public boolean isHQ(Office office) {
        return office == getHeadquarters();
    }
}

 class Employee {
    private final String name;
    private final String email;
    private final boolean existsInCompany;

    public Employee() {
        this.name = null;
        this.email = null;
        this.existsInCompany = false;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public boolean existsInCompany() {
        return existsInCompany;
    }

    public void existsInCompany(boolean exists) {
        this.existsInCompany = exists;
    }
}

public static <T> T find(T[] collection, Comparator<T> comparator, Predicate<T> predicate) {
    return IntStream.range(0, collection.length)
            .mapToObj(i -> collection[i])
            .filter(i -> predicate.test(i))
            .findFirst()
            .orElse(null);
}

public static <T> void removeFromAll(T target, Collection<T> source) {
    source.forEach(t -> {
        if (t != target) {
            t.remove(target);
        }
    });
}
/*=== COMPILE LOG ===
2025-06-29 17:35:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:194: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
public static <T> T find(T[] collection, Comparator<T> comparator, Predicate<T> predicate) {
              ^
  （请使用 --enable-preview 以启用 隐式声明的类）
1 个错误
=== END COMPILE LOG ===*/
