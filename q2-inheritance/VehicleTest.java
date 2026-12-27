// Name: Michael Asomani Quaning
// Student ID: 22443409
// Question: 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[] {
                new Trotro("GR-1234-22", 15, 5.0, "Madina - Circle"),
                new Taxi("GW-5678-23", 4, 15.0, true),
                new IntercityBus("AS-9012-21", 45, 50.0, "STC"),
                new VipBus("GT-3456-24", 35, 80.0, "VIP Jeoun", true)
        };

        double distance = 20.0;
        System.out.println("=== Testing Vehicle Hierarchy (Distance: " + distance + " km) ===");

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare: GHS %.2f%n%n", v.calculateFare(distance));
        }

        System.out.println("Testing final method getRegistrationNumber(): " + vehicles[0].getRegistrationNumber());
    }
}
