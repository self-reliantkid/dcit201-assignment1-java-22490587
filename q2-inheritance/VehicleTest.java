// Senanu Yao Folikumah
// 22490587
// Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Trotro trotro = new Trotro("GT-1246-26", 15, 2.50, "Tema");
        Taxi taxi = new Taxi("AK-2313-25", 15.00, true);
        IntercityBus stc = new IntercityBus("GR-2908-22", 50, 170.00, "STC");
        VipBus vip = new VipBus("GN-3455-25", 70, 200.00, "VIP", true);

        Vehicle[] vehicles = {trotro, taxi, stc, vip};

        for (Vehicle vehicle: vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.println("Fare for 20km trip: " + vehicle.calculateFare(20));
            System.out.println();
        }
    }
}