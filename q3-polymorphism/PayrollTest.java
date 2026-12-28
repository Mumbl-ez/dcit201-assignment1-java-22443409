// Name: Michael Asomani Quaning
// Student ID: 22443409
// Question: 3

public class PayrollTest {
    public static double calculateTotalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static void main(String[] args) {
        Employee[] staff = new Employee[] {
                new FullTimeEmployee("Ama Osei", "EMP-001", 4500.0),
                new FullTimeEmployee("Kwame Mensah", "EMP-002", 5200.0, 800.0),
                new PartTimeEmployee("Kofi Boateng", "EMP-003", 50.0, 40),
                new Contractor("Esi Darko", "EMP-004", 3500.0)
        };

        System.out.println("=== Company Payroll ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", calculateTotalPayroll(staff));
    }
}
