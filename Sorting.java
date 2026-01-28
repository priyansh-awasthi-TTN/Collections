import java.util.*;
import java.util.Comparator;

class Employee implements Comparable<Employee> {

    Double age;
    Double salary;
    String firstName;
    String lastName;

    public Employee(String firstName, String lastName, Double age, Double salary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.salary = salary;
    }

    @Override
    public int compareTo(Employee other) {
        int firstNameCompare = this.firstName.compareTo(other.firstName);
        if (firstNameCompare != 0) {
            return firstNameCompare;
        }
        return this.lastName.compareTo(other.lastName);
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " | Salary: " + salary;
    }
}


class SalaryComparator implements Comparator<Employee> {
    @Override
    public int compare(Employee e1, Employee e2) {
        return e1.salary.compareTo(e2.salary);
    }
}


public class Sorting {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("John", "Doe", 30.0, 60000.0));
        employees.add(new Employee("Alice", "Smith", 28.0, 75000.0));
        employees.add(new Employee("John", "Adams", 35.0, 50000.0));

        // Default sorting (firstName, then lastName)
        Collections.sort(employees);
        System.out.println("Sorted by Name:");
        employees.forEach(System.out::println);

        // Sorting by Salary
        Collections.sort(employees, new SalaryComparator());
        System.out.println("\nSorted by Salary:");
        employees.forEach(System.out::println);
    }
}

