// Senanu Yao Folikumah
// 22490587
// Question 3: Polymorphism

public class CommissionEmployee extends Employee {
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary, double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return this.salesTotal;
    }

    public double getCommissionRate() {
        return this.commissionRate;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + getSalesTotal() * getCommissionRate();
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
