// Name: Umar Mohammed Amin | Student ID: 22445895 | Question: 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 2.00, "Legon to Madina"),
            new Taxi("GR-5678-24", 5.00, true),
            new IntercityBus("AS-2468-25", 45, 20.00, "Coastal Express"),
            new VipBus("BA-1357-25", 30, 30.00, "Comfort Line", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", vehicle.calculateFare(20));
            System.out.println();
        }
    }
}
