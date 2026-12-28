// Name: Michael Asomani Quaning
// Student ID: 22443409
// Question: 3

public class Contractor extends Employee{
    private double projectFee;

    public Contractor(String name, String employeeId, double projectFee) {
        super(name, employeeId);
        this.projectFee = projectFee;
    }

    @Override
    public double calculatePay() {
        return projectFee;
    }

    @Override
    public String getRole() {
        return "Contractor";
    }
}
