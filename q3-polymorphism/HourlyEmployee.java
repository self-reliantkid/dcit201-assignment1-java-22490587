// Senanu Yao Folikumah
// 22490587
// Question 3: Polymorphism

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return this.hourlyRate;
    }

    public double getHoursWorked() {
        return this.hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (getHoursWorked() > 160) {
            return (160 * getHourlyRate()) + ((getHoursWorked() - 160) * 1.5 * getHourlyRate());
        }
        return getHoursWorked() * getHourlyRate();
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
