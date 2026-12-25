// Senanu Yao Folikumah
// 22490587
// Question 2: Inheritance

public class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned() {
        return this.airConditioned;
    }


    @Override
    public double calculateFare(double km) {
        if (this.airConditioned) {
            return super.calculateFare(km) + (0.20 * super.calculateFare(km));
        }
        return super.calculateFare(km);
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + isAirConditioned();
    }
}