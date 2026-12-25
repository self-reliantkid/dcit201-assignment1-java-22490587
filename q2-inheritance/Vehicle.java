// Senanu Yao Folikumah
// 22490587
// Question 2: Inheritance

public class Vehicle {
    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;
    protected static final double RATE_PER_KM = 1.50;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber() {
        return this.registrationNumber;
    }

    public int getCapacity() {
        return this.capacity;
    }

    public double calculateFare(double km) {
        return baseFare + RATE_PER_KM * km;
    }

    public String getDetails() {
        return "Reg: " + getRegistrationNumber() + " | Capacity: " + getCapacity();
    }
}