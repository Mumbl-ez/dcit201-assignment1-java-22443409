// Name: Michael Asomani Quaning
// Student ID: 22443409
// Question: 3

public class FullTimeEmployee extends Employee{
    private double monthlySalary;
    private double bonus;

    public FullTimeEmployee(String name, String employeeId, double monthlySalary) {
        this(name, employeeId, monthlySalary, 0.0);
    }

    public FullTimeEmployee(String name, String employeeId, double monthlySalary, double bonus) {
        super(name, employeeId);
        this.monthlySalary = monthlySalary;
        this.bonus = bonus;
    }

    @Override
    public double calculatePay() {
        return monthlySalary + bonus;
    }

    @Override
    public String getRole() {
        return "Full-Time Employee";
    }
}
