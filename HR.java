/**
 * HR.java
 * Child of Employee. Salary = base + 5% bonus on base salary.
 */
public class HR extends Employee {
    private static final double HR_BONUS_RATE = 0.05;

    public HR(String name, String id, double salary) {
        super(name, id, salary, "Human Resources");
    }

    @Override
    public double calculateSalary() {
        return baseSalary + (baseSalary * HR_BONUS_RATE);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("   HR Bonus (5%): " + (baseSalary * HR_BONUS_RATE));
    }
}
