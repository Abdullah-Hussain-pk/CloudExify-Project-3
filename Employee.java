/**
 * Employee.java
 * Abstract parent class for all employee types.
 * Holds common fields/behavior; forces subclasses to define calculateSalary().
 */
public abstract class Employee {
    protected String name;
    protected String employeeID;
    protected double baseSalary;
    protected String department;

    public Employee(String name, String id, double salary, String dept) {
        this.name = name;
        this.employeeID = id;
        this.baseSalary = salary;
        this.department = dept;
    }

    // Abstract method — every subclass must implement its own salary rule
    public abstract double calculateSalary();

    // Concrete method — shared by all employee types
    public void displayInfo() {
        System.out.println(name + " (" + employeeID + ") - " + department);
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return calculateSalary();
    }
}
