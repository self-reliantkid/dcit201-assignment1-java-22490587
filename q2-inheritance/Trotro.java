// Senanu Yao Folikumah
// 22490587
// Question 2: Inheritance

public class Trotro extends Vehicle {
    private String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    public String getRoute() {
        return this.route;
    }

    @Override
    public double calculateFare(double km) {
        return super.baseFare + 0.80 * km;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + getRoute();
    }
}