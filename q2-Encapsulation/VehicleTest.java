// NAME: APPIAGYEI DAVID 
// ID: 22443142
// QUESTION 2

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GN-7583-19", 15, 5.0, "Madina - Circle"),
            new Taxi("GR-5411-24", 4, 10.0, true),
            new IntercityBus("GX-691-24", 45, 50.0, "STC"),
            new VipBus("GE-1473-21", 35, 80.0, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.printf("%s | 10km Fare: GHS %.2f\n",v.getDetails(), v.calculateFare(10));
        }
    }
}
