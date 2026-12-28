// Name: Michael Asomani Quaning
// Student ID: 22443409
// Question: 3

public class Employee {
    private final String name;
    private final String employeeId;

    public Employee(String name, String employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public double calculatePay() {
        return 0.0;
    }

    public String getRole() {
        return "Employee";
    }

    @Override
    public String toString() {
        return name + " (" + employeeId + ") - " + getRole()
                + " | Pay: GHS " + String.format("%.2f", calculatePay());
    }
}
