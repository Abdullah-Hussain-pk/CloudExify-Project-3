import java.util.*;

/**
 * EmployeeApp.java
 * Main driver: stores employees in an ArrayList, validates input with
 * exception handling, displays a formatted table, and sorts by salary.
 */
public class EmployeeApp {
    private ArrayList<Employee> employees;

    public EmployeeApp() {
        employees = new ArrayList<Employee>();
    }

    // Validates salary before adding; catches bad input instead of crashing
    public void addEmployee(Employee emp) {
        try {
            if (emp.getBaseSalary() <= 0) {
                throw new IllegalArgumentException("Salary must be positive!");
            }
            employees.add(emp);
            System.out.println("Employee added: " + emp.getName());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void displayAllEmployees() {
        System.out.println("\nID     Name            Salary");
        System.out.println("-----------------------------------");
        for (Employee e : employees) {
            System.out.printf("%-6s %-15s %,.0f%n",
                    e.getEmployeeID(), e.getName(), e.getSalary());
        }
    }

    public void sortBySalary() {
        Collections.sort(employees, new Comparator<Employee>() {
            public int compare(Employee a, Employee b) {
                return Double.compare(a.getSalary(), b.getSalary());
            }
        });
        System.out.println("Sorted by salary!");
    }

    public static void main(String[] args) {
        EmployeeApp app = new EmployeeApp();

        System.out.println("=== Adding Employees ===");
        app.addEmployee(new Manager("Ahmed", "M001", 50000, 10000));
        app.addEmployee(new Developer("Ali", "D001", 40000, 6));   // >=5 yrs -> 20% bonus
        app.addEmployee(new Developer("Sara", "D002", 35000, 2));  // <5 yrs -> 10% bonus
        app.addEmployee(new HR("Bilal", "H001", 30000));           // 5% bonus

        System.out.println("\n=== Testing Exception Handling ===");
        app.addEmployee(new Manager("Bad Entry", "M999", -5000, 1000)); // should be caught

        app.displayAllEmployees();

        System.out.println("\n=== Polymorphism Demo (displayInfo) ===");
        for (Employee e : app.employees) {
            e.displayInfo();
        }

        System.out.println("\n=== Sorting ===");
        app.sortBySalary();
        app.displayAllEmployees();
    }
}
