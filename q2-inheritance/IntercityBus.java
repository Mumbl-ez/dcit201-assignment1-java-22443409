// Name: Michael Asomani Quaning
// Student ID: 22443409
// Question: 2

public class IntercityBus extends Vehicle{
    private String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public double calculateFare(double km) {
        return baseFare + (km * 1.20);
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Type: IntercityBus | Company: " + company;
    }
}
