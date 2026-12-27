// Name: Michael Asomani Quaning
// Student ID: 22443409
// Question: 2

public class Taxi extends Vehicle{
    private boolean hasAirConditioning;

    public Taxi(String registrationNumber, int capacity, double baseFare, boolean hasAirConditioning) {
        super(registrationNumber, capacity, baseFare);
        this.hasAirConditioning = hasAirConditioning;
    }

    public boolean hasAirConditioning() {
        return hasAirConditioning;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (hasAirConditioning) {
            fare += 10.0;
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Type: Taxi | AC: " + (hasAirConditioning ? "Yes" : "No");
    }
}
