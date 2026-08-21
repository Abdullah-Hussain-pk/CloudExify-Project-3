/**
 * Developer.java
 * Child of Employee. Salary = base + experience-tiered bonus.
 * 5+ years -> 20% bonus, otherwise -> 10% bonus.
 */
public class Developer extends Employee {
    private int yearsExperience;

    public Developer(String name, String id, double salary, int years) {
        super(name, id, salary, "Development");
        this.yearsExperience = years;
    }

    @Override
    public double calculateSalary() {
        double bonus = (yearsExperience >= 5) ? baseSalary * 0.20 : baseSalary * 0.10;
        return baseSalary + bonus;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("   Years Experience: " + yearsExperience);
    }

    public int getYearsExperience() {
        return yearsExperience;
    }
}
