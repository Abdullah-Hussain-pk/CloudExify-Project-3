/**
 * Manager.java
 * Child of Employee. Salary = base + flat bonus.
 */
public class Manager extends Employee {
    private double managerBonus;

    public Manager(String name, String id, double salary, double bonus) {
        super(name, id, salary, "Management");
        this.managerBonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + managerBonus;
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // reuse parent's formatted line
        System.out.println("   Manager Bonus: " + managerBonus);
    }

    public double getManagerBonus() {
        return managerBonus;
    }
}
