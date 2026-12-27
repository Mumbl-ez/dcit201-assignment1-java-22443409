// Name: Michael Asomani Quaning
// Student ID: 22443409
// Question: 2

public class VipBus extends IntercityBus{
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    public boolean hasWifi() {
        return hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (hasWifi) {
            fare += 15.0;
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | VIP | WiFi: " + (hasWifi ? "Yes" : "No");
    }
}
