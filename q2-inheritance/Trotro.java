// Name: Michael Asomani Quaning
// Student ID: 22443409
// Question: 2

public class Trotro extends Vehicle{
    private String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    public String getRoute() {
        return route;
    }

    @Override
    public double calculateFare(double km) {
        return baseFare + (km * 0.50);
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Type: Trotro | Route: " + route;
    }
}
