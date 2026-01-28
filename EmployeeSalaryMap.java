import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class Employee {

    private String name;
    private int age;
    private String designation;

    public Employee(String name, int age, String designation) {
        this.name = name;
        this.age = age;
        this.designation = designation;
    }

    // Required for Map key comparison
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        Employee employee = (Employee) o;
        return age == employee.age &&
               Objects.equals(name, employee.name) &&
               Objects.equals(designation, employee.designation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, designation);
    }

    @Override
    public String toString() {
        return name + " | " + age + " | " + designation;
    }
}


public class EmployeeSalaryMap {
    public static void main(String[] args) {

        Map<Employee, Double> employeeSalaryMap = new HashMap<>();

        Employee e1 = new Employee("Alice", 30, "Developer");
        Employee e2 = new Employee("Bob", 35, "Manager");
        Employee e3 = new Employee("Charlie", 28, "Tester");

        employeeSalaryMap.put(e1, 75000.0);
        employeeSalaryMap.put(e2, 90000.0);
        employeeSalaryMap.put(e3, 60000.0);

        // Accessing salary using Employee key
        System.out.println(employeeSalaryMap.get(e1)); // 75000.0

        // Iterating over Map
        for (Map.Entry<Employee, Double> entry : employeeSalaryMap.entrySet()) {
            System.out.println(entry.getKey() + " -> Salary: " + entry.getValue());
        }
    }
}
