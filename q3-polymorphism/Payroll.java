// Senanu Yao Folikumah
// 22490587
// Question 3: Polymorphism

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double totalPay = 0;
        for (Employee employee: staff) {
            totalPay += employee.calculatePay();
        }

        return totalPay;
    }

    public static double calculateBonus(Employee e) {
        return 0.10 * e.calculatePay();
    }

    public static double calculateBonus(Employee e, double percent) {
        return (percent/100) * e.calculatePay();
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee hourE) {
            return e.getName() + " worked for " + hourE.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee comE) {
            return e.getName() + " sold " + comE.getSalesTotal() + " worth of items.";
        }
        return e.getName() + " is on a fixed amount.";
    }
}
